package com.jack.sparrow.govt_exam_prep.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "gep_user_contests")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserContest {

    @EmbeddedId
    private UserContestId userContestId;

    @Column(name = "started_at", nullable = false)
    private Timestamp startedAt;
}
