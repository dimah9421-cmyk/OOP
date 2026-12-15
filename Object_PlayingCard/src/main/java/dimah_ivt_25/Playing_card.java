package dimah_ivt_25;
// Класс -- структурный ссылочный тип данных


/*
    public "+" - можно обращаться везде, из любого класса
    protected "#" - можно обращаться только потомкам данного класса (наследникам)
    privet "-" - можно обращаться только внутри данного класса
 */
import java.awt.*;
import java.util.Random;

// Игральная карта
public class Playing_card {

    private int suitCart, powerCart;   // Масть и мощность карты

    // Конструктор
    /// Метод инициализирует объект с переданными данными
    /// @param suitCart1 - переданная масть карты
    /// @param powerCart1 - переданная мощность карты
    public Playing_card(int suitCart1, int powerCart1){
        setSuitCart(suitCart1);
        setCart_power(powerCart1);
    }

    // Конструктор
    /// Метод инициализирует обЪект без переданных данных
    public Playing_card() {
        Random rand = new Random(); // Инициализация генератора псевдо-случайных чисел

        int randSuit = rand.nextInt(4) + 1;   // От 1 до 4 включительно
        int randPower = rand.nextInt(9) + 6;  // От 6 до 14 включительно

        setSuitCart(randSuit);
        setCart_power(randPower);
    }

    // Сеттер для масти карты
    /// Метод записывает данные о масти в объект если данные переданы корректно
    /// Метод может кинуть исключение если переданное значение будет 4 </> 1
    /// @param Suit_card1 - переданные данный о масти карты
    public void setSuitCart(int Suit_card1){
        if ((Suit_card1 < 1) || (Suit_card1 > 4)){
            throw new IllegalArgumentException("Ошибка: Масть карты должна быть от 1 до 4");
        }
        this.suitCart = Suit_card1;
    }

    // Сеттер для мощности карты
    /// Метод записывает данные о мощности карты в объект, если данные переданы корректно
    /// Метод может кинуть исключение если переданные данные 14 </> 6
    /// @param Power_cart1 - переданные данные о мощности карты
    public void setCart_power(int Power_cart1){
        if ((Power_cart1 < 6) || (Power_cart1 > 14)){
            throw new IllegalArgumentException("Ошибка: Мощность карты должна быть от 6 до 14 ");
        }
        this.powerCart = Power_cart1;
    }

    // Геттер для масти карты
    /// Метод при вызове возвращает значение масти карты (полезно для копирования данных)
    public int getSuitCart(){ return suitCart;}

    // Геттер для мощности карты
    /// Метод при вызове возвращает значение мощности карты
    public int getCart_power(){ return powerCart;}

    // Геттер для цвета масти карты
    /// Метод при вызове возращает цвет масти карты
    public Color getCart_color(){
        // Если пики или крести, то черный
        if (suitCart == 1 || suitCart == 2){
            return Color.BLACK;
        }
        // Иначе красный
        else{
            return  Color.RED;
        }
    }

    // Преобразование данных в строку для чтения данных в строковом виде
    /// Метод при вызове возвращает строку с данными о карте
    @Override
    public String toString(){

        String Suit_cart1 = "";
        switch (this.suitCart){
            case 1: Suit_cart1 = "♣"; break;
            case 2: Suit_cart1 = "♠"; break;
            case 3: Suit_cart1 = "♥"; break;
            case 4: Suit_cart1 = "♦"; break;
        }

        String Power_cart1 = String.format("%d", powerCart);
        switch (this.powerCart){
            case 11: Power_cart1 = "J"; break;
            case 12: Power_cart1 = "Q"; break;
            case 13: Power_cart1 = "K"; break;
            case 14: Power_cart1 = "A"; break;
        }

        return String.format("%s %s", Power_cart1, Suit_cart1);
    }
}