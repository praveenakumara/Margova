# Margova - Transport Agency Management System

A comprehensive transportation agency management application with fleet tracking, route planning, scheduling, driver management, bookings, payments, and reporting. Built as a PWA with Android APK support.

## Features

### Core Modules
- **Dashboard** — Centralized overview with stats, recent activity, upcoming trips, real-time charts
- **Fleet Management** — Vehicle CRUD, status tracking, maintenance schedules, odometer/fuel monitoring, map overview
- **Route Planning** — Route CRUD with waypoints, distance, pricing, origin/destination mapping
- **Schedule Management** — Trip scheduling, vehicle↔driver assignments, status workflow (SCHEDULED → IN_PROGRESS → COMPLETED), time-range filtering
- **Driver Management** — Driver CRUD with license tracking, rating system, status (AVAILABLE/ON_TRIP/OFF_DUTY/SUSPENDED), vehicle assignment, emergency contacts
- **Driver Assignments** — Trip-based assignments with check-in/check-out workflow, today's assignments view
- **Booking System** — Customer reservations with payment status tracking, confirmation/cancellation workflow
- **Customer Management** — Individual & corporate profiles, booking history, spending tracking
- **Payment Processing** — 7 Indian gateways (PhonePe, Paytm, GPay, etc.), UPI support, simulated 90% success verification, refund flow
- **Reports & Analytics** — Revenue reports, vehicle utilization, trips summary, date-range filtering

### Technical Features
- **JWT Authentication** — Spring Security with token-based auth, role-based access (ADMIN, DISPATCHER, DRIVER)
- **Google Maps Integration** — Vehicle locations, route polylines, geocoding, fleet overview map
- **PWA Support** — Service worker with cache-first strategy, manifest.json, offline capability, home-screen installable
- **Capacitor APK Build** — Android native app via Capacitor, one-click build script
- **Responsive Design** — Mobile-first CSS, glassmorphism UI, CSS variables, smooth animations, dark theme
- **RESTful API** — Full CRUD endpoints with pagination-ready design

## Technology Stack

### Frontend
| Layer | Technology |
|-------|-----------|
| UI | HTML5, CSS3 (CSS Variables, Grid, Flexbox, Animations) |
| Logic | JavaScript (ES6+) — Vanilla JS, no frameworks |
| Maps | Google Maps JavaScript API |
| Icons | SVG inline, emoji fallbacks |
| PWA | Service Worker API, Web App Manifest |
| Mobile | Capacitor 6 (Android wrapper) |

### Backend
| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 2.7.0 |
| Language | Java 11+ |
| Auth | Spring Security, JWT (jjwt 0.9.1) |
| Database | MongoDB (via Spring Data MongoDB) |
| Build | Maven |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Container | Docker, docker-compose |

### Tools
- **Maven** — Dependency management & builds
- **MongoDB** — NoSQL document database
- **Docker** — Containerized backend deployment
- **Capacitor** — Android APK wrapper
- **Swagger/OpenAPI** — Interactive API docs at `/swagger-ui.html`
- **Python HTTP Server** — Lightweight frontend dev server

## Project Structure

```
E:\Transport_app\
├── frontend\
│   ├── assets\logo.svg          # App icon
│   ├── css\
│   │   ├── styles.css           # Complete design system (variables, gradients, animations)
│   │   └── responsive.css       # Mobile breakpoints
│   ├── js\
│   │   ├── api.js               # All REST API calls with JWT handling
│   │   ├── config.js            # API_BASE_URL configuration
│   │   ├── main.js              # Dashboard logic (stats, activity, trips)
│   │   ├── map.js               # Google Maps utilities (init, markers, polylines, geocode)
│   │   └── utils.js             # formatCurrency, formatDate, showNotification, toggleMobileMenu
│   ├── pages\
│   │   ├── index.html           # Landing page / dashboard
│   │   ├── fleet.html           # Vehicle management
│   │   ├── routes.html          # Route planning
│   │   ├── schedules.html       # Trip scheduling
│   │   ├── drivers.html         # Driver management & assignments
│   │   ├── bookings.html        # Customer bookings
│   │   ├── customers.html       # Client profiles
│   │   ├── reports.html         # Analytics & reports
│   │   ├── login.html           # Auth (glassmorphism design)
│   │   └── register.html        # Registration
│   ├── sw.js                    # Service worker (cache-first)
│   ├── manifest.json            # PWA manifest
│   └── index.html               # Capacitor entry redirect
├── backend\
│   └── src\main\java\com\transportagency\
│       ├── model\               # Driver, Vehicle, Route, Trip, Booking, Customer, User, Payment
│       ├── repository\          # Spring Data MongoDB repositories
│       ├── service\             # Business logic layer
│       ├── controller\          # REST API endpoints
│       ├── config\              # SecurityConfig, CorsConfig, MongoConfig
│       └── dto\                 # Data Transfer Objects
├── database\scripts\seed_data.js # Sample data seeder
├── capacitor.config.json        # Capacitor Android configuration
├── build-apk.ps1                # One-click APK build script
├── backend\Dockerfile           # Backend container
├── docker-compose.yml           # MongoDB + Backend orchestration
└── README.md
```

