package com.bank;

import java.util.ArrayList;
import java.util.List;

public class CardService {
    public List<Card> cards = new ArrayList<>();
    private long cardId = 1;
    
    public Card createCard(String cardNumber, String ownerName, Long userId) {
        Card card = new Card();
        card.id = cardId++;
        card.cardNumber = cardNumber;
        card.ownerName = ownerName;
        card.status = "ACTIVE";
        card.balance = 0;
        card.userId = userId;
        cards.add(card);
        return card;
    }
    
    public void blockCard(Long cardId) {
        for (Card card : cards) {
            if (card.id.equals(cardId)) {
                card.status = "BLOCKED";
                break;
            }
        }
    }
    
    public List<Card> getUserCards(Long userId) {
        List<Card> userCards = new ArrayList<>();
        for (Card card : cards) {
            if (card.userId.equals(userId)) {
                userCards.add(card);
            }
        }
        return userCards;
    }
}
