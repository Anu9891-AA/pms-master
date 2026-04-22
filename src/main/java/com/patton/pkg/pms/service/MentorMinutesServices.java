//package com.patton.pkg.pms.service;
//
//import java.util.List;
//
//import javax.transaction.Transactional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.patton.pkg.pms.entity.MentorMinutes;
//import com.patton.pkg.pms.repository.MentorRepository;
//
//@Service
//public class MentorMinutesServices {
//
//	@Autowired
//	MentorRepository mentor;
//
//	/*** @CoreFuntions ***/
//
//	/***
//	 * @GetAllmentor to retrieve all mentor
//	 **/
//	public List<MentorMinutes> retrieveAllmentor() {
//		return mentor.findAll();
//	}
//
//	@Transactional
//	/***
//	 * @Savementor to save mentor
//	 **/
//	public MentorMinutes save(MentorMinutes act) {
//		return mentor.save(act);
//	}
//
//}
