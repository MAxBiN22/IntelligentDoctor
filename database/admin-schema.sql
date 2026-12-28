-- Structure only. No accounts, patient records, tokens or seed rows are included.

create table sys_dept (
  dept_id           bigint(20)      not null auto_increment    ,
  parent_id         bigint(20)      default 0                  ,
  ancestors         varchar(50)     default ''                 ,
  dept_name         varchar(30)     default ''                 ,
  order_num         int(4)          default 0                  ,
  leader            varchar(20)     default null               ,
  phone             varchar(11)     default null               ,
  email             varchar(50)     default null               ,
  status            char(1)         default '0'                ,
  del_flag          char(1)         default '0'                ,
  create_by         varchar(64)     default ''                 ,
  create_time 	    datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  primary key (dept_id)
) engine=innodb  ;

create table sys_user (
  user_id           bigint(20)      not null auto_increment    ,
  dept_id           bigint(20)      default null               ,
  user_name         varchar(30)     not null                   ,
  nick_name         varchar(30)     not null                   ,
  user_type         varchar(2)      default '00'               ,
  email             varchar(50)     default ''                 ,
  phonenumber       varchar(11)     default ''                 ,
  sex               char(1)         default '0'                ,
  avatar            varchar(100)    default ''                 ,
  password          varchar(100)    default ''                 ,
  status            char(1)         default '0'                ,
  del_flag          char(1)         default '0'                ,
  login_ip          varchar(128)    default ''                 ,
  login_date        datetime                                   ,
  create_by         varchar(64)     default ''                 ,
  create_time       datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  remark            varchar(500)    default null               ,
  primary key (user_id)
) engine=innodb  ;

create table sys_post
(
  post_id       bigint(20)      not null auto_increment    ,
  post_code     varchar(64)     not null                   ,
  post_name     varchar(50)     not null                   ,
  post_sort     int(4)          not null                   ,
  status        char(1)         not null                   ,
  create_by     varchar(64)     default ''                 ,
  create_time   datetime                                   ,
  update_by     varchar(64)     default ''			       ,
  update_time   datetime                                   ,
  remark        varchar(500)    default null               ,
  primary key (post_id)
) engine=innodb ;

create table sys_role (
  role_id              bigint(20)      not null auto_increment    ,
  role_name            varchar(30)     not null                   ,
  role_key             varchar(100)    not null                   ,
  role_sort            int(4)          not null                   ,
  data_scope           char(1)         default '1'                ,
  menu_check_strictly  tinyint(1)      default 1                  ,
  dept_check_strictly  tinyint(1)      default 1                  ,
  status               char(1)         not null                   ,
  del_flag             char(1)         default '0'                ,
  create_by            varchar(64)     default ''                 ,
  create_time          datetime                                   ,
  update_by            varchar(64)     default ''                 ,
  update_time          datetime                                   ,
  remark               varchar(500)    default null               ,
  primary key (role_id)
) engine=innodb  ;

create table sys_menu (
  menu_id           bigint(20)      not null auto_increment    ,
  menu_name         varchar(50)     not null                   ,
  parent_id         bigint(20)      default 0                  ,
  order_num         int(4)          default 0                  ,
  path              varchar(200)    default ''                 ,
  component         varchar(255)    default null               ,
  query             varchar(255)    default null               ,
  route_name        varchar(50)     default ''                 ,
  is_frame          int(1)          default 1                  ,
  is_cache          int(1)          default 0                  ,
  menu_type         char(1)         default ''                 ,
  visible           char(1)         default 0                  ,
  status            char(1)         default 0                  ,
  perms             varchar(100)    default null               ,
  icon              varchar(100)    default '#'                ,
  create_by         varchar(64)     default ''                 ,
  create_time       datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  remark            varchar(500)    default ''                 ,
  primary key (menu_id)
) engine=innodb  ;

create table sys_user_role (
  user_id   bigint(20) not null ,
  role_id   bigint(20) not null ,
  primary key(user_id, role_id)
) engine=innodb ;

create table sys_role_menu (
  role_id   bigint(20) not null ,
  menu_id   bigint(20) not null ,
  primary key(role_id, menu_id)
) engine=innodb ;

create table sys_role_dept (
  role_id   bigint(20) not null ,
  dept_id   bigint(20) not null ,
  primary key(role_id, dept_id)
) engine=innodb ;

create table sys_user_post
(
  user_id   bigint(20) not null ,
  post_id   bigint(20) not null ,
  primary key (user_id, post_id)
) engine=innodb ;

create table sys_oper_log (
  oper_id           bigint(20)      not null auto_increment    ,
  title             varchar(50)     default ''                 ,
  business_type     int(2)          default 0                  ,
  method            varchar(200)    default ''                 ,
  request_method    varchar(10)     default ''                 ,
  operator_type     int(1)          default 0                  ,
  oper_name         varchar(50)     default ''                 ,
  dept_name         varchar(50)     default ''                 ,
  oper_url          varchar(255)    default ''                 ,
  oper_ip           varchar(128)    default ''                 ,
  oper_location     varchar(255)    default ''                 ,
  oper_param        varchar(2000)   default ''                 ,
  json_result       varchar(2000)   default ''                 ,
  status            int(1)          default 0                  ,
  error_msg         varchar(2000)   default ''                 ,
  oper_time         datetime                                   ,
  cost_time         bigint(20)      default 0                  ,
  primary key (oper_id),
  key idx_sys_oper_log_bt (business_type),
  key idx_sys_oper_log_s  (status),
  key idx_sys_oper_log_ot (oper_time)
) engine=innodb  ;

