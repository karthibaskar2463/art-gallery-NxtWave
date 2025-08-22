create table if not exists artist(
    id int AUTO_INCREMENT primary key,
    name varchar(255),
    genre varchar(255)
); 

create table if not exists art(
    id int AUTO_INCREMENT PRIMARY KEY,
    title varchar(255),
    theme varchar(255), 
    artistId int, 
    foreign key(artistId) references art(id)
); 

create table if not exists gallery(
    id int AUTO_INCREMENT primary key,
    name varchar(255),
    location varchar(255)
); 

create table if not exists artist_gallery(
    artistId int,
    galleryId int,
    primary key(artistId, galleryId),
    foreign key(artistId) references artist(id), 
    foreign key(galleryId) references gallery(id)
);