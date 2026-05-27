// Margova Configuration
// ======================
// Set USE_NGROK to true for public URL, false for local WiFi
// NGROK_URL updates automatically when you start ngrok

const USE_NGROK = true;
const NGROK_URL = 'https://computer-unpaired-pushcart.ngrok-free.dev';
const LAPTOP_IP = '192.168.31.80';
const BACKEND_PORT = '8080';

window.APP_CONFIG = {
    API_BASE_URL: USE_NGROK ? NGROK_URL : `http://${LAPTOP_IP}:${BACKEND_PORT}`,
    BACKEND_PORT: BACKEND_PORT
};
