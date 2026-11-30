-- research_data.sql
-- Sample data for the ResTrack Research Management Database.
-- All staff and contact details are fictional demonstration records.
-- Matches the 23-table structure in research_create.sql.
-- Intended for a fresh database initialized by Docker Compose.
-- Run only after the 23-table schema has been created.

BEGIN;

-- 1. PUBLICATION TYPES
INSERT INTO publication_types (publication_type_id, type_name, description) VALUES
(1, 'Journal Article', 'Research article published in an academic journal.'),
(2, 'Conference Paper', 'Paper presented at an academic conference.'),
(3, 'Book Chapter', 'Chapter published in an edited academic book.');

-- 2. FACULTIES
INSERT INTO faculties (faculty_id, faculty_code, faculty_name) VALUES
(1, 'FICT', 'Faculty of Information and Computing Technology'),
(2, 'FEM', 'Faculty of Economics and Muamalat'),
(3, 'FSS', 'Faculty of Applied Sciences');

-- 3. DEPARTMENTS
INSERT INTO departments (department_id, faculty_id, department_code, department_name) VALUES
(1, 1, 'CS', 'Department of Computer Science'),
(2, 1, 'IT', 'Department of Information Technology'),
(3, 2, 'MGT', 'Department of Management');

-- 4. POSITIONS
INSERT INTO positions (position_id, position_name) VALUES
(1, 'Lecturer'),
(2, 'Senior Lecturer'),
(3, 'Associate Professor');

-- 5. STAFF
INSERT INTO staff (staff_id, staff_no, staff_name, email, phone_no, department_id, position_id) VALUES
(1, 9001, 'DEMO RESEARCHER 01', 'demo.researcher01@example.test', NULL, 1, 2),
(2, 9002, 'DEMO RESEARCHER 02', 'demo.researcher02@example.test', NULL, 2, 1),
(3, 9003, 'DEMO RESEARCHER 03', 'demo.researcher03@example.test', NULL, 1, 3),
(4, 9004, 'DEMO RESEARCHER 04', 'demo.researcher04@example.test', NULL, 2, 2),
(5, 9005, 'DEMO RESEARCHER 05', 'demo.researcher05@example.test', NULL, 1, 1),
(6, 9006, 'DEMO RESEARCHER 06', 'demo.researcher06@example.test', NULL, 2, 2),
(7, 9007, 'DEMO RESEARCHER 07', 'demo.researcher07@example.test', NULL, 1, 1),
(8, 9008, 'DEMO RESEARCHER 08', 'demo.researcher08@example.test', NULL, 2, 3),
(9, 9009, 'DEMO RESEARCHER 09', 'demo.researcher09@example.test', NULL, 3, 2),
(10, 9010, 'DEMO RESEARCHER 10', 'demo.researcher10@example.test', NULL, 1, 1);

-- 6. RESEARCH STATUSES
INSERT INTO research_statuses (status_id, status_name, description) VALUES
(1, 'Completed - KPI Achieved', 'Research project completed and KPI achieved.'),
(2, 'In Progress', 'Research project is currently ongoing.'),
(3, 'On Hold', 'Research project is temporarily on hold.');

-- 7. GRANT TYPES
INSERT INTO grant_types (grant_type_id, grant_type_name, description) VALUES
(1, 'Fakulti', 'Funding provided by the faculty.'),
(2, 'Universiti <= RM 10,000', 'University funding up to RM 10,000.'),
(3, 'Universiti > RM 10,000', 'University funding above RM 10,000.'),
(4, 'INTENSIFICATION OF RESEARCH IN PRIORITY AREAS', 'Funding for research in priority areas.'),
(5, 'AGENSI LUAR (DALAM NEGARA) SWASTA', 'Funding from private domestic external agencies.');

-- 8. RESEARCH CATEGORIES
INSERT INTO research_categories (category_id, category_name, description) VALUES
(1, 'Artificial Intelligence', 'Research involving AI methods and applications.'),
(2, 'Information Systems', 'Research involving information systems and applications.'),
(3, 'Cybersecurity', 'Research involving information and system security.');

-- 9. RESEARCH AREAS
INSERT INTO research_areas (research_area_id, research_area_name, description) VALUES
(1, 'Machine Learning', 'Algorithms that learn patterns from data.'),
(2, 'Internet of Things', 'Connected devices and sensor-based systems.'),
(3, 'Software Engineering', 'Methods and tools for software development.');

