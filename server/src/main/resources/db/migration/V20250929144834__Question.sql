-- 题目表
CREATE TABLE `problem` (
                           id              bigint          auto_increment comment '题目ID',
                           title           varchar(255)    not null comment '题目标题',
                           description     text            not null comment '题目描述',
                           difficulty      tinyint         not null comment '题目难度 0-简单 1-中等 2-困难',
                           judgeConfig text                               null comment '判题配置（json 对象）',
                           tags            varchar(512)    null comment '题目标签，逗号分隔',
                           input_description text          not null comment '输入描述',
                           output_description text         not null comment '输出描述',
                           sample_input    text            null comment '样例输入',
                           sample_output   text            null comment '样例输出',
                           hint            text            null comment '题目提示',
                           created_user_id bigint          not null comment '创建者用户ID',
                           visible         tinyint         default 1 not null comment '是否可见 0-不可见 1-可见',
                           submission_count bigint         default 0 not null comment '提交次数',
                           accepted_count  bigint          default 0 not null comment '通过次数',
                           create_time     datetime        default CURRENT_TIMESTAMP not null comment '创建时间',
                           update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                           is_delete       tinyint         default 0 not null comment '是否删除',
                           PRIMARY KEY (id),
                           KEY idx_difficulty (difficulty),
                           KEY idx_created_user (created_user_id),
                           KEY idx_visible (visible),
                           KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='题目表';

-- 提交记录表
CREATE TABLE `submission` (
                              id              bigint          auto_increment comment 'ID',
                              problem_id      bigint          not null comment '题目ID',
                              user_id         bigint          not null comment '提交用户ID',
                              code            text            not null comment '提交的代码',
                              language        varchar(32)     not null comment '编程语言',
                              status          varchar(64)     not null comment '提交状态',
                              judgeInfo       text            null comment '判题信息（json 对象）',
                              create_time     datetime        default CURRENT_TIMESTAMP not null comment '提交时间',
                              update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                              is_delete       tinyint         default 0 not null comment '是否删除',
                              PRIMARY KEY (id),
                              KEY idx_problem_user (problem_id, user_id),
                              KEY idx_user_time (user_id, create_time),
                              KEY idx_status (status),
                              KEY idx_problem_status (problem_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='提交记录表';

-- 测试样例表
CREATE TABLE `test_case` (
                                  id              bigint          auto_increment comment 'ID',
                                  problem_id      bigint          not null comment '题目ID',
                                  test_input    text            not null comment '测试样例输入',
                                  test_output   text            not null comment '测试样例输出',
                                  create_time     datetime        default CURRENT_TIMESTAMP not null comment '创建时间',
                                  update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                                  is_delete       tinyint         default 0 not null comment '是否删除',
                                  PRIMARY KEY (id),
                                  KEY idx_problem_id (problem_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='测试样例表';