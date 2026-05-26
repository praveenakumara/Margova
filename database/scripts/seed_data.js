// Seed data script for Transport Agency App
// Run with: mongosh transportagency seed_data.js

// Clear existing data
db.users.deleteMany({});
db.vehicles.deleteMany({});
db.routes.deleteMany({});
db.trips.deleteMany({});
db.bookings.deleteMany({});
db.customers.deleteMany({});
db.drivers.deleteMany({});
db.driver_assignments.deleteMany({});

// Create indexes
db.users.createIndex({ email: 1 }, { unique: true });
db.vehicles.createIndex({ licensePlate: 1 }, { unique: true });
db.bookings.createIndex({ bookingNumber: 1 }, { unique: true });
db.customers.createIndex({ customerNumber: 1 }, { unique: true });
db.customers.createIndex({ email: 1 }, { unique: true });
db.trips.createIndex({ tripNumber: 1 }, { unique: true });
db.drivers.createIndex({ licenseNumber: 1 }, { unique: true });
db.drivers.createIndex({ email: 1 }, { unique: true });

print("Indexes created successfully");

// ==================== SEED USERS ====================
const adminUser = db.users.insertOne({
    email: "admin@margova.com",
    password: "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy", // password: "admin123"
    fullName: "Admin User",
    role: "ADMIN",
    active: true,
    createdAt: new Date(),
    updatedAt: new Date()
});

const dispatcherUser = db.users.insertOne({
    email: "dispatcher@margova.com",
    password: "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy", // password: "admin123"
    fullName: "Jane Dispatcher",
    role: "DISPATCHER",
    active: true,
    createdAt: new Date(),
    updatedAt: new Date()
});

const driverUser1 = db.users.insertOne({
    email: "driver1@margova.com",
    password: "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy", // password: "admin123"
    fullName: "John Smith",
    role: "DRIVER",
    active: true,
    createdAt: new Date(),
    updatedAt: new Date()
});

