package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class NorthController {
	@RequestMapping("/Nor_main")
	public String N_main()
	{
		return "North_Main";
	}
	
	@RequestMapping("/nstarter")
	public String N_starter()
	{
		return "NorthStarters";
	}
	@RequestMapping("/nmcourse")
	public String N_maincourse()
	{
		return "Northcourse";
	}

}
