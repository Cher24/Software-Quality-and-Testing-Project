package web.handler;

// Import necessary classes for handling HTTP requests and Spring MVC
import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller // Marks this class as a Spring MVC controller
@RequestMapping("/") // Maps all requests starting from root URL
public class RoutingServlet {

	@GetMapping("/") // Handles GET requests to the root URL
	public String welcome() {
		System.out.println("Welcome ..."); // Log message to console
		return "view-welcome"; // Return view named 'view-welcome'
	}

	@GetMapping("/login") // Handles GET requests to '/login'
	public String loginView() {
		System.out.println("login view..."); // Log message to console
		return "view-login"; // Return view named 'view-login'
	}

	@PostMapping("/login") // Handles POST requests to '/login'
	public RedirectView login(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("login form..."); // Log form submission
		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");

		System.out.println("Username/password: " + username + ", " + password);

		RedirectView redirectView;
		if (LoginService.login(username, password, dob)) {
			redirectView = new RedirectView("/q1", true); // Redirect to question 1 if login successful
		} else {
			redirectView = new RedirectView("/login", true); // Redirect back to login page
			redirectAttributes.addFlashAttribute("message", "Incorrect credentials."); // Add error message
		}
		return redirectView;
	}

	@GetMapping("/q1") // Handles GET requests to '/q1'
	public String q1View() {
		System.out.println("q1 view..."); // Log message to console
		return "view-q1"; // Return view named 'view-q1'
	}

	@PostMapping("/q1") // Handles POST requests to '/q1'
	public RedirectView q1(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("q1 form...");
		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		RedirectView redirectView;
		try {
			double calculatedResult = MathQuestionService.q1Addition(number1, number2);
			double userResult = Double.parseDouble(resultUser);
			System.out.println("User result: " + userResult + ", answer: " + calculatedResult);

			if (calculatedResult == userResult) {
				redirectView = new RedirectView("/q2", true); // Correct answer
			} else {
				redirectView = new RedirectView("/q1", true);
				redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
			}
		} catch (NumberFormatException e) {
			// Invalid number input by user
			redirectView = new RedirectView("/q1", true);
			redirectAttributes.addFlashAttribute("message", "Please enter valid numeric values.");
		}
		return redirectView;
	}

	@GetMapping("/q2") // Handles GET requests to '/q2'
	public String q2View() {
		System.out.println("q2 view...");
		return "view-q2"; // Return view named 'view-q2'
	}

	@PostMapping("/q2") // Handles POST requests to '/q2'
	public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("q2 form..."); // Corrected from q1 form
		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		RedirectView redirectView;
		try {
			double calculatedResult = MathQuestionService.q2Subtraction(number1, number2);
			double userResult = Double.parseDouble(resultUser);
			System.out.println("User result: " + userResult + ", answer: " + calculatedResult);

			if (calculatedResult == userResult) {
				redirectView = new RedirectView("/q3", true); // Correct answer
			} else {
				redirectView = new RedirectView("/q2", true);
				redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
			}
		} catch (NumberFormatException e) {
			// Invalid number input by user
			redirectView = new RedirectView("/q2", true);
			redirectAttributes.addFlashAttribute("message", "Please enter valid numeric values.");
		}
		return redirectView;
	}

	@GetMapping("/q3") // Handles GET requests to '/q3'
	public String q3View() {
		System.out.println("q3 view...");
		return "view-q3"; // Return view named 'view-q3'
	}
}
