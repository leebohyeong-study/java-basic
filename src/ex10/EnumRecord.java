package ex10;

import java.util.List;

public class EnumRecord {
    public static void main(String[] args) {
        Menu a = new Menu("아메리카노", 4500, Category.COFFEE);
        Menu b = new Menu("아메리카노", 4500, Category.COFFEE);
        Menu c = new Menu("녹차", 3000, Category.TEA);

        System.out.println(a);
        System.out.println(a.name());
        System.out.println(a.equals(b));
        System.out.println(c);

        List<Menu> menus= List.of(
                a,
                new Menu("치즈케이크", 7500, Category.DESSERT),
                new Menu("얼그레이", 7000, Category.TEA),
                new Menu("바닐라아이스크림", 5000, Category.ICECREAM)
        );
        for(Menu m:menus) {
            String tip = switch (m.category()) {
                case TEA -> "온도 80도";
                case COFFEE -> "샷 추가 가능";
                case DESSERT -> "포장 가능";
                case ICECREAM -> "얼음 포장 가능";
            };
            System.out.println(m.name() + ":" + tip);
        }

        Menu sale = a.withPrice(4000);
        System.out.println(a.price() + " -> " + sale.price());
        System.out.println(Menu.coffee("라떼", 5000).info());
    }
}
