import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.*;
import java.net.URI;

public class CurrencyConverter 
{
    public static void main(String[] args) 
    {
        try 
        {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter base currency (e.g., USD): ");
            String baseCurrency = scanner.nextLine().toUpperCase();

            System.out.print("Enter target currency (e.g., INR): ");
            String targetCurrency = scanner.nextLine().toUpperCase();

            System.out.print("Enter amount to convert: ");
            double amount = scanner.nextDouble();

            // API URL
            String apiUrl = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;

            // API Call
            // URL url = new URL(apiUrl);
            URI uri = URI.create(apiUrl);
            URL url = uri.toURL();

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder apiResponse = new StringBuilder();
            while ((inputLine = in.readLine()) != null) 
            {
                apiResponse.append(inputLine);
            }
            in.close();

            // Step 4: JSON Parsing
            JSONObject jsonObject = new JSONObject(apiResponse.toString());
            JSONObject rates = jsonObject.getJSONObject("rates");

            if (!rates.has(targetCurrency)) 
            {
                System.out.println("Invalid target currency: " + targetCurrency);
                return;
            }

            double exchangeRate = rates.getDouble(targetCurrency);
            double convertedAmount = amount * exchangeRate;

            // Display result
            System.out.printf("\n%.2f %s = %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);
        } 
        catch (Exception e) 
        {
            System.out.println("Error: " + e.getMessage());
        } 
    }
}
