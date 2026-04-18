package com.jack.sparrow.govt_exam_prep.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
select
    username,
    score,
    DENSE_RANK() OVER (ORDER BY gus.score DESC) AS rank
from
    gep_user_submissions gus
    inner join gep_users gu  on gu.user_id = gus.user_id
    inner join gep_contests gc on gc.contest_id = gus.contest_id
where
    gc.contest_date = (select max(contest_date) from gep_contests)
order by
    gus.score desc;
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LeaderBoard {

    private String username;

    private double score;

    private int rank;
}
