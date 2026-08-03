package com.assignment.cardsbackend.contoller;


import com.assignment.cardsbackend.dto.CardRequest;
import com.assignment.cardsbackend.entity.Card;
import com.assignment.cardsbackend.service.CardService;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import org.springframework.data.domain.Page;


import java.util.Map;



@RestController
@RequestMapping("/cards")
public class CardController {


    private final CardService cardService;



    public CardController(CardService cardService) {

        this.cardService = cardService;
    }




    // GET API with Pagination
    @GetMapping
    public ResponseEntity<Page<Card>> getCards(
            @RequestParam(defaultValue = "0") int page) {


        return ResponseEntity.ok(
                cardService.getAllCards(page)
        );
    }





    // CREATE CARD
    @PostMapping
    public ResponseEntity<Card> createCard(
            @RequestBody CardRequest request) {


        return ResponseEntity.ok(
                cardService.createCard(request)
        );
    }





    // UPDATE CARD
    @PutMapping("/{id}")
    public ResponseEntity<Card> updateCard(
            @PathVariable Long id,
            @RequestBody CardRequest request) {


        return ResponseEntity.ok(
                cardService.updateCard(id, request)
        );
    }





    // External API Integration
    @GetMapping("/external")
    public ResponseEntity<Map<String,Object>> getExternalUser() {


        return ResponseEntity.ok(
                cardService.getExternalUser()
        );
    }

}