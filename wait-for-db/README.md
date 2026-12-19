# wait-for-db

```
./mvnw clean package
```

```
export datasource_username=zakupy
export datasource_password=zakupy123
export datasource_url=jdbc:oracle:thin:@//192.168.1.11:1521/XEPDB1
export datasource_driver_class_name=oracle.jdbc.driver.OracleDriver

java -cp target/wait-for-db-1.0.0-jar-with-dependencies.jar eu.opanowicz.utils.WaitForDB
```
