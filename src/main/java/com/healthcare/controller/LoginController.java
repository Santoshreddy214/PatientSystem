package com.healthcare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.healthcare.entity.User;
import com.healthcare.enums.Role;
import com.healthcare.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	static {
		System.out.println("STATIC BLOCK ");
	}
	
	{
		System.out.println("INSTANCE BLOCK");
	}
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String showLoginPage(Model model) {
		System.out.println("__________________HELLO___________________");
		model.addAttribute("user",new User());
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@ModelAttribute("user") User user,HttpSession session, Model model) {
		User dbUser=userService.getUserByUsername(user.getUsername());
		if(dbUser!=null && dbUser.getPassword().equals(user.getPassword())) {
			session.setAttribute("loggedUser", dbUser);
			
			if(dbUser.getRole()==Role.RECEPTIONIST) {
				return "redirect:/receptionist/dashboard";
			}else if(dbUser.getRole()==Role.DOCTOR) {
				return "redirect:/doctor/dashboard";
			}else if(dbUser.getRole()==Role.TECHNICIAN) {
				return "redirect:/technician/dashboard";
			}else {
				model.addAttribute("error","Unknown role!");
				return "login";
			}
		}else {
			model.addAttribute("error","Invalid username or password");
			return "login";
		}
	}
	
	@GetMapping("/logout")
		public String logout(HttpSession session) {
			session.invalidate();
			return "redirect:/";
		}
	
	
}
