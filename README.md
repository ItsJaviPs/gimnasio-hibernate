# gimnasio-hibernate

Práctica de Hibernate del módulo Acceso a Datos (2º DAM). Un gimnasio guarda sus socios y los pagos que hace cada uno. `Socio` y `Pago` tienen una relación bidireccional 1 a N.

## Tecnologías

- Java 21 y Maven
- Hibernate 6.6.1.Final
- MySQL 8.4 en Docker
- Lombok 1.18.34

## Estructura

```
src/main/java/org/example
 ├ models/Socio.java
 ├ models/Pago.java
 ├ service/HibernateService.java
 └ Main.java
src/main/resources/hibernate.cfg.xml
schema.sql
```

## Puesta en marcha

1. Arrancar MySQL con Docker:
   ```bash
   docker run --name mysql-gimnasio -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 -d mysql:8.4
   ```
2. Crear la base de datos vacía:
   ```bash
   docker exec -i mysql-gimnasio mysql -uroot -proot < schema.sql
   ```
3. Compilar:
   ```bash
   mvn clean compile
   ```
4. Ejecutar la clase `Main`, que prueba las historias en orden partiendo de la base de datos vacía.

## Historias de usuario

| Historia | Método | Descripción |
|---|---|---|
| H1 | `guardarSocioConPagos` | Guarda un socio nuevo con sus pagos en una sola operación |
| H2 | `buscarFichaCompleta` | Devuelve la ficha de un socio con todos sus pagos |
| H3 | `moverPago` | Pasa un pago a otro socio; si el pago o el socio no existen, no cambia nada |
| H4 | `pagosAltos` | Lista los pagos que superan un importe, de mayor a menor |
| H5 | `eliminarPago` | Elimina un pago del socio y de la base de datos |
