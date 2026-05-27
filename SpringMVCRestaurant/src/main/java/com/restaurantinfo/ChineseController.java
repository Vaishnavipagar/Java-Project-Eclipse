package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class ChineseController {
	@RequestMapping("/Chin_main")
	public String c_main()
	{
		return "Chinese_main";
	}
	
	@RequestMapping("/chstarter")
	public String c_starter()
	{
		return "ChineseStarters";
	}
	@RequestMapping("/chmcourse")
	public String c_maincourse()
	{
		return "ChineseCourses";
	}


}
