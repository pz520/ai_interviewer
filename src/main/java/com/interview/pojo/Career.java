package com.interview.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Career {

    private String uuid;
    private String careerName;
    private String introduction;
    private String task;
}
