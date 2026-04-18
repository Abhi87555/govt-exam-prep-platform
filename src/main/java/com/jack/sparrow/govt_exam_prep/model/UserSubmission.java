package com.jack.sparrow.govt_exam_prep.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "gep_user_submissions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "submission_id")
    private long submissionId;

    @Column(name = "user_id", nullable = false)
    private long userId;

    @Column(name = "contest_id", nullable = false)
    private long contestId;

    @Column(name = "total_correct")
    private int totalCorrect;

    @Column(name = "total_incorrect")
    private int totalIncorrect;

    @Column(name = "score")
    private double score;

    @Column(name = "submitted_at")
    private Timestamp submittedAt;

    public UserSubmission(long userId, long contestId, int totalCorrect, int totalIncorrect, double score, Timestamp submittedAt) {
        this.userId = userId;
        this.contestId = contestId;
        this.totalCorrect = totalCorrect;
        this.totalIncorrect = totalIncorrect;
        this.score = score;
        this.submittedAt = submittedAt;
    }
}
