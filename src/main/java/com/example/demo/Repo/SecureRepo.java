package com.example.demo.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.UserSecurityTable;

@Repository
public interface SecureRepo extends JpaRepository<UserSecurityTable, Long>{
	
	  Optional<UserSecurityTable> findByName(String name);

	  boolean existsByName(String name);

}
