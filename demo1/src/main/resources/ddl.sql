create table users
(
    user_id    int auto_increment
        primary key,
    username   varchar(50)                        not null,
    email      varchar(100)                       null,
    created_at datetime default CURRENT_TIMESTAMP null,
    constraint username
        unique (username)
);

create table todos
(
    todo_id      int auto_increment
        primary key,
    title        varchar(255)                                             not null,
    description  text                                                     null,
    is_completed tinyint(1)                     default 0                 null,
    priority     enum ('low', 'medium', 'high') default 'medium'          null,
    due_date     date                                                     null,
    created_at   datetime                       default CURRENT_TIMESTAMP null,
    updated_at   datetime                       default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    user_id      int                                                      null,
    constraint todos_ibfk_1
        foreign key (user_id) references users (user_id)
            on delete set null
);

create index user_id
    on todos (user_id);

