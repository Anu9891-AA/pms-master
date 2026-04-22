//package com.patton.pkg.pms.controller;
//
//import java.util.List;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.patton.pkg.pms.entity.MentorMinutes;
//import com.patton.pkg.pms.service.MentorMinutesServices;
//
//@RestController
//@RequestMapping("/pms")
//public class MentorController {
//	@Autowired
//	private MentorMinutesServices mm;
//
//	private static Logger logger = LoggerFactory.getLogger(MentorController.class);
//
//	@GetMapping("/getAllMentorMinutes")
//	public List<MentorMinutes> getAllAction() {
//		return mm.retrieveAllmentor();
//	}
//
//	@PostMapping(path = "/addMentorMinutes", consumes = "application/json", produces = "application/json")
//	public MentorMinutes addMentorMinutes(@RequestBody MentorMinutes bktUser) {
//		MentorMinutes saved = mm.save(bktUser);
//		return saved;
//	}
//}
