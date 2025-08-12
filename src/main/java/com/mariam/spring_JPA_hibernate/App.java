package com.mariam.spring_JPA_hibernate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mariam.spring_JPA_hibernate.config.AppConfig;
import com.mariam.spring_JPA_hibernate.entity.Student;
import com.mariam.spring_JPA_hibernate.repository.StudentDao;

/**
 * Hello world!
 *
 */
public class App {
	
	
	
    public static void main( String[] args )
    
    {
    	AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(AppConfig.class);
    	
    	StudentDao studentDaoImpl=container.getBean("studentDao",StudentDao.class );

		Student s = new Student("doaa" , 85);
    	studentDaoImpl.save(s);
    	
    }
}
