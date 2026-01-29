package com.app.EmployeeInfo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.app.EmployeeInfo.DTO.EmployeeDTO;
import com.app.EmployeeInfo.Model.Employee;
import com.app.EmployeeInfo.Repository.EmployeeRepository;
import com.app.EmployeeInfo.Service.EmployeeService;

@Controller
public class MainController {
	
	@Autowired
	private EmployeeService  employeeService;
	
	@Autowired
	private EmployeeRepository employeeRepo;

//	@GetMapping("/AboutUs")
//	public String ShowAboutUs() {
//		return "aboutus";
//	}
	
	@GetMapping("/")
	public String ShowIndex(Model model) {
		
		List<Employee> employees = employeeRepo.findAll();
		model.addAttribute("employees", employees);
		return "index";
	}
	
	@GetMapping("/AddEmployee")
	public String ShowAddEmployee(Model model) {
		
		EmployeeDTO dto=new EmployeeDTO();
		model.addAttribute("dto", dto);
		return "AddEmployee";
	}
	
	@PostMapping("/AddEmployee")
	public String AddEmployee(EmployeeDTO dto, RedirectAttributes attributes) {
		
		try {
			
			if(employeeRepo.existsByEmail(dto.getEmail())) {
				attributes.addFlashAttribute("msg", "Already Exist!");
				return "redirect:/AddEmployee";
			}
			
			employeeService.saveEmployee(dto);
			attributes.addFlashAttribute("msg", "Employee Successfully Added");
			//System.out.println("Successfully Saved");
		}catch(Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			//System.out.println("Error: "+e.getMessage());
		}
		return "redirect:/AddEmployee";
	}
	
	
	@GetMapping("/Delete/{id}")
	public String DeleteEmployee(@PathVariable long id) {
		
		employeeRepo.deleteById(id);
		return "redirect:/";
	}
	
	@PostMapping("/EditEmployee")
	public String EditEmployee(@RequestParam("id") long id, EmployeeDTO dto, RedirectAttributes attributes) {
		
		try {
			employeeService.updateEmployee(id, dto);
			attributes.addFlashAttribute("msg", "Update Successfully");
		}catch(Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
		}
		return "redirect:/";
	}
}