-- 10. PROJECT ROLES
INSERT INTO project_roles (role_id, role_name, description) VALUES
(1, 'Project Leader', 'Leads and coordinates the research project.'),
(2, 'Research Member', 'Contributes to research activities.'),
(3, 'Research Assistant', 'Assists with research tasks and data collection.');

-- 11. MILESTONE STATUSES
INSERT INTO milestone_statuses (milestone_status_id, status_name, description) VALUES
(1, 'Completed', 'Milestone has been completed.'),
(2, 'In Progress', 'Milestone work is ongoing.'),
(3, 'Pending', 'Milestone has not started.');

-- 12. DELIVERABLE TYPES
INSERT INTO deliverable_types (deliverable_type_id, type_name, description) VALUES
(1, 'Technical Report', 'A report describing technical work and findings.'),
(2, 'Software Prototype', 'A working software prototype.'),
(3, 'Research Publication', 'A publication produced by the project.');

-- 13. FUNDING AGENCIES
INSERT INTO funding_agencies (agency_id, agency_name, agency_type, country, contact_email) VALUES
(1, 'University Research Fund', 'University', 'Malaysia', 'researchfund@example.test'),
(2, 'National Research Agency', 'Government', 'Malaysia', 'contact@nra.example.test'),
(3, 'Private Industry Partner', 'Private', 'Malaysia', 'research@industry.example.test');

-- 14. RESEARCH PROJECTS
INSERT INTO research_projects
(research_id, so_code, research_title, grant_type_id, status_id, start_date, expected_date, end_date, research_detail)
VALUES
(1, '14501', 'ARTIFICIAL INTELLIGENCE-BASED STUDENT PERFORMANCE PREDICTION SYSTEM', 1, 1, '2022-01-01', '2022-12-31', '2022-12-15', NULL),
(2, '14502', 'DEVELOPMENT OF MOBILE APPLICATION FOR UNIVERSITY STUDENT ATTENDANCE MANAGEMENT', 2, 1, '2022-03-01', '2023-02-28', '2023-02-20', NULL),
(3, '14503', 'MACHINE LEARNING APPROACH FOR EARLY DETECTION OF CYBERSECURITY THREATS', 3, 1, '2022-06-01', '2024-05-31', '2024-05-15', NULL),
(4, '14504', 'SMART AGRICULTURE MONITORING SYSTEM USING INTERNET OF THINGS TECHNOLOGY', 4, 1, '2023-01-01', '2024-12-31', '2024-11-30', NULL),
(5, '14505', 'BLOCKCHAIN-BASED DIGITAL CERTIFICATE VERIFICATION SYSTEM FOR HIGHER EDUCATION', 5, 1, '2023-04-01', '2024-03-31', '2024-03-20', NULL),
(6, '14506', 'USER EXPERIENCE EVALUATION OF ONLINE LEARNING PLATFORMS AMONG UNIVERSITY STUDENTS', 1, 1, '2023-07-01', '2024-06-30', '2024-06-15', NULL),
(7, '14507', 'SENTIMENT ANALYSIS OF SOCIAL MEDIA CONTENT USING NATURAL LANGUAGE PROCESSING', 2, 1, '2024-01-01', '2024-12-31', '2024-12-20', NULL),
(8, '14508', 'CLOUD-BASED MICROSERVICES ARCHITECTURE FOR UNIVERSITY INFORMATION SYSTEMS', 3, 2, '2024-03-01', '2026-02-28', NULL, NULL),
(9, '14509', 'DEVELOPMENT OF AN INTELLIGENT FINANCIAL MANAGEMENT SYSTEM FOR SMALL ENTERPRISES', 5, 2, '2025-06-01', '2027-05-31', NULL, NULL),
(10, '14510', 'GENERATIVE ARTIFICIAL INTELLIGENCE FOR AUTOMATED SOFTWARE TESTING AND QUALITY ASSURANCE', 4, 2, '2026-01-01', '2027-12-31', NULL, NULL);

-- 15. PROJECT MEMBERS
INSERT INTO project_members (research_id, staff_id, role_id, date_joined, date_left) VALUES
(1, 1, 1, '2022-01-01', NULL), (2, 2, 1, '2022-03-01', NULL),
(3, 3, 1, '2022-06-01', NULL), (4, 4, 1, '2023-01-01', NULL),
(5, 5, 1, '2023-04-01', NULL), (6, 6, 1, '2023-07-01', NULL),
(7, 7, 1, '2024-01-01', NULL), (8, 8, 1, '2024-03-01', NULL),
(9, 9, 1, '2025-06-01', NULL), (10, 10, 1, '2026-01-01', NULL),
(1, 2, 2, '2022-01-15', NULL), (2, 3, 2, '2022-03-15', NULL),
(3, 4, 2, '2022-06-15', NULL);

