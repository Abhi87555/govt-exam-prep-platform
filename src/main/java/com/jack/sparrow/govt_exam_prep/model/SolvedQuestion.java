package com.jack.sparrow.govt_exam_prep.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "gep_solved_questions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SolvedQuestion {

    @EmbeddedId
    private SolvedQuestionId solvedQuestionId;

    @Column(name = "contest_id", nullable = false)
    private long contestId;

    @Column(name = "selected_option")
    private String selectedOption;

    @Column(name = "is_correct")
    private boolean isCorrect;

    @Column(name = "submitted_at")
    private Timestamp submittedAt;
}
