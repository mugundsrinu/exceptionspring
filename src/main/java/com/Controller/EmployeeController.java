package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.EmployeeEntity;
import com.GlobalException.IDNotFoundException;
import com.GlobalException.nameNotFoundException;
import com.GlobalException.salaryNotFoundException;
import com.Service.EmployeeService;


@RestController
@RequestMapping(value="/details/API")
public class EmployeeController {
	@Autowired
	EmployeeService es;
	@PostMapping(value="/postAll")
public String postAll(@RequestBody List<EmployeeEntity> a) {
		return es.postAll(a);
	}
	@GetMapping(value="/getall")
	public List<EmployeeEntity> getAll() {
		return es.getAll();
	}
	@GetMapping(value="/max")
	public int getmax() {
		return es.getmax();
	}
	@GetMapping(value="/sec")
	public EmployeeEntity getobj()
	{
		return es.getobj();
	}
	@GetMapping(value="/hello/{a}")
	public EmployeeEntity getval(@PathVariable String a)
	{
		return es.getval(a);
	}
	@GetMapping(value="/hai/{a}/{b}")
	public List<EmployeeEntity> getsal(@PathVariable int a,@PathVariable int b)
	{
		return es.getsal(a,b);
	}
	@GetMapping(value="/maxi")
	public int getmaxi() {
		return es.getmaxi();
	}
	@GetMapping(value="/obj")
	public EmployeeEntity getobj1()
	{
		return es.getobj1();
	}
	
	
	@GetMapping(value="/gets/{a}")
	public EmployeeEntity getval1(@PathVariable int a) {
		return es.getval1(a);
	}
	@GetMapping(value="/hi/{a}/{b}")
	public List<EmployeeEntity> gethi(@PathVariable int a,@PathVariable int b) {
		return es.gethi(a,b);
	}
	@GetMapping(value="/len")
	public List<String> getlen()  {
	return es.getlen();
}
	@GetMapping(value="/object/{a}")
	public EmployeeEntity getob(@PathVariable int a) throws IDNotFoundException {
		return es.getob(a);
	}
	@GetMapping(value="/name/{d}")
	public EmployeeEntity getna(@PathVariable String d) throws nameNotFoundException {
		return es.getna(d);
	}
	@GetMapping(value="/sal/{s}")
	public EmployeeEntity getsa(@PathVariable int s) throws salaryNotFoundException {
		return es.getsa(s);
	}
	@GetMapping(value="/obsal/{a}/{b}") 
	public List<EmployeeEntity> getobid(@PathVariable int a,@PathVariable int b) throws salaryNotFoundException {
		return es.getobid(a,b);
	}
}
