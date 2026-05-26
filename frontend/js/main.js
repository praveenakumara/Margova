// Main application logic for Transport Agency Dashboard

document.addEventListener('DOMContentLoaded', () => {
    // Initialize dashboard
    loadDashboardStats();
    loadRecentActivity();
    loadUpcomingTrips();
    
    // Set up event listeners
    setupMobileMenu();
});

// Load dashboard statistics
async function loadDashboardStats() {
    try {
        // In a real app, these would come from the API
        // For demo purposes, we're using mock data
        const stats = {
            totalVehicles: 12,
            activeRoutes: 8,
            todayTrips: 24,
            revenueToday: 2450
        };
        
        document.getElementById('total-vehicles').textContent = stats.totalVehicles;
        document.getElementById('active-routes').textContent = stats.activeRoutes;
        document.getElementById('today-trips').textContent = stats.todayTrips;
        document.getElementById('revenue-today').textContent = formatCurrency(stats.revenueToday);
    } catch (error) {
        console.error('Error loading dashboard stats:', error);
        showNotification('Failed to load dashboard statistics', 'error');
    }
}

// Load recent activity
async function loadRecentActivity() {
    try {
        // Mock data for demo
        const activityList = document.getElementById('activity-list');
        
        // Clear loading state
        activityList.innerHTML = '';
        
        const activities = [
            {
                type: 'maintenance',
                title: 'Vehicle Maintenance Completed',
                description: 'Truck #VT-2045 underwent routine inspection',
                time: '2 hours ago'
            },
            {
                type: 'booking',
                title: 'New Booking Confirmed',
                description: 'Corporate client booked 2 vehicles for airport transfer',
                time: '4 hours ago'
            },
            {
                type: 'route',
                title: 'Route Optimization',
                description: 'Southern route adjusted for better fuel efficiency',
                time: '6 hours ago'
            }
        ];
        
        activities.forEach(activity => {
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
        showNotification('Failed to load recent activity', 'error');
    }
}

// Load upcoming trips
async function loadUpcomingTrips() {
    try {
        // Mock data for demo
        const tripsList = document.getElementById('upcoming-trips-list');
        
        // Clear loading state
        tripsList.innerHTML = '';
        
        const trips = [
            {
                title: 'City to Airport Transfer',
                details: 'Vehicle: VT-2045 • Driver: John Smith',
                time: 'Today, 2:30 PM'
            },
            {
                title: 'Corporate Event Transport',
                details: 'Vehicle: VT-3012 • Driver: Maria Garcia',
                time: 'Today, 4:00 PM'
            },
            {
                title: 'School Field Trip',
                details: 'Vehicle: VT-1089 • Driver: Robert Chen',
                time: 'Tomorrow, 8:00 AM'
            }
        ];
        
        trips.forEach(trip => {
            const tripItem = document.createElement('div');
            tripItem.className = 'trip-item';
            
            tripItem.innerHTML = `
                <div class="trip-details">
                    <h4>${trip.title}</h4>
                    <p>${trip.details}</p>
                </div>
                <div class="trip-time">${trip.time}</div>
            `;
            
            tripsList.appendChild(tripItem);
        });
    } catch (error) {
        console.error('Error loading upcoming trips:', error);
        showNotification('Failed to load upcoming trips', 'error');
    }
}

// Helper function to get activity color based on type
function getActivityColor(type) {
    switch (type) {
        case 'maintenance': return '#2ecc71'; // Green
        case 'booking': return '#3498db';     // Blue
        case 'route': return '#f39c12';       // Orange
        default: return '#9b59b6';            // Purple
    }
}

// Setup mobile menu functionality
function setupMobileMenu() {
    // Mobile menu toggle is handled in HTML via onclick attribute
    // This function can be expanded for more complex mobile menu behavior
}

// Currency formatting utility (imported from utils.js)
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount);
}

// Notification utility (imported from utils.js)
function showNotification(message, type = 'info') {
    // Remove any existing notifications
    const existing = document.querySelector('.notification');
    if (existing) {
        existing.remove();
    }
    
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    
    // Add to body
    document.body.appendChild(notification);
    
    // Remove after 3 seconds
    setTimeout(() => {
        notification.remove();
    }, 3000);
}