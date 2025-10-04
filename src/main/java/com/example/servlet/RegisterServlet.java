package com.example.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Set response content type
		response.setContentType("text/html;charset=UTF-8");

		// Get form parameters
		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String city = request.getParameter("city");
		String zipCode = request.getParameter("zipCode");

		// Basic validation
		if (fullName == null || fullName.trim().isEmpty() || email == null || email.trim().isEmpty() || city == null
				|| city.trim().isEmpty() || zipCode == null || zipCode.trim().isEmpty()) {

			// Forward back to form with error message
			request.setAttribute("errorMessage", "All fields are required!");
			request.getRequestDispatcher("index.html").forward(request, response);
			return;
		}

		// Validate zip code format (basic US zip code validation)
		if (!zipCode.matches("\\d{5}")) {
			request.setAttribute("errorMessage", "Please enter a valid 5-digit zip code");
			request.getRequestDispatcher("index.html").forward(request, response);
			return;
		}

		// Validate email format
		if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			request.setAttribute("errorMessage", "Please enter a valid email address");
			request.getRequestDispatcher("index.html").forward(request, response);
			return;
		}

		// Process the registration (in a real app, you'd save to database here)
		try {
			// Simulate some processing time
			Thread.sleep(1000);

			// Log the registration (in real app, save to database)
			System.out.println("New registration received:");
			System.out.println("Name: " + fullName);
			System.out.println("Email: " + email);
			System.out.println("City: " + city);
			System.out.println("Zip Code: " + zipCode);
			System.out.println("Timestamp: " + new Date());
			System.out.println("---------------------------");

			// Set success message as request attribute
			String successMessage = "Thank you, " + fullName + "! Registration successful. "
					+ "Welcome to our Java Enterprise Application!";
			request.setAttribute("successMessage", successMessage);
			request.setAttribute("userData", new UserData(fullName, email, city, zipCode, new Date()));

			// Forward to a success page or back to form with success message
			request.getRequestDispatcher("index.html").forward(request, response);

		} catch (InterruptedException e) {
			e.printStackTrace();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Registration processing failed");
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Redirect POST requests or show form
		response.sendRedirect("index.html");
	}
}

// Simple data class to hold user information
class UserData {
	private String fullName;
	private String email;
	private String city;
	private String zipCode;
	private Date registrationDate;

	public UserData(String fullName, String email, String city, String zipCode, Date registrationDate) {
		this.fullName = fullName;
		this.email = email;
		this.city = city;
		this.zipCode = zipCode;
		this.registrationDate = registrationDate;
	}

	// Getters and setters
	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public String getCity() {
		return city;
	}

	public String getZipCode() {
		return zipCode;
	}

	public Date getRegistrationDate() {
		return registrationDate;
	}
}