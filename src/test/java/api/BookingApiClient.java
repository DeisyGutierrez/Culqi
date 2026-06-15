package api;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.http.ContentType.JSON;

public class BookingApiClient {

    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    public Response crearToken(String usuario, String password) {
        String body = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", usuario, password);
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType(JSON)
                .body(body)
                .post("/auth");
    }

    public Response crearReserva(String body) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType(JSON)
                .body(body)
                .post("/booking");
    }

    public Response obtenerReserva(int bookingId) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .get("/booking/" + bookingId);
    }

    public Response actualizarReserva(int bookingId, String body, String token) {
        var request = SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType(JSON);

        if (token != null) {
            request.cookie("token", token);
        }

        return request.body(body).put("/booking/" + bookingId);
    }
}