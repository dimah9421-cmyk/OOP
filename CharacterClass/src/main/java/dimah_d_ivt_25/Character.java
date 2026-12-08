package dimah_d_ivt_25;

/**
 * Абстрактный класс (в данной программе класс наследуемый)
 * Класс с основными полями и методами для игрового персонажа в маг. мире
 */
public abstract class Character {

    /** Поля класса Character:
     * hitPoints - количество жизней в (процентах)
     * stamina - количество выносливости персонажа
     */
    private int hitPoints;
    private int stamina;

    /* Конструктор
     * Изначально персонаж появляется с полным запасом здоровья:
     * HP = 100
     * и имеет 40 единиц выносливости
     */
    /// Метод конструктор класс Character без передаваемых значений
    Character(){
        setHitPoints(100);
        setStamina(40);
    }

    /* Конструктор
     * Этот метод может быть использован для создания персонажа
     * с меньшими или большими показателями здоровья и/или
     * выносливости персонажа
     */
    /// Метод конструктор класса Character с передаваемыми значениями
    /// @param hitPoints - переданный параметр здоровья персонажа
    /// @param stamina - переданный параметр выносливости персонажа
    Character(int hitPoints, int stamina)throws IllegalArgumentException{
        setHitPoints(hitPoints);
        setStamina(stamina);
    }

    /// get-ер HP возращает количество жизней персонажа
    public int getHitPoints() {
        return hitPoints;
    }

    /// set-ер HP безопасно записывает значение HP в поле объекта
    /// @param hitPoints - переданное значение HP
    /// @throws IllegalArgumentException - брошенное исключение при передаче отрицательного числа или числа больше 100
    public void setHitPoints(int hitPoints)throws IllegalArgumentException{
        if(hitPoints < 0 || hitPoints > 100)
            throw new IllegalArgumentException("HP должно быть от 0 до 100");
        this.hitPoints = hitPoints;
    }

    /// get-ер Stamina возращает количество выносливости
    public int getStamina() {
        return stamina;
    }

    /// set-ер Stamina безопасно записывает значение stamina в поле объекта
    /// @param stamina - переданное значение выносливости
    /// @throws IllegalArgumentException - брошенное исключение при передаче отрицательного числа или числа больше 120
    public void setStamina(int stamina) {
        if (stamina < 0 || stamina > 120)
            throw new IllegalArgumentException("Выносливость должна быть больше 0");
        this.stamina = stamina;
    }

    /*
     * Метод исцеления персонажа (добавляет к полю объекта HP + очки)
     * Персонаж может лечиться с помощью магии или зелей
     */
    /// Абстрактный метод (в классах наследниках необходимо реализовать)
    /// @param heal - количество исцеляемого здоровья
    public abstract void healing(int heal);

    /*
     * Метод получения персонажем урон (отнимает от поля объекта HP - очки)
     * Персонаж может получить урон от NPS или монстров
     */
    /// Аюстрактный метод (в классах наследниках необходимо реализовать)
    /// @param damage - количество полученного урона
    public abstract void takeDamage(int damage);

    /// Метод возвращает в виде строки показатели stamina и HP
    @Override
    public String toString() {
        return String.format("stamina = %d, hitPoints = %d", stamina, hitPoints);
    }
}
