package com.jack.sparrow.govt_exam_prep.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "gep_contests")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Contest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contest_id")
    private long contestId;

    @Column(name = "contestName")
    private String contestName;

    @Column(name = "contest_start_date")
    private Timestamp contestStartDate;

    @Column(name = "contest_end_date")
    private Timestamp contestEndDate;

    @Column(name = "contest_duration")
    private int contestDuration;

    public Contest(Timestamp contestStartDate, Timestamp contestEndDate, int contestDuration) {
        this.contestStartDate = contestStartDate;
        this.contestEndDate = contestEndDate;
        this.contestDuration = contestDuration;
    }
}
