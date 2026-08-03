package com.assignment.cardsbackend.service;


import com.assignment.cardsbackend.dto.CardRequest;
import com.assignment.cardsbackend.entity.Card;
import com.assignment.cardsbackend.repository.CardRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.client.RestTemplate;

import java.util.Map;


@Service
public class CardService {


    private static final Logger logger =
            LoggerFactory.getLogger(CardService.class);


    private final CardRepository cardRepository;

    private final RestTemplate restTemplate;



    public CardService(CardRepository cardRepository,
                       RestTemplate restTemplate) {

        this.cardRepository = cardRepository;
        this.restTemplate = restTemplate;
    }



    // GET API with pagination
    @Transactional(readOnly = true)
    public Page<Card> getAllCards(int page) {


        logger.info("Fetching cards page number: {}", page);


        return cardRepository.findAll(
                PageRequest.of(page, 10)
        );
    }




    // INSERT
    @Transactional
    public Card createCard(CardRequest request) {


        logger.info("Creating card for holder: {}",
                request.getCardHolderName());


        Card card = new Card();

        card.setCardNumber(request.getCardNumber());
        card.setCardHolderName(request.getCardHolderName());
        card.setCardType(request.getCardType());
        card.setStatus(request.getStatus());


        return cardRepository.save(card);
    }




    // UPDATE
    @Transactional
    public Card updateCard(Long id,
                           CardRequest request) {


        logger.info("Updating card with id: {}", id);



        Card existingCard =
                cardRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Card not found with id: " + id));



        existingCard.setCardNumber(
                request.getCardNumber());

        existingCard.setCardHolderName(
                request.getCardHolderName());

        existingCard.setCardType(
                request.getCardType());

        existingCard.setStatus(
                request.getStatus());



        return cardRepository.save(existingCard);
    }





    // External API call
    @Transactional(readOnly = true)
    public Map<String,Object> getExternalUser() {


        logger.info("Calling external user API");


        String externalUserApi =
                "https://jsonplaceholder.typicode.com/users/1";


        return restTemplate.getForObject(
                externalUserApi,
                Map.class
        );
    }

}