package com.meli.marketplace_api.model;

public interface IBuyer {
    
    void purchaseProduct(Long productId, Integer quantity);

}
