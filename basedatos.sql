CREATE DATABASE if not exists zapateriabd;
USE zapateriabd;

CREATE TABLE IF NOT EXISTS marcas (
idmarca int auto_increment primary key,
nombre varchar(50) not null,
pais varchar(50),
telefono varchar(9),
descripcion varchar(200));

CREATE TABLE IF NOT EXISTS proveedores (
idproveedor int auto_increment primary key,
nombre varchar(50) not null,
email varchar(100) not null,
telefono varchar(9),
direccion varchar(200));

CREATE TABLE IF NOT EXISTS empleados (
idempleado int auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
puesto varchar(30),
fechacontratacion date);

CREATE TABLE IF NOT EXISTS zapatos (
idzapato int auto_increment primary key,
modelo varchar(50) not null unique,
talla int not null,
color varchar(30),
precio float not null,
tipo varchar(30),
fechaentrada date,
idmarca int not null,
idproveedor int not null,
idempleado int not null);

alter table zapatos
add foreign key (idmarca) references marcas(idmarca),
add foreign key (idproveedor) references proveedores(idproveedor),
add foreign key (idempleado) references empleados(idempleado);

delimiter ||
create function existeModelo(f_modelo varchar(50))
returns bit
begin
   declare i int;
   set i=0;
   while (i<(select max(idzapato) from zapatos)) do
   if ((select modelo from zapatos
       where idzapato=(i+1)) like f_modelo)
   then return 1;
   end if;
   set i=i+1;
   end while;
   return 0;
end; ||
delimiter ;