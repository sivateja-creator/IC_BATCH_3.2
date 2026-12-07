const API = "http://localhost:8080/api/orders";

// Get HTML elements

const orderForm = document.getElementById("orderForm");
const orderTable = document.getElementById("orderTable");

const quantityInput = document.getElementById("quantity");
const priceInput = document.getElementById("price");

// Calculate total amount

function calculateTotal() {

    let quantity = Number(quantityInput.value);
    let price = Number(priceInput.value);

    let total = quantity * price;

    document.getElementById("totalAmount").innerText =
        "Total Amount: ₹" + total.toFixed(2);
}

quantityInput.addEventListener("input", calculateTotal);
priceInput.addEventListener("input", calculateTotal);


// Get all orders

async function getOrders() {

    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to load orders");
        }

        const orders = await response.json();

        displayOrders(orders);

    } catch (error) {

        alert("Backend connection failed!");

        console.error(error);

    }
}


// Display orders

function displayOrders(orders) {

    orderTable.innerHTML = "";

    let revenue = 0;

    orders.forEach(order => {

        revenue += Number(order.totalAmount);

        let row = document.createElement("tr");

        const values = [
            order.id,
            order.customerName,
            order.phoneNumber,
            order.foodName,
            order.quantity,
            "₹" + order.price,
            "₹" + order.totalAmount,
            order.orderStatus,
            order.orderDate
        ];

        values.forEach(value => {

            let cell = document.createElement("td");

            cell.textContent = value ?? "";

            row.appendChild(cell);

        });

        // Status styling

        const statusCell = row.children[7];

        const status = document.createElement("span");

        status.className = "status " +
            String(order.orderStatus || "").toLowerCase();

        status.textContent = order.orderStatus || "";

        statusCell.textContent = "";
        statusCell.appendChild(status);

        // Action buttons

        let actionCell = document.createElement("td");

        let editButton = document.createElement("button");

        editButton.textContent = "Edit";
        editButton.className = "edit-btn";

        editButton.onclick = () => editOrder(order);

        let deleteButton = document.createElement("button");

        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";

        deleteButton.onclick = () => deleteOrder(order.id);

        actionCell.appendChild(editButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);

        orderTable.appendChild(row);

    });

    document.getElementById("totalOrders").innerText = orders.length;

    document.getElementById("revenue").innerText =
        "₹" + revenue.toFixed(2);

}


// Add or update order

orderForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    let id = document.getElementById("orderId").value;

    let order = {

        customerName: document.getElementById("customerName").value,

        phoneNumber: document.getElementById("phoneNumber").value,

        foodName: document.getElementById("foodName").value,

        quantity: Number(quantityInput.value),

        price: Number(priceInput.value),

        orderStatus: document.getElementById("orderStatus").value,

        orderDate: document.getElementById("orderDate").value

    };

    if (order.quantity <= 0 || order.price <= 0) {
        alert("Quantity and price must be greater than zero");
        return;
    }

    let url = id ? `${API}/${id}` : API;

    let method = id ? "PUT" : "POST";

    try {

        const response = await fetch(url, {

            method: method,

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(order)

        });

        if (!response.ok) {
            throw new Error("Unable to save order");
        }

        alert(id ? "Order Updated Successfully!" : "Order Added Successfully!");

        orderForm.reset();

        document.getElementById("orderId").value = "";

        document.getElementById("submitBtn").innerText = "Add Order";

        document.getElementById("totalAmount").innerText = "Total Amount: ₹0";

        getOrders();

    } catch (error) {

        alert(error.message);

        console.error(error);

    }

});


// Edit order

function editOrder(order) {

    document.getElementById("orderId").value = order.id;

    document.getElementById("customerName").value = order.customerName;

    document.getElementById("phoneNumber").value = order.phoneNumber;

    document.getElementById("foodName").value = order.foodName;

    document.getElementById("quantity").value = order.quantity;

    document.getElementById("price").value = order.price;

    document.getElementById("orderStatus").value = order.orderStatus;

    document.getElementById("orderDate").value = order.orderDate;

    document.getElementById("submitBtn").innerText = "Update Order";

    calculateTotal();

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });

}


// Delete order

async function deleteOrder(id) {

    if (!confirm("Are you sure you want to delete this order?")) {
        return;
    }

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete order");
        }

        alert("Order Deleted Successfully!");

        getOrders();

    } catch (error) {

        alert(error.message);

    }

}


// Search orders

async function searchOrders() {

    let customer = document.getElementById("searchCustomer").value.trim();

    let status = document.getElementById("searchStatus").value;

    let date = document.getElementById("searchDate").value;

    let url = API;

    if (customer) {

        url = `${API}/customer/${encodeURIComponent(customer)}`;

    } else if (status) {

        url = `${API}/status/${encodeURIComponent(status)}`;

    } else if (date) {

        url = `${API}/date/${date}`;

    }

    try {

        const response = await fetch(url);

        if (!response.ok) {
            throw new Error("Search failed");
        }

        const orders = await response.json();

        displayOrders(orders);

    } catch (error) {

        alert(error.message);

    }

}


// Load orders when page opens

getOrders();