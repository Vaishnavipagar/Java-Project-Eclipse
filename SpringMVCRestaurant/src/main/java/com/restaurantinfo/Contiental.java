package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Contiental {
	@RequestMapping("/Con_main")
	public String c_main()
	{
		return "contiental_Main";
	}
	
	@RequestMapping("/cstarter")
	public String c_starter()
	{
		return "ContientalStarters";
	}
	@RequestMapping("/cmcourse")
	public String c_maincourse()
	{
		return "ContientalCourse";
	}


}
