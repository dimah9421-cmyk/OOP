
### 1. enum
`enum` (перечисление) — это специальный тип данных в Java, который позволяет создавать набор заранее определённых констант.

Он используется, когда переменная может принимать только одно значение из ограниченного списка вариантов.

Например:
enum ИмяПеречисления {
	ЗНАЧЕНИЕ1,
	ЗНАЧЕНИЕ2,
	ЗНАЧЕНИЕ3
}

### 2. Использование `enum` в операторе [[КОНСПЕКТ - switch-case в Java|switch]]

Перечисления удобно использовать вместе с оператором [[КОНСПЕКТ - switch-case в Java|switch]].

Пример:

```
enum Day {
    MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class Main {
    public static void main(String[] args) {
        Day day = Day.SUNDAY;

        switch (day) {
            case MONDAY:
                System.out.println("Начало недели");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Выходной");
                break;
            default:
                System.out.println("Рабочий день");
        }
    }
}
```
### 3. Основные методы `enum`

У перечислений есть специальные встроенные методы.

|Метод|Назначение|
|---|---|
|`values()`|Возвращает массив всех значений перечисления|
|`valueOf()`|Получает значение перечисления по имени|
|`ordinal()`|Возвращает порядковый номер значения (начиная с 0)|
|`name()`|Возвращает имя константы|
### 4. `enum` **с полями и методами**

Перечисления могут содержать поля, конструкторы и методы и
enum может быть своеобразным классом:
```
Пример:
enum Status {
    NEW("Новый"),
    PROCESSING("В обработке"),
    DONE("Завершён");

    private String description;

    Status(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

public class Main {
    public static void main(String[] args) {
        Status status = Status.PROCESSING;

        System.out.println(status.getDescription());
    }
}
```
#### 5. Преимущества `enum`

- Ограничивает возможные значения переменной.
    
- Уменьшает количество ошибок.
    
- Делает код понятнее.
    
- Удобно работает с `switch`.
    
- Позволяет добавлять собственные поля и методы.