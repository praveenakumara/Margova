// Margova Configuration
// ======================
// Auto-detected laptop IP for phone access on same WiFi
// Change this if your network IP changes

const LAPTOP_IP = '192.168.31.80';
const BACKEND_PORT = '8080';

window.APP_CONFIG = {
    API_BASE_URL: `http://${LAPTOP_IP}:${BACKEND_PORT}`,
    BACKEND_PORT: BACKEND_PORT
};
