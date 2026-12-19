import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class CalculatorClient {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String defaultBase = "http://localhost:5000";

        System.out.print("Enter service base URL (press Enter for " + defaultBase + "): ");
        String input = scanner.nextLine().trim();
        String baseUrl = input.isEmpty() ? defaultBase : input.replaceAll("/+$", "");

        System.out.print("Enter first number (a): ");
        double a = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter second number (b): ");
        double b = Double.parseDouble(scanner.nextLine().trim());

        HttpClient client = HttpClient.newHttpClient();
        String[] ops = {"add", "subtract", "multiply", "divide"};

        System.out.println("\nCalling " + baseUrl + " ...");
        for (String op : ops) {
            String url = String.format("%s/api/%s?a=%s&b=%s", baseUrl, op, a, b);
            HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.println(op.toUpperCase() + " [" + resp.statusCode() + "] -> " + resp.body());
        }
    }
}
