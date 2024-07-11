INSERT INTO public.role (id, date_created, date_modified, name, created_by, modified_by, uid, archived) VALUES (1, '2024-07-10 12:23:39.169', '2024-07-10 12:23:39.169', 'User', 'ilozue.chukwuemeka', 'ilozue.chukwuemeka', 'b723afa1-05cd-4ca8-ba34-a3d3fffbdf33', 0);

SELECT pg_catalog.setval('role_id_seq', (SELECT MAX(id) FROM public.role), false);