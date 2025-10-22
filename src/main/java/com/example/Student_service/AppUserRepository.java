package com.example.Student_service;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface AppUserRepository extends CrudRepository<AppUser, Long> {

	@Query("select a from AppUser a where a.username=:username")
	Optional<AppUser> findByUsername(String username);
}

