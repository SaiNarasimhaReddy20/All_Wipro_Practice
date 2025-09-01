const STORAGE_KEY = "restaurantMenu";

    // Simulated API Calls
    function apiCreateItem(item) {
        return new Promise((resolve) => {
            setTimeout(() => {
                let menu = JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];
                if (item.id) {
                    menu = menu.map(m => m.id === item.id ? item : m);
                } else {
                    item.id = Date.now();
                    menu.push(item);
                }
                localStorage.setItem(STORAGE_KEY, JSON.stringify(menu));
                resolve(item);
            }, 300);
        });
    }

    function apiGetAllItems() {
        return new Promise((resolve) => {
            setTimeout(() => {
                const menu = JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];
                resolve(menu);
            }, 300);
        });
    }

    function apiDeleteItem(id) {
        return new Promise((resolve) => {
            setTimeout(() => {
                let menu = JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];
                menu = menu.filter(item => item.id !== id);
                localStorage.setItem(STORAGE_KEY, JSON.stringify(menu));
                resolve();
            }, 300);
        });
    }

    const form = document.getElementById("menuForm");
    const tableBody = document.getElementById("menuTable");
    const submitBtn = document.getElementById("submitBtn");

    function loadMenu() {
        apiGetAllItems().then(menu => {
            tableBody.innerHTML = "";
            menu.forEach(item => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${item.name}</td>
                    <td>${item.description}</td>
                    <td>${item.category}</td>
                    <td>$${item.price}</td>
                    <td>${item.availability}</td>
                    <td>
                        <button class="btn btn-success btn-sm me-1" onclick="editItem(${item.id})">Edit</button>
                        <button class="btn btn-danger btn-sm" onclick="deleteItem(${item.id})">Delete</button>
                    </td>
                `;
                tableBody.appendChild(row);
            });
        });
    }

    form.addEventListener("submit", (e) => {
        e.preventDefault();
        const item = {
            id: document.getElementById("itemId").value ? Number(document.getElementById("itemId").value) : null,
            name: document.getElementById("itemName").value,
            description: document.getElementById("itemDescription").value,
            category: document.getElementById("itemCategory").value,
            price: parseFloat(document.getElementById("itemPrice").value),
            availability: document.getElementById("itemAvailability").value
        };

        if (item.id) {
            if (!confirm("Are you sure you want to update this item?")) return;
        }

        apiCreateItem(item).then(() => {
            form.reset();
            document.getElementById("itemId").value = "";
            submitBtn.textContent = "Add Item";
            loadMenu();
        });
    });

    window.editItem = function(id) {
        apiGetAllItems().then(menu => {
            const item = menu.find(i => i.id === id);
            document.getElementById("itemId").value = item.id;
            document.getElementById("itemName").value = item.name;
            document.getElementById("itemDescription").value = item.description;
            document.getElementById("itemCategory").value = item.category;
            document.getElementById("itemPrice").value = item.price;
            document.getElementById("itemAvailability").value = item.availability;
            submitBtn.textContent = "Update Item";
        });
    };

    window.deleteItem = function(id) {
        if (confirm("Are you sure you want to delete this item?")) {
            apiDeleteItem(id).then(() => loadMenu());
        }
    };

    loadMenu();