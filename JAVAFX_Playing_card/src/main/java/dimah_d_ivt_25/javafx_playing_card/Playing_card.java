package dimah_d_ivt_25.javafx_playing_card;
// Класс -- структурный ссылочный тип данных


/*
    public "+" - можно обращаться везде, из любого класса
    protected "#" - можно обращаться только потомкам данного класса (наследникам)
    privet "-" - можно обращаться только внутри данного класса
 */

import java.util.ArrayList;
import java.util.Random;

// Игральная карта
public class Playing_card {

    private int Suit_cart, Power_cart;   // Масть и мощность карты

    // Конструктор
    /// Метод инициализирует объект с переданными данными
    /// @param suit_cart1 - переданная масть карты
    /// @param power_cart1 - переданная мощность карты
    public Playing_card(int suit_cart1, int power_cart1){
        setSuit_cart(suit_cart1);
        setCart_power(power_cart1);
    }

    // Конструктор
    /// Метод инициализирует обЪект без переданных данных
    public Playing_card() {
        Random rand = new Random(); // Инициализация генератора псевдо-случайных чисел

        int randSuit = rand.nextInt(4) + 1;   // От 1 до 4 включительно
        int randPower = rand.nextInt(9) + 6;  // От 6 до 14 включительно

        setSuit_cart(randSuit);
        setCart_power(randPower);
    }

    // Сеттер для масти карты
    /// Метод записывает данные о масти в объект если данные переданы корректно
    /// Метод может кинуть исключение если переданное значение будет 4 </> 1
    /// @param Suit_card1 - переданные данный о масти карты
    public void setSuit_cart(int Suit_card1){
        if ((Suit_card1 < 1) || (Suit_card1 > 4)){
            throw new IllegalArgumentException("Ошибка: Масть карты должна быть от 1 до 4");
        }
        this.Suit_cart = Suit_card1;
    }

    // Сеттер для мощности карты
    /// Метод записывает данные о мощности карты в объект, если данные переданы корректно
    /// Метод может кинуть исключение если переданные данные 14 </> 6
    /// @param Power_cart1 - переданные данные о мощности карты
    public void setCart_power(int Power_cart1){
        if ((Power_cart1 < 6) || (Power_cart1 > 14)){
            throw new IllegalArgumentException("Ошибка: Мощность карты должна быть от 6 до 14 ");
        }
        this.Power_cart = Power_cart1;
    }

    // Геттер для масти карты
    /// Метод при вызове возвращает значение масти карты (полезно для копирования данных)
    public int getSuit_cart(){ return Suit_cart;}

    // Геттер для мощности карты
    /// Метод при вызове возвращает значение мощности карты
    public int getCart_power(){ return Power_cart;}

    // Геттер для цвета масти карты
    /// Метод при вызове возращает цвет масти карты
    public String getCart_color(){
        // Если пики или крести, то черный
        if (Suit_cart == 1 || Suit_cart == 2){
            return  "Черный";
        }
        // Иначе красный
        else{
            return  "Красный";
        }
    }

    // Преобразование данных в строку для чтения данных в строковом виде
    /// Метод при вызове возвращает строку с данными о карте
    @Override
    public String toString(){

        String Suit_cart1 = "";
        switch (this.Suit_cart){
            case 1: Suit_cart1 = "Крести";break;
            case 2: Suit_cart1 = "Пики";  break;
            case 3: Suit_cart1 = "Черви"; break;
            case 4: Suit_cart1 = "Бубны"; break;
        }

        String Color1 = getCart_color();

        String Power_cart1 = String.format("%d",Power_cart);
        switch (this.Power_cart){
            case 11: Power_cart1 = "Валет"; break;
            case 12: Power_cart1 = "Дама";  break;
            case 13: Power_cart1 = "Король";break;
            case 14: Power_cart1 = "Туз";   break;
        }

        return String.format("Масть %s; Карта %s; Цвет %s;", Suit_cart1, Power_cart1, Color1);
    }
}