# AGENTS.md

## Objetivo

Proyecto Maven que gestiona los socios de un gimnasio y sus pagos con Hibernate. El agente ayuda a implementar las historias H1 a H5 en `HibernateService` y a probarlas desde `Main`.

## Stack tecnológico

- Java 21, Maven
- Hibernate 6.6.1.Final (configuración en `hibernate.cfg.xml`)
- MySQL 8.4 en Docker, conector `mysql-connector-j` 9.1.0
- Lombok 1.18.34

## Convenciones de código

- Entidades con `@Entity`, `@Table`, `@Id` y `@GeneratedValue(strategy = GenerationType.IDENTITY)`, que implementan `Serializable`.
- Relación `Socio` 1 a N `Pago` bidireccional: `@OneToMany(mappedBy = "socio")` en `Socio` y `@ManyToOne` + `@JoinColumn(name = "socio_id")` en `Pago`.
- Mantener los dos lados de la relación con `addPago()`.
- Reescribir `toString()` en `Pago` para evitar referencias circulares.
- Abrir las sesiones con try-with-resources y hacer rollback si falla una transacción.
- Consultas en HQL con parámetros (`:nombre`), nunca concatenando cadenas.
- Los métodos del servicio se llaman exactamente como su historia.

## Estructura del repositorio

- `src/main/java/org/example/models`: entidades `Socio` y `Pago`
- `src/main/java/org/example/service`: `HibernateService`
- `src/main/java/org/example/Main.java`: pruebas de las historias en orden
- `src/main/resources/hibernate.cfg.xml`: conexión y mapeo de entidades
- `schema.sql`: esquema de la base de datos (Anexo A)

## Comandos frecuentes

- Arrancar MySQL: `docker start mysql-gimnasio`
- Vaciar la base de datos:
  `docker exec -i mysql-gimnasio mysql -uroot -proot -e "DROP DATABASE gimnasio"`
  `docker exec -i mysql-gimnasio mysql -uroot -proot < schema.sql`
- Compilar: `mvn clean compile`

## Flujo de trabajo

1. Leer los archivos relevantes del proyecto.
2. Modo Plan: analizar y proponer los cambios sin modificar nada.
3. Revisar el plan.
4. Modo Build: implementar los cambios.
5. Verificar que compila, que `Main` da la salida esperada partiendo de la base de datos vacía, y hacer el commit.

## Commits

- Commits atómicos, al menos uno por historia, con el formato `H2 buscarFichaCompleta`.
- El resto, con Conventional Commits: `feat:`, `fix:`, `docs:`, `chore:`, `refactor:`.
