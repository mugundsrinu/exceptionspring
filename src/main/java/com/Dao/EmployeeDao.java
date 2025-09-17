package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Entity.EmployeeEntity;
import com.Repository.EmployeeRepository;
@Repository
public class EmployeeDao {
	@Autowired
 EmployeeRepository ep;
	public String postAll(List<EmployeeEntity> a) {
		ep.saveAll(a) ;
		return "post Successfully";
	}
	public List<EmployeeEntity> getAll() {
		
		// TODO Auto-generated method stub
		return ep.findAll();
	}
	public int getmax() {
		return ep.getmax();
		 
	}
	public EmployeeEntity getobj() {
		// TODO Auto-generated method stub
		return ep.getobj();
	}
	public EmployeeEntity getval(String a) {
		// TODO Auto-generated method stub
		return ep.getval(a);
	}
	public List<EmployeeEntity> getsal(int a, int b) {
		// TODO Auto-generated method stub
		return ep.getsal(a,b);
	}
	public int getmaxi() {
		// TODO Auto-generated method stub
		return ep.getmaxi();
	}
	public EmployeeEntity getobj1() {
		// TODO Auto-generated method stub
		return ep.getobj1();
	}
	
	public EmployeeEntity getval1(int a) {
		// TODO Auto-generated method stub
		return ep.getval1(a);
	}
	public List<EmployeeEntity> gethi(int a, int b) {
		// TODO Auto-generated method stub
		return ep.gethi(a,b);
	}
	public List<String> getlen() {
		// TODO Auto-generated method stub
		return ep.getlen();
	}
	public EmployeeEntity getob(int a) {
		// TODO Auto-generated method stub
		return ep.getob(a);
	}
	public EmployeeEntity getna(String d) {
		// TODO Auto-generated method stub
		return ep.getna(d);
	}
	public EmployeeEntity getsa(int s) {
		// TODO Auto-generated method stub
		return ep.getsal(s);
	}
	public List<EmployeeEntity> getobid(int a, int b) {
		// TODO Auto-generated method stub
		return ep.getobid(a,b);
	}

}
