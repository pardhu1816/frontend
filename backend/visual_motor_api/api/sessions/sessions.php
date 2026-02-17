<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$patientId = $_GET['patient_id'] ?? null;
$limit = $_GET['limit'] ?? 10;

if ($method === 'GET') {
    if (!$patientId) {
        sendResponse(false, 'Patient ID is required', null, 400);
    }
    
    $stmt = $conn->prepare("SELECT * FROM sessions WHERE patient_id = ? ORDER BY session_date DESC LIMIT " . (int)$limit);
    $stmt->execute([$patientId]);
    $sessions = $stmt->fetchAll(PDO::FETCH_ASSOC);
    
    // Decode JSON details
    foreach ($sessions as &$session) {
        if ($session['details']) {
            $session['details'] = json_decode($session['details'], true);
        }
    }
    
    sendResponse(true, 'Sessions retrieved', $sessions);

} elseif ($method === 'POST') {
    $data = getJsonInput();
    
    $patientId = $data['patient_id'] ?? null;
    $gameType = $data['game_type'] ?? null;
    
    if (!$patientId || !$gameType) {
        sendResponse(false, 'Patient ID and Game Type are required', null, 400);
    }
    
    $score = $data['score'] ?? 0;
    $duration = $data['duration_seconds'] ?? 0;
    $details = isset($data['details']) ? json_encode($data['details']) : null;
    
    $stmt = $conn->prepare("INSERT INTO sessions (patient_id, game_type, score, duration_seconds, details) VALUES (?, ?, ?, ?, ?)");
    if ($stmt->execute([$patientId, $gameType, $score, $duration, $details])) {
        $sessionId = $conn->lastInsertId();
        sendResponse(true, 'Session created', ['id' => $sessionId], 201);
    } else {
        sendResponse(false, 'Failed to create session', null, 500);
    }

} elseif ($method === 'PUT') {
    // Only update specific fields
     $data = getJsonInput();
     $sessionId = $data['id'] ?? null;
     
     if (!$sessionId) {
         sendResponse(false, 'Session ID is required', null, 400);
     }
     
     // Construct update query dynamically based on provided fields
     $fields = [];
     $params = [];
     
     if (isset($data['score'])) { $fields[] = "score = ?"; $params[] = $data['score']; }
     if (isset($data['duration_seconds'])) { $fields[] = "duration_seconds = ?"; $params[] = $data['duration_seconds']; }
     if (isset($data['details'])) { $fields[] = "details = ?"; $params[] = json_encode($data['details']); }
     
     if (empty($fields)) {
         sendResponse(true, 'Nothing to update'); // Or error
     }
     
     $sql = "UPDATE sessions SET " . implode(", ", $fields) . " WHERE id = ?";
     $params[] = $sessionId;
     
     $stmt = $conn->prepare($sql);
     if ($stmt->execute($params)) {
         sendResponse(true, 'Session updated');
     } else {
         sendResponse(false, 'Update failed', null, 500);
     }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
