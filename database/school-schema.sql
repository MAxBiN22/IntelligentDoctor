-- Structure only. No accounts, patient records, tokens or seed rows are included.

CREATE TABLE `chat_message` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `is_system` tinyint(1) DEFAULT NULL,
  `message` text,
  `from_name` varchar(255) DEFAULT NULL,
  `from_id` varchar(50) DEFAULT NULL,
  `to_id` varchar(50) DEFAULT NULL,
  `to_name` varchar(255) DEFAULT NULL,
  `send_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `forum_post` (
  `post_id` int(20) NOT NULL AUTO_INCREMENT ,
  `post_user_id` varchar(200) NOT NULL ,
  `post_title` varchar(100) NOT NULL ,
  `post_content` text ,
  `post_likes_number` int(20) DEFAULT '0' ,
  `post_collect_number` int(20) DEFAULT '0' ,
  `post_is_image` tinyint(1) NOT NULL DEFAULT '0' ,
  `post_image_number` int(10) DEFAULT NULL ,
  `post_create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ,
  `post_update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP ,
  `post_isdelete` tinyint(1) NOT NULL DEFAULT '0' ,
  PRIMARY KEY (`post_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `gen_table` (
  `table_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `table_name` varchar(200) DEFAULT '' ,
  `table_comment` varchar(500) DEFAULT '' ,
  `sub_table_name` varchar(64) DEFAULT NULL ,
  `sub_table_fk_name` varchar(64) DEFAULT NULL ,
  `class_name` varchar(100) DEFAULT '' ,
  `tpl_category` varchar(200) DEFAULT 'crud' ,
  `tpl_web_type` varchar(30) DEFAULT '' ,
  `package_name` varchar(100) DEFAULT NULL ,
  `module_name` varchar(30) DEFAULT NULL ,
  `business_name` varchar(30) DEFAULT NULL ,
  `function_name` varchar(50) DEFAULT NULL ,
  `function_author` varchar(50) DEFAULT NULL ,
  `gen_type` char(1) DEFAULT '0' ,
  `gen_path` varchar(200) DEFAULT '/' ,
  `options` varchar(1000) DEFAULT NULL ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`table_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `gen_table_column` (
  `column_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `table_id` bigint(20) DEFAULT NULL ,
  `column_name` varchar(200) DEFAULT NULL ,
  `column_comment` varchar(500) DEFAULT NULL ,
  `column_type` varchar(100) DEFAULT NULL ,
  `java_type` varchar(500) DEFAULT NULL ,
  `java_field` varchar(200) DEFAULT NULL ,
  `is_pk` char(1) DEFAULT NULL ,
  `is_increment` char(1) DEFAULT NULL ,
  `is_required` char(1) DEFAULT NULL ,
  `is_insert` char(1) DEFAULT NULL ,
  `is_edit` char(1) DEFAULT NULL ,
  `is_list` char(1) DEFAULT NULL ,
  `is_query` char(1) DEFAULT NULL ,
  `query_type` varchar(200) DEFAULT 'EQ' ,
  `html_type` varchar(200) DEFAULT NULL ,
  `dict_type` varchar(200) DEFAULT '' ,
  `sort` int(11) DEFAULT NULL ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  PRIMARY KEY (`column_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `healthpopularization` (
  `id` int(20) NOT NULL AUTO_INCREMENT,
  `activityPoster` varchar(200) NOT NULL,
  `activityTitle` varchar(50) NOT NULL,
  `content` text NOT NULL,
  `createDate` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updateDate` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `isShow` tinyint(1) NOT NULL DEFAULT '0' ,
  `type` int(10) DEFAULT '1' ,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `management_admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(20) NOT NULL,
  `password` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `personaldata` (
  `id` int(20) NOT NULL AUTO_INCREMENT,
  `userid` varchar(50) NOT NULL,
  `name` varchar(20) DEFAULT NULL,
  `age` int(5) DEFAULT NULL,
  `gender` int(1) DEFAULT NULL,
  `birthdate` date DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `post_comment` (
  `comment_id` int(20) NOT NULL AUTO_INCREMENT,
  `post_id` int(20) NOT NULL,
  `user_id` varchar(200) NOT NULL,
  `comment_content` text NOT NULL,
  `comment_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`comment_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `post_image` (
  `image_id` int(20) NOT NULL AUTO_INCREMENT ,
  `image_url` varchar(200) NOT NULL ,
  `post_id` int(20) NOT NULL ,
  `image_create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ,
  PRIMARY KEY (`image_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `post_like` (
  `like_id` int(20) NOT NULL AUTO_INCREMENT,
  `post_id` int(20) NOT NULL,
  `user_id` varchar(200) NOT NULL,
  `like_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`like_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `product` (
  `ProductID` int(11) NOT NULL AUTO_INCREMENT,
  `ProductName` varchar(255) NOT NULL,
  `TypeID` int(11) NOT NULL,
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `UpdateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `Picture` varchar(200) NOT NULL,
  `intro` varchar(200) DEFAULT NULL ,
  `Stock` int(10) DEFAULT NULL,
  `price` float NOT NULL,
  PRIMARY KEY (`ProductID`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `producttype` (
  `TypeID` int(11) NOT NULL AUTO_INCREMENT,
  `TypeName` varchar(255) NOT NULL,
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `UpdateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`TypeID`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `qrtz_blob_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `blob_data` blob ,
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_calendars` (
  `sched_name` varchar(120) NOT NULL ,
  `calendar_name` varchar(200) NOT NULL ,
  `calendar` blob NOT NULL ,
  PRIMARY KEY (`sched_name`,`calendar_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_cron_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `cron_expression` varchar(200) NOT NULL ,
  `time_zone_id` varchar(80) DEFAULT NULL ,
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_fired_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `entry_id` varchar(95) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `instance_name` varchar(200) NOT NULL ,
  `fired_time` bigint(13) NOT NULL ,
  `sched_time` bigint(13) NOT NULL ,
  `priority` int(11) NOT NULL ,
  `state` varchar(16) NOT NULL ,
  `job_name` varchar(200) DEFAULT NULL ,
  `job_group` varchar(200) DEFAULT NULL ,
  `is_nonconcurrent` varchar(1) DEFAULT NULL ,
  `requests_recovery` varchar(1) DEFAULT NULL ,
  PRIMARY KEY (`sched_name`,`entry_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_job_details` (
  `sched_name` varchar(120) NOT NULL ,
  `job_name` varchar(200) NOT NULL ,
  `job_group` varchar(200) NOT NULL ,
  `description` varchar(250) DEFAULT NULL ,
  `job_class_name` varchar(250) NOT NULL ,
  `is_durable` varchar(1) NOT NULL ,
  `is_nonconcurrent` varchar(1) NOT NULL ,
  `is_update_data` varchar(1) NOT NULL ,
  `requests_recovery` varchar(1) NOT NULL ,
  `job_data` blob ,
  PRIMARY KEY (`sched_name`,`job_name`,`job_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_locks` (
  `sched_name` varchar(120) NOT NULL ,
  `lock_name` varchar(40) NOT NULL ,
  PRIMARY KEY (`sched_name`,`lock_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_paused_trigger_grps` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  PRIMARY KEY (`sched_name`,`trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_scheduler_state` (
  `sched_name` varchar(120) NOT NULL ,
  `instance_name` varchar(200) NOT NULL ,
  `last_checkin_time` bigint(13) NOT NULL ,
  `checkin_interval` bigint(13) NOT NULL ,
  PRIMARY KEY (`sched_name`,`instance_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_simple_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `repeat_count` bigint(7) NOT NULL ,
  `repeat_interval` bigint(12) NOT NULL ,
  `times_triggered` bigint(10) NOT NULL ,
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_simprop_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `str_prop_1` varchar(512) DEFAULT NULL ,
  `str_prop_2` varchar(512) DEFAULT NULL ,
  `str_prop_3` varchar(512) DEFAULT NULL ,
  `int_prop_1` int(11) DEFAULT NULL ,
  `int_prop_2` int(11) DEFAULT NULL ,
  `long_prop_1` bigint(20) DEFAULT NULL ,
  `long_prop_2` bigint(20) DEFAULT NULL ,
  `dec_prop_1` decimal(13,4) DEFAULT NULL ,
  `dec_prop_2` decimal(13,4) DEFAULT NULL ,
  `bool_prop_1` varchar(1) DEFAULT NULL ,
  `bool_prop_2` varchar(1) DEFAULT NULL ,
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `qrtz_triggers` (
  `sched_name` varchar(120) NOT NULL ,
  `trigger_name` varchar(200) NOT NULL ,
  `trigger_group` varchar(200) NOT NULL ,
  `job_name` varchar(200) NOT NULL ,
  `job_group` varchar(200) NOT NULL ,
  `description` varchar(250) DEFAULT NULL ,
  `next_fire_time` bigint(13) DEFAULT NULL ,
  `prev_fire_time` bigint(13) DEFAULT NULL ,
  `priority` int(11) DEFAULT NULL ,
  `trigger_state` varchar(16) NOT NULL ,
  `trigger_type` varchar(8) NOT NULL ,
  `start_time` bigint(13) NOT NULL ,
  `end_time` bigint(13) DEFAULT NULL ,
  `calendar_name` varchar(200) DEFAULT NULL ,
  `misfire_instr` smallint(2) DEFAULT NULL ,
  `job_data` blob ,
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  KEY `sched_name` (`sched_name`,`job_name`,`job_group`),
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `reservation` (
  `id` int(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(30) NOT NULL,
  `gender` int(1) NOT NULL,
  `age` int(10) NOT NULL,
  `phone` varchar(30) NOT NULL,
  `doctorname` varchar(30) DEFAULT NULL,
  `time` varchar(30) NOT NULL,
  `describe` varchar(100) NOT NULL,
  `state` int(1) NOT NULL ,
  `userid` varchar(50) NOT NULL,
  `createtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updatetime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `rota` (
  `id` int(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(20) NOT NULL,
  `vocationalSkill` varchar(50) NOT NULL,
  `photo` varchar(200) NOT NULL,
  `workDate` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `sys_config` (
  `config_id` int(5) NOT NULL AUTO_INCREMENT ,
  `config_name` varchar(100) DEFAULT '' ,
  `config_key` varchar(100) DEFAULT '' ,
  `config_value` varchar(500) DEFAULT '' ,
  `config_type` char(1) DEFAULT 'N' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`config_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_dept` (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `parent_id` bigint(20) DEFAULT '0' ,
  `ancestors` varchar(50) DEFAULT '' ,
  `dept_name` varchar(30) DEFAULT '' ,
  `order_num` int(4) DEFAULT '0' ,
  `leader` varchar(20) DEFAULT NULL ,
  `phone` varchar(11) DEFAULT NULL ,
  `email` varchar(50) DEFAULT NULL ,
  `status` char(1) DEFAULT '0' ,
  `del_flag` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  PRIMARY KEY (`dept_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_dict_data` (
  `dict_code` bigint(20) NOT NULL AUTO_INCREMENT ,
  `dict_sort` int(4) DEFAULT '0' ,
  `dict_label` varchar(100) DEFAULT '' ,
  `dict_value` varchar(100) DEFAULT '' ,
  `dict_type` varchar(100) DEFAULT '' ,
  `css_class` varchar(100) DEFAULT NULL ,
  `list_class` varchar(100) DEFAULT NULL ,
  `is_default` char(1) DEFAULT 'N' ,
  `status` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`dict_code`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_dict_type` (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `dict_name` varchar(100) DEFAULT '' ,
  `dict_type` varchar(100) DEFAULT '' ,
  `status` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`dict_id`),
  UNIQUE KEY `dict_type` (`dict_type`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_job` (
  `job_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `job_name` varchar(64) NOT NULL DEFAULT '' ,
  `job_group` varchar(64) NOT NULL DEFAULT 'DEFAULT' ,
  `invoke_target` varchar(500) NOT NULL ,
  `cron_expression` varchar(255) DEFAULT '' ,
  `misfire_policy` varchar(20) DEFAULT '3' ,
  `concurrent` char(1) DEFAULT '1' ,
  `status` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT '' ,
  PRIMARY KEY (`job_id`,`job_name`,`job_group`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_job_log` (
  `job_log_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `job_name` varchar(64) NOT NULL ,
  `job_group` varchar(64) NOT NULL ,
  `invoke_target` varchar(500) NOT NULL ,
  `job_message` varchar(500) DEFAULT NULL ,
  `status` char(1) DEFAULT '0' ,
  `exception_info` varchar(2000) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  PRIMARY KEY (`job_log_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_logininfor` (
  `info_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `user_name` varchar(50) DEFAULT '' ,
  `ipaddr` varchar(128) DEFAULT '' ,
  `login_location` varchar(255) DEFAULT '' ,
  `browser` varchar(50) DEFAULT '' ,
  `os` varchar(50) DEFAULT '' ,
  `status` char(1) DEFAULT '0' ,
  `msg` varchar(255) DEFAULT '' ,
  `login_time` datetime DEFAULT NULL ,
  PRIMARY KEY (`info_id`),
  KEY `idx_sys_logininfor_s` (`status`),
  KEY `idx_sys_logininfor_lt` (`login_time`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_menu` (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `menu_name` varchar(50) NOT NULL ,
  `parent_id` bigint(20) DEFAULT '0' ,
  `order_num` int(4) DEFAULT '0' ,
  `path` varchar(200) DEFAULT '' ,
  `component` varchar(255) DEFAULT NULL ,
  `query` varchar(255) DEFAULT NULL ,
  `route_name` varchar(50) DEFAULT '' ,
  `is_frame` int(1) DEFAULT '1' ,
  `is_cache` int(1) DEFAULT '0' ,
  `menu_type` char(1) DEFAULT '' ,
  `visible` char(1) DEFAULT '0' ,
  `status` char(1) DEFAULT '0' ,
  `perms` varchar(100) DEFAULT NULL ,
  `icon` varchar(100) DEFAULT '#' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT '' ,
  PRIMARY KEY (`menu_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_notice` (
  `notice_id` int(4) NOT NULL AUTO_INCREMENT ,
  `notice_title` varchar(50) NOT NULL ,
  `notice_type` char(1) NOT NULL ,
  `notice_content` longblob ,
  `status` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(255) DEFAULT NULL ,
  PRIMARY KEY (`notice_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_oper_log` (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `title` varchar(50) DEFAULT '' ,
  `business_type` int(2) DEFAULT '0' ,
  `method` varchar(200) DEFAULT '' ,
  `request_method` varchar(10) DEFAULT '' ,
  `operator_type` int(1) DEFAULT '0' ,
  `oper_name` varchar(50) DEFAULT '' ,
  `dept_name` varchar(50) DEFAULT '' ,
  `oper_url` varchar(255) DEFAULT '' ,
  `oper_ip` varchar(128) DEFAULT '' ,
  `oper_location` varchar(255) DEFAULT '' ,
  `oper_param` varchar(2000) DEFAULT '' ,
  `json_result` varchar(2000) DEFAULT '' ,
  `status` int(1) DEFAULT '0' ,
  `error_msg` varchar(2000) DEFAULT '' ,
  `oper_time` datetime DEFAULT NULL ,
  `cost_time` bigint(20) DEFAULT '0' ,
  PRIMARY KEY (`oper_id`),
  KEY `idx_sys_oper_log_bt` (`business_type`),
  KEY `idx_sys_oper_log_s` (`status`),
  KEY `idx_sys_oper_log_ot` (`oper_time`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_post` (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `post_code` varchar(64) NOT NULL ,
  `post_name` varchar(50) NOT NULL ,
  `post_sort` int(4) NOT NULL ,
  `status` char(1) NOT NULL ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`post_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_role` (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `role_name` varchar(30) NOT NULL ,
  `role_key` varchar(100) NOT NULL ,
  `role_sort` int(4) NOT NULL ,
  `data_scope` char(1) DEFAULT '1' ,
  `menu_check_strictly` tinyint(1) DEFAULT '1' ,
  `dept_check_strictly` tinyint(1) DEFAULT '1' ,
  `status` char(1) NOT NULL ,
  `del_flag` char(1) DEFAULT '0' ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_role_dept` (
  `role_id` bigint(20) NOT NULL ,
  `dept_id` bigint(20) NOT NULL ,
  PRIMARY KEY (`role_id`,`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_role_menu` (
  `role_id` bigint(20) NOT NULL ,
  `menu_id` bigint(20) NOT NULL ,
  PRIMARY KEY (`role_id`,`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_user` (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT ,
  `dept_id` bigint(20) DEFAULT NULL ,
  `user_name` varchar(30) NOT NULL ,
  `nick_name` varchar(30) NOT NULL ,
  `user_type` varchar(2) DEFAULT '00' ,
  `email` varchar(50) DEFAULT '' ,
  `phonenumber` varchar(11) DEFAULT '' ,
  `sex` char(1) DEFAULT '0' ,
  `avatar` varchar(100) DEFAULT '' ,
  `password` varchar(100) DEFAULT '' ,
  `status` char(1) DEFAULT '0' ,
  `del_flag` char(1) DEFAULT '0' ,
  `login_ip` varchar(128) DEFAULT '' ,
  `login_date` datetime DEFAULT NULL ,
  `create_by` varchar(64) DEFAULT '' ,
  `create_time` datetime DEFAULT NULL ,
  `update_by` varchar(64) DEFAULT '' ,
  `update_time` datetime DEFAULT NULL ,
  `remark` varchar(500) DEFAULT NULL ,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_user_post` (
  `user_id` bigint(20) NOT NULL ,
  `post_id` bigint(20) NOT NULL ,
  PRIMARY KEY (`user_id`,`post_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `sys_user_role` (
  `user_id` bigint(20) NOT NULL ,
  `role_id` bigint(20) NOT NULL ,
  PRIMARY KEY (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ;

CREATE TABLE `wx_role` (
  `role_id` int(11) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(50) NOT NULL,
  `role_desc` varchar(50) NOT NULL,
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

CREATE TABLE `wx_user` (
  `id` varchar(50) NOT NULL,
  `openid` varchar(50) NOT NULL,
  `username` varchar(20) NOT NULL ,
  `createTime` datetime NOT NULL ,
  `avatar` varchar(200) NOT NULL ,
  `role` int(11) NOT NULL DEFAULT '3' ,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

