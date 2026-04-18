package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.ContestQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestQuestionRepository extends JpaRepository<ContestQuestion, Long> {
}
