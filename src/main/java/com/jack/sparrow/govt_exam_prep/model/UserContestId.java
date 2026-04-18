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
public class UserContestId implements Serializable {

    @Column(name = "user_id")
    private long userId;

    @Column(name = "contest_id")
    private long contestId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserContestId that = (UserContestId) o;
        return userId == that.userId && contestId == that.contestId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, contestId);
    }
}
