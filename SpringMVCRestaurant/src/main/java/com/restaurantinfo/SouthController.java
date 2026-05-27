package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SouthController {
	@RequestMapping("/Sou_main")
	public String m_main()
	{
		return "South_Main";
	}
	
	@RequestMapping("/Sstarter")
	public String s_starter()
	{
		return "SouthStarters";
	}
	@RequestMapping("/Smcourse")
	public String s_maincourse()
	{
		return "southmaincourse";
	}


}
