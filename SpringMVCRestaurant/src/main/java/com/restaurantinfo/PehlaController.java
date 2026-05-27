package com.restaurantinfo;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PehlaController {
	@RequestMapping("/")
	public String indexPage()
	{
		return "index";
	}
	
	@RequestMapping("/welcome")
	public String welcomePage()
	{
		return "Welcome";
	}
	
	@RequestMapping("/login")
	public String loginpage() {
		
		return "LoginPage";
	}
	@RequestMapping("/home")
//	public String homePage(HttpServletRequest request,Model model) {
	public String homePage(@RequestParam("uname")String name,@RequestParam("upass")String pass,Model model) {
		
//		String name=request.getParameter("uname");
//		String pass=request.getParameter("upass");
		
		if(name.equals("Vaishnavi") && pass.equals("Vaishu@123"))
		{
			String msg="Welcome "+name+" to MarathWada.";
			model.addAttribute("message", msg);
			return "Home";
		}
		else {
			return "ErrorLogin";
			
		}
		
		
	  
	}

}
