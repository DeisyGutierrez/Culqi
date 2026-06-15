#language: es
@booking
Característica: API Booking

  @auth @happy
  Escenario: Crear token con credenciales válidas
    Cuando solicito un token con el usuario "admin" y la contraseña "password123"
    Entonces el servicio responde con el código de estado 200
    Y la respuesta contiene el campo "token"

  @auth @unhappy
  Escenario: Crear token con credenciales inválidas
    Cuando solicito un token con el usuario "admin" y la contraseña "incorrecta"
    Entonces el servicio responde con el código de estado 200
    Y la respuesta no contiene el campo "token"
    Y el campo "reason" tiene el valor "Bad credentials"

  @getbooking @happy
  Escenario: Obtener una reserva existente
    Dado que existe una reserva registrada
    Cuando consulto la reserva registrada
    Entonces el servicio responde con el código de estado 200

  @getbooking @unhappy
  Escenario: Obtener una reserva inexistente
    Cuando consulto la reserva con id 0
    Entonces el servicio responde con el código de estado 404

  @updatebooking @happy
  Escenario: Actualizar una reserva con token válido
    Dado que existe una reserva registrada
    Y que tengo un token válido
    Cuando actualizo la reserva con el nombre "Deisy" y apellido "Gutierrez"
    Entonces el servicio responde con el código de estado 200
    Y el campo "firstname" tiene el valor "Deisy"
    Y el campo "lastname" tiene el valor "Gutierrez"

  @updatebooking @unhappy
  Escenario: Actualizar una reserva sin token de autenticación
    Dado que existe una reserva registrada
    Y que no cuento con un token de autenticación
    Cuando actualizo la reserva con el nombre "Deisy" y apellido "Gutierrez"
    Entonces el servicio responde con el código de estado 403