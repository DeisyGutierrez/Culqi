package stepdefinition;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import steps.BookingStep;

public class BookingStepDefinition {

    @Steps
    BookingStep steps;

    @Cuando("solicito un token con el usuario {string} y la contraseña {string}")
    public void solicitoUnToken(String usuario, String password) {
        steps.crearToken(usuario, password);
    }

    @Dado("que existe una reserva registrada")
    public void queExisteUnaReservaRegistrada() {
        steps.crearReservaDePrueba();
    }

    @Cuando("consulto la reserva registrada")
    public void consultoLaReservaRegistrada() {
        steps.obtenerReservaRegistrada();
    }

    @Cuando("consulto la reserva con id {int}")
    public void consultoLaReservaConId(int id) {
        steps.obtenerReservaConId(id);
    }

    @Y("que tengo un token válido")
    public void queTengoUnTokenValido() {
        steps.guardarToken();
    }

    @Y("que no cuento con un token de autenticación")
    public void queNoCuentoConToken() {
        steps.sinToken();
    }

    @Cuando("actualizo la reserva con el nombre {string} y apellido {string}")
    public void actualizoLaReserva(String nombre, String apellido) {
        steps.actualizarReserva(nombre, apellido);
    }

    @Entonces("el servicio responde con el código de estado {int}")
    public void elServicioRespondeConElCodigo(int codigo) {
        steps.validarCodigoEstado(codigo);
    }

    @Y("la respuesta contiene el campo {string}")
    public void laRespuestaContieneElCampo(String campo) {
        steps.validarQueExisteElCampo(campo);
    }

    @Y("la respuesta no contiene el campo {string}")
    public void laRespuestaNoContieneElCampo(String campo) {
        steps.validarQueNoExisteElCampo(campo);
    }

    @Y("el campo {string} tiene el valor {string}")
    public void elCampoTieneElValor(String campo, String valor) {
        steps.validarValorDelCampo(campo, valor);
    }
}