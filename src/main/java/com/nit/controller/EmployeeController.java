package com.nit.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.nit.entity.Employee;

@Controller
public class EmployeeController {
	
	
	@GetMapping("/sal")
	public String showForm() {
		
		return "form";
	}
	
	@GetMapping("/cal")
	public String calculateBill(@ModelAttribute Employee emp, Map<String,Object> map)
	{
		double grossSal = emp.getBasicSalary()+emp.getDa() + emp.getHra();
		 
		map.put("gross", grossSal);
		map.put("emp", emp);
		return "bill";
	}
	

}
