// Manage apps functionality
document.addEventListener('DOMContentLoaded', function() {
    loadOwnerApps();
});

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
            displayManageApps(data.content || []);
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

function displayManageApps(apps) {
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
                <button onclick="deleteApp(${app.id})" class="btn btn-secondary">Delete</button>
                <button onclick="toggleVisibility(${app.id}, ${!app.visible})" class="btn">
                    ${app.visible ? 'Hide' : 'Show'}
                </button>
            </div>
        </div>
    `).join('');
    
    container.innerHTML = appsHtml;
}

async function deleteApp(appId) {
    if (!confirm('Are you sure you want to delete this app? This action cannot be undone.')) {
        return;
    }
    
    try {
        showLoading('Deleting app...');
        const response = await apiCall(`/api/owners/apps/${appId}`, {
            method: 'DELETE'
        });
        
        if (response && response.ok) {
            showSuccess('App deleted successfully');
            loadOwnerApps(); // Reload the list
        } else {
            showError('Failed to delete app');
        }
    } catch (error) {
        console.error('Error deleting app:', error);
        showError('Failed to delete app');
    } finally {
        hideLoading();
    }
}

async function toggleVisibility(appId, visible) {
    try {
        showLoading(visible ? 'Showing app...' : 'Hiding app...');
        const response = await apiCall(`/api/owners/apps/${appId}/visibility?visible=${visible}`, {
            method: 'PUT'
        });
        
        if (response && response.ok) {
            showSuccess(`App ${visible ? 'shown' : 'hidden'} successfully`);
            loadOwnerApps(); // Reload the list
        } else {
            showError('Failed to update visibility');
        }
    } catch (error) {
        console.error('Error updating visibility:', error);
        showError('Failed to update visibility');
    } finally {
        hideLoading();
    }
}