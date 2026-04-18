package com.jack.sparrow.govt_exam_prep.repository;

import com.jack.sparrow.govt_exam_prep.model.UserSubmission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaderBoardRepository extends JpaRepository<UserSubmission, Long> {

    @Query(value = "select username, score, DENSE_RANK() OVER (ORDER BY gus.score DESC) AS rank " +
            "from gep_user_submissions gus " +
            "inner join gep_users gu  on gu.user_id = gus.user_id " +
            "inner join gep_contests gc on gc.contest_id = gus.contest_id " +
            "where gc.contest_date = (select max(contest_date) from gep_contests) " +
            "order by gus.score desc;", nativeQuery = true)
    List<Object[]> fetchLeaderBoard();

    @Query(value = "select username, score, DENSE_RANK() OVER (ORDER BY gus.score DESC) AS rank " +
            "from gep_user_submissions gus " +
            "inner join gep_users gu  on gu.user_id = gus.user_id " +
            "inner join gep_contests gc on gc.contest_id = gus.contest_id " +
            "where gc.contest_date = (select max(contest_date) from gep_contests) " +
            "order by gus.score desc;",
            countQuery = "select count(*) " +
            "from gep_user_submissions gus " +
            "inner join gep_users gu  on gu.user_id = gus.user_id " +
            "inner join gep_contests gc on gc.contest_id = gus.contest_id " +
            "where gc.contest_date = (select max(contest_date) from gep_contests);", nativeQuery = true)
    Page<Object[]> fetchLeaderBoard(Pageable pageable);

    @Query(value = "select username, score, DENSE_RANK() OVER (ORDER BY gus.score DESC) AS rank " +
            "from gep_user_submissions gus " +
            "inner join gep_users gu  on gu.user_id = gus.user_id " +
            "inner join gep_contests gc on gc.contest_id = gus.contest_id " +
            "where gc.contest_date = (select max(contest_date) from gep_contests) " +
            "and gu.user_id = :userId " +
            "order by gus.score desc;", nativeQuery = true)
    List<Object[]> fetchRank(@Param("userId") long userId);
}
