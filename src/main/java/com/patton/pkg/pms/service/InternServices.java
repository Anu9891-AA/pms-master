package com.patton.pkg.pms.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.patton.pkg.pms.entity.Intern;
import com.patton.pkg.pms.repository.InternRepository;

@Service
public class InternServices {

	@Autowired
	InternRepository Intern;

	/*** @CoreFuntions ***/

	/***
	 * @GetAllintern to retrieve all Interns
	 **/
	public List<Intern> retrieveAllInterns() {
		return Intern.findAll();
	}

	@Transactional
	/***
	 * @SaveIntern to save Intern
	 **/
	public Intern save(Intern gl) {
		return Intern.save(gl);
	}

}