create table sys_dict_type
(
  dict_id          bigint(20)      not null auto_increment    ,
  dict_name        varchar(100)    default ''                 ,
  dict_type        varchar(100)    default ''                 ,
  status           char(1)         default '0'                ,
  create_by        varchar(64)     default ''                 ,
  create_time      datetime                                   ,
  update_by        varchar(64)     default ''                 ,
  update_time      datetime                                   ,
  remark           varchar(500)    default null               ,
  primary key (dict_id),
  unique (dict_type)
) engine=innodb  ;

create table sys_dict_data
(
  dict_code        bigint(20)      not null auto_increment    ,
  dict_sort        int(4)          default 0                  ,
  dict_label       varchar(100)    default ''                 ,
  dict_value       varchar(100)    default ''                 ,
  dict_type        varchar(100)    default ''                 ,
  css_class        varchar(100)    default null               ,
  list_class       varchar(100)    default null               ,
  is_default       char(1)         default 'N'                ,
  status           char(1)         default '0'                ,
  create_by        varchar(64)     default ''                 ,
  create_time      datetime                                   ,
  update_by        varchar(64)     default ''                 ,
  update_time      datetime                                   ,
  remark           varchar(500)    default null               ,
  primary key (dict_code)
) engine=innodb  ;

create table sys_config (
  config_id         int(5)          not null auto_increment    ,
  config_name       varchar(100)    default ''                 ,
  config_key        varchar(100)    default ''                 ,
  config_value      varchar(500)    default ''                 ,
  config_type       char(1)         default 'N'                ,
  create_by         varchar(64)     default ''                 ,
  create_time       datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  remark            varchar(500)    default null               ,
  primary key (config_id)
) engine=innodb  ;

create table sys_logininfor (
  info_id        bigint(20)     not null auto_increment   ,
  user_name      varchar(50)    default ''                ,
  ipaddr         varchar(128)   default ''                ,
  login_location varchar(255)   default ''                ,
  browser        varchar(50)    default ''                ,
  os             varchar(50)    default ''                ,
  status         char(1)        default '0'               ,
  msg            varchar(255)   default ''                ,
  login_time     datetime                                 ,
  primary key (info_id),
  key idx_sys_logininfor_s  (status),
  key idx_sys_logininfor_lt (login_time)
) engine=innodb  ;

create table sys_job (
  job_id              bigint(20)    not null auto_increment    ,
  job_name            varchar(64)   default ''                 ,
  job_group           varchar(64)   default 'DEFAULT'          ,
  invoke_target       varchar(500)  not null                   ,
  cron_expression     varchar(255)  default ''                 ,
  misfire_policy      varchar(20)   default '3'                ,
  concurrent          char(1)       default '1'                ,
  status              char(1)       default '0'                ,
  create_by           varchar(64)   default ''                 ,
  create_time         datetime                                 ,
  update_by           varchar(64)   default ''                 ,
  update_time         datetime                                 ,
  remark              varchar(500)  default ''                 ,
  primary key (job_id, job_name, job_group)
) engine=innodb  ;

create table sys_job_log (
  job_log_id          bigint(20)     not null auto_increment    ,
  job_name            varchar(64)    not null                   ,
  job_group           varchar(64)    not null                   ,
  invoke_target       varchar(500)   not null                   ,
  job_message         varchar(500)                              ,
  status              char(1)        default '0'                ,
  exception_info      varchar(2000)  default ''                 ,
  create_time         datetime                                  ,
  primary key (job_log_id)
) engine=innodb ;

create table sys_notice (
  notice_id         int(4)          not null auto_increment    ,
  notice_title      varchar(50)     not null                   ,
  notice_type       char(1)         not null                   ,
  notice_content    longblob        default null               ,
  status            char(1)         default '0'                ,
  create_by         varchar(64)     default ''                 ,
  create_time       datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  remark            varchar(255)    default null               ,
  primary key (notice_id)
) engine=innodb  ;

create table gen_table (
  table_id          bigint(20)      not null auto_increment    ,
  table_name        varchar(200)    default ''                 ,
  table_comment     varchar(500)    default ''                 ,
  sub_table_name    varchar(64)     default null               ,
  sub_table_fk_name varchar(64)     default null               ,
  class_name        varchar(100)    default ''                 ,
  tpl_category      varchar(200)    default 'crud'             ,
  tpl_web_type      varchar(30)     default ''                 ,
  package_name      varchar(100)                               ,
  module_name       varchar(30)                                ,
  business_name     varchar(30)                                ,
  function_name     varchar(50)                                ,
  function_author   varchar(50)                                ,
  gen_type          char(1)         default '0'                ,
  gen_path          varchar(200)    default '/'                ,
  options           varchar(1000)                              ,
  create_by         varchar(64)     default ''                 ,
  create_time 	    datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  remark            varchar(500)    default null               ,
  primary key (table_id)
) engine=innodb  ;

create table gen_table_column (
  column_id         bigint(20)      not null auto_increment    ,
  table_id          bigint(20)                                 ,
  column_name       varchar(200)                               ,
  column_comment    varchar(500)                               ,
  column_type       varchar(100)                               ,
  java_type         varchar(500)                               ,
  java_field        varchar(200)                               ,
  is_pk             char(1)                                    ,
  is_increment      char(1)                                    ,
  is_required       char(1)                                    ,
  is_insert         char(1)                                    ,
  is_edit           char(1)                                    ,
  is_list           char(1)                                    ,
  is_query          char(1)                                    ,
  query_type        varchar(200)    default 'EQ'               ,
  html_type         varchar(200)                               ,
  dict_type         varchar(200)    default ''                 ,
  sort              int                                        ,
  create_by         varchar(64)     default ''                 ,
  create_time 	    datetime                                   ,
  update_by         varchar(64)     default ''                 ,
  update_time       datetime                                   ,
  primary key (column_id)
) engine=innodb  ;

