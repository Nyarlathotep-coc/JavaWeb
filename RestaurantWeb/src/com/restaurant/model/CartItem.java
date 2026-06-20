package com.restaurant.model;

import java.math.BigDecimal;

public class CartItem {
    private Menu menu;
    private int quantity;

    public CartItem() {}

    public CartItem(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        if (menu == null || menu.getPrice() == null) {
            return new BigDecimal("0");
        }
        return menu.getPrice().multiply(new BigDecimal(quantity));
    }
}
