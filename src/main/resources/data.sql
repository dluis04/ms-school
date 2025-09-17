-- INSERT IGNORE test users
INSERT IGNORE INTO users (id, email, password, name, phone, role, created_at, updated_at) VALUES
(1, 'carlos.gomez@school.edu', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Carlos Gomez', '+57 312 345 6789', 'PARENT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'maria.rodriguez@school.edu', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Maria Rodriguez', '+57 300 123 4567', 'PARENT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'admin@school.edu', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Admin User', '+57 300 999 8888', 'ADMIN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- INSERT IGNORE test students
INSERT IGNORE INTO students (id, name, grade, student_group, parent_id, created_at, updated_at) VALUES
(1, 'Mariana Rodriguez', '9th', 'A', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Santiago Gómez', '7th', 'B', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Ana Rodriguez', '11th', 'C', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- INSERT IGNORE test reports
INSERT IGNORE INTO reports (id, term, student_id, created_at, updated_at) VALUES
(1, '2025-Semester-1', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, '2024-Semester-2', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, '2025-Semester-1', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, '2025-Semester-1', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- INSERT IGNORE test subjects for report 1 (current report for Mariana)
INSERT IGNORE INTO subjects (id, name, grade, comment, status, report_id) VALUES
(1, 'Matematicas', 4.2, 'Ha mostrado buen progreso en temas de algebra.', 'EXCITED', 1),
(2, 'Ciencias', 3.8, 'Necesita mejorar en laboratorio.', 'IMPROVING', 1),
(3, 'Historia', 4.5, 'Excelente Participacion en clase.', 'HAPPY', 1),
(4, 'Ingles', 4.0, 'Buen dominio del idioma.', 'EXCITED', 1),
(5, 'Arte', 4.8, 'Muy creativa en sus proyectos.', 'HAPPY', 1);

-- INSERT IGNORE test subjects for report 2 (past report for Mariana)
INSERT IGNORE INTO subjects (id, name, grade, comment, status, report_id) VALUES
(6, 'Matematicas', 3.9, 'Progreso constante.', 'IMPROVING', 2),
(7, 'Ciencias', 4.1, 'Buen trabajo en experimentos.', 'EXCITED', 2),
(8, 'Historia', 4.3, 'Participacion activa.', 'HAPPY', 2),
(9, 'Ingles', 3.7, 'Necesita practicar mas.', 'CONCERNED', 2),
(10, 'Arte', 4.2, 'Creatividad destacada.', 'HAPPY', 2);

-- INSERT IGNORE test subjects for report 3 (current report for Santiago)
INSERT IGNORE INTO subjects (id, name, grade, comment, status, report_id) VALUES
(11, 'Matematicas', 3.5, 'Necesita apoyo adicional.', 'CONCERNED', 3),
(12, 'Ciencias', 4.0, 'Interes en experimentos.', 'EXCITED', 3),
(13, 'Historia', 3.8, 'Participacion regular.', 'IMPROVING', 3),
(14, 'Ingles', 4.2, 'Buen progreso.', 'EXCITED', 3),
(15, 'Arte', 3.9, 'Esfuerzo notable.', 'IMPROVING', 3);

-- INSERT IGNORE test subjects for report 4 (current report for Ana)
INSERT IGNORE INTO subjects (id, name, grade, comment, status, report_id) VALUES
(16, 'Matematicas', 4.7, 'Excelente rendimiento.', 'HAPPY', 4),
(17, 'Ciencias', 4.8, 'Lider en proyectos.', 'EXCITED', 4),
(18, 'Historia', 4.6, 'Analisis profundo.', 'HAPPY', 4),
(19, 'Ingles', 4.9, 'Dominio avanzado.', 'EXCITED', 4),
(20, 'Arte', 4.5, 'Expresion artistica unica.', 'HAPPY', 4);

-- INSERT IGNORE test messages
INSERT IGNORE INTO messages (id, subject, content, recipient_id, read_message, created_at, updated_at) VALUES
(1, 'Reunion de Padres', 'La proxima reunion de padres sera el viernes a las 7:00 AM en el salon de actos.', 1, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Actividad Extraescolar', 'Se ha programado una excursion al museo de ciencias para el proximo mes.', 1, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Informe de Progreso', 'Su hijo/a ha mostrado excelente progreso en Matematicas este semestre.', 1, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Evento Deportivo', 'El torneo intercolegial de futbol se realizara el proximo sabado.', 2, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'Actualizacion Academica', 'Se han actualizado las calificaciones del segundo bimestre.', 2, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP); 