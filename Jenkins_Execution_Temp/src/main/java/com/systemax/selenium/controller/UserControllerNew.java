package com.systemax.selenium.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.systemax.selenium.model.UserNew;

@Controller
@SessionAttributes("user")
public class UserControllerNew {
	private Map<String, UserNew> users = new HashMap<>();

	@GetMapping("/loginNew")
	public String showLoginForm() {
		return "loginNew";
	}

	@PostMapping("/loginNew")
	public String login(@RequestParam String username, @RequestParam String password, Model model) {
		UserNew user = users.get(username);
		// user != null &&

		// if (!user.getPassword().equals(password)) {
		boolean flagUser = true;

		if (flagUser) {
			model.addAttribute("user", user);
			return "redirect:/homeNew";
		} else {
			model.addAttribute("error", "Invalid username or password");
			return "loginNew";
		}
	}

	@GetMapping("/homeNew")
	public String showHomePage(@ModelAttribute("user") UserNew user, Model model) {
		if (user.isAdmin()) {
			// Add logic for admin pages
			return "admin_home";
		} else {
			// Add logic for normal user home page
			return "user_home";
		}
	}

	@PostMapping("/createUserNew")
	public String createUser(@ModelAttribute("user") UserNew admin, @RequestParam String username,
			@RequestParam String password, @RequestParam(required = false) boolean isAdmin) {
		System.out.println("hi");
		if (!admin.isAdmin()) {
			return "access_denied";
			// Return an error page if non-admin triesto create user
		}

		UserNew user = new UserNew();
		user.setUsername(username);
		user.setPassword(password);
		user.setAdmin(isAdmin);

		users.put(username, user);

		return "redirect:/homeNew";
	}
}
