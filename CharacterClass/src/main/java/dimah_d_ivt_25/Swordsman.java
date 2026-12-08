package dimah_d_ivt_25;

/**
 * Класс Swordsman - наследуемый класс от класса Character
 * Класс описывающий игрового персонажа класса мечник
 */
public class Swordsman extends Character {

    /** Поля класса Swordsman:
     * armor - броня мечника
     * damage - урон от меча мечника
     */
    private int armor;
    private int damage;

    /// Конструктор для персонажа класса Swordsman
    Swordsman(){
        // Здесь происходит неявный автоматический вызов конструктора класса Character
        setArmor(50);
        setDamage(7);
    }

    /// Конструктор для персонажа мечника
    /// @param hitPoints - HP персонажа
    /// @param stamina - выносливость персонажа
    /// @param damage - урон от персонажа
    /// @param armor - броня персонажа
    Swordsman(int hitPoints, int stamina, int damage, int armor){
        super(hitPoints, stamina);     // Вызов конструкции базового класса Character c параметрами
        setDamage(damage);
        setArmor(armor);
    }

    /// set-ер брони
    public void setArmor(int armor)throws IllegalArgumentException{
         if (armor < 0 || armor > 100)
             throw new IllegalArgumentException("Броня должна быть от 0 до 100");
         this.armor = armor;
    }

    /// get-ер брони
    public int getArmor() {
        return armor;
    }

    /// set-ер урона
    public void setDamage(int damage) {
        if (damage < 0)
            throw new IllegalArgumentException("Урон должен быть больше 0");
        this.damage = damage;
    }

    /// get-ер урона
    public int getDamage() {
        return damage;
    }

    /* (из абстрактного класса абстрактный метод преобразуется в полноценный метод)
     * Метод проверяет щит и здоровье мечника и вычитает
     * полученный урон
     * Если на полученный урон достаточно щита то вычитается только из него
     * Иначе обнуляет щит и вычитает из здоровья
     * Если де суммы здоровья и щита не достаточно то все обнуляется
     */

    /// Метод уменьшающий поле объекта HP и\или armor на damage
    /// @param damage - количество полученного урона
    /// @throws IllegalArgumentException исключение бросается при damage < 0
    @Override
    public void takeDamage(int damage)throws IllegalArgumentException{
        if (damage < 0){
            throw new IllegalArgumentException("Урон должен быть больше 0");
        }
        if (getHitPoints() + getArmor() > damage) {
            if (getArmor() > damage)
                setArmor(getArmor() - damage);
            else {
                setHitPoints(getHitPoints() + getArmor() - damage);
                setArmor(0);
            }
        } else {
            setHitPoints(0);
            setArmor(0);
        }

    }

    /* (из абстрактного класса абстрактный метод преобразуется в полноценный метод)
     * Метод проверяет сумму HP и heal
     * Если > или равно 100, то HP идет до своего максимума (100)
     * Иначе просто добавляет к HP heal
     */

    /// Метод увеличивает поле HP на heal
    /// @param heal - количество исцеляемого здоровья
    /// @throws IllegalArgumentException
    @Override
    public void healing(int heal)throws IllegalArgumentException{
        if (heal < 0){
            throw new IllegalArgumentException("Исцеление должно быть больше 0");
        }
        if (getHitPoints() + heal >= 100)
            setHitPoints(100);
        else setHitPoints(getHitPoints() + heal);
    }

    /** (из абстрактного класса абстрактный метод преобразуется в полноценный метод)
     */
    /// Метод возвращает значения переменных в строковом виде
    @Override
    public String toString(){
        return String.format("%s, damage = %d, armor = %d",super.toString(), getDamage(), getArmor());
    }
}
