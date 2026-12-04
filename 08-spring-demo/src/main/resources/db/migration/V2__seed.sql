INSERT INTO contact_group (id, name) VALUES (1, 'Famille');
INSERT INTO contact_group (id, name) VALUES (2, 'Travail');

INSERT INTO contact (id, lastname, firstname, email, tel, group_id) VALUES (1, 'Martin', 'Léa', 'lea.martin@example.com', '0601020304', 1);
INSERT INTO contact (id, lastname, firstname, email, tel, group_id) VALUES (2, 'Durand', 'Karim', 'karim.durand@example.com', '0611223344', 2);
INSERT INTO contact (id, lastname, firstname, email, tel, group_id) VALUES (3, 'Petit', 'Sophie', 'sophie.petit@example.com', NULL, 2);

INSERT INTO address (street, city, zip_code, contact_id) VALUES ('12 rue des Lilas', 'Toulouse', '31000', 1);
INSERT INTO address (street, city, zip_code, contact_id) VALUES ('3 allée Jean Jaurès', 'Toulouse', '31000', 2);
INSERT INTO address (street, city, zip_code, contact_id) VALUES ('8 quai de la Fosse', 'Nantes', '44000', 2);

-- explicit ids were inserted: move the identity sequences past them
ALTER TABLE contact_group ALTER COLUMN id RESTART WITH 3;
ALTER TABLE contact ALTER COLUMN id RESTART WITH 4;
