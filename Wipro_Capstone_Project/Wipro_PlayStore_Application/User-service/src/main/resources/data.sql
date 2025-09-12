INSERT INTO users (username, password, email, role, created_at, updated_at) VALUES
('admin', '$2a$10$rOzJqZ7s5c8e3dKvjWqZQuLQKXq9nY7Z6VkXqY6zV3kKvXqY6zV3k', 'admin@playstore.com', 'OWNER', NOW(), NOW()),
('user1', '$2a$10$rOzJqZ7s5c8e3dKvjWqZQuLQKXq9nY7Z6VkXqY6zV3kKvXqY6zV3k', 'user1@example.com', 'USER', NOW(), NOW()),
('user2', '$2a$10$rOzJqZ7s5c8e3dKvjWqZQuLQKXq9nY7Z6VkXqY6zV3kKvXqY6zV3k', 'user2@example.com', 'USER', NOW(), NOW());