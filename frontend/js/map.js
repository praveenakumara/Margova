// Google Maps Integration for Margova Transport App
// Get your API key: https://console.cloud.google.com/google/maps-apis

const GOOGLE_MAPS_API_KEY = 'YOUR_GOOGLE_MAPS_API_KEY';

let mapsLibrary = null;
let mapInstances = {};

function loadGoogleMapsAPI() {
    return new Promise((resolve, reject) => {
        if (window.google && window.google.maps) {
            resolve(window.google.maps);
            return;
        }
        if (document.getElementById('google-maps-script')) {
            const checkReady = setInterval(() => {
                if (window.google && window.google.maps) {
                    clearInterval(checkReady);
                    resolve(window.google.maps);
                }
            }, 200);
            return;
        }
        const script = document.createElement('script');
        script.id = 'google-maps-script';
        script.src = `https://maps.googleapis.com/maps/api/js?key=${GOOGLE_MAPS_API_KEY}&libraries=places`;
        script.async = true;
        script.defer = true;
        script.onload = () => {
            if (window.google && window.google.maps) {
                resolve(window.google.maps);
            } else {
                reject(new Error('Google Maps failed to load'));
            }
        };
        script.onerror = () => reject(new Error('Failed to load Google Maps API'));
        document.head.appendChild(script);
    });
}

async function initMap(containerId, options = {}) {
    try {
        const maps = await loadGoogleMapsAPI();
        const center = options.center || { lat: 40.7128, lng: -74.0060 };
        
        const map = new maps.Map(document.getElementById(containerId), {
            center: center,
            zoom: options.zoom || 12,
            mapTypeId: maps.MapTypeId.ROADMAP,
            mapTypeControl: true,
            streetViewControl: true,
            fullscreenControl: true,
            zoomControl: true,
            styles: options.styles || [
                { featureType: 'poi', elementType: 'labels', stylers: [{ visibility: 'off' }] },
                { featureType: 'transit', elementType: 'labels', stylers: [{ visibility: 'off' }] }
            ]
        });

        mapInstances[containerId] = map;
        return map;
    } catch (error) {
        console.error('Map init error:', error);
        const container = document.getElementById(containerId);
        if (container) {
            container.innerHTML = `
                <div class="map-error">
                    <div class="map-error-icon">🗺️</div>
                    <h3>Map Unavailable</h3>
                    <p>Google Maps could not be loaded. Please check your API key.</p>
                    <small>Set your key in <code>frontend/js/map.js</code> (GOOGLE_MAPS_API_KEY)</small>
                </div>
            `;
        }
        return null;
    }
}

function addMarker(map, position, options = {}) {
    if (!map || !window.google) return null;
    
    const marker = new window.google.maps.Marker({
        position: position,
        map: map,
        title: options.title || 'Vehicle',
        icon: options.icon || null,
        animation: options.animate ? window.google.maps.Animation.DROP : null,
        label: options.label || null
    });

    if (options.infoContent) {
        const infoWindow = new window.google.maps.InfoWindow({
            content: options.infoContent
        });
        marker.addListener('click', () => infoWindow.open(map, marker));
    }

    return marker;
}

function addRoutePolyline(map, path, options = {}) {
    if (!map || !window.google || !path || path.length < 2) return null;

    const polyline = new window.google.maps.Polyline({
        path: path,
        geodesic: true,
        strokeColor: options.color || '#6a11cb',
        strokeOpacity: options.opacity || 0.8,
        strokeWeight: options.weight || 4,
        map: map
    });

    return polyline;
}

function addWaypointMarkers(map, waypoints, options = {}) {
    if (!map || !window.google || !waypoints) return;
    const markers = [];

    waypoints.forEach((wp, index) => {
        const marker = new window.google.maps.Marker({
            position: { lat: wp.lat, lng: wp.lng },
            map: map,
            title: wp.label || `Stop ${index + 1}`,
            label: options.showLabels ? `${index + 1}` : null,
            icon: {
                path: window.google.maps.SymbolPath.CIRCLE,
                scale: 8,
                fillColor: index === 0 ? '#2ecc71' : index === waypoints.length - 1 ? '#e74c3c' : '#6a11cb',
                fillOpacity: 1,
                strokeColor: '#fff',
                strokeWeight: 2
            }
        });

        if (wp.infoContent) {
            const infoWindow = new window.google.maps.InfoWindow({ content: wp.infoContent });
            marker.addListener('click', () => infoWindow.open(map, marker));
        }

        markers.push(marker);
    });

    return markers;
}

function fitMapToBounds(map, coordinates) {
    if (!map || !window.google || !coordinates || coordinates.length === 0) return;

    const bounds = new window.google.maps.LatLngBounds();
    coordinates.forEach(coord => bounds.extend(coord));
    map.fitBounds(bounds);

    if (coordinates.length === 1) {
        map.setZoom(14);
    }
}

function geocodeAddress(address) {
    return new Promise((resolve, reject) => {
        if (!window.google) {
            reject(new Error('Google Maps not loaded'));
            return;
        }
        const geocoder = new window.google.maps.Geocoder();
        geocoder.geocode({ address: address }, (results, status) => {
            if (status === 'OK' && results[0]) {
                resolve({
                    lat: results[0].geometry.location.lat(),
                    lng: results[0].geometry.location.lng(),
                    formattedAddress: results[0].formatted_address
                });
            } else {
                reject(new Error(`Geocoding failed: ${status}`));
            }
        });
    });
}

