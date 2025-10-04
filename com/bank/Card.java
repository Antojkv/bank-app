package com.bank;

public class Card {
    public Long id;
    public String cardNumber;
    public String ownerName;
    public String status;
    public double balance;
    public Long userId;
    
    public String getMaskedNumber() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
