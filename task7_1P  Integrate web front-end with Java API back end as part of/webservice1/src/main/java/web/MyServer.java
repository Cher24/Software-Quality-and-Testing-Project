package web;

//Import necessary Jetty server classes
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.HandlerList;
import org.eclipse.jetty.server.handler.ResourceHandler;
import org.eclipse.jetty.servlet.ServletContextHandler;

//Import custom servlet classes to handle web requests
import web.handler.LoginServlet;
import web.handler.RegistrationServlet;
import web.handler.WelcomeServlet;

/**
 * HTTP server class.
 * Sets up an embedded Jetty server, serves static files, and maps servlets to URL paths.
 */
public class MyServer {

	// Port number the server will listen on
    private static int PORT = 8082;

    // Method to start the server
    public void start() throws Exception {
    	// Create a new Jetty server instance listening on the specified port
        Server server = new Server(PORT);

        // Static file handler
        ResourceHandler resourceHandler = new ResourceHandler();
        resourceHandler.setResourceBase("pages"); 
        resourceHandler.setDirectoriesListed(true);

        // Servlet handler
        ServletContextHandler servletHandler = new ServletContextHandler();
        servletHandler.addServlet(WelcomeServlet.class, "/");
        servletHandler.addServlet(LoginServlet.class, "/login");
        servletHandler.addServlet(RegistrationServlet.class, "/reg");

        // Combine both handlers (static handler goes first)
        HandlerList handlers = new HandlerList();
        handlers.addHandler(resourceHandler);
        handlers.addHandler(servletHandler);

        // Set the combined handlers for the server
        server.setHandler(handlers);

        // Print a message to the console indicating server startup
        System.out.println("Server started at http://127.0.0.1:" + PORT);
        
        // Start the server
        server.start();
    }

    // Entry point of the application
    public static void main(String[] args) throws Exception {
        new MyServer().start();
    }
}