import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;

public class Server {

    static ArrayList<Complaint> complaints = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // ================= ADD COMPLAINT =================
        server.createContext("/add", (HttpExchange exchange) -> {

            String query = exchange.getRequestURI().getQuery();

            if (query == null) {
                String response = "Invalid Request!";
                exchange.sendResponseHeaders(400, response.length());
                exchange.getResponseBody().write(response.getBytes());
                exchange.close();
                return;
            }

            String[] params = query.split("&");

            int id = Integer.parseInt(params[0].split("=")[1]);
            String desc = params[1].split("=")[1].replace("+", " ");
            String cat = params[2].split("=")[1].replace("+", " ");

            Complaint c = new Complaint(id, desc, new Category(cat));
            complaints.add(c);

            String response =
                    "<html><body>" +
                    "<h2>Complaint Added Successfully!</h2>" +
                    "<a href='http://127.0.0.1:5500/index.html'>Go Back</a>" +
                    "</body></html>";

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        // ================= VIEW COMPLAINTS =================
        server.createContext("/view", (HttpExchange exchange) -> {

            StringBuilder response = new StringBuilder();

            response.append("<html><body>");
            response.append("<h2>Complaints</h2>");

            if (complaints.isEmpty()) {
                response.append("<p>No complaints found.</p>");
            } else {
                for (Complaint c : complaints) {
                    response.append("<div style='margin-bottom:15px;'>")
                            .append("<b>ID:</b> ").append(c.getId()).append("<br>")
                            .append(c.getDetails())
                            .append("</div><hr>");
                }
            }

            response.append("<br><a href='http://127.0.0.1:5500/index.html'>Go Back</a>");
            response.append("</body></html>");

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.toString().getBytes());
            exchange.close();
        });

        // ================= UPDATE STATUS =================
        server.createContext("/update", (HttpExchange exchange) -> {

            String query = exchange.getRequestURI().getQuery();
            String[] params = query.split("&");

            int id = Integer.parseInt(params[0].split("=")[1]);
            String newStatus = params[1].split("=")[1].replace("+", " ");

            boolean found = false;

            for (Complaint c : complaints) {
                if (c.getId() == id) {
                    c.updateStatus(newStatus);
                    found = true;
                    break;
                }
            }

            String response;

            if (found) {
                response =
                        "<html><body>" +
                        "<h2>Status Updated Successfully!</h2>";
            } else {
                response =
                        "<html><body>" +
                        "<h2>Complaint Not Found!</h2>";
            }

            response += "<a href='http://127.0.0.1:5500/index.html'>Go Back</a>";
            response += "</body></html>";

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        // ================= START SERVER =================
        server.start();
        System.out.println("Server started on port 8080...");
    }
}