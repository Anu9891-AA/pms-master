package com.patton.pkg.pms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.patton.pkg.pms.entity.UserTbl;

@Repository
public interface UserRepository extends JpaRepository<UserTbl, Long> {

	public static final String FIND_PASSWORD = "SELECT user_id,user_password FROM user_tbl  WHERE user_id = :id";

	/*** Delete User ****/
	@Query(value = "SELECT bucket_id e FROM bucket_tbl e WHERE e.bucket_owner_id IN (?1)", nativeQuery = true)
	@Modifying
	List<Long> getAllBucketsByUserId(List<Long> id);

	@Query("DELETE UserTbl e WHERE e.id IN (?1)")
	@Modifying
	void deleteUserByIdHard(List<Long> id);

	/**
	 * to find the user based on the userName... Dont remove this
	 * 
	 */
	UserTbl findByUserEmail(String email);

	UserTbl findByUserFirstName(String firstName);

	// softDelete the Operation in jpa...
	@Query("UPDATE UserTbl e SET e.userStatus='InActive' WHERE e.id =?1")
	@Modifying
	public int deleteUserById(Long id);

	// hardDelete the Operation in jpa...
	@Query("DELETE UserTbl e WHERE e.id =?1")
	@Modifying
	public int deleteUser(Long id);

}
