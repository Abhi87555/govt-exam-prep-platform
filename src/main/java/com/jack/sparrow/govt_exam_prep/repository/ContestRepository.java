package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.Contest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestRepository extends JpaRepository<Contest, Long> {

    @Query(value = "select c from Contest c where c.contestStartDate = (select max(c2.contestStartDate) from Contest c2)")
    Contest getLatestContest();
}
