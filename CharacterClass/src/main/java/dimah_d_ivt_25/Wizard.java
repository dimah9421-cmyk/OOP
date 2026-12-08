package dimah_d_ivt_25;

/**
 * Класс Wizard - наследуемый класс от класса Character
 * Класс описывающий игрового персонажа класса маг
 */
public class Wizard extends Character {

    /** Поля класса Wizard:
     * mama - количество маны мага
     * damageOfMagic - магический урон
     */
    private int mana;
    private int damageOfMagic;

    /// Конструктор для персонажа класса Wizard
    Wizard(){
        setMana(100);
        setDamageOfMagic(20);
    }

    /// Конструктор для персонажа класса Wizard
    /// @param hitPoints - HP персонажа
    /// @param stamina - выносливость персонажа
    /// @param mana - количество маны мага
    /// @param damageOfMagic - магический урон от атаки
    Wizard(int hitPoints, int stamina, int mana, int damageOfMagic){
        super(hitPoints, stamina);
        setMana(mana);
        setDamageOfMagic(damageOfMagic);
    }

    /// get-ер маны
    public int getMana() {
        return mana;
    }

    /// set-ер маны
    /// @param mana - количество маны мага
    public void setMana(int mana) {
        if (mana < 0 || mana > 100)
            throw new IllegalArgumentException("Мана должна быть от 0 до 100");
        this.mana = mana;
    }

    /// get-ер магического урона
    public int getDamageOfMagic() {
        return damageOfMagic;
    }

    /// set-ер магического урона
    public void setDamageOfMagic(int damageOfMagic) {
        if (damageOfMagic < 0)
            throw new IllegalArgumentException("Урон должен быть больше 0");
        this.damageOfMagic = damageOfMagic;
    }

    /// Метод получения урона и изменение количества HP
    /// @param damage - количество полученного урона
    @Override
    public void takeDamage(int damage){
        if (damage < 0)
            throw new IllegalArgumentException("Урон должен быть больше 0");

        if (getHitPoints() > damage)
            setHitPoints(getHitPoints() - damage);
        else setHitPoints(0);
    }

    /// Метод восстановления HP
    /// @param heal - количество исцеляемого здоровья
    @Override
    public void healing(int heal) {
        if (heal < 0)
            throw new IllegalArgumentException("исцеление должно быть больше 0");

        if (getHitPoints() + heal < 100)
            setHitPoints(getHitPoints() + heal);
        else setHitPoints(100);
    }

    /// Метод возвращающий строну со всеми значениями в полях объекта класса
    @Override
    public String toString(){
        return String.format("%s, mana = %d, damageOfMagic = %d",super.toString(), getMana(), getDamageOfMagic());
    }
}
