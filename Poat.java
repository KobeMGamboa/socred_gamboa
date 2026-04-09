<?php
session_start();
require_once 'config/database.php';

// Check if user is logged in
if (!isset($_SESSION['user_id'])) {
    header("Location: login.php");
    exit;
}

// Fetch all posts with user details - ordered by most recent [citation:4]
$sql = "SELECT posts.id, posts.content, posts.created_at, users.username, users.profile_pic 
        FROM posts 
        JOIN users ON posts.user_id = users.id 
        ORDER BY posts.created_at DESC";
$result = $conn->query($sql);

// Include navbar
include 'includes/navbar.php';
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Timeline - Social Media</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="timeline-container">
        <h1>Timeline</h1>
        
        <?php if ($result && $result->num_rows > 0): ?>
            <?php while ($row = $result->fetch_assoc()): ?>
                <div class="post-card">
                    <div class="post-header">
                        <div class="post-author">
                            <img src="uploads/<?php echo htmlspecialchars($row['profile_pic']); ?>" alt="Avatar" class="post-avatar">
                            <strong><?php echo htmlspecialchars($row['username']); ?></strong>
                        </div>
                        <small><?php echo date('F j, Y g:i a', strtotime($row['created_at'])); ?></small>
                    </div>
                    <div class="post-content">
                        <?php echo nl2br(htmlspecialchars($row['content'])); ?>
                    </div>
                </div>
            <?php endwhile; ?>
        <?php else: ?>
            <p class="no-posts">No posts yet. Be the first to create a post on your profile!</p>
        <?php endif; ?>
    </div>
</body>
</html>