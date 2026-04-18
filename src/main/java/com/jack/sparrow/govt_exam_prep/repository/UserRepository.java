package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
