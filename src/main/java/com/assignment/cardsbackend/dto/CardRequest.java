package com.assignment.cardsbackend.dto;

import lombok.Data;

@Data
public class CardRequest {

    private String cardNumber;

    private String cardHolderName;

    private String cardType;

    private String status;
}
