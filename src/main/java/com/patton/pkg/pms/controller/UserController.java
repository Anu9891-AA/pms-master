package com.patton.pkg.pms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patton.pkg.pms.auth.JwtTokenUtil;
import com.patton.pkg.pms.entity.UserTbl;
import com.patton.pkg.pms.service.UserServices;

@RestController
@RequestMapping("/pms")
public class UserController {

	private static Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
	UserServices usr;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	private PasswordEncoder bcryptEncoder;

	/** @CorefunctionsStart */

	@GetMapping("/allUsers")
	public List<UserTbl> getAllUsers(HttpServletRequest request) {
		return usr.retrieveAllUsers();
	}

	@PostMapping(path = "/addUser", consumes = "application/json", produces = "application/json")
	public UserTbl addUser(@RequestBody UserTbl user) {
		if (user.getUserId() == null) {
			user.setUserStatus("Active");
			user.setUserPassword(bcryptEncoder.encode(user.getUserPassword()));
		}
		UserTbl u = usr.save(user);
		return u;
	}

//	@PostMapping(path = "/deleteByUserId", consumes = "application/json", produces = "application/json")
//	@ResponseBody
//	public void removeUsrById(@RequestBody List<Long> usrIds) {
//		usr.d(usrIds);
//		;
//	}

	/** @Corefunctionscompleted */

}
