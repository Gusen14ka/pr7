
class Shape{}

class Circle extends Shape{}

public class Main {
    public static void main(String[] args){
        int a = 10, b = 5;
        long L = 1L;
        double x = 5.5;
        float f = 2.1f;
        char c1 = 'A', c2 = 'B';
        boolean t = true, fz = false;

        // = и составные присваивания += -= *= /= %=
        int sum = a + b; // =
        a += 5; // a = a + 5
        b -= 1; // b = b - 1
        a *= 2; // a = a * 2
        a /= 3; // a = a / 3 (целочисленное деление, тк a - int)
        b %= 2; // b = b % 2

        // ?: (тернарный)
        int max = (a > b) ? a : b;

        // Логические || && (работают с boolean)
        boolean any = t || fz; // логическое или
        boolean all  = t && (a > 0); // логическое и

        // Побитовые | ^ & (с целыми типами), если применены к boolean, то работают как логические
        int p = 6;  // 110
        int q = 3;  // 011
        int bor = p | q;   // побитовое OR -> 111 (7)
        int bxor = p ^ q;  // побитовое XOR -> 101 (5)
        int band = p & q;  // побитовое AND -> 010 (2)

        boolean boolOr  = (a > b) | (p < q); // одна | — логическое/побитовое OR, без short-circuit (boolean)
        boolean boolAnd = (a > b) & (p < q); // & без short-circuit
        // short-circuit - ленивое вычисление, если первый операнд  уже даёт ответ для всего выражения
        // то второй операнд не будет вычислен

        // == (для примитивов сравнение по значению), != аналогично
        boolean eqInt = (a == b);
        boolean neqInt = (a != b);

        // Сравнения > >= < <=
        boolean gt = a > b;
        boolean ge = a >= b;
        boolean lt = a < b;
        boolean le = a <= b;

        // Сдвиги >> >>> <<
        int s1 = -16;
        int right = s1 >> 2;   // арифметический сдвиг вправо (-16 >> 2 = -4) - сохраняет старший бит (то есть знак)
        int uright = s1 >>> 2; // логический сдвиг вправо (для положительных = тоже 4) - заполняет нулями
        int left = s1 << 1;    // сдвиг влево (-16 << 1 = -32)

        // Арифметика + - * / %
        b = 5;
        int add = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mod = a % b; // остаток от деления

        // ++ и -- (префиксная и постфиксная формы)
        int i = 0;
        int pre = ++i; // i сначала увеличивается до 1, pre = 1
        i = 0;
        int post = i++; // post = 0, потом i становится 1

        int j = 5;
        int preDec = --j; // j->4, preDec=4
        j = 5;
        int postDec = j--; // postDec=5, j->4

        // Битовый побитовый унарный ~ и логический унарный !
        int negBits = ~p;   // побитовое отрицание
        boolean notT = !t;  // логическое отрицание

        // Скобки ( ) и доступ по индексу [ ] (массивы / строки)
        int[] arr = {10, 20, 30};
        int v0 = arr[1];     // [ ] доступ к элементу
        int expr = (a + b) * (int)x;

        // Примеры с float/double/long/char
        double dres = x / f;
        long sumLong = L + a;
        int charSum = c1 + c2; // char автоматически приводится к int

        // ---- Работа со String ----
        String sA = "Hello";
        String sB = "World";
        String sC = "Hello!!";

        // Конкатенация + и +=
        String concat = sA + " " + sB; // "Hello World"
        sA += "!!";                    // sA = "Hello!!"

        // Тернарный ?: с String
        String pick = (sB.length() > 3) ? sB : sA;

        // == с String сравнивает ссылки (не содержимое) 
        boolean sameRef = (sA == sC); // скорее всего false (т.к. sA изменялся), для литералов может быть true
        // Для сравнения содержимого используется equals:
        boolean sameContent = sA.equals(sC);

        // Сравнение на null и логические операторы
        String maybe = null;
        boolean isEmpty = (maybe != null) && maybe.isEmpty(); // безопасная проверка
        // если null.isEmpty() - NullPointerException

        // Побитовые и арифметические операторы НЕ применимы к String:
        // Например, sA - sB, sA * 2, sA << 1 — компилятор не позволит.
        // == допустим (сравнивает ссылки), != тоже.
        // ! и ~ не применимы к String (оператор ! работает только с boolean).

        // Печать результатов (коротко)
        System.out.println("a=" + a + " b=" + b + " sum=" + sum);
        System.out.println("max=" + max);
        System.out.println("bor=" + bor + " bxor=" + bxor + " band=" + band);
        System.out.println("right=" + right + " uright=" + uright + " left=" + left);
        System.out.println("pre=" + pre + " post=" + post + " preDec=" + preDec + " postDec=" + postDec);
        System.out.println("negBits=" + negBits + " notT=" + notT);
        System.out.println("concat='" + concat + "' sA(after +=)='" + sA + "'");
        System.out.println("sameRef(sA==sC): " + sameRef + " sameContent: " + sameContent);
        System.out.println("isEmpty (maybe): " + isEmpty);

        // Задание 2
        Shape shape = new Shape();
        Circle circle = new Circle();
        Shape shapeCircle = new Circle();

        Shape nl = null;

        System.out.println("shape is Shape: " + (shape instanceof Shape));
        System.out.println("circle is Shape: " + (circle instanceof Shape)); // true - насследование
        System.out.println("shapeCircle is Shape: " + (shapeCircle instanceof Circle)); // true - фактически Circle
        System.out.println("nl is Shape: " + (nl instanceof Shape)); // false
        System.out.println("nl is Object: " + (nl instanceof Object)); // false

    }
}