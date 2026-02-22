<?php
/**
 * User Login Endpoint
 */
include_once '../config/db.php';
include_once '../utils/functions.php';

// Check only POST
if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendResponse(false, 'Method Not Allowed', null, 405);
}

// Get JSON data
$data = getJsonInput();
$email = $data['email'] ?? '';
$password = $data['password'] ?? '';

// Validation
if (empty($email) || empty($password)) {
    sendResponse(false, 'Email and password are required', null, 400);
}

try {
    // Fetch user with their profile details to provide a full response
    $stmt = $conn->prepare("SELECT id, email, password_hash, role, created_at FROM users WHERE email = ?");
    $stmt->execute([$email]);

    if ($stmt->rowCount() > 0) {
        $user = $stmt->fetch(PDO::FETCH_ASSOC);
        
        // Verify password against the hashed password in the database
        if (password_verify($password, $user['password_hash'])) {

            // Generate a simple API token
            $token = generateToken($user['id'], $user['role']);
            $currentTime = time() * 1000; // Convert to milliseconds for Android compatibility

            // Fetch profile data to get fullName
            $fullName = '';
            if ($user['role'] === 'patient') {
                $profStmt = $conn->prepare("SELECT full_name FROM patient_profiles WHERE user_id = ?");
                $profStmt->execute([$user['id']]);
                if ($profStmt->rowCount() > 0) {
                    $fullName = $profStmt->fetchColumn();
                }
            } else {
                $profStmt = $conn->prepare("SELECT full_name FROM doctor_profiles WHERE user_id = ?");
                $profStmt->execute([$user['id']]);
                if ($profStmt->rowCount() > 0) {
                    $fullName = $profStmt->fetchColumn();
                }
            }

            // Prepare response data matching Android UserResponse class
            $responseData = [
                'id' => (int)$user['id'],
                'email' => $user['email'],
                'full_name' => $fullName ?? 'User',
                'phone_number' => '', // Not stored in schema
                'role' => $user['role'],
                'is_verified' => true, // Mocking as it's missing from DB schema
                'api_token' => $token,
                'created_at' => strtotime($user['created_at']) * 1000,
                'last_login_at' => $currentTime
            ];

            sendResponse(true, 'Login successful', $responseData);
        } else {
            // Password mismatch
            sendResponse(false, 'Invalid email or password', null, 401);
        }
    } else {
        // User not found
        sendResponse(false, 'Invalid email or password', null, 401);
    }
} catch (PDOException $e) {
    sendResponse(false, 'Database error: ' . $e->getMessage(), null, 500);
}
?>
