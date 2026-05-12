-- ini_db.sql
CREATE DATABSE IF NOT EXISTS redsocial;
USE redsocial;

    CREATE TABLE usuarios (
        id Bigint auto_increment primary key,
        username varchar(50) not null unique,
        email varchar(100) not null unique,
        password varchar(255) not null,
        foto_perfil varchar(255) default null,
        bio varchar(255) default null,
        fecha_registro datetime default current_timestamp
    );

    CREATE TABLE posts (

        id  BIGINT AUTO_INCREMENT PRIMARY KEY,
        usuario_id  BIGINT       NOT NULL,
        contenido   VARCHAR(500) NOT NULL,
        imagen_url  VARCHAR(255) DEFAULT NULL,
        fecha       DATETIME     DEFAULT CURRENT_TIMESTAMP,
        FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
    );

    CREATE TABLE seguimientos (
        seguidor_id BIGINT NOT NULL,
        seguido_id  BIGINT NOT NULL,
        fecha       DATETIME DEFAULT CURRENT_TIMESTAMP,
        PRIMARY KEY (seguidor_id, seguido_id),
        FOREIGN KEY (seguidor_id) REFERENCES usuarios(id) ON DELETE CASCADE,
        FOREIGN KEY (seguido_id)  REFERENCES usuarios(id) ON DELETE CASCADE
    );

    CREATE TABLE likes (
        usuario_id BIGINT NOT NULL,
        post_id    BIGINT NOT NULL,
        fecha      DATETIME DEFAULT CURRENT_TIMESTAMP,
        PRIMARY KEY (usuario_id, post_id),
        FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
        FOREIGN KEY (post_id)    REFERENCES posts(id)    ON DELETE CASCADE
    );