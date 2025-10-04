package com.bank;

public class BankApp {
    public static void main(String[] args) {
        CardService cardService = new CardService();
        TransferService transferService = new TransferService(cardService);
        
        Card card1 = cardService.createCard("1111222233334444", "IVAN IVANOV", 1L);
        Card card2 = cardService.createCard("5555666677778888", "IVAN IVANOV", 1L);
        
        card1.balance = 1000;
        card2.balance = 500;
        
        System.out.println("Карты пользователя:");
        for (Card card : cardService.getUserCards(1L)) {
            System.out.println(card.getMaskedNumber() + " - " + card.balance + " руб.");
        }
        
        boolean success = transferService.transfer(card1.id, card2.id, 200);
        System.out.println("Перевод: " + (success ? "успешно" : "ошибка"));
        
        System.out.println("После перевода:");
        System.out.println("Карта 1: " + card1.balance + " руб.");
        System.out.println("Карта 2: " + card2.balance + " руб.");
    }
}
