# Prueba técnica Senior Software Engineer
Atención
- Este documento es confidencial y no puede ser compartido sin
  autorización expresa por parte de Avoristech.
- El resultado de la prueba debe ser devuelto como fichero zip comprimido y
  nunca subido a ningún repositorio público.

# Objetivo
Desarrollo de aplicación con Spring Boot, con los siguientes endpoints:
 
## Implementar `POST /search`
Con el siguiente payload:
```json
{
  "hotelId": "1234aBc",
  "checkIn": "29/12/2023",
  "checkOut": "31/12/2023",
  "ages": [30, 29, 1, 3]
}
```
* El servicio debe realizar las siguientes acciones:
  * Validar el payload remitido
  * El payload debe ser recibido en un objeto inmutable
  * Debe enviarse ese payload al topic de Kafka `hotel_availability_searches`
* Devolverá un identificador atribuido a esta búsqueda:
  ```json
    {"searchId": "xxxxx"}
  ```

## Implementar `GET /count` con parámetro `searchId`
Nos devolverá el número de búsquedas similares.

> `searchId` es la referencia devuelta por la llamada a la petición `POST /search` anterior.
 ```json
{
    "searchId": "xxxxx",
    "search": {
      "hotelId": "1234aBc",
      "checkIn": "29/12/2023",
      "checkOut": "31/12/2023",
      "ages": [30, 29, 1, 3]
    },
    "count": 100
}
```

## Implementar consumidor Kafka
Debe consumir del topic `hotel_availability_searches` y persistir en una base de datos (Mongo o Postgresql)


## Notas importantes
- No puede utilizarse Lombok
- La aplicación debe incluir tests
