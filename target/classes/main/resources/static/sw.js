
// A very simple service worker for PWA installability.
// In a real app, this would handle caching and offline capabilities.

self.addEventListener('install', (event) => {
  console.log('Service Worker: Installing...');
});

self.addEventListener('activate', (event) => {
  console.log('Service Worker: Activating...');
});

self.addEventListener('fetch', (event) => {
  // For now, we just pass the request through to the network.
  event.respondWith(fetch(event.request));
});
