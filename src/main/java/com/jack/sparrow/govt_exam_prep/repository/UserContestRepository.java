package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.UserContest;
import com.jack.sparrow.govt_exam_prep.model.UserContestId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserContestRepository extends JpaRepository<UserContest, UserContestId> {
}
