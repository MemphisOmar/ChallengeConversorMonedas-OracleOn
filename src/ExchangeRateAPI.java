import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateAPI {
    private static final String API_KEY = "2480baf2a2195989187b00c3";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static double obtenerTasaDeCambio(String monedaOrigen, String monedaDestino) {
        try {
            HttpClient cliente = HttpClient.newHttpClient();
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(new URI(API_URL + monedaOrigen))
                    .build();

            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                JsonObject json = JsonParser.parseString(respuesta.body()).getAsJsonObject();
                return json.getAsJsonObject("conversion_rates")
                        .get(monedaDestino)
                        .getAsDouble();
            }
        } catch (Exception e) {
            System.out.println("Error al conectar con la API");
        }
        return 0;
    }

    public static double convertir(double cantidad, String monedaOrigen, String monedaDestino) {
        double tasa = obtenerTasaDeCambio(monedaOrigen, monedaDestino);
        return cantidad * tasa;
    }
}
