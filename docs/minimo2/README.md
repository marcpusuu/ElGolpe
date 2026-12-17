# Mínimo 2 - EJ2: Consulta (Marc, G3)

## Implementado
- **Backend:** nueva ruta `POST /elgolpe/question` (`ConsultaService` y `ConsultaTO`). Es una ruta dummy, no guarda nada en la base de datos, solo escribe la consulta por consola y devuelve 201.
- **Android:** nueva actividad `ConsultaActivity` con un formulario (tema y mensaje). Se abre con el botón "Fer una consulta" del menú principal y envía la consulta con Retrofit (`enviarConsulta` en `ElGolpeApi`). La fecha y el usuario se ponen solos.

Ejemplo de consulta:
```json
{
  "date": "17/12/2026",
  "title": "Botiga",
  "message": "Com es compra la bomba de fum?",
  "sender": "marc2"
}
```

## Funciona
- La ruta se ha probado con Swagger y desde la app, y la consulta sale por la consola del servidor.

## Pendiente
- Guardar las consultas en la base de datos y poder responderlas.

## Evidencias

**1. Swagger: la ruta devuelve 201**

![Swagger](1-swagger.png)

**2. Consola del servidor con la consulta enviada desde Swagger**

![Consola Swagger](2-consola-swagger.png)

**3. Formulario de la app**

![Formulario](3-app-formulari.png)

**4. Consola del servidor con la consulta enviada desde la app**

![Consola app](4-consola-app.png)

**5. Menú principal con el botón nuevo**

![Menú](5-app-menu.png)
