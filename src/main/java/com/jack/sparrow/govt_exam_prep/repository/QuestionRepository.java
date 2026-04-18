package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Query(value = "select q.* from gep_questions q" +
            " inner join gep_contest_questions cq on cq.question_id = q.question_id" +
            " where cq.contest_id = :contestId and cq.question_sequence = :sequence", nativeQuery = true)
    List<Question> getContestQuestion(@Param("contestId") long contestId, @Param("sequence") int sequence);

    /**
     * Select random 15 question based on category which is not part of the given contest
     * @param contestId - contestId of the contest
     * @param category - category of the question
     * @return List of the Questions
     */
    @Query(value = "select q.* from gep_questions q " +
            "left join gep_contest_questions cq on cq.question_id = q.question_id and cq.contest_id = :contestId " +
            "where (:contestId is null or cq.contest_id is null) and q.category = :category " +
            "order by RANDOM() limit 15", nativeQuery = true)
    List<Question> getRandomQuestion(@Param("contestId") Long contestId, @Param("category") String category);

    List<Question> findByCategory(String category);
}
