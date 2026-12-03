// Your Spring Boot backend base URL
const API_BASE_URL = "http://localhost:8080";

const studentForm = document.getElementById("studentForm");
const studentId = document.getElementById("studentId");
const studentName = document.getElementById("studentName");
const studentAge = document.getElementById("studentAge");
const studentDepartment = document.getElementById("studentDepartment");
const tableBody = document.getElementById("studentTableBody");
const message = document.getElementById("message");
const submitBtn = document.getElementById("submitBtn");
const cancelBtn = document.getElementById("cancelBtn");
const refreshBtn = document.getElementById("refreshBtn");
const formTitle = document.getElementById("formTitle");
const formMode = document.getElementById("formMode");
const studentCount = document.getElementById("studentCount");

let editingStudentId = null;

function showMessage(text, type = "success") {
  message.textContent = text;
  message.className = `message ${type}`;
}

function clearMessage() {
  message.textContent = "";
  message.className = "message";
}

function getStudentFromForm() {
  return {
    id: Number(studentId.value),
    name: studentName.value.trim(),
    age: Number(studentAge.value),
    department: studentDepartment.value.trim()
  };
}

function resetForm() {
  studentForm.reset();
  editingStudentId = null;
  submitBtn.textContent = "Add Student";
  formTitle.textContent = "Add Student";
  formMode.textContent = "CREATE MODE";
  cancelBtn.classList.add("hidden");
  studentId.disabled = false;
}

function makeCell(value) {
  const td = document.createElement("td");
  td.textContent = value ?? "";
  return td;
}

// GET: fetch and display all students
async function loadStudents() {
  tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">Loading students...</td></tr>';

  try {
    const response = await fetch(`${API_BASE_URL}/getstud`);
    if (!response.ok) {
      throw new Error(`Server returned ${response.status}`);
    }

    const students = await response.json();
    if (!Array.isArray(students)) {
      throw new Error("Expected an array from GET /getstud. Check your backend response.");
    }

    tableBody.replaceChildren();
    studentCount.textContent = `${students.length} student${students.length === 1 ? "" : "s"}`;

    if (students.length === 0) {
      tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">No students found. Add your first student above.</td></tr>';
      return;
    }

    students.forEach((student) => {
      const row = document.createElement("tr");
      row.append(
        makeCell(student.id),
        makeCell(student.name),
        makeCell(student.age),
        makeCell(student.department)
      );

      const actionCell = document.createElement("td");
      const actions = document.createElement("div");
      actions.className = "actions";

      const editButton = document.createElement("button");
      editButton.type = "button";
      editButton.className = "edit-btn";
      editButton.textContent = "Edit";
      editButton.addEventListener("click", () => startEdit(student));

      const deleteButton = document.createElement("button");
      deleteButton.type = "button";
      deleteButton.className = "delete-btn";
      deleteButton.textContent = "Delete";
      deleteButton.addEventListener("click", () => deleteStudent(student.id));

      actions.append(editButton, deleteButton);
      actionCell.append(actions);
      row.append(actionCell);
      tableBody.append(row);
    });
  } catch (error) {
    tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">Could not load students. Check that your backend is running.</td></tr>';
    studentCount.textContent = "Unavailable";
    showMessage(`Unable to fetch students: ${error.message}`, "error");
  }
}

// POST: create a student
async function addStudent(student) {
  const response = await fetch(`${API_BASE_URL}/`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(student)
  });

  if (!response.ok) {
    throw new Error(`Create failed (${response.status})`);
  }
}

// PUT: update a student by ID
async function updateStudent(student) {
  const response = await fetch(`${API_BASE_URL}/update/${editingStudentId}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(student)
  });

  if (!response.ok) {
    throw new Error(`Update failed (${response.status})`);
  }
}

// DELETE: delete a student by ID
async function deleteStudent(id) {
  if (!confirm(`Are you sure you want to delete student ${id}?`)) return;

  try {
    const response = await fetch(`${API_BASE_URL}/delete/${encodeURIComponent(id)}`, {
      method: "DELETE"
    });

    if (!response.ok) {
      throw new Error(`Delete failed (${response.status})`);
    }

    showMessage(`Student ${id} deleted successfully.`);
    if (String(editingStudentId) === String(id)) resetForm();
    await loadStudents();
  } catch (error) {
    showMessage(error.message, "error");
  }
}

// Put selected row data into the form
function startEdit(student) {
  clearMessage();
  editingStudentId = student.id;
  studentId.value = student.id;
  studentName.value = student.name ?? "";
  studentAge.value = student.age ?? "";
  studentDepartment.value = student.department ?? "";

  // ID is kept visible but locked while editing because it is part of the URL.
  studentId.disabled = true;
  submitBtn.textContent = "Update Student";
  formTitle.textContent = "Update Student";
  formMode.textContent = "EDIT MODE";
  cancelBtn.classList.remove("hidden");
  studentForm.scrollIntoView({ behavior: "smooth", block: "start" });
}

studentForm.addEventListener("submit", async (event) => {
  event.preventDefault();
  clearMessage();

  const student = getStudentFromForm();
  if (!student.name || !student.department || !student.id || !student.age) {
    showMessage("Please fill in all fields with valid values.", "error");
    return;
  }

  submitBtn.disabled = true;

  try {
    if (editingStudentId === null) {
      await addStudent(student);
      showMessage("Student added successfully.");
    } else {
      await updateStudent(student);
      showMessage("Student updated successfully.");
    }

    resetForm();
    await loadStudents();
  } catch (error) {
    showMessage(`${error.message}. Check your backend endpoint and console.`, "error");
  } finally {
    submitBtn.disabled = false;
  }
});

cancelBtn.addEventListener("click", () => {
  resetForm();
  clearMessage();
});

refreshBtn.addEventListener("click", loadStudents);

// Load records when the page opens
loadStudents();
