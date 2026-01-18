package springmvc.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import springmvc.model.User;
import springmvc.service.UserService;




@Controller
public class ContactController {
	
	@Autowired
	private UserService userService;
	
	@ModelAttribute
	public void commonDataForModel(Model m) {
		m.addAttribute("Header", "Spring Is Awesome For Java Developers");
		m.addAttribute("Desc", "Home for Programmers");
		System.out.println("Adding Common Data");
	}
	
	@RequestMapping("/contact")
	public String showForm() {
		System.out.println("Creating form in Contact Url");
		
		  return "contact";
	}
	
	
	@RequestMapping(path="/processForm", method=RequestMethod.POST)
	public String handleForm(@ModelAttribute User user , Model model) {

	System.out.println(user);
	int createdUser = this.userService.createUser(user);
	model.addAttribute("msg", "User created succesFully with id : " +createdUser);
	
	if(user.getUsername().isBlank()) {
		return "redirect:/contact";
	}
	
	 return "success"; 
	
	}
}
	
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			//These Handle by @ModelAttribute so easily
			
	/*@RequestParam("email")String email,  //fetching Data into these Variables
	@RequestParam("username")String username, 
	@RequestParam("password")String password ,
	Model model )
	{
		
		
		System.out.println("This is ProcessForm Url");
		
		System.out.println("User Email : " +email);
		System.out.println("User Name : " +username);
		System.out.println("User Password : " +password);
		//process
		model.addAttribute("Name", username);  //set data into model to send in view
		model.addAttribute("Email", email);
		model.addAttribute("Userpassword", password);
		
		  return "success";   //return data into succes.jsp
	}
	//Sending data from CONTROLLER ---> VIEW
*/