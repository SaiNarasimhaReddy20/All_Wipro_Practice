// App detail functionality
document.addEventListener('DOMContentLoaded', function() {
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('downloaded') === 'true') {
        showSuccess('App downloaded successfully!');
    }
    if (urlParams.get('reviewed') === 'true') {
        showSuccess('Review submitted successfully!');
    }
    
    loadAppDetail();
    loadAppReviews();
    setupReviewForm();
});

async function loadAppDetail() {
    const appId = window.location.pathname.split('/').pop();
    if (!appId) return;
    
    try {
        showLoading('Loading app details...');
        const response = await apiCall(`/api/owners/apps/${appId}`);
        
        if (response && response.ok) {
            const app = await response.json();
            displayAppDetail(app);
        } else {
            showError('Failed to load app details');
        }
    } catch (error) {
        console.error('Error loading app detail:', error);
        showError('Unable to load app details. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displayAppDetail(app) {
    const container = document.getElementById('app-detail-container');
    if (!container) return;
    
    container.innerHTML = `
        <div class="app-detail">
            <div class="app-header">
                <h1>${escapeHtml(app.name)}</h1>
                <div class="app-meta">
                    <span class="version">Version: ${escapeHtml(app.version)}</span>
                    <span class="rating">⭐ ${app.rating || 'No ratings yet'}</span>
                    <span class="downloads">📥 ${app.downloadCount || 0} downloads</span>
                    <span class="release-date">${app.releaseDate ? `Released: ${new Date(app.releaseDate).toLocaleDateString()}` : ''}</span>
                </div>
                <div class="app-categories">
                    ${(app.categories || []).map(cat => 
                        `<span class="category-tag">${escapeHtml(cat)}</span>`
                    ).join('')}
                </div>
            </div>
            
            <div class="app-content">
                <div class="app-description">
                    <h3>Description</h3>
                    <p>${escapeHtml(app.description)}</p>
                </div>
                
                <div class="app-actions">
                    <button onclick="downloadApp(${app.id})" class="btn btn-primary">Download App</button>
                </div>
            </div>
        </div>
    `;
}

async function loadAppReviews() {
    const appId = window.location.pathname.split('/').pop();
    if (!appId) return;
    
    try {
        const response = await apiCall(`/api/owners/apps/${appId}/reviews`);
        
        if (response && response.ok) {
            const reviews = await response.json();
            displayReviews(reviews.content || []);
        }
    } catch (error) {
        console.error('Error loading reviews:', error);
    }
}

function displayReviews(reviews) {
    const container = document.getElementById('reviews-container');
    if (!container) return;
    
    if (reviews.length === 0) {
        container.innerHTML = `
            <div class="reviews-section">
                <h3>Reviews</h3>
                <p>No reviews yet. Be the first to review!</p>
            </div>
        `;
        return;
    }
    
    const reviewsHtml = `
        <div class="reviews-section">
            <h3>Reviews (${reviews.length})</h3>
            <div class="reviews-list">
                ${reviews.map(review => `
                    <div class="review-card">
                        <div class="review-header">
                            <span class="review-rating">⭐ ${review.rating}/5</span>
                            <span class="review-user">User #${review.userId}</span>
                            <span class="review-date">${new Date(review.createdAt).toLocaleDateString()}</span>
                        </div>
                        <div class="review-comment">
                            <p>${escapeHtml(review.comment)}</p>
                        </div>
                    </div>
                `).join('')}
            </div>
        </div>
    `;
    
    container.innerHTML = reviewsHtml;
}

function setupReviewForm() {
    const reviewForm = document.getElementById('reviewForm');
    if (reviewForm) {
        reviewForm.addEventListener('submit', handleReviewSubmit);
    }
}

async function handleReviewSubmit(e) {
    e.preventDefault();
    
    const appId = window.location.pathname.split('/').pop();
    const formData = {
        rating: parseInt(document.getElementById('rating').value),
        comment: document.getElementById('comment').value,
        appId: parseInt(appId)
    };
    
    try {
        showLoading('Submitting review...');
        const response = await apiCall('/api/owners/reviews', {
            method: 'POST',
            body: JSON.stringify(formData)
        });
        
        if (response && response.ok) {
            showSuccess('Review submitted successfully!');
            document.getElementById('reviewForm').reset();
            loadAppReviews(); // Reload reviews
        } else {
            const error = await response.text();
            showError('Failed to submit review: ' + error);
        }
    } catch (error) {
        console.error('Error submitting review:', error);
        showError('Failed to submit review. Please try again.');
    } finally {
        hideLoading();
    }
}

async function downloadApp(appId) {
    try {
        showLoading('Downloading app...');
        const response = await apiCall(`/api/owners/apps/${appId}/download`, {
            method: 'POST'
        });
        
        if (response && response.ok) {
            showSuccess('App downloaded successfully!');
            // Record download for current user
            const username = localStorage.getItem('username');
            if (username) {
                const userResponse = await apiCall(`/api/users/username/${username}`);
                if (userResponse && userResponse.ok) {
                    const user = await userResponse.json();
                    await apiCall(`/api/users/${user.id}/download/${appId}`, {
                        method: 'POST'
                    });
                }
            }
        } else {
            showError('Failed to download app');
        }
    } catch (error) {
        console.error('Error downloading app:', error);
        showError('Failed to download app. Please try again.');
    } finally {
        hideLoading();
    }
}