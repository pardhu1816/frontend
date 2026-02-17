<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$patientId = $_GET['patient_id'] ?? null;

if ($method === 'GET') {
    if (!$patientId) {
        sendResponse(false, 'Patient ID is required', null, 400);
    }
    
    $stmt = $conn->prepare("SELECT * FROM therapy_plans WHERE patient_id = ? ORDER BY created_at DESC");
    $stmt->execute([$patientId]);
    $plans = $stmt->fetchAll(PDO::FETCH_ASSOC);
    
    sendResponse(true, 'Plans retrieved', $plans);

} elseif ($method === 'POST') {
    $data = getJsonInput();
    
    $patientId = $data['patient_id'] ?? null;
    $doctorId = $data['doctor_id'] ?? null;
    $title = $data['title'] ?? null;
    
    if (!$patientId || !$doctorId || !$title) {
        sendResponse(false, 'Patient ID, Doctor ID, and Title are required', null, 400);
    }
    
    $description = $data['description'] ?? '';
    $startDate = $data['start_date'] ?? null;
    $endDate = $data['end_date'] ?? null;
    
    $stmt = $conn->prepare("INSERT INTO therapy_plans (patient_id, doctor_id, title, description, start_date, end_date) VALUES (?, ?, ?, ?, ?, ?)");
    if ($stmt->execute([$patientId, $doctorId, $title, $description, $startDate, $endDate])) {
        sendResponse(true, 'Therapy plan created', ['id' => $conn->lastInsertId()], 201);
    } else {
        sendResponse(false, 'Failed to create plan', null, 500);
    }

} elseif ($method === 'PUT') {
    $data = getJsonInput();
    $planId = $data['id'] ?? null;
    
    if (!$planId) {
        sendResponse(false, 'Plan ID is required', null, 400);
    }
    
    // Simple update logic, extend as needed
    $status = $data['status'] ?? null;
    if ($status) {
        $stmt = $conn->prepare("UPDATE therapy_plans SET status = ? WHERE id = ?");
        $stmt->execute([$status, $planId]);
        sendResponse(true, 'Plan updated');
    } else {
        sendResponse(false, 'No valid fields to update', null, 400);
    }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
