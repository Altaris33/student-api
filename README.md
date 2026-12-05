## How to work with the API

```shell
mvn clean package
```

```shell
cp target/student-api-1.0-SNAPSHOT.war $CATALINA_HOME/webapps/student-api.war
```

```shell
"$CATALINA_HOME/bin/catalina.sh" run
```

```shell
curl -iv localhost:8080/student-api/api/students
```


```
Terminal 1                    Terminal 2

Tomcat                        curl

   │                            │
   │  ◀──── HTTP GET ───────────┤
   │                            │
StudentsServlet                 │
   │                            │
   ├──── HTTP 200 + JSON ─────▶ │
   │                            │
```
