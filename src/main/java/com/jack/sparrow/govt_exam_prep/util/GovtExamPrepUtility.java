package com.jack.sparrow.govt_exam_prep.util;

import com.jack.sparrow.govt_exam_prep.model.Question;

import java.util.HashMap;
import java.util.Map;

public class GovtExamPrepUtility {

    public static Map<String, String> getOptionMap(Question question){
        Map<String, String> optionMap = new HashMap<>();
        optionMap.put("a", question.getOptionA());
        optionMap.put("b", question.getOptionB());
        optionMap.put("c", question.getOptionC());
        optionMap.put("d", question.getOptionD());
        return optionMap;
    }
}
