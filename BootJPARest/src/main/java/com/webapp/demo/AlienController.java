package com.webapp.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import jakarta.websocket.server.PathParam;

@Controller
public class AlienController {
	
	@Autowired
	AlienRepo repo;
	
	@RequestMapping("createAlien")
	public String createalien() {
		System.out.println("Hello alien");
		return "alien.jsp";
	}
	
	//@ResponseBody
	@RequestMapping("addAlien")
	public String addAlien(Alien alien) {
		System.out.println("Hello Create alien");
		repo.save(alien);
		return "alien.jsp";
	}
	
	@RequestMapping("aliens")
	@ResponseBody                
	public List<Alien> getallaliens(){
		return repo.findAll();
	}
	
	@RequestMapping("aliens/{aid}")
	@ResponseBody                
	public Optional<Alien> getalienbyid(@PathVariable("aid") int id){
		System.out.println("inside getalienbyid");
		return repo.findById(id);
	}
	
	@RequestMapping("getAlien")
	public ModelAndView getAlien(@RequestParam int aid) {
		System.out.println("Hello Get alien");
		ModelAndView mv=new ModelAndView("showalien.jsp");
		Alien alien=repo.findById(aid).orElse(new Alien());
		mv.addObject(alien);
		
//		System.out.println(repo.findByTech("java"));
//		System.out.println(repo.findByaidGreaterThan(100));
//		System.out.println(repo.findByTechSorted("java"));
		return mv;
	}
	
	@ResponseBody
	@RequestMapping("deleteAlien")
	public String deleteAlien(@RequestParam int aid) {
		System.out.println("Hello Delete alien");
		repo.deleteById(aid);
		return "Record deleted successfully";
	}
	
	@ResponseBody
	@RequestMapping("updateAlien")
	public String updateAlien(Alien alien) {
		System.out.println("Hello Update alien");
		repo.save(alien);
		return "Record Updated successfully";
	}
}
