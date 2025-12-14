INSERT INTO organization (id, name, type, active) VALUES (1, 'Acme Corp', 'COMPANY', true);
INSERT INTO department (id, name, floor_number, organization_id) VALUES (1, 'IT', 3, 1);

INSERT INTO permission (id, code, level) VALUES (1, 'READ', 'LOW'), (2, 'WRITE', 'MEDIUM'), (3, 'ADMIN', 'HIGH');

INSERT INTO users (id, first_name, last_name, age, email, active, registered_at, role, organization_id)
VALUES (1, 'John', 'Doe', 30, 'john.doe@example.com', true, NOW(), 'USER', 1);
INSERT INTO users_permissions (user_id, permission_id) VALUES (1,1), (1,2);

