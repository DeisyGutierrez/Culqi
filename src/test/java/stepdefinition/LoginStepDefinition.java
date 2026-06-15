package stepdefinition;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import steps.LoginStep;

public class LoginStepDefinition {
    @Steps
    LoginStep STEPS;

    @Dado("que ingreso al portal web {string}")
    public void ingresoAlPortalWeb(String url) {
        STEPS.ingresarPagina(url);
    }

    @Cuando("ingrese a la pagina de inicio de sesión")
    public void ingresoAlLogin() {
        STEPS.ingresarLogin();
    }

    @E("ingreso el usuario {string}")
    public void ingresoElUsuario(String email) {
        STEPS.ingresarCorreoElectronico(email);
    }

    @Y("la contraseña {string}")
    public void laContraseña(String contrasena) {
        STEPS.ingresarContrasena(contrasena);
    }

    @Y("selecciono el botón Login")
    public void selecciono() {
        STEPS.presionarLogin();
    }

    @Entonces("deberé de visualizar el mensaje {string} al loguearme exitosamente")
    public void deberéDeVisualizarElMensajeAlLoguearmeExitosamente(String mensaje) {
        STEPS.validarMensaje(mensaje);
    }

    @Entonces("deberé de visualizar el mensaje de error {string}")
    public void deberéDeVisualizarElMensajeDeError(String mensajeError) {
        STEPS.validarMensajeError(mensajeError);
    }
}
