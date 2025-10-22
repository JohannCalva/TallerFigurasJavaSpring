Esta aplicación permite crear figuras geométricas básicas (Círculo, Rectángulo, Triángulo) de forma dinámica, calcular su área y perímetro, y devolver los resultados en JSON mediante un endpoint REST.

Uso

Ejecutar la app con Spring Boot (FigurasApplication.java).

POST a /figuras/crear?tipo=<nombre_figura> con JSON de parámetros:

{
  "radio": 5
}


Respuesta ejemplo:

{
  "nombre": "Círculo",
  "area": 78.54,
  "perimetro": 31.42
}
