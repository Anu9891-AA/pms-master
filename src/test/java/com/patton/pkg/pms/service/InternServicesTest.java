package com.patton.pkg.pms.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.patton.pkg.pms.entity.Intern;

@SpringBootTest
public class InternServicesTest {

	public static long deleteId;

	@Autowired
	InternServices usr;

	@Test
	public void find_All_Interns() {
		List<Intern> Intern = usr.retrieveAllInterns();
		assertThat(Intern).asList();
	}

//	@Test
//	public void findBy_Invalid_InternId() {
//		Assertions.assertThrows(InternNotFoundException.class, () -> {
//			usr.findById(402L);
//		});
//	}

//	@Test
//	public void findBy_Valid_InternId() {
//		Intern Intern = usr.findById(30L);
//		assertThat(Intern.getInternId()).isEqualTo(30L);
//	}

	@Test
	public void save_InternId() {
		Intern Intern = new Intern();
		Intern.setFirstName("doodle");
		Intern.setLastName("google");
		Intern saved = usr.save(Intern);

		/*****
		 * check whether it is saved or not...
		 */
		assertThat(saved.getFirstName()).isEqualTo("doodle");
		assertThat(saved.getLastName()).isEqualTo("google");
	}

//	@Test
//	public void delete_Intern() {
//		/***
//		 * deleting the record...
//		 */
//		Intern Intern = usr.getInternByFirstName("testing");
//		System.out.println("Intern..." + Intern.getInternEmail());
//		System.out.println("Intern..." + Intern.getInternId());
//		usr.deleteById(Intern.getInternId());
//
//		/**
//		 * validate whether record got deleted or not...
//		 */
//		Assertions.assertThrows(InternNotFoundException.class, () -> {
//			usr.findById(Intern.getInternId());
//		});
//	}

}