function addMarkerCluster(map, markers, options = {}) {
    if (!map || !window.google || !markers || markers.length === 0) return;

    // Fallback: just add all markers individually if no cluster library
    markers.forEach(m => addMarker(map, m.position, m.options));
}

async function showRouteOnMap(containerId, routeData) {
    const map = await initMap(containerId, { zoom: 12 });
    if (!map) return;

    const coordinates = [];

    if (routeData.originCoords) {
        coordinates.push(routeData.originCoords);
    }
    if (routeData.waypointsCoords) {
        routeData.waypointsCoords.forEach(wp => coordinates.push(wp));
    }
    if (routeData.destinationCoords) {
        coordinates.push(routeData.destinationCoords);
    }

    if (coordinates.length >= 2) {
        addRoutePolyline(map, coordinates, {
            color: '#6a11cb',
            weight: 4
        });
    }

    const waypoints = [];
    if (routeData.originCoords) {
        waypoints.push({
            lat: routeData.originCoords.lat,
            lng: routeData.originCoords.lng,
            label: routeData.originName || 'Origin',
            infoContent: `<div class="map-info"><strong>Origin</strong><br>${routeData.originName || ''}</div>`
        });
    }
    
    const wpWithLabels = (routeData.waypointsCoords || []).map((wp, i) => ({
        lat: wp.lat,
        lng: wp.lng,
        label: `Stop ${i + 1}`,
        infoContent: `<div class="map-info"><strong>Stop ${i + 1}</strong><br>Waypoint</div>`
    }));
    waypoints.push(...wpWithLabels);

    if (routeData.destinationCoords) {
        waypoints.push({
            lat: routeData.destinationCoords.lat,
            lng: routeData.destinationCoords.lng,
            label: routeData.destinationName || 'Destination',
            infoContent: `<div class="map-info"><strong>Destination</strong><br>${routeData.destinationName || ''}</div>`
        });
    }

    if (waypoints.length > 0) {
        addWaypointMarkers(map, waypoints, { showLabels: true });
    }

    if (coordinates.length > 0) {
        fitMapToBounds(map, coordinates);
    }
}

async function showVehiclesOnMap(containerId, vehicles, options = {}) {
    const map = await initMap(containerId, { zoom: 11 });
    if (!map) return;

    const coordinates = [];
    const vehicleIcons = {
        'BUS': 'https://maps.google.com/mapfiles/ms/icons/bus.png',
        'TRUCK': 'https://maps.google.com/mapfiles/ms/icons/truck.png',
        'VAN': 'https://maps.google.com/mapfiles/ms/icons/blue-dot.png',
        'CAR': 'https://maps.google.com/mapfiles/ms/icons/red-dot.png'
    };

    vehicles.forEach(v => {
        if (v.latitude && v.longitude && v.latitude !== 0 && v.longitude !== 0) {
            const pos = { lat: v.latitude, lng: v.longitude };
            coordinates.push(pos);

            const statusColors = {
                'AVAILABLE': '#2ecc71',
                'IN_TRANSIT': '#3498db',
                'MAINTENANCE': '#f39c12',
                'OUT_OF_SERVICE': '#e74c3c'
            };

            addMarker(map, pos, {
                title: v.licensePlate || v.id,
                icon: options.useCustomIcons ? (vehicleIcons[v.type] || null) : {
                    path: window.google.maps.SymbolPath.CIRCLE,
                    scale: 10,
                    fillColor: statusColors[v.status] || '#6a11cb',
                    fillOpacity: 1,
                    strokeColor: '#fff',
                    strokeWeight: 2
                },
                label: options.showLabels ? (v.licensePlate || '').substring(0, 3) : null,
                infoContent: `
                    <div class="map-info">
                        <h4 style="margin:0 0 5px">${v.licensePlate || 'N/A'}</h4>
                        <p><strong>Type:</strong> ${v.type || 'N/A'}</p>
                        <p><strong>Status:</strong> <span class="vehicle-status" style="display:inline-block;padding:2px 8px;border-radius:8px;font-size:11px;background:${statusColors[v.status] || '#6a11cb'};color:#fff">${v.status || 'N/A'}</span></p>
                        <p><strong>Driver:</strong> ${v.driverId || 'Unassigned'}</p>
                        <p><strong>Fuel:</strong> ${v.fuelLevel || 0}%</p>
                    </div>
                `
            });
        }
    });

    if (coordinates.length > 0) {
        fitMapToBounds(map, coordinates);
    }

    if (coordinates.length === 0) {
        const container = document.getElementById(containerId);
        if (container) {
            container.innerHTML = `
                <div class="map-empty">
                    <div class="map-empty-icon">📍</div>
                    <p>No vehicle locations available</p>
                </div>
            `;
        }
    }
}

async function showAllActivityOnMap(containerId, vehicles, routes) {
    const map = await initMap(containerId, { zoom: 11 });
    if (!map) return;

    const allCoords = [];

    if (vehicles) {
        vehicles.forEach(v => {
            if (v.latitude && v.longitude && v.latitude !== 0 && v.longitude !== 0) {
                const pos = { lat: v.latitude, lng: v.longitude };
                allCoords.push(pos);
                addMarker(map, pos, {
                    title: v.licensePlate,
                    infoContent: `<div class="map-info"><strong>${v.licensePlate || 'Vehicle'}</strong><br>${v.type || ''} - ${v.status || ''}</div>`
                });
            }
        });
    }

    // Always show a default center point if no data
    if (allCoords.length === 0) {
        allCoords.push({ lat: 40.7128, lng: -74.0060 });
        map.setCenter(allCoords[0]);
        map.setZoom(10);
    } else {
        fitMapToBounds(map, allCoords);
    }
}