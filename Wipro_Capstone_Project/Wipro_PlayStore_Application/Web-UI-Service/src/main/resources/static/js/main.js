// Main page functionality
document.addEventListener('DOMContentLoaded', function() {
    loadFeaturedApps();
    setupEventListeners();
});

async function loadFeaturedApps() {
    try {
        showLoading('Loading featured apps...');
        const response = await apiCall('/api/owners/apps');
        
        if (response && response.ok) {
            const data = await response.json();
            displayApps(data.content || []);
        } else {
            showError('Failed to load apps');
        }
    } catch (error) {
        console.error('Error loading apps:', error);
        showError('Unable to load apps. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displayApps(apps) {
    const container = document.getElementById('apps-container');
    if (!container) return;
    
    if (apps.length === 0) {
        container.innerHTML = `
            <div class="no-apps">
                <p>No apps available yet. Be the first to add one!</p>
            </div>
        `;
        return;
    }
    
    const appsHtml = apps.slice(0, 6).map(app => `
        <div class="app-card">
            <h3>${escapeHtml(app.name)}</h3>
            <p>${escapeHtml(app.description.substring(0, 100))}${app.description.length > 100 ? '...' : ''}</p>
            <div class="app-meta">
                <span class="version">v${escapeHtml(app.version)}</span>
                <span class="rating">⭐ ${app.rating || 'No ratings'}</span>
                <span class="downloads">📥 ${app.downloadCount || 0}</span>
            </div>
            <div class="app-categories">
                ${(app.categories || []).map(cat => 
                    `<span class="category-tag">${escapeHtml(cat)}</span>`
                ).join('')}
            </div>
            <a href="/app/${app.id}" class="btn">View Details</a>
        </div>
    `).join('');
    
    container.innerHTML = appsHtml;
}

function setupEventListeners() {
    // Search form
    const searchForm = document.getElementById('searchForm');
    if (searchForm) {
        searchForm.addEventListener('submit', function(e) {
            e.preventDefault();
            const query = document.getElementById('searchQuery').value;
            if (query.trim()) {
                window.location.href = `/search?query=${encodeURIComponent(query)}`;
            }
        });
    }
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}