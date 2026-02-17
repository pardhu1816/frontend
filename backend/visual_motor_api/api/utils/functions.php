<?php
// Set headers for CORS and JSON content type
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");
header("Access-Control-Allow-Methods: POST, GET, PUT, DELETE, OPTIONS");
header("Access-Control-Max-Age: 3600");
header("Access-Control-Allow-Headers: Content-Type, Access-Control-Allow-Headers, Authorization, X-Requested-With");

// Handle preflight OPTIONS request
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

/**
 * Send JSON response
 * @param bool $success
 * @param string $message
 * @param mixed $data
 * @param int $statusCode
 */
function sendResponse($success, $message, $data = null, $statusCode = 200) {
    http_response_code($statusCode);
    
    $response = [
        'success' => $success,
        'message' => $message
    ];
    
    if ($data !== null) {
        $response['data'] = $data;
    }
    
    echo json_encode($response);
    exit;
}

/**
 * Get posted JSON data
 * @return mixed
 */
function getJsonInput() {
    return json_decode(file_get_contents("php://input"), true);
}

// Simple JWT-like token generation (for demonstration, use a proper library in production)
function generateToken($userId, $role) {
    // In a real app, use a proper JWT library with a secret key
    $payload = [
        'user_id' => $userId,
        'role' => $role,
        'exp' => time() + (7 * 24 * 60 * 60) // 7 days
    ];
    // Simple base64 encoding (NOT SECURE for production, but allows passing data)
    // For production, use Firebase/JWT library
    return base64_encode(json_encode($payload));
}

function verifyToken_Simple() {
    $headers = apache_request_headers();
    if (!isset($headers['Authorization'])) {
        // Try getting from $_SERVER for some server configs
        if (isset($_SERVER['HTTP_AUTHORIZATION'])) {
            $headers['Authorization'] = $_SERVER['HTTP_AUTHORIZATION'];
        } else {
            return null;
        }
    }
    
    $authHeader = $headers['Authorization'];
    $matches = [];
    if (preg_match('/Bearer\s(\S+)/', $authHeader, $matches)) {
        $token = $matches[1];
        $json = base64_decode($token);
        if ($json) {
            return json_decode($json, true);
        }
    }
    return null;
}
?>
