package springmvc.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
	
	@RequestMapping(path="/home",method=RequestMethod.GET)
	//Using Model to send data into index
	public String home(Model model) {
		System.out.println("This is Home Url");
		
		model.addAttribute("name" , "Ashish Kumar" );
		model.addAttribute("id" , 2234 );
		
		List<String> friends = new ArrayList<String>();
		friends.add("Vandana");
		friends.add("Roshni");
		friends.add("pagl");
		friends.add("ABC");
		model.addAttribute("f", friends);
		
		return "index";
	}
	
	@RequestMapping("/about")
	public String about() {
		System.out.println("This is About  Url");
		return "about";
	}
	
	@RequestMapping("/help")
	public ModelAndView help() {
		System.out.println("This is Help  Url");
		
		//Creating Object
		ModelAndView modelAndview = new ModelAndView();
		
		//setting data
		modelAndview.addObject("name",  "RajaBabu");
		modelAndview.addObject("roll",  430121010);
		LocalDateTime now = LocalDateTime.now();
		modelAndview.addObject("time", now);
		
		//marks
		List<Integer> list = new ArrayList<Integer>();
		list.add(95);
		list.add(45);
		list.add(69);
		list.add(96);
		list.add(100);
		modelAndview.addObject("marks",list);
		
		
		
		//setting view name
		modelAndview.setViewName("help");
		return modelAndview;
	}

}
