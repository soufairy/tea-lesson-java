-- Creates the practice user and database (run once, as the postgres user)
create user tea with password 'tea';
create database tea owner tea encoding 'UTF8' template template0;
