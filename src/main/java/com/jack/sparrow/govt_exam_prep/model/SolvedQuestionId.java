package com.jack.sparrow.govt_exam_prep.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Embeddable
public class SolvedQuestionId implements Serializable {

    @Column(name = "user_id")
    private long userId;

    @Column(name = "question_id")
    private long questionId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SolvedQuestionId)) return false;
        SolvedQuestionId that = (SolvedQuestionId) o;
        return Objects.equals(getUserId(), that.getUserId()) &&
                Objects.equals(getQuestionId(), that.getQuestionId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getUserId(), getQuestionId());
    }
}