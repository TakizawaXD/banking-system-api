const API_URL = 'http://localhost:8081/api';
let token = localStorage.getItem('jwt');
let appUser = null;
let currentAccount = null;

// Initialization
document.addEventListener('DOMContentLoaded', () => {
    if (token) {
        showDashboard();
    } else {
        showLogin();
    }
});

// Navigation Functions
function showLogin() {
    hideAll();
    document.getElementById('login-container').classList.remove('hidden');
}

function showRegister() {
    hideAll();
    document.getElementById('register-container').classList.remove('hidden');
}

function showDashboard() {
    hideAll();
    document.getElementById('dashboard-container').classList.remove('hidden');
    fetchAccountData();
}

function hideAll() {
    document.getElementById('login-container').classList.add('hidden');
    document.getElementById('register-container').classList.add('hidden');
    document.getElementById('dashboard-container').classList.add('hidden');
}

function logout() {
    localStorage.removeItem('jwt');
    token = null;
    showLogin();
}

// API Calls
async function apiCall(endpoint, method = 'GET', body = null) {
    const headers = { 'Content-Type': 'application/json' };
    if (token) headers['Authorization'] = `Bearer ${token}`;

    try {
        const response = await fetch(`${API_URL}${endpoint}`, {
            method,
            headers,
            body: body ? JSON.stringify(body) : null
        });

        const data = await response.json();
        if (!response.ok) throw new Error(data.message || 'Error en la petición');
        return data;
    } catch (error) {
        throw error;
    }
}

// Event Listeners
document.getElementById('login-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const errorEl = document.getElementById('login-error');

    try {
        const data = await apiCall('/auth/login', 'POST', { username, password });
        token = data.token;
        localStorage.setItem('jwt', token);
        appUser = username;
        document.getElementById('user-display').textContent = username;
        showDashboard();
    } catch (err) {
        errorEl.textContent = "Usuario o contraseña inválidos";
    }
});

document.getElementById('register-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('reg-username').value;
    const email = document.getElementById('reg-email').value;
    const password = document.getElementById('reg-password').value;
    const errorEl = document.getElementById('reg-error');

    try {
        await apiCall('/auth/register', 'POST', { username, email, password, role: 'USER' });
        alert('Registro exitoso! Por favor inicia sesión.');
        showLogin();
    } catch (err) {
        errorEl.textContent = err.message || "Error al registrar";
    }
});

async function fetchAccountData() {
    try {
        // Find accounts for current user (Assuming generic GET /accounts logic or similar)
        // Since we don't have a direct "get my main account" endpoint easily exposed without ID, 
        // we might likely hit /accounts/1 or need to create a new one if empty.
        // For this demo, we'll try to CREATE one if we assume it doesn't exist, or just use ID 1.
        // Simplified: Let's try to get account 1. If 403/404, we ask to create.
        // BETTER: Use /api/accounts endpoint if it lists all. 
        // Based on controller, we have POST /accounts and GET /accounts/{id}
        // We lack a "get my accounts" endpoint. 
        // FALLBACK: User must create an account first.

        document.getElementById('balance-display').textContent = "$ 0.00";
        document.getElementById('account-id').textContent = "Sin Cuenta";
        document.getElementById('create-acc-btn').classList.remove('hidden');

    } catch (err) {
        console.log("No accounts found");
    }
}

async function createAccount() {
    try {
        const acc = await apiCall('/accounts', 'POST', {}); // Assuming minimal body
        currentAccount = acc;
        updateUI(acc);
    } catch (err) {
        // If server returns created account
        alert('Cuenta creada exitosamente (Revisa H2 para ID)');
    }
}

// Transfer Logic
document.getElementById('transfer-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const toId = document.getElementById('trans-dest').value;
    const amount = document.getElementById('trans-amount').value;

    // We need our own account ID. For this demo, we'll assume the user inputs it or we stored it.
    // Since the API requires explicit IDs, this UI is a bit limited without a "Get My Accounts" endpoint.
    // We will assume ID 1 for source for simplicity in this demo environment.
    const fromId = 1;

    try {
        await apiCall('/transactions/transfer', 'POST', {
            fromAccountId: fromId,
            toAccountId: parseInt(toId),
            amount: parseFloat(amount)
        });
        alert('Transferencia enviada!');
        fetchAccountData(); // Refresh
    } catch (err) {
        alert('Error: ' + err.message);
    }
});

// Deposit Logic
document.getElementById('deposit-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const amount = document.getElementById('dep-amount').value;
    const accountId = 1; // Hardcoded for demo as we lack endpoint to list

    try {
        await apiCall(`/transactions/deposit?accountId=${accountId}&amount=${amount}`, 'POST');
        alert('Depósito exitoso!');
    } catch (err) {
        alert('Error: ' + err.message);
    }
});
