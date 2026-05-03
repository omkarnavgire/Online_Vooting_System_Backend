package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.UserAdmin;
import mypackage.servicess.UserAdminService;

@RestController
@RequestMapping("/api/useradmin")
@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
public class UserAdminController {
	@Autowired
	UserAdminService useradminservice;
	
	@PostMapping("/save")
	public UserAdmin savAdmin(@RequestBody UserAdmin userAdmin) {
		return useradminservice.saveUserAdmin(userAdmin);
	}
	@GetMapping("/all")
	public List<UserAdmin> getAllUsers(){
		return useradminservice.getUserAdmins();
	}
	@GetMapping("/get/{id}")
	public UserAdmin getUser(@PathVariable("id") Integer id) {
	    return useradminservice.getUserAdminById(id);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable Integer id) {
		useradminservice.deleteUser(id);
		return "User Deleted Successfully.....!";
	}
	@PostMapping("/login")
	public UserAdmin login(
	        @RequestParam("email") String email,
	        @RequestParam("password") String password) {

	    return useradminservice.login(email, password);
	}
}

//package mypackage.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import mypackage.model.UserAdmin;
//import mypackage.servicess.UserAdminService;
//import mypackage.servicess.EmailService; // ✅ NEW
//
//@RestController
//@RequestMapping("/api/useradmin")
//@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
//public class UserAdminController {
//
//    @Autowired
//    UserAdminService useradminservice;
//
//    @Autowired
//    EmailService emailService; // ✅ NEW
//
//    // ✅ REGISTER + EMAIL
//    @PostMapping("/save")
//    public UserAdmin savAdmin(@RequestBody UserAdmin userAdmin) {
//
//        UserAdmin savedUser = useradminservice.saveUserAdmin(userAdmin);
//
//        // 📧 Send Email
//        emailService.sendMail(savedUser.getEmail(), savedUser.getPassword());
//
//        return savedUser;
//    }
//
//    @GetMapping("/all")
//    public List<UserAdmin> getAllUsers(){
//        return useradminservice.getUserAdmins();
//    }
//
//    @GetMapping("/get/{id}")
//    public UserAdmin getUser(@PathVariable("id") Integer id) {
//        return useradminservice.getUserAdminById(id);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public String deleteUser(@PathVariable Integer id) {
//        useradminservice.deleteUser(id);
//        return "User Deleted Successfully.....!";
//    }
//
//    @PostMapping("/login")
//    public UserAdmin login(
//            @RequestParam("email") String email,
//            @RequestParam("password") String password) {
//
//        return useradminservice.login(email, password);
//    }
//}
