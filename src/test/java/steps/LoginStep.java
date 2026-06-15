package steps;

import pages.LoginPage;

public class LoginStep {
    private LoginPage PAGE;

    public void ingresarPagina(String url) {
        PAGE.openUrl(url);
    }

    public void ingresarLogin() {
        PAGE.loginSignUpBtn.click();
    }

    public void ingresarCorreoElectronico(String email) {
        PAGE.emailTxt.sendKeys(email);
    }

    public void ingresarContrasena(String contrasena) {
        PAGE.passwordTxt.sendKeys(contrasena);
    }

    public void presionarLogin() {
        PAGE.loginBtn.click();
    }

    public void validarMensaje(String mensaje) {
        PAGE.loggedInLbl.shouldContainText(mensaje);
    }

    public void validarMensajeError(String mensajeError) {
        PAGE.mensajeErrorLbl.shouldContainText(mensajeError);
    }
}
