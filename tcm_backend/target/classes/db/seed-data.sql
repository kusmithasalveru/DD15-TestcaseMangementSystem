-- Reset and seed TCM database: exactly 5 users, 5 test cases, 5 executions
-- Run this in MySQL Workbench against the tcm database
-- Password for all users: password123

SET FOREIGN_KEY_CHECKS = 0;

DELETE FROM executions;
DELETE FROM bdd_execution_results;
DELETE FROM password_reset_tokens;
DELETE FROM test_cases;
DELETE FROM users;

SET FOREIGN_KEY_CHECKS = 1;

-- Reset auto-increment
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE test_cases AUTO_INCREMENT = 1;
ALTER TABLE executions AUTO_INCREMENT = 1;
ALTER TABLE bdd_execution_results AUTO_INCREMENT = 1;

-- 5 users: kusmitha, teja, surya, varhsini, ramya (password: password123)
INSERT INTO users (username, email, password, role, created_at) VALUES
('kusmitha', 'kusmitha@tcm.io', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'TESTER', NOW()),
('teja', 'teja@tcm.io', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'TESTER', NOW()),
('surya', 'surya@tcm.io', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'ADMIN', NOW()),
('varhsini', 'varhsini@tcm.io', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'TESTER', NOW()),
('ramya', 'ramya@tcm.io', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'TESTER', NOW());

-- 5 test cases (scenarios from the app)
INSERT INTO test_cases (title, module, preconditions, steps, expected_result, priority, status, created_at, updated_at) VALUES
('User Login with valid credentials', 'Authentication', 'User is registered', '1. Enter username\n2. Enter password\n3. Click Login', 'User is logged in successfully', 'HIGH', 'PASSED', NOW(), NOW()),
('Password reset flow', 'Authentication', 'User has email configured', '1. Click Forgot Password\n2. Enter email\n3. Click reset link\n4. Set new password', 'Password is reset successfully', 'HIGH', 'PASSED', NOW(), NOW()),
('Create new test case', 'Test Management', 'User is logged in', '1. Click Create Test Case\n2. Fill title, module, steps\n3. Submit form', 'Test case is created and visible in list', 'MEDIUM', 'PENDING', NOW(), NOW()),
('Export test report to PDF', 'Reports', 'Executions exist', '1. Go to Reports\n2. Click Export PDF\n3. Select date range', 'PDF report is downloaded', 'LOW', 'FAILED', NOW(), NOW()),
('Filter test cases by module', 'Test Management', 'Test cases exist', '1. Go to Manage Test Cases\n2. Select module from filter\n3. Apply filter', 'Only test cases of selected module are shown', 'MEDIUM', 'PASSED', NOW(), NOW());

-- 5 executions (one per test case, each by a different user)
INSERT INTO executions (test_case_id, execution_status, executed_by, execution_date, notes) VALUES
(1, 'PASSED', 'kusmitha', NOW() - INTERVAL 1 DAY, NULL),
(2, 'PASSED', 'teja', NOW() - INTERVAL 2 DAY, NULL),
(3, 'PENDING', 'surya', NOW(), NULL),
(4, 'FAILED', 'varhsini', NOW() - INTERVAL 1 DAY, NULL),
(5, 'PASSED', 'ramya', NOW() - INTERVAL 3 DAY, NULL);

-- 5 BDD execution results (sample)
INSERT INTO bdd_execution_results (scenario_name, status, execution_time_ms, executed_at, run_id, error_message) VALUES
('Create new test case with valid details', 'PASSED', 450, NOW(), UUID(), NULL),
('Successful login with valid credentials', 'PASSED', 320, NOW(), UUID(), NULL),
('Get all test cases', 'PASSED', 180, NOW(), UUID(), NULL),
('Run executions for test cases', 'PASSED', 1200, NOW(), UUID(), NULL),
('Get report summary', 'PASSED', 280, NOW(), UUID(), NULL);
