(function () {
    window.VET_API_BASE = window.VET_API_BASE || "http://127.0.0.1:8080";
    const apiBase = window.VET_API_BASE.replace(/\/$/, "");
    const originalFetch = window.fetch.bind(window);

    window.fetch = function (input, options) {
        const requestOptions = Object.assign({}, options || {}, {
            credentials: "include"
        });
        const requestInput = typeof input === "string"
            ? input.replace("http://127.0.0.1:8080", apiBase)
            : input;
        return originalFetch(requestInput, requestOptions);
    };

    document.addEventListener("click", function (event) {
        const link = event.target.closest("a");
        if (!link || !/logout/i.test(link.textContent)) {
            return;
        }

        event.preventDefault();
        const destination = link.href;
        originalFetch(apiBase + "/api/auth/logout", {
            method: "POST",
            credentials: "include"
        }).finally(function () {
            window.location.href = destination;
        });
    });
})();
