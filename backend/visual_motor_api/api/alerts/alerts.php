<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$patientId = $_GET['patient_id'] ?? null;
$unreadOnly = $_GET['unread'] ?? null;

if ($method === 'GET') {
    if ($unreadOnly === 'true') {
         // This assumes the logged in user is the patient, implementation depends on how we pass current user ID
         // For now, require patient_id in query
         if (!$patientId) {
             sendResponse(false, 'Patient ID is required', null, 400);
         }
         $sql = "SELECT * FROM alerts WHERE patient_id = ? AND is_read = 0 ORDER BY created_at DESC";
    } else {
         if (!$patientId) {
             sendResponse(false, 'Patient ID is required', null, 400);
         }
         $sql = "SELECT * FROM alerts WHERE patient_id = ? ORDER BY created_at DESC";
    }
    
    $stmt = $conn->prepare($sql);
    $stmt->execute([$patientId]);
    $alerts = $stmt->fetchAll(PDO::FETCH_ASSOC);
    
    sendResponse(true, 'Alerts retrieved', $alerts);

} elseif ($method === 'POST') {
    $data = getJsonInput();
    
    $patientId = $data['patient_id'] ?? null;
    $title = $data['title'] ?? null;
    $message = $data['message'] ?? null;
    
    if (!$patientId || !$title || !$message) {
         sendResponse(false, 'Patient ID, Title, and Message are required', null, 400);
    }
    
    $stmt = $conn->prepare("INSERT INTO alerts (patient_id, title, message) VALUES (?, ?, ?)");
    if ($stmt->execute([$patientId, $title, $message])) {
        sendResponse(true, 'Alert created', ['id' => $conn->lastInsertId()], 201);
    } else {
        sendResponse(false, 'Failed to create alert', null, 500);
    }

} elseif ($method === 'PUT') {
    // Mark as read usually
    $data = getJsonInput();
    $alertId = $data['id'] ?? null;
    $isRead = $data['is_read'] ?? true;
    
    if (!$alertId) {
         sendResponse(false, 'Alert ID is required', null, 400);
    }
    
    $stmt = $conn->prepare("UPDATE alerts SET is_read = ? WHERE id = ?");
    if ($stmt->execute([(int)$isRead, $alertId])) {
        sendResponse(true, 'Alert updated');
    } else {
        sendResponse(false, 'Update failed', null, 500);
    }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
