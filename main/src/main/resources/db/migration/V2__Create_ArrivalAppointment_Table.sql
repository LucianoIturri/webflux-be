create table arrivals (
    id serial,
    date_time varchar(255),
    user_id int,
    constraint arrivals_pk primary key (id)
);