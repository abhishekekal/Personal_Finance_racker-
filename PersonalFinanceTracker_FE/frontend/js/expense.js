const BASE_URL = "http://localhost:8080/api";

function getToken() {
    return localStorage.getItem("token");
}

function addExpense() {
    fetch(BASE_URL + "/expense", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + getToken()
        },
        body: JSON.stringify({
            amount: document.getElementById("amount").value,
            category: document.getElementById("category").value,
            date: document.getElementById("date").value
        })
    }).then(() => loadTransactions());
}

function addIncome() {
    fetch(BASE_URL + "/income", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + getToken()
        },
        body: JSON.stringify({
            amount: document.getElementById("incomeAmount").value,
            source: document.getElementById("source").value
        })
    }).then(() => loadTransactions());
}

function setBudget() {
    fetch(BASE_URL + "/budget", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            category: document.getElementById("budgetCategory").value,
            amount: document.getElementById("budgetAmount").value
        })
    });
}

function loadTransactions() {
    fetch(BASE_URL + "/transactions", {
        headers: {
            "Authorization": "Bearer " + getToken()
        }
    })
    .then(res => res.json())
    .then(data => {
        let list = document.getElementById("transactionList");
        list.innerHTML = "";

        let totalExpense = 0;
        let budget = 10000; // sample

        data.forEach(t => {
            let li = document.createElement("li");
            li.innerText = `${t.category} - ₹${t.amount}`;
            list.appendChild(li);

            totalExpense += t.amount;
        });

        updateProgress(totalExpense, budget);
    });
}

function updateProgress(expense, budget) {
    let percent = (expense / budget) * 100;
    let bar = document.getElementById("progressBar");

    bar.style.width = percent + "%";
    bar.innerText = Math.round(percent) + "%";
}

function searchTransaction() {
    let value = document.getElementById("search").value.toLowerCase();
    let items = document.querySelectorAll("#transactionList li");

    items.forEach(i => {
        i.style.display = i.innerText.toLowerCase().includes(value) ? "" : "none";
    });
}

loadTransactions();