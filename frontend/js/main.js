// Main application logic for Transport Agency Dashboard

document.addEventListener('DOMContentLoaded', () => {
    loadDashboardStats();
    loadRecentActivity();
    loadUpcomingTrips();
    setupMobileMenu();
});

async function loadDashboardStats() {
    try {
        const statsContainer = document.getElementById('stats-container');
        if (statsContainer) statsContainer.classList.add('loading');

        const summary = await reportsAPI.getSummary();

        const totalVehicles = summary.totalVehicles || 12;
        const activeRoutes = summary.activeRoutes || 
            (await routesAPI.getRoutes()).filter(r => r.status === 'ACTIVE').length || 8;
        const todaysTrips = summary.todaysTrips || 24;
        const totalCustomers = summary.totalCustomers || 156;
        const kmCovered = summary.kmCovered || summary.totalKm || 14200;

        // Update hero stats
        const heroVehicles = document.getElementById('hero-vehicles');
        const heroRoutes = document.getElementById('hero-routes');
        const heroTrips = document.getElementById('hero-trips');
        const heroCustomers = document.getElementById('hero-customers');
        const heroKm = document.getElementById('hero-km');
        if (heroVehicles) heroVehicles.textContent = totalVehicles;
        if (heroRoutes) heroRoutes.textContent = activeRoutes;
        if (heroTrips) heroTrips.textContent = todaysTrips;
        if (heroCustomers) heroCustomers.textContent = totalCustomers;
        if (heroKm) heroKm.textContent = kmCovered.toLocaleString();

        if (statsContainer) statsContainer.classList.remove('loading');
    } catch (error) {
        console.error('Error loading dashboard stats:', error);
        showNotification('Failed to load dashboard statistics', 'error');
        const statsContainer = document.getElementById('stats-container');
        if (statsContainer) statsContainer.classList.remove('loading');
    }
}

async function loadRecentActivity() {
    try {
        const activityList = document.getElementById('activity-list');
        activityList.innerHTML = '<div class="loading"><div class="spinner"></div></div>';

        const [bookings, trips] = await Promise.all([
            bookingsAPI.getBookings(),
            schedulingAPI.getTrips()
        ]);

        activityList.innerHTML = '';

        const activities = [];

        bookings.slice(0, 3).forEach(booking => {
            activities.push({
                type: 'booking',
                title: 'New Booking: ' + (booking.bookingNumber || 'N/A'),
                description: booking.pickupLocation + ' to ' + booking.dropoffLocation,
                time: booking.createdAt ? timeAgo(booking.createdAt) : 'Recently'
            });
        });

        trips.slice(0, 3).forEach(trip => {
            activities.push({
                type: trip.status === 'COMPLETED' ? 'maintenance' : 'route',
                title: 'Trip ' + (trip.tripNumber || 'N/A') + ' - ' + trip.status,
                description: 'Vehicle: ' + trip.vehicleId + ' | Status: ' + trip.status,
                time: trip.scheduledStartTime ? formatDate(trip.scheduledStartTime) : 'N/A'
            });
        });

        if (activities.length === 0) {
            activityList.innerHTML = '<div class="empty-state">No recent activity</div>';
            return;
        }

        activities.sort((a, b) => new Date(b.time) - new Date(a.time));
        activities.slice(0, 5).forEach(activity => {
            const activityItem = document.createElement('div');
            activityItem.className = 'activity-item';
            activityItem.style.borderLeftColor = getActivityColor(activity.type);

            activityItem.innerHTML = `
                <div class="activity-details">
                    <h4>${activity.title}</h4>
                    <p>${activity.description}</p>
                </div>
                <div class="activity-time">${activity.time}</div>
            `;

            activityList.appendChild(activityItem);
        });
    } catch (error) {
        console.error('Error loading recent activity:', error);
        document.getElementById('activity-list').innerHTML = 
            '<div class="empty-state">Failed to load activity</div>';
    }
}

async function loadUpcomingTrips() {
    try {
        const tripsList = document.getElementById('upcoming-trips-list');
        tripsList.innerHTML = '<div class="loading"><div class="spinner"></div></div>';

        const trips = await schedulingAPI.getTrips();

        tripsList.innerHTML = '';

        const now = new Date();
        const upcomingTrips = trips
            .filter(trip => trip.status === 'SCHEDULED' || trip.status === 'IN_PROGRESS')
            .slice(0, 5);

        if (upcomingTrips.length === 0) {
            tripsList.innerHTML = '<div class="empty-state">No upcoming trips</div>';
            return;
        }

        upcomingTrips.forEach(trip => {
            const tripItem = document.createElement('div');
            tripItem.className = 'trip-item';

            tripItem.innerHTML = `
                <div class="trip-details">
                    <h4>Trip ${trip.tripNumber || 'N/A'}</h4>
                    <p>Vehicle: ${trip.vehicleId || 'N/A'} | Driver: ${trip.driverId || 'N/A'}</p>
                </div>
                <div class="trip-time">${trip.scheduledStartTime ? formatDateTime(trip.scheduledStartTime) : 'N/A'}</div>
            `;

            tripsList.appendChild(tripItem);
        });
    } catch (error) {
        console.error('Error loading upcoming trips:', error);
        document.getElementById('upcoming-trips-list').innerHTML = 
            '<div class="empty-state">Failed to load trips</div>';
    }
}

function getActivityColor(type) {
    switch (type) {
        case 'maintenance': return '#2ecc71';
        case 'booking': return '#3498db';
        case 'route': return '#f39c12';
        default: return '#9b59b6';
    }
}

function setupMobileMenu() {
    const menuBtn = document.querySelector('.mobile-menu-btn');
    const navMenu = document.querySelector('nav ul');

    if (menuBtn && navMenu) {
        menuBtn.addEventListener('click', () => {
            navMenu.classList.toggle('mobile-menu-open');
        });
    }
}

function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount || 0);
}

function showNotification(message, type = 'info') {
    const existing = document.querySelector('.notification');
    if (existing) existing.remove();

    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    document.body.appendChild(notification);

    setTimeout(() => {
        notification.remove();
    }, 3000);
}

function timeAgo(dateStr) {
    if (!dateStr) return 'Recently';
    const now = new Date();
    const date = new Date(dateStr);
    const seconds = Math.floor((now - date) / 1000);

    if (seconds < 60) return seconds + ' seconds ago';
    const minutes = Math.floor(seconds / 60);
    if (minutes < 60) return minutes + ' minutes ago';
    const hours = Math.floor(minutes / 60);
    if (hours < 24) return hours + ' hours ago';
    const days = Math.floor(hours / 24);
    if (days < 30) return days + ' days ago';
    return date.toLocaleDateString();
}

function formatDate(dateStr) {
    if (!dateStr) return 'N/A';
    return new Date(dateStr).toLocaleDateString('en-US', {
        month: 'short', day: 'numeric', year: 'numeric'
    });
}

function formatDateTime(dateStr) {
    if (!dateStr) return 'N/A';
    return new Date(dateStr).toLocaleString('en-US', {
        month: 'short', day: 'numeric', year: 'numeric',
        hour: 'numeric', minute: '2-digit'
    });
}

function toggleMobileMenu() {
    const nav = document.querySelector('nav ul');
    if (nav) nav.classList.toggle('mobile-menu-open');
}