package com.mz3co.fleet.dataaccess.test;

import java.io.Reader;
import java.util.List;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
 
 
import com.mz3co.fleet.dataaccess.dao.EmployeeMapper;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.fleet.dataaccess.model.EmployeeExample;

public class Test {

	public static void main(String[] args) throws Exception {
		String resource = "sqlConfig.xml";     
		
		Reader reader = Resources.getResourceAsReader(resource);
		
		SqlSessionFactory sqlMapper = new SqlSessionFactoryBuilder().build(reader);
					
		SqlSession sqlSession = sqlMapper.openSession();
		EmployeeExample emp =new EmployeeExample();
		//EmployeeExample emp = new EmployeeExample();	 
		 emp.or().andEIdIsNotNull();
		try {	
			EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
			List<Employee> allRecords = mapper.selectByExample(emp);	
			 System.out.println(mapper.countByExample(emp));	
		    for (Employee e : allRecords){ 
			   System.out.println(e.geteEname());	 
		 } 
		}finally {
			sqlSession.close();
		}
    }
 
}