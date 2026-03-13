package mits.student_portal_backend;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class Student_service {
     private final Student_Repo sr;
     public Student_service(Student_Repo repo) {
    	 this.sr=repo;
     }
     //insert
     //register
     public Student register(Student stu) {
    	 return sr.save(stu);
     }
    	 //login
    	 public Student login(String email, String password) {
    	 Student user = sr.findByEmail(email);
    	 return (user!=null && user.getPassword().equals(password))?user:null;
    	 }
    	 //retrieve
    	 public List<Student> allusers(){
    		 return sr.findAll();
    	 }
    	 //update
    	 public Student updateStudent (Long id,Student s)
    	 {
    		 Student existing = sr.findById(id).orElse(null);
    		 if(existing !=null) {
    			 existing.setName(s.getName());
    			 existing.setEmail(s.getEmail());
    			 existing.setPassword(s.getPassword());
    			 
    			 return sr.save(existing);
    		 }
    		 return null;
    		 
    	 }
    	 
    	 //delete
    	 public void deletestudent(Long id)
    	 {
    		 sr.deleteById(id);
    	 }
}
