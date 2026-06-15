package steps;

import api.BookingApiClient;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Steps;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BookingStep {

    @Steps
    BookingApiClient api;

    private Response response;
    private String token;
    private int bookingId;

    public void crearToken(String usuario, String password) {
        response = api.crearToken(usuario, password);
    }

    public void crearReservaDePrueba() {
        String body = "{ \"firstname\":\"Deisy\", \"lastname\":\"Test\", \"totalprice\":150, " +
                "\"depositpaid\":true, \"bookingdates\": {\"checkin\":\"2026-06-01\",\"checkout\":\"2026-06-10\"}, " +
                "\"additionalneeds\":\"Breakfast\" }";
        Response creacion = api.crearReserva(body);
        bookingId = creacion.jsonPath().getInt("bookingid");
    }

    public void obtenerReservaRegistrada() {
        response = api.obtenerReserva(bookingId);
    }

    public void obtenerReservaConId(int id) {
        response = api.obtenerReserva(id);
    }

    public void guardarToken() {
        crearToken("admin", "password123");
        token = response.jsonPath().getString("token");
    }

    public void sinToken() {
        token = null;
    }

    public void actualizarReserva(String nombre, String apellido) {
        String body = String.format("{ \"firstname\":\"%s\", \"lastname\":\"%s\", \"totalprice\":150, " +
                "\"depositpaid\":true, \"bookingdates\": {\"checkin\":\"2026-06-01\",\"checkout\":\"2026-06-10\"}, " +
                "\"additionalneeds\":\"Breakfast\" }", nombre, apellido);
        response = api.actualizarReserva(bookingId, body, token);
    }

    public void validarCodigoEstado(int codigoEsperado) {
        assertThat(response.getStatusCode(), equalTo(codigoEsperado));
    }

    public void validarQueExisteElCampo(String campo) {
        assertThat(response.jsonPath().get(campo), notNullValue());
    }

    public void validarQueNoExisteElCampo(String campo) {
        assertThat(response.jsonPath().getMap("$"), not(hasKey(campo)));
    }

    public void validarValorDelCampo(String campo, String valorEsperado) {
        assertThat(response.jsonPath().getString(campo), equalTo(valorEsperado));
    }
}