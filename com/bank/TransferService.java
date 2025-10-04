package com.bank;

public class TransferService {
    private CardService cardService;
    
    public TransferService(CardService cardService) {
        this.cardService = cardService;
    }
    
    public boolean transfer(Long fromCardId, Long toCardId, double amount) {
        Card fromCard = null;
        Card toCard = null;
        
        for (Card card : cardService.cards) {
            if (card.id.equals(fromCardId)) fromCard = card;
            if (card.id.equals(toCardId)) toCard = card;
        }
        
        if (fromCard == null || toCard == null) return false;
        if (!fromCard.status.equals("ACTIVE") || !toCard.status.equals("ACTIVE")) return false;
        if (fromCard.balance < amount) return false;
        if (!fromCard.userId.equals(toCard.userId)) return false;
        
        fromCard.balance -= amount;
        toCard.balance += amount;
        return true;
    }
}
