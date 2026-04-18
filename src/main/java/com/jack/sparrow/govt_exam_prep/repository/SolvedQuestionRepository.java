package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.SolvedQuestion;
import com.jack.sparrow.govt_exam_prep.model.SolvedQuestionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SolvedQuestionRepository extends JpaRepository<SolvedQuestion, SolvedQuestionId> {

    @Query(value = "select sq from SolvedQuestion sq " +
            "where sq.solvedQuestionId.userId = :userId and sq.contestId = :contestId")
    List<SolvedQuestion> findByUserIdAndContestId(@Param("userId") long userId, @Param("contestId") long contestId);
}
