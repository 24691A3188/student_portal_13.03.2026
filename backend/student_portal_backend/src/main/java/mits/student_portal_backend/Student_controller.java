package mits.student_portal_backend;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http://localhost:5173/")
public class Student_controller {
  private final Student_service ss;
  public Student_controller(Student_service ser) {
  this.ss = ser;
  }
  @PostMapping("/register")
  public String register(@RequestBody Student user) {
	  ss.register(user);
	  return "user registered successfully";
	  
  }
  @PostMapping("/login")
  public String login(@RequestBody Student user ) {
	  return ss.login(user.getEmail(), user.getPassword())!=null?"login successfully":"invalid credentials";
  }
  //retrieve
  @GetMapping("/users")
  public List<Student> getallusers(){
	  return ss.allusers();
  }
  //update
  @PutMapping("/update/{id}")
  public Student updateStu(@PathVariable Long id, @RequestBody Student st) {
	  return ss.updateStudent(id, st);
  }
  
  //delete
  @DeleteMapping("/delete/{id}")
  public String deletestud(@PathVariable Long id)
  {
	  ss.deletestudent(id);
	  return "deleted successfully";
  }
}
