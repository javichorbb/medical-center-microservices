-- ============================================================================
-- ATENCIONES MÉDICAS DE PRUEBA (Historias 1 y 2)
-- ============================================================================

INSERT INTO atencion_medica (id_atencion, id_cita, id_historia, id_medico, fecha, hora, diagnostico, tratamiento) VALUES (1, 1, 1, 1, '2026-11-20', '08:45:00', 'Faringitis aguda', 'Reposo e hidratación por 5 días');
INSERT INTO atencion_medica (id_atencion, id_cita, id_historia, id_medico, fecha, hora, diagnostico, tratamiento) VALUES (2, 2, 2, 8, '2026-11-21', '15:25:00', 'Hipertensión arterial leve', 'Dieta hiposódica y control en 15 días');

INSERT INTO detalle_receta (id_atencion, id_medicamento, dosis, cantidad) VALUES (1, 1, '1 cápsula cada 8 horas por 7 días', 21);
INSERT INTO detalle_receta (id_atencion, id_medicamento, dosis, cantidad) VALUES (2, 8, '1 tableta cada 12 horas por 5 días', 10);

INSERT INTO detalle_analisis (id_atencion, id_analisis, indicacion) VALUES (1, 1, 'En ayunas por 8 horas');
INSERT INTO detalle_analisis (id_atencion, id_analisis, indicacion) VALUES (2, 8, 'En reposo');
