package com.cubic.contoller;

import com.cubic.controller.MessageResponse;
import com.cubic.controller.SignupDTO;
import com.cubic.service.SignupService;
import com.cubic.service.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@RestController  //@Controller +@ResponseBody
@RequestMapping("/v2")
@CrossOrigin(origins = "*")
public class SignupRestController {
	
	  @Autowired
	  AuthenticationManager authenticationManager;


	  @Autowired
	  PasswordEncoder encoder;

	  @Autowired
	  JwtUtils jwtUtils;
	
	  @PostMapping("/auth")
	  public ResponseEntity<?> authenticateUser(@Valid @RequestBody AuthDTO loginRequest) {

	    Authentication authentication = authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        //This line means you are authenticated and your role ready for u
	    SecurityContextHolder.getContext().setAuthentication(authentication);
	    
	    String jwt = jwtUtils.generateJwtToken(authentication);
	    
	    User userDetails = (User) authentication.getPrincipal();    
	    List<String> roles = userDetails.getAuthorities().stream()
	        .map(item -> item.getAuthority())
	        .collect(Collectors.toList());

	    return ResponseEntity.ok(new JwtResponse(jwt, 
	                         100L, 
	                         userDetails.getUsername(), 
	                         "nagen@gmail.com", 
	                         roles));
	  }
	
	/**
	 * GET , POST , PUT , PATCH , DELETE
	 * URI
	 * URL
	 */

	@Autowired
	private SignupService signupService;

	//http://localhost:3039/signups?sid=12 - >> Passing data as a part of query string
	//http://localhost:3039/signups/12 //Passing data as a part of uri
	@DeleteMapping("/signups/{sid}")
	@PreAuthorize("hasAuthority('ADMIN')")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public MessageResponse deleteData(@PathVariable int sid) {
		// code to fetch data from database
		signupService.deleteById(sid);
		return createMessage("Hey! your resource is deleted succcessfully.");
	}
	
	//DRY - >> Do not repeat yourself
	/**
	 * 
	 * @param message
	 * @return
	 */
	private MessageResponse createMessage(String message) {
		MessageResponse messageResponse=new MessageResponse();
		messageResponse.setCode(1);
		messageResponse.setMessage(message);
		return messageResponse;
	}
	
	
	@PatchMapping("/signups/image")
	@ResponseStatus(HttpStatus.OK)
	public MessageResponse updateImagePost(@RequestParam int sid,@RequestParam String newimage) {
		signupService.updateImage(sid , newimage );
		//show all the records
		return createMessage("Hey your images is updated succcessfully.");
	}
	

	//@RequestBody we use inside rest API - to read JSON data from incoming request body
	//and map with Java object - >> Jackson mapper
	@PostMapping("/signups")
	@ResponseStatus(HttpStatus.CREATED)
	public MessageResponse postSignup(@RequestBody SignupDTO signup) {
		signupService.save(signup);
		return createMessage("You have signed up successfully.");
	}
	
	@PutMapping("/signups")
	@ResponseStatus(HttpStatus.OK)
	public MessageResponse updateSignup(@RequestBody SignupDTO signup) {
		signupService.update(signup);
		return createMessage("You have updated data successfully.");
	}
	
	@PostMapping("/signups/changepassword")
	public Map<String,String> changepassword(@RequestParam String username) {
		boolean status = signupService.findByUsername(username);
		Map<String,String> response = new LinkedHashMap<>();
		response.put("username", username);
		response.put("status","success" );
		response.put("message", status ? 
				"Ahah username is ok!": "Hmmmm I am sorry , username does not exist!");
		return response; // this view name for JSP
	}
	
	@PatchMapping("/signups/changepassword")
	public Map<String,String> patchChangepassword(@RequestParam String username,@RequestParam String password) {
		signupService.updatePassword(username,password);
		Map<String,String> response = new LinkedHashMap<>();
		response.put("username", username);
		response.put("message","Password is updated sucessfully" );
		response.put("status","success" );
		return response; // this view name for JSP
	}
	
	
	@GetMapping("/signup")
	public SignupDTO editProfileImage(@RequestParam int sid) {
		SignupDTO signupDTO = signupService.findById(sid);
		return signupDTO; // this view name for JSP
	}
	
	@GetMapping("/signups/{sid}")
	public SignupDTO findOneProfile(@PathVariable int sid) {
		SignupDTO signup = signupService.findById(sid);
		return signup; // this view name for JSP
	}

	@GetMapping("/signups")
	public List<SignupDTO> showAllData() {
		List<SignupDTO> signups = signupService.findAll();
		return signups; // this view name for JSP
	}


}
