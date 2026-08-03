package com.assignment.cardsbackend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_number", nullable = false)
    private String cardNumber;

    @Column(name = "card_holder_name", nullable = false)
    private String cardHolderName;

    @Column(name = "card_type")
    private String cardType;

    @Column(name = "status")
    private String status;


    public Card() {
    }


    public Card(String cardNumber, String cardHolderName,
                String cardType, String status) {

        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cardType = cardType;
        this.status = status;
    }


    public Long getId() {
        return id;
    }


    public String getCardNumber() {
        return cardNumber;
    }


    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }


    public String getCardHolderName() {
        return cardHolderName;
    }


    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }


    public String getCardType() {
        return cardType;
    }


    public void setCardType(String cardType) {
        this.cardType = cardType;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }
}