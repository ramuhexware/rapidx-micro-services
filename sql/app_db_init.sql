create table customers (
 id bigserial primary key,
 full_name varchar(120),
 email varchar(150),
 status varchar(20),
 created_at timestamp default current_timestamp
);

create view vw_active_customers as
select id customer_id, full_name, email, status
from customers
where status='ACTIVE';

create table orders (
 id bigserial primary key,
 customer_id bigint,
 product_name varchar(120),
 quantity int,
 price numeric(12,2),
 order_date timestamp default current_timestamp
);

create view vw_order_summary as
select id order_id, customer_id, product_name, quantity, price,
quantity*price total_amount, order_date
from orders;
