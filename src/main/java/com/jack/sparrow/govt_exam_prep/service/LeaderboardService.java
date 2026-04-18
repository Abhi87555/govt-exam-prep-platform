package com.jack.sparrow.govt_exam_prep.service;

import com.jack.sparrow.govt_exam_prep.repository.LeaderBoardRepository;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.view.response.LeaderBoardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {

    @Autowired
    private LeaderBoardRepository leaderBoardRepository;

    public List<RestModel> getLeaderBoard(){
        List<Object[]> leaderBoardList = leaderBoardRepository.fetchLeaderBoard();

        return leaderBoardList.stream().map(l -> new LeaderBoardResponse((String)l[1], (double) l[2],
                (int) l[3]))
                .collect(Collectors.toList());
    }

    public List<RestModel> getLeaderBoardPaginated(int page, int size){
        Pageable top50 = PageRequest.of(page, size);
        Page<Object[]> leaderBoardList = leaderBoardRepository.fetchLeaderBoard(top50);

        return leaderBoardList.stream().map(l -> new LeaderBoardResponse((String)l[1], (double) l[2],
                (int) l[3]))
                .collect(Collectors.toList());
    }

    public LeaderBoardResponse getYourRank(long userId){
        List<Object[]> yourRankList = leaderBoardRepository.fetchRank(userId);

        if (yourRankList.isEmpty()) {
            throw new RuntimeException("Contest not attempted");
        }

        Object[] yourRank = yourRankList.get(0);

        return new LeaderBoardResponse((String) yourRank[1], (double) yourRank[2],
                (int) yourRank[3]);
    }
}
