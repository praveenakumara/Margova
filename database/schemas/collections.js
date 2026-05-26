// MongoDB Collection Schemas for Transport Agency App

// ==================== USERS ====================
// Collection: users
// Schema:
// {
//   "_id": ObjectId,
//   "email": "admin@margova.com",
//   "password": "$2a$10$...", // BCrypt encrypted
//   "fullName": "Admin User",
//   "role": "ADMIN | MANAGER | DISPATCHER | DRIVER",
//   "active": true,
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }
// Indexes: email (unique)

// ==================== VEHICLES ====================
// Collection: vehicles
// Schema:
// {
//   "_id": ObjectId,
//   "licensePlate": "BUS-001",
//   "make": "Mercedes",
//   "model": "Sprinter",
//   "year": 2024,
//   "type": "BUS | TRUCK | VAN | CAR | MINIBUS",
//   "capacity": 50,
//   "status": "AVAILABLE | IN_TRANSIT | MAINTENANCE | OUT_OF_SERVICE",
//   "driverId": ObjectId (ref: users),
//   "lastMaintenanceDate": ISODate,
//   "nextMaintenanceDate": ISODate,
//   "currentOdometer": 15000.5,
//   "fuelLevel": 75.0,
//   "latitude": 40.7128,
//   "longitude": -74.0060,
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }
// Indexes: licensePlate (unique)

// ==================== ROUTES ====================
// Collection: routes
// Schema:
// {
//   "_id": ObjectId,
//   "name": "Downtown Express",
//   "description": "Route from City Center to Airport",
//   "origin": "City Center",
//   "destination": "Airport Terminal",
//   "waypoints": ["Midtown", "Suburb Station"],
//   "distance": 25.5,
//   "estimatedDuration": 35,
//   "basePrice": 5.00,
//   "pricePerKm": 0.50,
//   "status": "ACTIVE | INACTIVE",
//   "vehicleIds": [ObjectId],
//   "dailyTrips": 10,
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }

// ==================== TRIPS ====================
// Collection: trips
// Schema:
// {
//   "_id": ObjectId,
//   "routeId": ObjectId,
//   "vehicleId": ObjectId,
//   "driverId": ObjectId,
//   "tripNumber": "TRIP-001",
//   "scheduledStartTime": ISODate,
//   "scheduledEndTime": ISODate,
//   "actualStartTime": ISODate,
//   "actualEndTime": ISODate,
//   "status": "SCHEDULED | IN_PROGRESS | COMPLETED | CANCELLED | DELAYED",
//   "passengerCount": 30,
//   "actualDistance": 24.8,
//   "actualDuration": 33,
//   "fuelConsumed": 12.5,
//   "notes": "On time departure",
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }

// ==================== BOOKINGS ====================
// Collection: bookings
// Schema:
// {
//   "_id": ObjectId,
//   "customerId": ObjectId,
//   "tripId": ObjectId,
//   "vehicleId": ObjectId,
//   "bookingNumber": "BK-20260526-0001",
//   "bookingDate": ISODate,
//   "scheduledDateTime": ISODate,
//   "pickupDateTime": ISODate,
//   "dropoffDateTime": ISODate,
//   "numberOfPassengers": 2,
//   "totalPrice": 45.00,
//   "pickupLocation": "Grand Central Terminal",
//   "dropoffLocation": "JFK Airport",
//   "pickupAddress": "89 E 42nd St, New York, NY",
//   "dropoffAddress": "JFK Airport, Terminal 4",
//   "status": "PENDING | CONFIRMED | IN_PROGRESS | COMPLETED | CANCELLED",
//   "paymentStatus": "PENDING | PAID | PARTIALLY_PAID | REFUNDED",
//   "specialRequests": "Wheelchair accessible",
//   "notes": "",
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }
// Indexes: bookingNumber (unique)

// ==================== CUSTOMERS ====================
// Collection: customers
// Schema:
// {
//   "_id": ObjectId,
//   "customerNumber": "CUST-0001",
//   "firstName": "John",
//   "lastName": "Doe",
//   "email": "john@example.com",
//   "phone": "+1-555-0100",
//   "address": "123 Main St",
//   "city": "New York",
//   "state": "NY",
//   "zipCode": "10001",
//   "country": "USA",
//   "customerType": "INDIVIDUAL | CORPORATE | GOVERNMENT",
//   "companyName": "Acme Corp",
//   "taxId": "TAX-12345",
//   "sinceDate": ISODate,
//   "totalBookings": 15,
//   "totalSpent": 2500.00,
//   "isActive": true,
//   "lastBookingDate": ISODate,
//   "notes": "Preferred customer",
//   "createdAt": ISODate,
//   "updatedAt": ISODate
// }
// Indexes: customerNumber (unique), email (unique)