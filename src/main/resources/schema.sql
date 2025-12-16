create table "USER"
(
    user_id  INTEGER IDENTITY primary key,
    name     varchar(255),
    email    varchar(255),
    password varchar(255),
    version  bigint
);