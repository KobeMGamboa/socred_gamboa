<?php
session_start();
require_once 'config/database.php';

// Check if user is logged in
if (!isset($_SESSION['user_id'])) {
    header("Location: login.php");
    exit;
}

$user_id = $_SESSION['user_id'];
$message = '';

// Handle new post submission [citation:3][citation:5]
if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['post_content'])) {
    $content = trim($_POST['post_content']);
    
    if (!empty($content)) {
        $stmt = $conn->prepare("INSERT INTO posts (user_id, content) VALUES (?, ?)");
        $stmt->bind_param("is", $user_id, $content);
        
        if ($stmt->execute()) {
            $message = '<div class="alert success">Post created successfully!</div>';
        } else {
            $message = '<div class="alert error">Failed to create post</div>';
        }
        $stmt->close();
    } else {
        $message = '<div class="alert error">Post content cannot be empty</div>';
    }
}

// Fetch user data
$user_stmt = $conn->prepare("SELECT username, email, banner, profile_pic FROM users WHERE id = ?");
$user_stmt->bind_param("i", $user_id);
$user_stmt->execute();
$user = $user_stmt->get_result()->fetch_assoc();
$user_stmt->close();

// Fetch user's posts
$posts_stmt = $conn->prepare("SELECT id, content, created_at FROM posts WHERE user_id = ? ORDER BY created_at DESC");
$posts_stmt->bind_param("i", $user_id);
$posts_stmt->execute();
$posts = $posts_stmt->get_result();
$posts_stmt->close();

// Include navbar
include 'includes/navbar.php';
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo htmlspecialchars($user['username']); ?>'s Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="profile-container">
        <!-- Banner Section -->
        <div class="profile-banner" style="background-image: url('uploads/<?php echo htmlspecialchars($user['banner']); ?>');">
            <div class="banner-overlay"></div>
        </div>
        
        <!-- Profile Info Section -->
        <div class="profile-header">
            <div class="profile-avatar">
                <img src="uploads/<?php echo htmlspecialchars($user['profile_pic']); ?>" alt="Avatar">
            </div>
            <div class="profile-details">
                <h1><?php echo htmlspecialchars($user['username']); ?></h1>
                <p class="profile-email"><?php echo htmlspecialchars($user['email']); ?></p>
            </div>
        </div>
        
        <!-- Create Post Section -->
        <div class="create-post-section">
            <h3>Create a Post</h3>
            <?php echo $message; ?>
            <form method="POST" action="">
                <textarea name="post_content" placeholder="What's on your mind, <?php echo htmlspecialchars($_SESSION['username']); ?>?" rows="4" required></textarea>
                <button type="submit" class="btn btn-primary">Post</button>
            </form>
        </div>
        
        <!-- User Posts Section -->
        <div class="user-posts-section">
            <h3>Your Posts</h3>
            <?php if ($posts->num_rows > 0): ?>
                <?php while ($post = $posts->fetch_assoc()): ?>
                    <div class="post-card">
                        <div class="post-header">
                            <strong><?php echo htmlspecialchars($_SESSION['username']); ?></strong>
                            <small><?php echo date('F j, Y g:i a', strtotime($post['created_at'])); ?></small>
                        </div>
                        <div class="post-content">
                            <?php echo nl2br(htmlspecialchars($post['content'])); ?>
                        </div>
                    </div>
                <?php endwhile; ?>
            <?php else: ?>
                <p class="no-posts">You haven't created any posts yet. Share something above!</p>
            <?php endif; ?>
        </div>
    </div>
</body>
</html>