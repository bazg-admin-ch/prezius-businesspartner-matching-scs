/**
 * Proxy config for redirecting relative /ui-api calls to the backend running on port 8421
 *
 * @see https://github.com/chimurai/http-proxy-middleware#options
 */
module.exports = {
  '/prezius-matchmaking/ui-api/*': {
    target: 'http://localhost:8421',
    changeOrigin: true,
    secure: false,
    logLevel: 'debug',
  },
};
