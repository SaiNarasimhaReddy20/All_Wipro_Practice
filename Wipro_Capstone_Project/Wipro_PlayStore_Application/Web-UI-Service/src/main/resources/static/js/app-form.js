// App form functionality
document.addEventListener('DOMContentLoaded', function() {
    const appId = document.getElementById('appId')?.value;
    if (appId) {
        loadAppData(appId);
    }
    
    setupFormValidation();
});

async function loadAppData(appId) {
    try {
        showLoading('Loading app data...');
        const response = await apiCall(`/api/owners/apps/${appId}`);
        
        if (response && response.ok) {
            const app = await response.json();
            populateForm(app);
        } else {
            showError('Failed to load app data');
        }
    } catch (error) {
        console.error('Error loading app data:', error);
        showError('Unable to load app data. Please try again later.');
    } finally {
        hideLoading();
    }
}

function populateForm(app) {
    document.getElementById('name').value = app.name || '';
    document.getElementById('description').value = app.description || '';
    document.getElementById('version').value = app.version || '';
    document.getElementById('categories').value = (app.categories || []).join(', ');
}

function setupFormValidation() {
    const form = document.getElementById('appForm');
    if (form) {
        form.addEventListener('submit', handleFormSubmit);
    }
}

async function handleFormSubmit(e) {
    e.preventDefault();
    
    const appId = document.getElementById('appId')?.value;
    const formData = {
        name: document.getElementById('name').value,
        description: document.getElementById('description').value,
        version: document.getElementById('version').value,
        categories: document.getElementById('categories').value.split(',').map(cat => cat.trim()).filter(cat => cat)
    };
    
    try {
        showLoading(appId ? 'Updating app...' : 'Creating app...');
        
        const url = appId ? `/api/owners/apps/${appId}` : '/api/owners/apps';
        const method = appId ? 'PUT' : 'POST';
        
        const response = await apiCall(url, {
            method: method,
            body: JSON.stringify(formData)
        });
        
        if (response && response.ok) {
            showSuccess(appId ? 'App updated successfully!' : 'App created successfully!');
            setTimeout(() => {
                window.location.href = '/admin/apps';
            }, 1500);
        } else {
            const error = await response.text();
            showError(`Failed to ${appId ? 'update' : 'create'} app: ${error}`);
        }
    } catch (error) {
        console.error('Error saving app:', error);
        showError(`Failed to ${appId ? 'update' : 'create'} app. Please try again.`);
    } finally {
        hideLoading();
    }
}