## API Endpoints

| Prefix | Module | Base Path |
|--------|--------|-----------|
| Auth | Authentication | `/api/auth` |
| Fleet | Vehicle management | `/api/fleet/vehicles` |
| Routes | Route planning | `/api/routes` |
| Scheduling | Trips | `/api/scheduling/trips` |
| Drivers | Driver management | `/api/drivers` |
| Driver Assignments | Assignments | `/api/drivers/assignments` |
| Bookings | Customer bookings | `/api/bookings` |
| Customers | Client profiles | `/api/customers` |
| Payments | Payment processing | `/api/payments` |
| Reports | Analytics | `/api/reports` |

All endpoints except `/api/auth/*` require JWT Bearer token.

## Deployment

### Prerequisites
- **Java 11+** and **Maven** for backend
- **MongoDB** (local or Docker)
- **Node.js 18+** (for Capacitor/npm scripts if building APK)
- **Google Maps API Key** — set in `frontend/js/map.js`

### Windows Deployment

#### 1. Start MongoDB
```powershell
# Option A: Local MongoDB
mongod --dbpath C:\data\db

# Option B: Docker MongoDB
docker run -d -p 27017:27017 --name mongodb mongo:6
```

#### 2. Seed Database
```powershell
mongosh transportagency .\database\scripts\seed_data.js
```

#### 3. Run Backend (Spring Boot)
```powershell
cd backend
mvn spring-boot:run
```
Backend runs on `http://localhost:8080`. Swagger UI at `http://localhost:8080/swagger-ui.html`.

#### 4. Serve Frontend
```powershell
cd frontend
python -m http.server 3000
```
Open `http://localhost:3000/pages/index.html` in browser.

**Default login:** `admin@margova.com` / `admin123`

### Android APK Deployment

#### 1. Prerequisites
- Install **Android Studio** with Android SDK
- Set environment variable `ANDROID_HOME` (e.g., `C:\Users\<user>\AppData\Local\Android\Sdk`)
- Add `%ANDROID_HOME%\platform-tools` and `%ANDROID_HOME%\cmdline-tools\latest\bin` to PATH
- Install Node.js 18+ and npm

#### 2. Configure for Phone Access
Edit `frontend/js/config.js`:
```javascript
window.APP_CONFIG = {
    API_BASE_URL: 'http://<YOUR_LAPTOP_IP>:8080' // e.g., http://192.168.1.100:8080
};
```
Replace `<YOUR_LAPTOP_IP>` with your laptop's local network IP (run `ipconfig` to find it).

#### 3. Build APK
```powershell
.\build-apk.ps1
```
Or manually:
```powershell
npm install -g @capacitor/cli
npx cap sync android
npx cap open android
# In Android Studio: Build → Build Bundle(s) / APK(s) → Build APK(s)
```

The APK will be at: `android\app\build\outputs\apk\debug\app-debug.apk`

Transfer the APK to your Android phone and install. Ensure both devices are on the same Wi-Fi network.

### Docker Deployment

```powershell
docker-compose up --build
```
This starts MongoDB and the Spring Boot backend in containers.

### Google Maps API Key
Replace the placeholder in `frontend/js/map.js`:
```javascript
const GOOGLE_MAPS_API_KEY = 'YOUR_ACTUAL_API_KEY';
```
Get a key from the [Google Cloud Console](https://console.cloud.google.com) (enable Maps JavaScript API).

## Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@margova.com | admin123 |
| Dispatcher | dispatcher@margova.com | admin123 |
| Driver | driver1@margova.com | admin123 |

## License

MIT
