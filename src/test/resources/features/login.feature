#language: es
@login
Característica: Login

  @happy
  Escenario: Login exitoso
    Dado que ingreso al portal web "https://www.automationexercise.com/"
    Cuando ingrese a la pagina de inicio de sesión
    E ingreso el usuario "gutierrezherreradeisy@gmail.com"
    Y la contraseña "Calidad26."
    Y selecciono el botón Login
    Entonces deberé de visualizar el mensaje "Logged in" al loguearme exitosamente

  @unhappy
  Escenario: Login con contraseña incorrecta
    Dado que ingreso al portal web "https://www.automationexercise.com/"
    Cuando ingrese a la pagina de inicio de sesión
    E ingreso el usuario "gutierrezherreradeisy@gmail.com"
    Y la contraseña "12345"
    Y selecciono el botón Login
    Entonces deberé de visualizar el mensaje de error "Your email or password is incorrect!"
