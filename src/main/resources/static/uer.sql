create database if not exists learning_demo;
use learning_demo;
create table if not exists user (
        id int auto_increment primary key,
        name varchar(30),
        email varchar(50)
);
