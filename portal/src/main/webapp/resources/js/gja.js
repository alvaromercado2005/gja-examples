// Keep the user's place when a JSF demo button submits and reloads the same page.
(function () {
    var key = 'gja-form-scroll';
    var saved;
    try {
        saved = JSON.parse(sessionStorage.getItem(key) || 'null');
        sessionStorage.removeItem(key);
    } catch (error) {
        saved = null;
    }
    if (saved && saved.path === location.pathname && Number.isFinite(saved.y)) {
        document.querySelectorAll('.gja-details').forEach(function (details, index) {
            details.open = Boolean(saved.openDetails && saved.openDetails[index]);
        });
        requestAnimationFrame(function () { window.scrollTo(0, saved.y); });
    }
    document.addEventListener('submit', function (event) {
        if (event.target instanceof HTMLFormElement) {
            try {
                var openDetails = Array.from(document.querySelectorAll('.gja-details'), function (details) {
                    return details.open;
                });
                sessionStorage.setItem(key, JSON.stringify({ path: location.pathname, y: window.scrollY, openDetails: openDetails }));
            } catch (error) {
                // The demo still works when storage is disabled.
            }
        }
    }, true);
}());
