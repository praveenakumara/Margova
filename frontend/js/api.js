// API service for Transport Agency App
// Handles communication with the Spring Boot backend

const API_BASE_URL = 'http://localhost:8080/api';

// Generic fetch function with error handling
async function fetchAPI(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            headers: {
                'Content-Type': 'application/json',
                ...options.headers
            },
            ...options
        });

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Fleet API
export const fleetAPI = {
    getVehicles: () => fetchAPI('/fleet/vehicles'),
    getVehicle: (id) => fetchAPI(`/fleet/vehicles/${id}`),
    createVehicle: (vehicleData) => fetchAPI('/fleet/vehicles', {
        method: 'POST',
        body: JSON.stringify(vehicleData)
    }),
    updateVehicle: (id, vehicleData) => fetchAPI(`/fleet/vehicles/${id}`, {
        method: 'PUT',
        body: JSON.stringify(vehicleData)
    }),
    deleteVehicle: (id) => fetchAPI(`/fleet/vehicles/${id}`, {
        method: 'DELETE'
    })
};

// Routes API
export const routesAPI = {
    getRoutes: () => fetchAPI('/routes'),
    getRoute: (id) => fetchAPI(`/routes/${id}`),
    createRoute: (routeData) => fetchAPI('/routes', {
        method: 'POST',
        body: JSON.stringify(routeData)
    }),
    updateRoute: (id, routeData) => fetchAPI(`/routes/${id}`, {
        method: 'PUT',
        body: JSON.stringify(routeData)
    }),
    deleteRoute: (id) => fetchAPI(`/routes/${id}`, {
        method: 'DELETE'
    })
};

// Scheduling API
export const schedulingAPI = {
    getTrips: () => fetchAPI('/scheduling/trips'),
    getTrip: (id) => fetchAPI(`/scheduling/trips/${id}`),
    createTrip: (tripData) => fetchAPI('/scheduling/trips', {
        method: 'POST',
        body: JSON.stringify(tripData)
    }),
    updateTrip: (id, tripData) => fetchAPI(`/scheduling/trips/${id}`, {
        method: 'PUT',
        body: JSON.stringify(tripData)
    }),
    deleteTrip: (id) => fetchAPI(`/scheduling/trips/${id}`, {
        method: 'DELETE'
    })
};

// Bookings API
export const bookingsAPI = {
    getBookings: () => fetchAPI('/bookings'),
    getBooking: (id) => fetchAPI(`/bookings/${id}`),
    createBooking: (bookingData) => fetchAPI('/bookings', {
        method: 'POST',
        body: JSON.stringify(bookingData)
    }),
    updateBooking: (id, bookingData) => fetchAPI(`/bookings/${id}`, {
        method: 'PUT',
        body: JSON.stringify(bookingData)
    }),
    deleteBooking: (id) => fetchAPI(`/bookings/${id}`, {
        method: 'DELETE'
    })
};

// Customers API
export const customersAPI = {
    getCustomers: () => fetchAPI('/customers'),
    getCustomer: (id) => fetchAPI(`/customers/${id}`),
    createCustomer: (customerData) => fetchAPI('/customers', {
        method: 'POST',
        body: JSON.stringify(customerData)
    }),
    updateCustomer: (id, customerData) => fetchAPI(`/customers/${id}`, {
        method: 'PUT',
        body: JSON.stringify(customerData)
    }),
    deleteCustomer: (id) => fetchAPI(`/customers/${id}`, {
        method: 'DELETE'
    })
};

// Reports API
export const reportsAPI = {
    getSummary: () => fetchAPI('/reports/summary'),
    getRevenue: (params) => fetchAPI(`/reports/revenue?${new URLSearchParams(params)}`),
    getVehicleUtilization: () => fetchAPI('/reports/vehicle-utilization')
};

// Authentication API
export const authAPI = {
    login: (credentials) => fetchAPI('/auth/login', {
        method: 'POST',
        body: JSON.stringify(credentials)
    }),
    register: (userData) => fetchAPI('/auth/register', {
        method: 'POST',
        body: JSON.stringify(userData)
    }),
    logout: () => fetchAPI('/auth/logout', {
        method: 'POST'
    })
};