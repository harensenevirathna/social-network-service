CREATE TABLE followers (
    id INT NOT NULL AUTO_INCREMENT,
    followerId INT NULL,
    userId INT NULL,
    CONSTRAINT pk_followers PRIMARY KEY (id)
);

INSERT INTO followers (followerId, userId) VALUES (1,2);
INSERT INTO followers (followerId, userId) VALUES (2,3);
INSERT INTO followers (followerId, userId) VALUES (3,1);

CREATE TABLE friends (
    id INT NOT NULL AUTO_INCREMENT,
    friendId INT NULL,
    userId INT NULL,
    CONSTRAINT pk_friends PRIMARY KEY (id)
);


INSERT INTO friends (friendId, userId) VALUES (1,2);
INSERT INTO friends (friendId, userId) VALUES (2,3);
INSERT INTO friends (friendId, userId) VALUES (3,1);

CREATE TABLE posts (
    id INT NOT NULL AUTO_INCREMENT,
    postedOn TIMESTAMP NULL,
    text varchar(255) NULL,
    userId INT NULL,
    visibility varchar(255) NULL,
    CONSTRAINT pk_posts PRIMARY KEY (id)
);

INSERT INTO posts (postedOn, text,userId,visibility) VALUES (LOCALTIMESTAMP,'Have a Nice Day',1,'public');
INSERT INTO posts (postedOn, text,userId,visibility) VALUES (LOCALTIMESTAMP,'Good morning',2,'public');
INSERT INTO posts (postedOn, text,userId,visibility) VALUES (LOCALTIMESTAMP,'Good evening',3,'private');
INSERT INTO posts (postedOn, text,userId,visibility) VALUES (LOCALTIMESTAMP,'Good Night!',1,'private');

CREATE TABLE post_like (
    id INT NOT NULL AUTO_INCREMENT,
    likeCount INT NULL,
    likeUserId INT NULL,
    postId INT NULL,
    CONSTRAINT pk_post_like PRIMARY KEY (id)
);

INSERT INTO post_like(likeCount,likeUserId,postId) VALUES(1,1,1);
INSERT INTO post_like(likeCount,likeUserId,postId) VALUES(1,2,2);
INSERT INTO post_like(likeCount,likeUserId,postId) VALUES(1,3,1);
INSERT INTO post_like(likeCount,likeUserId,postId) VALUES(1,1,4);

CREATE TABLE users (
    id INT NOT NULL AUTO_INCREMENT,
    fullName varchar(255) NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

INSERT INTO users (fullName) VALUES('Alice Norton');
INSERT INTO users (fullName) VALUES('Ryan Gosling');
INSERT INTO users (fullName) VALUES('Ryan Reynolds');