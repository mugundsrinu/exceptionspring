 package com.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

	@Query(value = "select max(salary) from employeedetails", nativeQuery = true)
	public Integer getmax();

	@Query(value = "select * from employeedetails where salary=(select max(salary)from employeedetails)", nativeQuery = true)
	public EmployeeEntity getobj();

	@Query(value = "select * from employeedetails where id=?", nativeQuery = true)
	public EmployeeEntity getval(String a);

	@Query(value = "select * from employeedetails where salary between ? and ?", nativeQuery = true)
	public List<EmployeeEntity> getsal(int a, int b);

	@Query("select max(e.salary) from EmployeeEntity e")
	public Integer getmaxi();
	
	@Query(value = "select e from EmployeeEntity e where salary=(select max(e.salary)from EmployeeEntity e)")
	public EmployeeEntity getobj1();

	
    @Query(value="select e from EmployeeEntity e where e.id=?1")
	public EmployeeEntity getval1(int a);

    @Query(value="select e from EmployeeEntity e where e.salary between :a and :b")
	public List<EmployeeEntity> gethi(@Param("a") int a,@Param("b") int b);
    
    @Query("select e.name,LENGTH(e.name) from EmployeeEntity e")
	public List<String> getlen();

    @Query(value="select e from EmployeeEntity e where e.id=?1 ")
	public EmployeeEntity getob(int a);

    @Query(value="select e from EmployeeEntity e where e.name=?1")
	public EmployeeEntity getna(String d);

    @Query(value="Select e from EmployeeEntity e where e.salary=?1")
	public EmployeeEntity getsal(int s);

//    @Query(value="select e from EmployeeEntity e where e.salary between ?1 and ?2")
//	public List<EmployeeEntity> getobid(int a, int b);
    
    @Query(value="select * from employeedetails where salary between ?1 and ?2",nativeQuery=true)
    public List<EmployeeEntity> getobid(int a,int b);
    
    
    @Query(nativeQuery = true, value = "SELECT * FROM EmployeeEntity ORDER BY salary")
    public List<EmployeeEntity> getorder();
}
