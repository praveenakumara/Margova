// API service for Transport Agency App
// Handles communication with the Spring Boot backend

const API_BASE_URL = (window.APP_CONFIG?.API_BASE_URL || 'http://localhost:8080') + '/api';

// Store auth token
let authToken = localStorage.getItem('authToken') || null;

function setAuthToken(token) {
    authToken = token;
    if (token) {
        localStorage.setItem('authToken', token);
    } else {
        localStorage.removeItem('authToken');
    }
}

function getAuthToken() {
    return authToken;
}

// Generic fetch function with error handling and auth
async function fetchAPI(endpoint, options = {}) {
    const headers = {
        'Content-Type': 'application/json',
        ...options.headers
    };

    if (authToken) {
        headers['Authorization'] = 'Bearer ' + authToken;
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            headers: headers,
            ...options
        });

        if (!response.ok) {
            if (response.status === 401) {
                // Token expired or invalid - redirect to login
                setAuthToken(null);
                window.location.href = 'login.html';
                throw new Error('Authentication required');
            }
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Fleet API
const fleetAPI = {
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
const routesAPI = {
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
const schedulingAPI = {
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
const bookingsAPI = {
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
const customersAPI = {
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
const reportsAPI = {
    getSummary: () => fetchAPI('/reports/summary'),
    getRevenue: (params) => fetchAPI(`/reports/revenue?${new URLSearchParams(params)}`),
    getVehicleUtilization: () => fetchAPI('/reports/vehicle-utilization'),
    getTripsSummary: (params) => fetchAPI(`/reports/trips-summary?${new URLSearchParams(params)}`)
};

// Authentication API
const authAPI = {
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

// Drivers API
const driversAPI = {
    getDrivers: () => fetchAPI('/drivers'),
    getDriver: (id) => fetchAPI(`/drivers/${id}`),
    getDriverByLicense: (license) => fetchAPI(`/drivers/license/${license}`),
    createDriver: (data) => fetchAPI('/drivers', {
        method: 'POST',
        body: JSON.stringify(data)
    }),
    updateDriver: (id, data) => fetchAPI(`/drivers/${id}`, {
        method: 'PUT',
        body: JSON.stringify(data)
    }),
    deleteDriver: (id) => fetchAPI(`/drivers/${id}`, {
        method: 'DELETE'
    }),
    getDriversByStatus: (status) => fetchAPI(`/drivers/status/${status}`),
    getAvailableDrivers: () => fetchAPI('/drivers/available'),
    assignVehicle: (driverId, vehicleId) => fetchAPI(`/drivers/${driverId}/assign-vehicle/${vehicleId}`, {
        method: 'POST'
    }),
    unassignVehicle: (driverId) => fetchAPI(`/drivers/${driverId}/unassign-vehicle`, {
        method: 'POST'
    }),
    updateStatus: (id, status) => fetchAPI(`/drivers/${id}/status?status=${status}`, {
        method: 'PATCH'
    }),
    getTopRated: (minRating) => fetchAPI(`/drivers/top-rated?minRating=${minRating}`)
};

// Driver Assignments API
const driverAssignmentsAPI = {
    getAssignments: () => fetchAPI('/drivers/assignments'),
    getAssignment: (id) => fetchAPI(`/drivers/assignments/${id}`),
    createAssignment: (data) => fetchAPI('/drivers/assignments', {
        method: 'POST',
        body: JSON.stringify(data)
    }),
    updateAssignment: (id, data) => fetchAPI(`/drivers/assignments/${id}`, {
        method: 'PUT',
        body: JSON.stringify(data)
    }),
    deleteAssignment: (id) => fetchAPI(`/drivers/assignments/${id}`, {
        method: 'DELETE'
    }),
    getByDriver: (driverId) => fetchAPI(`/drivers/assignments/driver/${driverId}`),
    getByTrip: (tripId) => fetchAPI(`/drivers/assignments/trip/${tripId}`),
    getByStatus: (status) => fetchAPI(`/drivers/assignments/status/${status}`),
    getTodays: () => fetchAPI('/drivers/assignments/today'),
    checkIn: (id) => fetchAPI(`/drivers/assignments/${id}/check-in`, { method: 'POST' }),
    checkOut: (id) => fetchAPI(`/drivers/assignments/${id}/check-out`, { method: 'POST' }),
    complete: (id) => fetchAPI(`/drivers/assignments/${id}/complete`, { method: 'POST' }),
    cancel: (id) => fetchAPI(`/drivers/assignments/${id}/cancel`, { method: 'POST' }),
    getActiveByDriver: (driverId) => fetchAPI(`/drivers/assignments/driver/${driverId}/active`)
};

// Payments API
const paymentsAPI = {
    getPayments: () => fetchAPI('/payments'),
    getPayment: (id) => fetchAPI(`/payments/${id}`),
    getPaymentsByBooking: (bookingId) => fetchAPI(`/payments/booking/${bookingId}`),
    getPaymentsByCustomer: (customerId) => fetchAPI(`/payments/customer/${customerId}`),
    getPaymentsByStatus: (status) => fetchAPI(`/payments/status/${status}`),
    getSupportedGateways: () => fetchAPI('/payments/gateways'),
    initiatePayment: (data) => fetchAPI('/payments/initiate', {
        method: 'POST',
        body: JSON.stringify(data)
    }),
    verifyPayment: (transactionId) => fetchAPI('/payments/verify', {
        method: 'POST',
        body: JSON.stringify({ transactionId })
    }),
    refundPayment: (transactionId) => fetchAPI('/payments/refund', {
        method: 'POST',
        body: JSON.stringify({ transactionId })
    })
};