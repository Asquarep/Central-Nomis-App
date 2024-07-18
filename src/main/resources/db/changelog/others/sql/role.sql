INSERT INTO public.role (id, date_created, date_modified, name, created_by, modified_by, code, archived) VALUES (1, '2024-07-10 12:23:39.169', '2024-07-10 12:23:39.169', 'User', 'ilozue.chukwuemeka', 'ilozue.chukwuemeka', 'user', 0);

SELECT pg_catalog.setval('role_id_seq', (SELECT MAX(id) + 1 FROM public.role), true);