const driverUser2 = db.users.insertOne({
    email: "driver2@margova.com",
    password: "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy", // password: "admin123"
    fullName: "Maria Garcia",
    role: "DRIVER",
    active: true,
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Users seeded: " + db.users.countDocuments());

// ==================== SEED VEHICLES ====================
const vehicle1 = db.vehicles.insertOne({
    licensePlate: "BUS-001",
    make: "Mercedes",
    model: "Sprinter",
    year: 2024,
    type: "BUS",
    capacity: 50,
    status: "AVAILABLE",
    driverId: driverUser1.insertedId.toString(),
    lastMaintenanceDate: new Date("2026-05-01"),
    nextMaintenanceDate: new Date("2026-06-01"),
    currentOdometer: 15420.5,
    fuelLevel: 85.0,
    latitude: 40.7128,
    longitude: -74.0060,
    createdAt: new Date(),
    updatedAt: new Date()
});

const vehicle2 = db.vehicles.insertOne({
    licensePlate: "VAN-002",
    make: "Ford",
    model: "Transit",
    year: 2023,
    type: "VAN",
    capacity: 12,
    status: "AVAILABLE",
    driverId: driverUser2.insertedId.toString(),
    lastMaintenanceDate: new Date("2026-05-15"),
    nextMaintenanceDate: new Date("2026-06-15"),
    currentOdometer: 8920.3,
    fuelLevel: 62.0,
    latitude: 40.7580,
    longitude: -73.9855,
    createdAt: new Date(),
    updatedAt: new Date()
});

const vehicle3 = db.vehicles.insertOne({
    licensePlate: "TRK-003",
    make: "Volvo",
    model: "FH16",
    year: 2022,
    type: "TRUCK",
    capacity: 2,
    status: "MAINTENANCE",
    driverId: "",
    lastMaintenanceDate: new Date("2026-05-20"),
    nextMaintenanceDate: new Date("2026-05-27"),
    currentOdometer: 45210.0,
    fuelLevel: 10.0,
    latitude: 40.7484,
    longitude: -73.9857,
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Vehicles seeded: " + db.vehicles.countDocuments());

// ==================== SEED CUSTOMERS ====================
const customer1 = db.customers.insertOne({
    customerNumber: "CUST-0001",
    firstName: "Alice",
    lastName: "Johnson",
    email: "alice@example.com",
    phone: "+1-555-0101",
    address: "456 Park Ave",
    city: "New York",
    state: "NY",
    zipCode: "10022",
    country: "USA",
    customerType: "INDIVIDUAL",
    companyName: null,
    taxId: null,
    sinceDate: new Date("2025-01-15"),
    totalBookings: 12,
    totalSpent: 840.00,
    isActive: true,
    lastBookingDate: new Date("2026-05-20"),
    notes: "Regular customer",
    createdAt: new Date(),
    updatedAt: new Date()
});

const customer2 = db.customers.insertOne({
    customerNumber: "CUST-0002",
    firstName: "Robert",
    lastName: "Chen",
    email: "robert.chen@acmecorp.com",
    phone: "+1-555-0102",
    address: "789 Corporate Blvd",
    city: "New York",
    state: "NY",
    zipCode: "10036",
    country: "USA",
    customerType: "CORPORATE",
    companyName: "Acme Corp",
    taxId: "TAX-98765",
    sinceDate: new Date("2024-06-01"),
    totalBookings: 45,
    totalSpent: 12500.00,
    isActive: true,
    lastBookingDate: new Date("2026-05-25"),
    notes: "Corporate account - monthly billing",
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Customers seeded: " + db.customers.countDocuments());

// ==================== SEED ROUTES ====================
const route1 = db.routes.insertOne({
    name: "Downtown Express",
    description: "Route from City Center to Airport Terminal",
    origin: "City Center",
    destination: "Airport Terminal",
    waypoints: ["Midtown Station", "East Side Hub"],
    distance: 25.5,
    estimatedDuration: 35.0,
    basePrice: 5.00,
    pricePerKm: 0.50,
    status: "ACTIVE",
    vehicleIds: [vehicle1.insertedId.toString()],
    dailyTrips: 10,
    createdAt: new Date(),
    updatedAt: new Date()
});

const route2 = db.routes.insertOne({
    name: "Suburban Loop",
    description: "Connecting north and south suburbs",
    origin: "North Suburb Terminal",
    destination: "South Suburb Terminal",
    waypoints: ["Central Park West", "Shopping Mall"],
    distance: 42.3,
    estimatedDuration: 55.0,
    basePrice: 8.00,
    pricePerKm: 0.45,
    status: "ACTIVE",
    vehicleIds: [vehicle2.insertedId.toString()],
    dailyTrips: 6,
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Routes seeded: " + db.routes.countDocuments());

// ==================== SEED DRIVERS ====================
const driver1 = db.drivers.insertOne({
    name: "John Smith",
    email: "driver1@margova.com",
    phone: "+1-555-1001",
    licenseNumber: "DL-NY-84521",
    licenseType: "COMMERCIAL",
    status: "AVAILABLE",
    assignedVehicleId: vehicle1.insertedId.toString(),
    address: "123 Driver Lane, New York, NY",
    hireDate: new Date("2023-03-15"),
    dateOfBirth: new Date("1988-07-22"),
    rating: 4.8,
    totalTrips: 342,
    totalEarnings: 48500.00,
    emergencyContact: "Sarah Smith",
    emergencyPhone: "+1-555-9001",
    notes: "Experienced city driver",
    createdAt: new Date(),
    updatedAt: new Date()
});

const driver2 = db.drivers.insertOne({
    name: "Maria Garcia",
    email: "driver2@margova.com",
    phone: "+1-555-1002",
    licenseNumber: "DL-NY-84522",
    licenseType: "COMMERCIAL",
    status: "AVAILABLE",
    assignedVehicleId: vehicle2.insertedId.toString(),
    address: "456 Oak Avenue, New York, NY",
    hireDate: new Date("2024-01-10"),
    dateOfBirth: new Date("1992-11-05"),
    rating: 4.6,
    totalTrips: 189,
    totalEarnings: 27300.00,
    emergencyContact: "Carlos Garcia",
    emergencyPhone: "+1-555-9002",
    notes: "Punctual and reliable",
    createdAt: new Date(),
    updatedAt: new Date()
});

const driver3 = db.drivers.insertOne({
    name: "Robert Kim",
    email: "robert.kim@margova.com",
    phone: "+1-555-1003",
    licenseNumber: "DL-NY-84523",
    licenseType: "HEAVY",
    status: "ON_TRIP",
    assignedVehicleId: null,
    address: "789 Pine Road, New York, NY",
    hireDate: new Date("2022-06-20"),
    dateOfBirth: new Date("1985-03-14"),
    rating: 4.9,
    totalTrips: 512,
    totalEarnings: 67200.00,
    emergencyContact: "Lisa Kim",
    emergencyPhone: "+1-555-9003",
    notes: "Specializes in long-haul trucking",
    createdAt: new Date(),
    updatedAt: new Date()
});

const driver4 = db.drivers.insertOne({
    name: "Priya Sharma",
    email: "priya.sharma@margova.com",
    phone: "+1-555-1004",
    licenseNumber: "DL-NY-84524",
    licenseType: "COMMERCIAL",
    status: "OFF_DUTY",
    assignedVehicleId: null,
    address: "321 Elm Street, New York, NY",
    hireDate: new Date("2024-09-01"),
    dateOfBirth: new Date("1995-08-30"),
    rating: 4.7,
    totalTrips: 78,
    totalEarnings: 11200.00,
    emergencyContact: "Raj Sharma",
    emergencyPhone: "+1-555-9004",
    notes: "New hire, performing well",
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Drivers seeded: " + db.drivers.countDocuments());

// ==================== SEED DRIVER ASSIGNMENTS ====================
const startTime = new Date(today.getTime() + 2 * 60 * 60 * 1000);
const endTime = new Date(today.getTime() + 2.5 * 60 * 60 * 1000);

db.driver_assignments.insertOne({
    driverId: driver1.insertedId.toString(),
    tripId: trip1.insertedId.toString(),
    vehicleId: vehicle1.insertedId.toString(),
    routeId: route1.insertedId.toString(),
    assignedAt: new Date(),
    startTime: startTime,
    endTime: endTime,
    status: "ASSIGNED",
    notes: "",
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Driver assignments seeded: " + db.driver_assignments.countDocuments());

// ==================== SEED TRIPS ====================
const today = new Date();
today.setHours(8, 0, 0, 0);

const trip1 = db.trips.insertOne({
    routeId: route1.insertedId.toString(),
    vehicleId: vehicle1.insertedId.toString(),
    driverId: driverUser1.insertedId.toString(),
    tripNumber: "TRIP-001",
    scheduledStartTime: new Date(today.getTime() + 2 * 60 * 60 * 1000),
    scheduledEndTime: new Date(today.getTime() + 2.5 * 60 * 60 * 1000),
    actualStartTime: null,
    actualEndTime: null,
    status: "SCHEDULED",
    passengerCount: 35,
    actualDistance: 0,
    actualDuration: 0,
    fuelConsumed: 0,
    notes: "",
    createdAt: new Date(),
    updatedAt: new Date()
});

const trip2 = db.trips.insertOne({
    routeId: route2.insertedId.toString(),
    vehicleId: vehicle2.insertedId.toString(),
    driverId: driverUser2.insertedId.toString(),
    tripNumber: "TRIP-002",
    scheduledStartTime: new Date(today.getTime() + 4 * 60 * 60 * 1000),
    scheduledEndTime: new Date(today.getTime() + 5 * 60 * 60 * 1000),
    actualStartTime: null,
    actualEndTime: null,
    status: "SCHEDULED",
    passengerCount: 20,
    actualDistance: 0,
    actualDuration: 0,
    fuelConsumed: 0,
    notes: "",
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Trips seeded: " + db.trips.countDocuments());

// ==================== SEED BOOKINGS ====================
const booking1 = db.bookings.insertOne({
    customerId: customer1.insertedId.toString(),
    tripId: trip1.insertedId.toString(),
    vehicleId: vehicle1.insertedId.toString(),
    bookingNumber: "BK-20260526-0001",
    bookingDate: new Date(),
    scheduledDateTime: new Date(today.getTime() + 2 * 60 * 60 * 1000),
    pickupDateTime: null,
    dropoffDateTime: null,
    numberOfPassengers: 1,
    totalPrice: 17.75,
    pickupLocation: "City Center Station",
    dropoffLocation: "Airport Terminal 3",
    pickupAddress: "100 Main St, New York, NY",
    dropoffAddress: "JFK Airport, Terminal 3",
    status: "CONFIRMED",
    paymentStatus: "PAID",
    specialRequests: "",
    notes: "",
    createdAt: new Date(),
    updatedAt: new Date()
});

const booking2 = db.bookings.insertOne({
    customerId: customer2.insertedId.toString(),
    tripId: trip2.insertedId.toString(),
    vehicleId: vehicle2.insertedId.toString(),
    bookingNumber: "BK-20260526-0002",
    bookingDate: new Date(),
    scheduledDateTime: new Date(today.getTime() + 4 * 60 * 60 * 1000),
    pickupDateTime: null,
    dropoffDateTime: null,
    numberOfPassengers: 3,
    totalPrice: 32.50,
    pickupLocation: "Acme Corp HQ",
    dropoffLocation: "Downtown Terminal",
    pickupAddress: "789 Corporate Blvd, New York, NY",
    dropoffAddress: "Downtown Bus Terminal",
    status: "PENDING",
    paymentStatus: "PENDING",
    specialRequests: "Need extra luggage space",
    notes: "",
    createdAt: new Date(),
    updatedAt: new Date()
});

print("Bookings seeded: " + db.bookings.countDocuments());

print("\n=== SEED DATA SCRIPT COMPLETED ===");
print("Users: " + db.users.countDocuments());
print("Vehicles: " + db.vehicles.countDocuments());
print("Customers: " + db.customers.countDocuments());
print("Routes: " + db.routes.countDocuments());
print("Trips: " + db.trips.countDocuments());
print("Drivers: " + db.drivers.countDocuments());
print("Driver Assignments: " + db.driver_assignments.countDocuments());

print("\nDefault login credentials:");
print("Admin: admin@margova.com / admin123");
print("Dispatcher: dispatcher@margova.com / admin123");
print("Driver: driver1@margova.com / admin123");