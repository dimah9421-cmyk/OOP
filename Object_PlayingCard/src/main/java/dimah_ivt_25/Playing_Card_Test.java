package dimah_ivt_25;

import java.awt.*;

public class Playing_Card_Test{
    public static void asserts(){
        Playing_card card1 = new Playing_card(1,10);
        assert Color.BLACK.equals(card1.getCart_color()): "Ошибка: Неверный цвет карты";
        assert card1.getCart_power() == 10: "Ошибка: Неверная мощность карты";
        assert card1.getSuitCart() == 1: "Ошибка: Неверная масть карты";

        Playing_card card2 = new Playing_card(3,14);
        assert Color.RED.equals(card2.getCart_color()): "Ошибка: Неверный цвет карты";
        assert card2.getCart_power() == 14: "Ошибка: Неверная мощность карты";
        assert card2.getSuitCart() == 3: "Ошибка: Неверная масть карты";

        card1.setSuitCart(2);
        assert card1.getSuitCart() == 2: "Ошибка: Неверная масть карты";
        card2.setCart_power(6);
        assert card2.getCart_power() == 6:  "Ошибка: Неверная мощность карты";

        assert "6 ♥".equals(card2.toString()): "Ошибка, неверный возврат строки";
        assert "10 ♠".equals(card1.toString()): "Ошибка, неверный возврат строки";

        try {
            Playing_card card3 = new Playing_card(5, 10);   // Создаем объект передав в конструктор не корректные значения
            assert false : "Ошибка: Не возникло исключение при неверной масти"; // Если при вызове конструктора не вызвалось исключение,
                                                                                // то бросается другое исключение
        } catch (IllegalArgumentException e) {      // Реагируем на исключение вызванное не корректными параметрами в конструкторе
            System.out.println("Тест пройден: неверная масть обработана");
        }

        try {
            Playing_card card3 = new Playing_card(1, 20);
            assert false : "Ошибка: Не возникло исключение при неверной мощности";
        } catch (IllegalArgumentException e) {
            System.out.println("Тест пройден: неверная мощность обработана");
        }
    }
}

