// Search results functionality
document.addEventListener('DOMContentLoaded', function() {
    const urlParams = new URLSearchParams(window.location.search);
    const query = urlParams.get('query');
    
    if (query) {
        performSearch(query);
    } else {
        showError('No search query provided');
    }
});

async function performSearch(query) {
    try {
        showLoading('Searching apps...');
        const response = await apiCall(`/api/owners/apps/search/${encodeURIComponent(query)}`);
        
        if (response && response.ok) {
            const data = await response.json();
            displaySearchResults(data.content || [], query);
        } else {
            showError('Search failed');
        }
    } catch (error) {
        console.error('Error searching apps:', error);
        showError('Search failed. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displaySearchResults(apps, query) {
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