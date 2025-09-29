CREATE DATABASE `online_judge` DEFAULT CHARSET=utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 插入角色数据
INSERT INTO `role` (id, name, code, create_time, update_time)
VALUES
    (326867823680696320, '管理员', 'ROLE_ADMIN', '2025-09-20 12:37:02', '2025-09-20 12:37:02'),
    (326867823772971008, '普通用户', 'ROLE_USER', '2025-09-20 12:37:02', '2025-09-20 12:37:02'),
    (326867823772971009, '超级管理员', 'ROLE_SUPER_ADMIN', '2025-09-20 12:37:02', '2025-09-20 12:37:02');

-- 插入用户数据
INSERT INTO `user` (id, account, password, name, gender, profile, email, create_time, update_time, is_delete)
VALUES
    (327240176267829248, 'superAdmin', '64164d3d97644af45780a0e70d5d4396', '用户_superAdmin', 0, NULL, NULL, '2025-09-21 13:16:37', '2025-09-21 14:17:23', 0),
    (327240244454629376, 'testUser', '755d614d9f64d8e05c0fd520ecfc7b04', '用户_testUser', 0, NULL, NULL, '2025-09-21 13:16:54', '2025-09-21 14:17:23', 0);

-- 插入用户角色关联数据
INSERT INTO `user_role` (id, user_id, role_id, create_time, update_time, is_delete)
VALUES
    (327240176301383680, 327240176267829248, 326867823772971009, '2025-09-21 13:16:37', '2025-09-21 13:39:24', 0),
    (327240244475600896, 327240244454629376, 326867823772971008, '2025-09-21 13:16:54', '2025-09-21 13:16:54', 0);

-- 插入用户统计数据
INSERT INTO `user_statistics` (id, user_id, solved, submit, create_time, update_time, is_delete)
VALUES
    (327240176280412160, 327240176267829248, 0, 0, '2025-09-21 13:16:37', '2025-09-21 13:16:37', 0),
    (327240244463017984, 327240244454629376, 0, 0, '2025-09-21 13:16:54', '2025-09-21 13:16:54', 0);