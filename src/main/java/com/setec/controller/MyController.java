package com.setec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.setec.TelegramBot.MyTelegramBot;
import com.setec.entities.Booked;
import com.setec.repos.BookedRepo;

@Controller
public class MyController {
	
	@GetMapping({"/","/home"})
	public String home(Model mod) {
		Booked booked = new Booked(
				1,"CHHAY Samnang",
				"098752511",
				"samnang@gmail.com",
				"09/09/2025",
				"12:00 Am",
				2
				);
		mod.addAttribute("booked",booked);
		return "index";
	}
	
	@GetMapping("/about")
		public String about(){
			return "about";
		}
	
	@GetMapping ("/service")
		public String service(){
			return "service";
		}
	
	@GetMapping ("/menu")
	public String menu(){
		return "menu";
	}
	
	@GetMapping ("/reservation")
	public String reservation(Model mod) {
		Booked booked = new Booked(
				1,"CHHAY Samang",
				"081271251",
				"samnang@gmail.com",
				"09/09/2025",
				"12:00 Am",
				2
				);
		mod.addAttribute("booked",booked);
		return "reservation";
	}
	
	@GetMapping ("/testimonial")
	public String testimonial(){
		return "testimonial";
	}
	
	@GetMapping ("/contact")
	public String contact(){
		return "contact";
	}
	
	@Autowired
	private BookedRepo bookedRepo;
	
	@Autowired
	private MyTelegramBot bot;
	
	@PostMapping ("/success")
	public String success(@ModelAttribute Booked booked){
		bookedRepo.save(booked);
	    bot.message( "📌 *Booked*\n" +
	              "🆔 ID: " + booked.getId() + "\n" +
	              "👤 Name: " + booked.getName() + "\n" +
	              "📞 Phone: " + booked.getPhoneNumber() + "\n" +
	              "✉️ Email: " + booked.getEmail() + "\n" +
	              "📅 Date: " + booked.getDate() + "\n" +
	              "⏰ Time: " + booked.getTime() + "\n" +
	              "👥 Person: " + booked.getPerson()
	          );
	    return "success";
	}


}
