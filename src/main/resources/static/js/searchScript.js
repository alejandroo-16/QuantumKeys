const searchIcon = document.getElementById("searchIcon");
        const closeIcon = document.getElementById("closeIcon");
        const nav = document.getElementById("nav");
        const searchBar = document.getElementById("searchBar");
        const searchDiv = document.querySelector(".search-icon");

        function showSearchBar() {
            nav.classList.add("hidden");
            searchBar.classList.add("visible");
            closeIcon.classList.add("visible");
            searchIcon.classList.add("hidden");
            searchDiv.classList.add("full-width");
        }

        function hideSearchBar() {
            nav.classList.remove("hidden");
            searchBar.classList.remove("visible");
            closeIcon.classList.remove("visible");
            searchIcon.classList.remove("hidden");
            searchDiv.classList.remove("full-width");
        }