-- 16. PROJECT CATEGORIES
INSERT INTO project_categories (research_id, category_id) VALUES
(1, 1), (2, 2), (3, 3), (4, 1), (5, 2),
(6, 2), (7, 1), (8, 2), (9, 2), (10, 1);

-- 17. PROJECT RESEARCH AREAS
INSERT INTO project_research_areas (research_id, research_area_id) VALUES
(1, 1), (2, 3), (3, 1), (4, 2), (5, 3),
(6, 3), (7, 1), (8, 3), (9, 3), (10, 1);

-- 18. PROJECT FUNDING
INSERT INTO project_funding
(project_funding_id, research_id, agency_id, funding_amount, approval_date, funding_start_date, funding_end_date)
VALUES
(1, 1, 1, 8000.00, '2022-01-01', '2022-01-01', '2022-12-31'),
(2, 2, 1, 9500.00, '2022-03-01', '2022-03-01', '2023-02-28'),
(3, 3, 2, 25000.00, '2022-06-01', '2022-06-01', '2024-05-31'),
(4, 4, 2, 40000.00, '2023-01-01', '2023-01-01', '2024-12-31'),
(5, 5, 3, 30000.00, '2023-04-01', '2023-04-01', '2024-03-31');

-- 19. PROJECT MILESTONES
INSERT INTO project_milestones
(milestone_id, research_id, milestone_name, description, due_date, completion_date, milestone_status_id)
VALUES
(1, 1, 'Requirement Analysis', 'Identify project requirements.', '2022-03-31', '2022-03-20', 1),
(2, 1, 'System Development', 'Develop the prediction system.', '2022-09-30', '2022-09-25', 1),
(3, 8, 'Architecture Design', 'Design the microservices architecture.', '2025-03-31', NULL, 2);

-- 20. PROJECT DELIVERABLES
INSERT INTO project_deliverables
(deliverable_id, research_id, deliverable_type_id, deliverable_title, description, due_date, submission_date, file_location)
VALUES
(1, 1, 1, 'Final Research Report', 'Final report for the completed project.', '2022-12-31', '2022-12-15', NULL),
(2, 2, 2, 'Attendance Application Prototype', 'Prototype of the student attendance application.', '2023-02-28', '2023-02-20', NULL),
(3, 8, 2, 'Microservices Prototype', 'Prototype for the university information system.', '2026-02-28', NULL, NULL);

-- 21. ETHICS APPROVALS
INSERT INTO ethics_approvals
(ethics_approval_id, research_id, approval_reference, submission_date, approval_date, expiry_date, approval_status, remarks)
VALUES
(1, 1, 'ETH-2022-001', '2022-01-05', '2022-01-20', '2023-01-20', 'Approved', 'Approval granted.'),
(2, 6, 'ETH-2023-006', '2023-07-05', '2023-07-20', '2024-07-20', 'Approved', 'Approval granted.'),
(3, 9, 'ETH-2025-009', '2025-06-10', NULL, NULL, 'Pending', 'Awaiting review.');

-- 22. PUBLICATIONS
INSERT INTO publications
(publication_id, publication_type_id, title, publication_date, publisher, doi)
VALUES
(1, 1, 'Artificial Intelligence for Student Performance Prediction', '2022-11-15', 'Journal of Computing Research', '10.1000/example.001'),
(2, 2, 'Machine Learning for Cybersecurity Threat Detection', '2024-04-10', 'International Computing Conference', '10.1000/example.002'),
(3, 3, 'Internet of Things Applications in Smart Agriculture', '2024-10-01', 'Advances in Applied Technology', '10.1000/example.003');

-- 23. PROJECT PUBLICATIONS
INSERT INTO project_publications (research_id, publication_id) VALUES
(1, 1), (3, 2), (4, 3);

