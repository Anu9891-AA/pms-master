package com.patton.pkg.pms.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.patton.pkg.pms.entity.UserTbl;
import com.patton.pkg.pms.repository.UserRepository;

@Service
public class UserServices {

	@Autowired
	UserRepository usr;

	/*** @CoreFuntions ***/

	/***
	 * @GetAllUsers to retrieve all User
	 **/
	public List<UserTbl> retrieveAllUsers() {
		return usr.findAll();
	}

	@Transactional
	/***
	 * @SaveUser to save User
	 **/
	public UserTbl save(UserTbl user) {
		return usr.save(user);
	}

	/**
	 * @DeleteUser delete bucket and its children's 1) get all bucket with owener id
	 *             2) call the deleteById In bucketService 3) delete the user...
	 **/
//	@Transactional
//	public void deleteUsers(List<Long> ids) {
//		List<Long> users = usr.getAllBucketsByUserId(ids);
//		bkt.deleteBuckets(users);
//		usr.deleteUserByIdHard(ids);
//	}

	/***
	 * @authentication
	 ***/
	public UserTbl getUserByEmail(String email) {
		UserTbl user = usr.findByUserEmail(email);
		return user;
	}

	/*** @CoreFunctions Completed ***/

}
