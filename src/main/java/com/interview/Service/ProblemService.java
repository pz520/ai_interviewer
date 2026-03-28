package com.interview.Service;

import com.interview.DTO.ProblemDTO;

import java.util.List;

public interface ProblemService {
    ProblemDTO getProblemById(String id);


    List<ProblemDTO> getProblemDTOList(String position, Integer pageNum);
}
