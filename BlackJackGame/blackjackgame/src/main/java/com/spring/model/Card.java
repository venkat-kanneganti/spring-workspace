package com.spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Card {
    private Integer CardNo;
    private String CardName;
    private Integer CardValue;

    public Card(String cardName, Integer cardValue) {
        CardName = cardName;
        CardValue = cardValue;
    }
}
