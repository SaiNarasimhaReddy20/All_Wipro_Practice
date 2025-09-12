// Admin dashboard functionality
document.addEventListener('DOMContentLoaded', function() {
    loadAdminStats();
    loadOwnerApps();
});

async function loadAdminStats() {
    try {
        const username = localStorage.getItem('username');
        if (!username) return;
        
        const userResponse = await apiCall(`/api/users/username/${username}`);
        if (userResponse && userResponse.ok) {
            const user = await userResponse.json();
            
            const appsResponse = await apiCall(`/api/owners/${user.id}/apps`);
            if (appsResponse && appsResponse.ok) {
                const apps = await appsResponse.json();
                updateStats(apps.content || []);
            }
        }
    } catch (error) {
        console.error('Error loading stats:', error);
    }
}

function updateStats(apps) {
    const statsContainer = document.getElementById('admin-stats');
    if (!statsContainer) return;
    
    const totalApps = apps.length;
    const totalDownloads = apps.reduce((sum, app) => sum + (app.downloadCount || 0), 0);
    const visibleApps = apps.filter(app => app.visible).length;
    
    statsContainer.innerHTML = `
        <div class="stat-card">
            <h3>Total Apps</h3>
            <p class="stat-number">${totalApps}</p>
        </div>
        <div class="stat-card">
            <h3>Total Downloads</h3>
            <p class="stat-number">${totalDownloads}</p>
        </div>
        <div class="stat-card">
            <h3>Visible Apps</h3>
            <p class="stat-number">${visibleApps}</p>
        </div>
    `;
}

async function loadOwnerApps() {
    try {
        showLoading('Loading your apps...');
        const username = localStorage.getItem('username');
        if (!username) throw new Error('User not found');
        
        const userResponse = await apiCall(`/api/users/username/${username}`);
        if (!userResponse.ok) throw new Error('Failed to get user info');
        
        const user = await userResponse.json();
        const appsResponse = await apiCall(`/api/owners/${user.id}/apps`);
        
        if (appsResponse && appsResponse.ok) {
            const data = await appsResponse.json();
            displayOwnerApps(data.content || []);
        } else {
            showError('Failed to load your apps');
        }
    } catch (error) {
        console.error('Error loading owner apps:', error);
        showError('Unable to load your apps. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displayOwnerApps(apps) {
    const container = document.getElementById('apps-container');
    if (!container) return;
    
    if (apps.length === 0) {
        container.innerHTML = `
            <div class="no-apps">
                <p>You haven't created any apps yet.</p>
                <a href="/admin/apps/new" class="btn">Create Your First App</a>
            </div>
        `;
        return;
    }
    
    const appsHtml = apps.map(app => `
        <div class="app-card ${app.visible ? '' : 'hidden-app'}">
            <h3>${escapeHtml(app.name)}</h3>
            <p>${escapeHtml(app.description.substring(0, 120))}${app.description.length > 120 ? '...' : ''}</p>
            <div class="app-meta">
                <span class="version">v${escapeHtml(app.version)}</span>
                <span class="rating">⭐ ${app.rating || 'No ratings'}</span>
                <span class="downloads">📥 ${app.downloadCount || 0}</span>
                <span class="visibility">${app.visible ? 'Visible' : 'Hidden'}</span>
            </div>
            <div class="app-actions">
                <a href="/app/${app.id}" class="btn">View</a>
                <a href="/admin/apps/edit/${app.id}" class="btn">Edit</a>
                <form action="/app/visibility/${app.id}" method="post" style="display:inline;">
                    <input type="hidden" name="visible" value="${!app.visible}">
                    <button type="submit" class="btn">
                        ${app.visible ? 'Hide' : 'Show'}
                    </button>
                </form>
            </div>
        </div>
    `).join('');
    
    container.innerHTML = appsHtml;
    
    // Add form submission handlers
    const forms = container.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', async function(e) {
            e.preventDefault();
            const formData = new FormData(this);
            const visible = formData.get('visible') === 'true';
            
            try {
                const response = await apiCall(`/api/owners/apps/${this.dataset.appId}/visibility?visible=${visible}`, {
                    method: 'PUT'
                });
                
                if (response && response.ok) {
                    showSuccess(`App ${visible ? 'shown' : 'hidden'} successfully`);
                    loadOwnerApps(); // Reload apps
                } else {
                    showError('Failed to update visibility');
                }
            } catch (error) {
                console.error('Error updating visibility:', error);
                showError('Failed to update visibility');
            }
        });
    });
}