package org.practice.springcoreaopandconcurrence.repository;

import org.practice.springcoreaopandconcurrence.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