-- Reset identity sequences so future generated IDs continue after the inserted sample IDs.
SELECT setval(pg_get_serial_sequence('publication_types', 'publication_type_id'), (SELECT MAX(publication_type_id) FROM publication_types));
SELECT setval(pg_get_serial_sequence('faculties', 'faculty_id'), (SELECT MAX(faculty_id) FROM faculties));
SELECT setval(pg_get_serial_sequence('departments', 'department_id'), (SELECT MAX(department_id) FROM departments));
SELECT setval(pg_get_serial_sequence('positions', 'position_id'), (SELECT MAX(position_id) FROM positions));
SELECT setval(pg_get_serial_sequence('staff', 'staff_id'), (SELECT MAX(staff_id) FROM staff));
SELECT setval(pg_get_serial_sequence('research_statuses', 'status_id'), (SELECT MAX(status_id) FROM research_statuses));
SELECT setval(pg_get_serial_sequence('grant_types', 'grant_type_id'), (SELECT MAX(grant_type_id) FROM grant_types));
SELECT setval(pg_get_serial_sequence('research_categories', 'category_id'), (SELECT MAX(category_id) FROM research_categories));
SELECT setval(pg_get_serial_sequence('research_areas', 'research_area_id'), (SELECT MAX(research_area_id) FROM research_areas));
SELECT setval(pg_get_serial_sequence('project_roles', 'role_id'), (SELECT MAX(role_id) FROM project_roles));
SELECT setval(pg_get_serial_sequence('milestone_statuses', 'milestone_status_id'), (SELECT MAX(milestone_status_id) FROM milestone_statuses));
SELECT setval(pg_get_serial_sequence('deliverable_types', 'deliverable_type_id'), (SELECT MAX(deliverable_type_id) FROM deliverable_types));
SELECT setval(pg_get_serial_sequence('funding_agencies', 'agency_id'), (SELECT MAX(agency_id) FROM funding_agencies));
SELECT setval(pg_get_serial_sequence('research_projects', 'research_id'), (SELECT MAX(research_id) FROM research_projects));
SELECT setval(pg_get_serial_sequence('project_funding', 'project_funding_id'), (SELECT MAX(project_funding_id) FROM project_funding));
SELECT setval(pg_get_serial_sequence('project_milestones', 'milestone_id'), (SELECT MAX(milestone_id) FROM project_milestones));
SELECT setval(pg_get_serial_sequence('project_deliverables', 'deliverable_id'), (SELECT MAX(deliverable_id) FROM project_deliverables));
SELECT setval(pg_get_serial_sequence('ethics_approvals', 'ethics_approval_id'), (SELECT MAX(ethics_approval_id) FROM ethics_approvals));
SELECT setval(pg_get_serial_sequence('publications', 'publication_id'), (SELECT MAX(publication_id) FROM publications));

COMMIT;

-- Verification: count the rows in all 23 tables.
SELECT 'publication_types' AS table_name, COUNT(*) AS total_rows FROM publication_types
UNION ALL SELECT 'faculties', COUNT(*) FROM faculties
UNION ALL SELECT 'departments', COUNT(*) FROM departments
UNION ALL SELECT 'positions', COUNT(*) FROM positions
UNION ALL SELECT 'staff', COUNT(*) FROM staff
UNION ALL SELECT 'research_statuses', COUNT(*) FROM research_statuses
UNION ALL SELECT 'grant_types', COUNT(*) FROM grant_types
UNION ALL SELECT 'research_categories', COUNT(*) FROM research_categories
UNION ALL SELECT 'research_areas', COUNT(*) FROM research_areas
UNION ALL SELECT 'project_roles', COUNT(*) FROM project_roles
UNION ALL SELECT 'milestone_statuses', COUNT(*) FROM milestone_statuses
UNION ALL SELECT 'deliverable_types', COUNT(*) FROM deliverable_types
UNION ALL SELECT 'funding_agencies', COUNT(*) FROM funding_agencies
UNION ALL SELECT 'research_projects', COUNT(*) FROM research_projects
UNION ALL SELECT 'project_members', COUNT(*) FROM project_members
UNION ALL SELECT 'project_categories', COUNT(*) FROM project_categories
UNION ALL SELECT 'project_research_areas', COUNT(*) FROM project_research_areas
UNION ALL SELECT 'project_funding', COUNT(*) FROM project_funding
UNION ALL SELECT 'project_milestones', COUNT(*) FROM project_milestones
UNION ALL SELECT 'project_deliverables', COUNT(*) FROM project_deliverables
UNION ALL SELECT 'ethics_approvals', COUNT(*) FROM ethics_approvals
UNION ALL SELECT 'publications', COUNT(*) FROM publications
UNION ALL SELECT 'project_publications', COUNT(*) FROM project_publications
ORDER BY table_name;
