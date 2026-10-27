package com.spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Session {

    private Integer gameNo;
    @NonNull
    private Integer playerTotal;
    @NonNull
    private Integer dealerTotal;
    private String gameResult;
}