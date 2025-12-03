create table users(username varchar(50) not null primary key,password varchar(500) not null,enabled boolean not null);
create table authorities (username varchar(50) not null,authority varchar(50) not null,constraint fk_authorities_users foreign key(username) references users(username));
create unique index ix_auth_username on authorities (username,authority);


INSERT INTO users (username, password, enabled)
VALUES ('admin', 'password123', TRUE);

INSERT INTO authorities (username, authority)
VALUES ('admin', 'ROLE_ADMIN');

INSERT INTO users (username, password, enabled)
VALUES ('user', '$2a$10$DowJ/Mv5WOVYb/YQ8gV1pO3TtN8Z9gZ3iYo2v5bMlG6vQr/6cPhuG', TRUE);