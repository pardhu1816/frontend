<?php
/**
 * User Registration Endpoint
 */
include_once '../config/db.php';
include_once '../utils/functions.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendResponse(false, 'Method Not Allowed', null, 405);
}

$data = getJsonInput();

$email = $data['email'] ?? '';
$password = $data['password'] ?? '';
$fullName = $data['full_name'] ?? '';
$phoneNumber = $data['phone_number'] ?? '';
$role = $data['role'] ?? 'patient';

if (empty($email) || empty($password)) {
    sendResponse(false, 'Email and password are required', null, 400);
}

// Validate email format
if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
    sendResponse(false, 'Invalid email format', null, 400);
}

// Validate strong password (min 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special character)
if (!preg_match('/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).{8,}$/', $password)) {
    sendResponse(false, 'Password must be at least 8 characters long and contain at least one uppercase letter, one lowercase letter, one number, and one special character', null, 400);
}
// Check if user exists
$stmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
$stmt->execute([$email]);

if ($stmt->rowCount() > 0) {
    sendResponse(false, 'Email already registered', null, 409);
}

// Hash password
$password_hash = password_hash($password, PASSWORD_DEFAULT);
$createdAt = time() * 1000;

try {
    $conn->beginTransaction();

    // Insert user into users table
    $stmt = $conn->prepare("INSERT INTO users (email, password_hash, role) VALUES (?, ?, ?)");
    if ($stmt->execute([$email, $password_hash, $role])) {
        $userId = $conn->lastInsertId();
        
        // Create corresponding profile entry
        if ($role === 'patient') {
            $stmtProfile = $conn->prepare("INSERT INTO patient_profiles (user_id, full_name) VALUES (?, ?)");
            $stmtProfile->execute([$userId, $fullName]);
        } else {
            $stmtProfile = $conn->prepare("INSERT INTO doctor_profiles (user_id, full_name) VALUES (?, ?)");
            $stmtProfile->execute([$userId, $fullName]);
        }
        
        $conn->commit();

        $token = generateToken($userId, $role);
        
        sendResponse(true, 'User registered successfully', [
            'id' => (int)$userId,
            'email' => $email,
            'role' => $role,
            'token' => $token
        ], 201);
    } else {
        $conn->rollBack();
        sendResponse(false, 'Failed to create user', null, 500);
    }
} catch (Exception $e) {
    if ($conn->inTransaction()) {
        $conn->rollBack();
    }
    sendResponse(false, 'Database error: ' . $e->getMessage(), null, 500);
}
?>
