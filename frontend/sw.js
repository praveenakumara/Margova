const CACHE_NAME = 'margova-v1';
const STATIC_ASSETS = [
  '/frontend/pages/index.html',
  '/frontend/pages/fleet.html',
  '/frontend/pages/routes.html',
  '/frontend/pages/schedules.html',
  '/frontend/pages/bookings.html',
  '/frontend/pages/customers.html',
  '/frontend/pages/reports.html',
  '/frontend/pages/login.html',
  '/frontend/pages/register.html',
  '/frontend/css/styles.css',
  '/frontend/css/responsive.css',
  '/frontend/js/config.js',
  '/frontend/js/api.js',
  '/frontend/js/main.js',
  '/frontend/js/utils.js',
  '/frontend/js/map.js',
  '/frontend/manifest.json',
  '/frontend/assets/logo.svg'
];

self.addEventListener('install', (event) => {
  event.waitUntil(
    caches.open(CACHE_NAME).then((cache) => {
      return cache.addAll(STATIC_ASSETS);
    })
  );
  self.skipWaiting();
});

self.addEventListener('activate', (event) => {
  event.waitUntil(
    caches.keys().then((keys) => {
      return Promise.all(
        keys.filter((key) => key !== CACHE_NAME).map((key) => caches.delete(key))
      );
    })
  );
  self.clients.claim();
});

self.addEventListener('fetch', (event) => {
  event.respondWith(
    caches.match(event.request).then((cached) => {
      return cached || fetch(event.request).then((response) => {
        if (event.request.url.includes('/api/')) {
          return response;
        }
        return caches.open(CACHE_NAME).then((cache) => {
          cache.put(event.request, response.clone());
          return response;
        });
      });
    })
  );
});
