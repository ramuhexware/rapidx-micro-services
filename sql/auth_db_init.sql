create table users (
 id bigserial primary key,
 username varchar(100) unique not null,
 password_hash varchar(255) not null,
 role_name varchar(50) not null,
 enabled boolean default true,
 created_at timestamp default current_timestamp
);

create view vw_enabled_users as
select id user_id, username, role_name, enabled
from users
where enabled = true;
