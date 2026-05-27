package com.restaurantinfo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MaharashtraController {
	@RequestMapping("/maha_main")
	public String m_main()
	{
		return "Maharashtra_Main";
	}
	
	@RequestMapping("/mstarter")
	public String m_starter()
	{
		return "MahaStarters";
	}
	@RequestMapping("/mmcourse")
	public String m_maincourse()
	{
		return "MahaMainCourse";
	}

}
