package com.patton.pkg.pms.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patton.pkg.pms.entity.Intern;
import com.patton.pkg.pms.service.InternServices;

@RestController
@RequestMapping("/pms")
public class InternController {
	@Autowired
	private InternServices intern;

	private static Logger logger = LoggerFactory.getLogger(InternController.class);

	@GetMapping("/getAllIntern")
	public List<Intern> getAllIntern() {
		return intern.retrieveAllInterns();
	}

	@PostMapping(path = "/addIntern", consumes = "application/json", produces = "application/json")
	public Intern assignBucket(@RequestBody Intern bktUser) {

//			address: "mock"
//			city: "mock"
//			country: "mock"
//			email: "mockbird@gmail.com"
//			endDate: "6/8/2020"
//			firstName: "MockTest"
//			goalId: 32
//			id: ""
//			lastName: "Test"
//			mentorName: "raj"
//			phone: "123456789"
//			skypeId: "mock@gmail.com"
//			startDate: "05/17/2020"
//			state: "mock"
//			status: true
//			techSupervisor: "Chris"
//			zipcode: "12355"

		Intern saved = intern.save(bktUser);

		// to save the GoalIntern from Goal table
		// to save the PlanIntern from Plan table
		// to save the ActionIntern from Action table

		//

		// and finally save the Intern

		return saved;
	}
}
