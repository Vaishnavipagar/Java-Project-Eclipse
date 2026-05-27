package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Punjabi {
	@RequestMapping("/Pun_main")
	public String p_main()
	{
		return "Punjabi_main";
	}
	
	@RequestMapping("/pstarter")
	public String p_starter()
	{
		return "PunjabiStarters";
	}
	@RequestMapping("/pmcourse")
	public String p_maincourse()
	{
		return "PunjabiCourses";
	}

}
