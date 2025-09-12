// auth.js

// Set your backend URL here
const API_BASE = 'http://localhost:8081/api/users';

// Check authentication status on page load
document.addEventListener('DOMContentLoaded', () => {
    checkAuthStatus();
    setupAuthForms();
});

// Update navigation menu based on login status
function checkAuthStatus() {
    const token = localStorage.getItem('token');
    const username = localStorage.getItem('username');
    const role = localStorage.getItem('role');
    
    const navMenu = document.getElementById('nav-menu');
    if (!navMenu) return;

    if (token && username) {
        // Logged in: render links safely
        navMenu.innerHTML = `
            <li><a href="/">Home</a></li>
            <li><a href="/dashboard">Dashboard</a></li>
            <li><a href="/notifications">Notifications</a></li>
            <li><a href="/logout" id="logoutBtn">Logout</a></li>
        `;
        const welcomeLi = document.createElement('li');
        const span = document.createElement('span');
        span.textContent = `Welcome, ${username}`;
        welcomeLi.appendChild(span);
        const logoutAnchor = navMenu.querySelector('#logoutBtn');
        if (logoutAnchor && logoutAnchor.parentElement) {
            navMenu.insertBefore(welcomeLi, logoutAnchor.parentElement);
        } else {
            navMenu.appendChild(welcomeLi);
        }
        const logoutBtn = document.getElementById('logoutBtn');
        if (logoutBtn) logoutBtn.addEventListener('click', handleLogout);

        // Highlight current page
        const currentPath = window.location.pathname.replace(/\/$/, '');
        navMenu.querySelectorAll('a').forEach(link => {
            const href = (link.getAttribute('href') || '').replace(/\/$/, '');
            if (href === currentPath) {
                link.classList.add('active');
            }
        });
    } else {
        // User is not logged in
        navMenu.innerHTML = `
            <li><a href="/">Home</a></li>
            <li><a href="/login">Login</a></li>
            <li><a href="/register">Register</a></li>
        `;
    }
}

// Attach event listeners to forms
function setupAuthForms() {
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');
    
    if (loginForm) loginForm.addEventListener('submit', handleLogin);
    if (registerForm) registerForm.addEventListener('submit', handleRegister);
}

// Handle login
// Handle login
async function handleLogin(e) {
    e.preventDefault();
    
    const formData = {
        username: document.getElementById('username').value.trim(),
        password: document.getElementById('password').value.trim(),
    };
    
    try {
        showLoading('Logging in...');
        
        const response = await fetch(`${API_BASE}/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(formData)
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => null);
            const errorMsg = errorData?.error || await response.text();
            showError('Login failed: ' + errorMsg);
            return;
        }

        // Expect backend returns JSON: { token, username, role }
        const data = await response.json();

        if (!data.token) {
            showError('Login failed: missing token in response.');
            return;
        }

        // Save login details
        localStorage.setItem('token', data.token);
        localStorage.setItem('username', data.username || formData.username);
        localStorage.setItem('role', data.role);

        // Redirect based on role
        if (data.role === 'OWNER') {
            window.location.href = '/admin-dashboard';
        } else {
            window.location.href = '/user-dashboard';
        }

    } catch (error) {
        console.error('Login error:', error);
        showError('An error occurred during login. Please try again.');
    } finally {
        hideLoading();
    }
}


// Handle registration
async function handleRegister(e) {
    e.preventDefault();

    const roleEl = document.getElementById('role');
    const formData = {
        username: document.getElementById('username').value.trim(),
        email: document.getElementById('email').value.trim(),
        password: document.getElementById('password').value.trim(),
        role: roleEl ? roleEl.value.trim() : ''
    };

    try {
        showLoading('Creating account...');

        const response = await fetch(`${API_BASE}/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(formData)
        });

        if (response.ok) {
            showSuccess('Registration successful! Redirecting to login...');
            setTimeout(() => {
                window.location.href = '/login?registered=true';
            }, 2000);
            return;
        }

        // Safe error parsing
        let message = 'Registration failed.';
        try {
            const contentType = response.headers.get('content-type') || '';
            if (contentType.includes('application/json')) {
                const err = await response.json();
                message = err.error || err.message || message;
            } else {
                const text = await response.text();
                if (text) message = `${message} ${text}`;
            }
        } catch (parseError) {
            console.error('Error parsing registration error:', parseError);
        }

        showError(message);

    } catch (networkError) {
        console.error('Registration error:', networkError);
        showError('An error occurred during registration. Please try again.');
    } finally {
        hideLoading();
    }
}



// Logout
function handleLogout(e) {
    e.preventDefault();
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('role');
    window.location.href = '/login';
}

// Show messages
function showError(msg) { showMessage('error-message', 'error', msg); }
function showSuccess(msg) { showMessage('success-message', 'success', msg); }
function showLoading(msg = 'Loading...') { showMessage('loading-message', 'loading', msg); }

function hideLoading() { const div = document.getElementById('loading-message'); if (div) div.style.display = 'none'; }
function hideMessages() { document.querySelectorAll('.error, .success, .loading').forEach(el => el.style.display = 'none'); }

function showMessage(id, className, msg) {
    hideMessages();
    const div = document.getElementById(id) || createMessageDiv(id, className);
    div.textContent = msg;
    div.style.display = 'block';
}

function createMessageDiv(id, className) {
    const div = document.createElement('div');
    div.id = id;
    div.className = className;
    div.style.display = 'none';
    document.body.prepend(div);
    return div;
}

// General API call helper
async function apiCall(url, options = {}) {
    const token = localStorage.getItem('token');
    const headers = { 'Content-Type': 'application/json', ...options.headers };
    if (token) headers['Authorization'] = `Bearer ${token}`;
    const opts = { ...options, headers };

    try {
        const response = await fetch(url, opts);
        if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);
        if (response.status === 204) return null;
        const ct = response.headers.get('content-type') || '';
        if (ct.includes('application/json')) return response.json();
        return response.text();
    } catch (error) {
        console.error('API call failed:', error);
        showError('An error occurred. Please try again.');
        throw error;
    }
}
