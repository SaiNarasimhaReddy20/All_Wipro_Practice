// Category page functionality
document.addEventListener('DOMContentLoaded', function() {
    const category = window.location.pathname.split('/').pop();
    
    if (category) {
        loadCategoryApps(category);
    } else {
        showError('No category specified');
    }
});

async function loadCategoryApps(category) {
    try {
        showLoading(`Loading ${category} apps...`);
        const response = await apiCall(`/api/owners/apps/category/${encodeURIComponent(category)}`);
        
        if (response && response.ok) {
            const data = await response.json();
            displayCategoryApps(data.content || [], category);
        } else {
            showError('Failed to load category apps');
        }
    } catch (error) {
        console.error('Error loading category apps:', error);
        showError('Unable to load category apps. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displayCategoryApps(apps, category) {
    const container = document.getElementById('apps-container');
    const noResults = document.getElementById('no-results');
    
    if (!container) return;
    
    // Filter only visible apps
    const visibleApps = apps.filter(app => app.visible);
    
    if (visibleApps.length === 0) {
        container.style.display = 'none';
        if (noResults) noResults.style.display = 'block';
        return;
    }
    
    if (noResults) noResults.style.display = 'none';
    container.style.display = 'grid';
    
    const appsHtml = visibleApps.map(app => `
        <div class="app-card">
            <h3>${escapeHtml(app.name)}</h3>
            <p>${escapeHtml(app.description.substring(0, 150))}${app.description.length > 150 ? '...' : ''}</p>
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