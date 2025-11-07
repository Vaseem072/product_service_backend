FROM openjdk:21

COPY target/product_service.jar /usr/app/

WORKDIR /usr/app

ENTRYPOINT [ "java", "-jar", "product_service.jar" ]
#"--db_url=jdbc:postgresql://localhost:5432/Test", "--db_username=postgres", "--db_password=vaseem"
#"--db_url=jdbc:postgresql://postgres:5432/Test", "--db_username=postgres", "--db_password=vaseem"