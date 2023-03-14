# Decision logs

Reactive n-layer architecture with:
- WebFlux
- MongoDb Spring repositories.
- Jakarta validations (custom validator for birthdate/age).
  
Bootstrap project with Spring initializer
![img.png](images/springInitializer.png)

- Unit testing (with Junit5 and mockito).
- Integration tests with TestContainers.

# Infrastructure prerequisites
A preinstalled docker machine is needed.

# Run the application
1. Run `docker-compose up` to start up servers.
2. Run SpringBoot Application.

## Swagger UI
[Swagger-openapiv3](http://localhost:8080/swagger-ui.html)
[Swagger-openapiv3 api-docs](http://localhost:8080/v3/api-docs)

## Postman collection

Checkout `postman_collection.json`

## Spring shell
In the Spring shell you can run all usecause commands. F.ex.:

    save-or-update username pass 1976-03-22 1.8 70
    list
    list-by-average-bmi
