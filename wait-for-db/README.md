# wait-for-db

```bash
./mvnw clean package
```

```bash
export datasource_username=postgres
export datasource_password=postgres
export datasource_url=jdbc:postgresql://localhost:5432/postgres
export datasource_driver_class_name=org.postgresql.Driver

java -cp target/wait-for-db-1.0.0-jar-with-dependencies.jar eu.opanowicz.utils.WaitForDB
```
