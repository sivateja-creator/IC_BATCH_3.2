const API = "/api";

// ADD / UPDATE BOOKING
document.getElementById("bookingForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const id = document.getElementById("id").value;

    const booking = {
        customerName: document.getElementById("customerName").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        roomNumber: document.getElementById("roomNumber").value,
        roomType: document.getElementById("roomType").value,
        checkInDate: document.getElementById("checkInDate").value,
        checkOutDate: document.getElementById("checkOutDate").value,
        numberOfGuests: Number(document.getElementById("numberOfGuests").value),
        bookingStatus: document.getElementById("bookingStatus").value
    };

    try {
        const response = await fetch(
            id ? `${API}/bookings/${id}` : `${API}/bookings`,
            {
                method: id ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(booking)
            }
        );

        if (!response.ok) {
            throw new Error("Request failed: " + response.status);
        }

        alert(id ? "Booking Updated Successfully!" : "Booking Added Successfully!");

        resetForm();
        getAllBookings();

    } catch (error) {
        alert("Error: " + error.message);
    }
});


// GET ALL BOOKINGS
async function getAllBookings() {
    try {
        const response = await fetch(`${API}/bookings`);

        if (!response.ok) {
            throw new Error("Unable to fetch bookings");
        }

        const data = await response.json();
        displayBookings(data);

    } catch (error) {
        alert("Error: " + error.message);
    }
}


// DISPLAY BOOKINGS
function displayBookings(bookings) {
    const table = document.getElementById("bookingTable");

    table.innerHTML = "";

    if (!bookings || bookings.length === 0) {
        table.innerHTML = `<tr><td colspan="10">No bookings found</td></tr>`;
        return;
    }

    bookings.forEach(booking => {
        const row = document.createElement("tr");

        const values = [
            booking.id,
            booking.customerName,
            booking.phoneNumber,
            booking.roomNumber,
            booking.roomType,
            booking.checkInDate,
            booking.checkOutDate,
            booking.numberOfGuests,
            booking.bookingStatus
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit-btn";
        editButton.addEventListener("click", () => editBooking(booking.id));

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.addEventListener("click", () => deleteBooking(booking.id));

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);

        table.appendChild(row);
    });
}


// SEARCH BY ID
async function searchById() {
    const id = document.getElementById("searchId").value;

    if (!id) {
        alert("Enter Booking ID");
        return;
    }

    try {
        const response = await fetch(`${API}/bookings/${id}`);

        if (!response.ok) {
            throw new Error("Booking not found");
        }

        const data = await response.json();
        displayBookings([data]);

    } catch (error) {
        alert(error.message);
    }
}


// SEARCH BY CUSTOMER NAME
async function searchByName() {
    const name = document.getElementById("searchName").value.trim();

    if (!name) {
        alert("Enter Customer Name");
        return;
    }

    searchBookings(`${API}/customer/${encodeURIComponent(name)}`);
}


// SEARCH BY ROOM NUMBER
async function searchByRoom() {
    const room = document.getElementById("searchRoom").value.trim();

    if (!room) {
        alert("Enter Room Number");
        return;
    }

    searchBookings(`${API}/room/${encodeURIComponent(room)}`);
}


// SEARCH BY STATUS
async function searchByStatus() {
    const status = document.getElementById("searchStatus").value;

    if (!status) {
        alert("Select Booking Status");
        return;
    }

    searchBookings(`${API}/status/${encodeURIComponent(status)}`);
}


// COMMON SEARCH FUNCTION
async function searchBookings(url) {
    try {
        const response = await fetch(url);

        if (!response.ok) {
            throw new Error("Search failed");
        }

        const data = await response.json();

        displayBookings(Array.isArray(data) ? data : [data]);

    } catch (error) {
        alert(error.message);
    }
}


// EDIT BOOKING
async function editBooking(id) {
    try {
        const response = await fetch(`${API}/bookings/${id}`);

        if (!response.ok) {
            throw new Error("Booking not found");
        }

        const booking = await response.json();

        document.getElementById("id").value = booking.id;
        document.getElementById("customerName").value = booking.customerName;
        document.getElementById("phoneNumber").value = booking.phoneNumber;
        document.getElementById("roomNumber").value = booking.roomNumber;
        document.getElementById("roomType").value = booking.roomType;
        document.getElementById("checkInDate").value = booking.checkInDate;
        document.getElementById("checkOutDate").value = booking.checkOutDate;
        document.getElementById("numberOfGuests").value = booking.numberOfGuests;
        document.getElementById("bookingStatus").value = booking.bookingStatus;

        document.getElementById("submitBtn").textContent = "Update Booking";

        window.scrollTo({ top: 0, behavior: "smooth" });

    } catch (error) {
        alert(error.message);
    }
}


// DELETE BOOKING
async function deleteBooking(id) {
    if (!confirm("Are you sure you want to delete this booking?")) {
        return;
    }

    try {
        const response = await fetch(`${API}/bookings/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete booking");
        }

        alert("Booking Deleted Successfully!");
        getAllBookings();

    } catch (error) {
        alert(error.message);
    }
}


// RESET FORM
function resetForm() {
    document.getElementById("bookingForm").reset();
    document.getElementById("id").value = "";
    document.getElementById("submitBtn").textContent = "Add Booking";
}


// LOAD BOOKINGS WHEN PAGE OPENS
getAllBookings();