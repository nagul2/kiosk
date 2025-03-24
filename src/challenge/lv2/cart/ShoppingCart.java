package challenge.lv2.cart;

import challenge.lv2.discount.DiscountPolicy;
import challenge.lv2.Menu.MenuItem;

import java.util.*;
import java.util.stream.IntStream;

import static challenge.util.PriceFormatter.priceFormat;

public class ShoppingCart {

    /**
     * 장바구니 List
     * 장바구니에 등록된 아이템인 CartItem을 가지고 있음
     */
    private final List<CartItem> cart = new ArrayList<>();

    /**
     * 장바구니에 선택된 MenuItem과 수량을 저장
     * 만약 장바구니의 cartItem에 파라미터의 MenuItem이 존재한다면 기존의 수량에 수량을 추가
     *
     * @param menuItem 선택된 MenuItem
     * @param quantity 장바구니에 추가할 수량
     */
    public void addCart(MenuItem menuItem, int quantity) {

        Optional<CartItem> optionalCartItem = cart.stream()
                .filter(cartItem -> cartItem.getMenuItem().equals(menuItem))
                .findAny();

        if (optionalCartItem.isPresent()) {
            optionalCartItem.get().addQuantity(quantity);
        } else {
            cart.add(new CartItem(menuItem, quantity));
        }

        System.out.println(menuItem.getName() + " " + quantity + " 개가 장바구니에 추가 되었습니다.");
    }

    /**
     * 장바구니의 내역을 Stream으로 순회하며 출력
     * 도전 LV1에서 전체 가격을 함께 출력했던 기능을 분리하였음.
     */
    public void showCart() {
        System.out.println("[Orders]");
        cart.stream().forEach(cartItem -> System.out.printf("%-18s | %d개 | 상품 합계: ₩ %10s | %s%n",
                // itemPrice(): 수량이 반영된 개별 메뉴당 합계 가격
                cartItem.getMenuItem().getName(),
                cartItem.getCartQuantity(),
                priceFormat(cartItem.itemPrice()),
                cartItem.getMenuItem().getDescription()));
        System.out.println();
    }

    /**
     * 장바구니에 담긴 전체 금액을 포맷팅 하여 출력하고 long 타입으로 반환 (할인 전)
     *
     * @return 장바구니의 할인 전 전체 금액
     */
    public long getTotalPrice() {
        long totalPrice = cart.stream()
                .mapToLong(CartItem::itemPrice)
                .sum();

        System.out.println("[Total]");
        String priceFormat = priceFormat(totalPrice);
        System.out.println("₩ " + priceFormat);
        return totalPrice;
    }

    /**
     * 할인 정책이 적용되어 할인이 적용된 전체 금액을 반환
     * Enum의 values를 활용하여 Enum의 상수들을 꺼내고 stream()을 통해 입력받은 할인 정책과 동일한지 비교하여 맞는 할인정책을 적용
     *
     * @param totalPrice     할인 전 장바구니 전체 금액
     * @param discountNumber 입력받은 할인 정책 번호
     * @return 출력을 위한 포맷팅된 할인 적용된 총 금액
     */
    public String getDiscountPrice(long totalPrice, int discountNumber) {

        DiscountPolicy[] values = DiscountPolicy.values();
        DiscountPolicy discountPolicy = Arrays.stream(values)
                .filter(policy -> policy.getInput() == discountNumber)
                .findFirst().get();

        long discount = discountPolicy.discount(totalPrice);
        return priceFormat(totalPrice - discount);
    }

    /**
     * Stream API를 활용하여 장바구니의 특정 아이템을 삭제하는 메서드
     * 키오스크에서 입력값으로 삭제할 메뉴명을 입력 받고 Stream을 활용하여 index를 구하여
     * List인 cart에서 O(n)의 성능으로 특정 아이템을 삭제할 수 있도록 코드를 작성
     * 처음에는 cart.stream()으로 활용하려고 했으나 결과적으로 두 번 순회하게되어 성능상 이점이 없을 것 같아서 이렇게 구성하였음
     *
     * @param cancelMenuItemName 장바구니에서 삭제할 MenuItem 이름
     */
    public void deleteOneCartList(String cancelMenuItemName) {
        int index = IntStream.range(0, cart.size())
                .filter(i -> cart.get(i).getMenuItem().getName().equalsIgnoreCase(cancelMenuItemName))
                .findFirst()
                .getAsInt();

        System.out.println(cart.get(index).getMenuItem().getName() + " 가 장바구니에서 제거 되었습니다.");
        cart.remove(index);
    }

    /**
     * 장바구니 내역을 모두 삭제
     */
    public void deleteAllCart() {
        cart.clear();
    }

}
