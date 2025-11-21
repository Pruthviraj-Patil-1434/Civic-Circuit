package com.spring.civic.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.spring.civic.model.UserDetails;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails, String> {

	UserDetails findByEmail(String email);

}
