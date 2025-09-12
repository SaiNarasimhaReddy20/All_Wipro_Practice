INSERT INTO apps (name, description, release_date, version, rating, visible, download_count, owner_id, created_at, updated_at) VALUES
('Angry Birds', 'Fun puzzle game with birds and pigs', '2023-01-15', '1.2.0', 4.5, true, 1000, 1, NOW(), NOW()),
('Beauty Camera', 'Photo editing app with filters', '2023-02-20', '2.1.0', 4.2, true, 800, 1, NOW(), NOW()),
('Fashion Guide', 'Latest fashion trends and tips', '2023-03-10', '1.0.5', 4.0, true, 500, 1, NOW(), NOW());

INSERT INTO app_categories (app_id, category) VALUES
(1, 'GAMES'),
(1, 'ENTERTAINMENT'),
(2, 'BEAUTY'),
(2, 'PHOTOGRAPHY'),
(3, 'FASHION'),
(3, 'LIFESTYLE');

INSERT INTO reviews (user_id, app_id, rating, comment, created_at, updated_at) VALUES
(2, 1, 5, 'Amazing game! Love it!', NOW(), NOW()),
(3, 1, 4, 'Good game but needs more levels', NOW(), NOW()),
(2, 2, 5, 'Best photo editor ever!', NOW(), NOW());