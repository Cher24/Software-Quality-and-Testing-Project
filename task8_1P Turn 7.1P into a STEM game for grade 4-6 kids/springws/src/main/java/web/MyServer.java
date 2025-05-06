// Package declaration - this class is part of the 'web' package
package web;

// Import statements for Spring Boot classes
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * The @SpringBootApplication annotation marks this class as the entry point
 * for Spring Boot. It enables component scanning, auto-configuration, and
 * other Spring Boot features. The 'scanBasePackages' tells Spring where to 
 * look for components (like Controllers, Services, etc.).
 */
@SpringBootApplication(scanBasePackages = "web")
public class MyServer extends SpringBootServletInitializer {

    /**
     * This method is overridden to configure the application when it's
     * deployed to a servlet container (like Tomcat). It uses a builder
     * to point to the main application class.
     *
     * @param builder the Spring application builder
     * @return configured builder
     */
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(MyServer.class); // Pointing to the main class
    }

    /**
     * The main() method is the entry point of the Spring Boot application
     * when run as a standalone Java application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(MyServer.class); // Start the Spring Boot application
    }
}
