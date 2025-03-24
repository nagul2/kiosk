package challenge.lv2.cart;

import challenge.lv2.Menu.MenuItem;

import java.util.Objects;

public class CartItem {

    private final MenuItem menuItem;
    private int cartQuantity;

    public CartItem(MenuItem menuItem, int cartQuantity) {
        this.menuItem = menuItem;
        this.cartQuantity = Math.abs(cartQuantity);
    }

    public CartItem addQuantity(int quantity) {
        cartQuantity += Math.abs(quantity);
        return this;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getCartQuantity() {
        return cartQuantity;
    }

    public long itemPrice() {
        return menuItem.getPrice() * cartQuantity;
    }
}
