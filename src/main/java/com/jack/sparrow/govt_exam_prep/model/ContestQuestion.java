package com.jack.sparrow.govt_exam_prep.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;


@Entity
@Table(name = "gep_contest_questions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ContestQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contest_question_id")
    private long contestQuestionId;

    @Column(name = "question_sequence")
    private int questionSeq;

    @Column(name = "contest_id", nullable = false)
    private long contestId;

    @Column(name = "question_id", nullable = false)
    private long questionId;

    public ContestQuestion(int questionSeq, long contestId, long questionId) {
        this.questionSeq = questionSeq;
        this.contestId = contestId;
        this.questionId = questionId;
    }
}
