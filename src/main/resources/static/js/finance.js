let transactions = [];

function addTransaction() {
    let amount = parseFloat(document.getElementById("amount").value);
    let category = document.getElementById("category").value;
    let type = document.getElementById("type").value;
    let date = document.getElementById("date").value || new Date().toISOString().split('T')[0];

    if (!amount || amount <= 0) {
        alert("Enter a valid amount");
        return;
    }

    transactions.push({ amount, category, type, date });
    updateUI();
}

function filterTransactions() {
    let startDate = document.getElementById("startDate").value;
    let endDate = document.getElementById("endDate").value;
    let sortOption = document.getElementById("sortOption").value;

    let filtered = transactions.filter(t => {
        return (!startDate || t.date >= startDate) && (!endDate || t.date <= endDate);
    });

    if (sortOption === "latest") {
        filtered.sort((a, b) => new Date(b.date) - new Date(a.date));
    } else if (sortOption === "highest") {
        filtered.sort((a, b) => b.amount - a.amount);
    }

    displayTransactions(filtered);
}

function updateUI() {
    displayTransactions(transactions);
    updateSummary();
    updateChart();
}

function displayTransactions(data) {
    let list = document.getElementById("transactionList");
    list.innerHTML = "";
    data.forEach(t => {
        let li = document.createElement("li");
        li.textContent = `${t.date} - ${t.category} - ₹${t.amount} (${t.type})`;
        list.appendChild(li);
    });
}

function updateSummary() {
    let income = transactions.filter(t => t.type === "income").reduce((acc, t) => acc + t.amount, 0);
    let expense = transactions.filter(t => t.type === "expense").reduce((acc, t) => acc + t.amount, 0);
    let balance = income - expense;

    document.getElementById("totalIncome").textContent = income;
    document.getElementById("totalExpenses").textContent = expense;
    document.getElementById("balance").textContent = balance;
    document.getElementById("progressBar").value = expense;
}

function updateChart() {
    let expenseByCategory = {};
    transactions.filter(t => t.type === "expense").forEach(t => {
        expenseByCategory[t.category] = (expenseByCategory[t.category] || 0) + t.amount;
    });

    let ctx = document.getElementById("expenseChart").getContext("2d");
    if (window.expenseChart) {
        window.expenseChart.destroy();
    }
    window.expenseChart = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: Object.keys(expenseByCategory),
            datasets: [{
                data: Object.values(expenseByCategory),
                backgroundColor: ['#ff6384', '#36a2eb', '#ffce56', '#4caf50', '#ff9800']
            }]
        }
    });
}
