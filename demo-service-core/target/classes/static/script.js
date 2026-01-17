const API_URL = "http://localhost:8080/expenses";

// Handle form submit
document.getElementById("expenseForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const expense = {
        id: crypto.randomUUID(),
        amount: document.getElementById("amount").value,
        category: document.getElementById("category").value,
        description: document.getElementById("description").value,
        date: document.getElementById("date").value
    };

    try {
        await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(expense)
        });

        loadExpenses();
        this.reset();
    } catch (err) {
        alert("Error saving expense");
    }
});

// Load expenses
async function loadExpenses() {
    const category = document.getElementById("filterCategory").value;
    let url = API_URL + "?sort=date_desc";

    if (category) {
        url += "&category=" + category;
    }

    const response = await fetch(url);
    const expenses = await response.json();

    const table = document.getElementById("expenseTable");
    table.innerHTML = "";

    let total = 0;

    expenses.forEach(e => {
        total += parseFloat(e.amount);

        table.innerHTML += `
            <tr>
                <td>${e.date}</td>
                <td>${e.category}</td>
                <td>${e.description || ""}</td>
                <td>₹${e.amount}</td>
            </tr>
        `;
    });

    document.getElementById("total").innerText = total.toFixed(2);
}

// Initial load
loadExpenses();
