package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.RequestBody;

import com.Dao.EmployeeDao;
import com.Entity.EmployeeEntity;
import com.GlobalException.IDNotFoundException;
import com.GlobalException.nameNotFoundException;
import com.GlobalException.salaryNotFoundException;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao ed;

	public String postAll(List<EmployeeEntity> a) {
		// TODO Auto-generated method stub

		return ed.postAll(a);
	}

	public List<EmployeeEntity> getAll() {

		// TODO Auto-generated method stub
		return ed.getAll();
	}

	public int getmax() {
		// TODO Auto-generated method stub
		return ed.getmax();
	}

	public EmployeeEntity getobj() {
		return ed.getobj();
	}

	public EmployeeEntity getval(String a) {
		// TODO Auto-generated method stub
		return ed.getval(a);
	}

	public List<EmployeeEntity> getsal(int a, int b) {
		// TODO Auto-generated method stub
		return ed.getsal(a, b);
	}

	public int getmaxi() {
		// TODO Auto-generated method stub
		return ed.getmaxi();
	}

	public EmployeeEntity getobj1() {
		return ed.getobj1();
	}

	public EmployeeEntity getval1(int a) {
		// TODO Auto-generated method stub
		return ed.getval1(a);
	}

	public List<EmployeeEntity> gethi(int a, int b) {
		// TODO Auto-generated method stub
		return ed.gethi(a, b);
	}

	public List<String> getlen() {
		// TODO Auto-generated method stub
		return ed.getlen();
	}

	public EmployeeEntity getob(int a) throws IDNotFoundException {
		// TODO Auto-generated method
		if (ed.getob(a) == null) {
			throw new IDNotFoundException("NotFound");
		} else {
			return ed.getob(a);
		}
	}

	public EmployeeEntity getna(String d) throws nameNotFoundException {
		// TODO Auto-generated method stub
		if (ed.getna(d) == null) {
			throw new nameNotFoundException("NotDone");
		}
		return ed.getna(d);
	}

	public EmployeeEntity getsa(int s) throws salaryNotFoundException {
		// TODO Auto-generated method stub
		if (ed.getsa(s) == null) {
			throw new salaryNotFoundException("NOTFOUND");
		}
		return ed.getsa(s);
	}

	public List<EmployeeEntity> getobid(int a, int b) throws salaryNotFoundException {
		if (ed.getobid(a, b).isEmpty()) {
			throw new salaryNotFoundException("NotFound");
		} else {
			return ed.getobid(a, b);
		}
	}
}
