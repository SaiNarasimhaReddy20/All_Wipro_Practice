// Notifications functionality
document.addEventListener('DOMContentLoaded', function() {
    loadNotifications();
});

async function loadNotifications() {
    try {
        showLoading('Loading notifications...');
        // This would typically call a notifications API endpoint
        // For now, we'll simulate some notifications
        
        const notifications = [
            {
                id: 1,
                type: 'download',
                message: 'Your app "Angry Birds" was downloaded 15 times today',
                timestamp: new Date().toISOString(),
                read: false
            },
            {
                id: 2,
                type: 'review',
                message: 'New review received for "Beauty Camera"',
                timestamp: new Date(Date.now() - 86400000).toISOString(),
                read: true
            },
            {
                id: 3,
                type: 'update',
                message: 'App update available for "Fashion Guide"',
                timestamp: new Date(Date.now() - 172800000).toISOString(),
                read: true
            }
        ];
        
        displayNotifications(notifications);
    } catch (error) {
        console.error('Error loading notifications:', error);
        showError('Unable to load notifications. Please try again later.');
    } finally {
        hideLoading();
    }
}

function displayNotifications(notifications) {
    const container = document.getElementById('notifications-container');
    const noNotifications = document.getElementById('no-notifications');
    
    if (!container) return;
    
    if (notifications.length === 0) {
        container.style.display = 'none';
        if (noNotifications) noNotifications.style.display = 'block';
        return;
    }
    
    if (noNotifications) noNotifications.style.display = 'none';
    container.style.display = 'block';
    
    const notificationsHtml = notifications.map(notif => `
        <div class="notification-card ${notif.read ? 'read' : 'unread'}">
            <div class="notification-content">
                <p class="notification-message">${escapeHtml(notif.message)}</p>
                <span class="notification-time">${formatTime(notif.timestamp)}</span>
            </div>
            ${!notif.read ? `<button onclick="markAsRead(${notif.id})" class="btn btn-sm">Mark as read</button>` : ''}
        </div>
    `).join('');
    
    container.innerHTML = notificationsHtml;
}

function formatTime(timestamp) {
    const date = new Date(timestamp);
    const now = new Date();
    const diff = now - date;
    
    if (diff < 60000) return 'Just now';
    if (diff < 3600000) return `${Math.floor(diff / 60000)}m ago`;
    if (diff < 86400000) return `${Math.floor(diff / 3600000)}h ago`;
    return date.toLocaleDateString();
}

function markAsRead(notificationId) {
    // This would typically call an API to mark notification as read
    const notificationElement = document.querySelector(`[data-notification-id="${notificationId}"]`);
    if (notificationElement) {
        notificationElement.classList.remove('unread');
        notificationElement.classList.add('read');
        notificationElement.querySelector('button').remove();
    }
    
    showSuccess('Notification marked as read');
}

// Add these styles to your CSS for notifications
const notificationStyles = `
.notification-card {
    background: white;
    padding: 1rem;
    border-radius: 8px;
    box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    margin-bottom: 1rem;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.notification-card.unread {
    border-left: 4px solid #3498db;
    background-color: #f8f9fa;
}

.notification-content {
    flex: 1;
}

.notification-message {
    margin: 0 0 0.5rem 0;
    color: #2c3e50;
}

.notification-time {
    font-size: 0.8rem;
    color: #7f8c8d;
}

.btn-sm {
    padding: 0.3rem 0.8rem;
    font-size: 0.8rem;
}
`;

// Inject styles
const styleSheet = document.createElement('style');
styleSheet.textContent = notificationStyles;
document.head.appendChild(styleSheet);