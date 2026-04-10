const AUTH_API = "http://localhost:8080/api/auth";

// ✅ REGISTER
function register() {
    fetch(AUTH_API + "/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Registration failed: " + res.status);
        return res.json();
    })
    .then(() => {
        alert("Registered Successfully!");
        window.location.href = "login.html";
    })
    .catch(err => console.error(err));
}

// ✅ LOGIN (store JWT)
function login() {
    fetch(AUTH_API + "/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: document.getElementById("email").value,
            password: document.getElementById("password").value
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Login failed");
        return res.json();
    })
    .then(data => {
        console.log("TOKEN:", data.token);

        // ✅ Save token
        localStorage.setItem("token", data.token);

        window.location.href = "dashboard.html";
    })
    .catch(err => console.error(err));
}

// ✅ CALL PROTECTED API
function loadDashboard() {
    const token = localStorage.getItem("token");

    fetch("http://localhost:8080/api/test", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => {
        if (res.status === 403) {
            alert("Unauthorized! Please login again.");
            window.location.href = "login.html";
        }
        return res.text();
    })
    .then(data => {
        document.getElementById("data").innerText = data;
    });
}

// ✅ LOGOUT
function logout() {
    localStorage.removeItem("token");
    window.location.href = "login.html";
}