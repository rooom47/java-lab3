package ru.stryapunin.main;

import ru.stryapunin.geometry.Circle;
import ru.stryapunin.geometry.ClosedPolygonalChain;
import ru.stryapunin.geometry.Line;
import ru.stryapunin.geometry.Point;
import ru.stryapunin.geometry.PolygonalChain;
import ru.stryapunin.geometry.Rectangle;
import ru.stryapunin.geometry.Shape;
import ru.stryapunin.geometry.Square;
import ru.stryapunin.geometry.Triangle;
import ru.stryapunin.tree.Node;
import ru.stryapunin.util.Input;

public class Main {

    public static void main(String[] args) {
        Input in = new Input();
        // меню крутится, пока не выберут 0
        while (true) {
            printMenu();
            int choice = in.readIntInRange("Ваш выбор: ", 0, 9);
            System.out.println();
            switch (choice) {
                case 1: demoSquare(in); break;
                case 2: demoTree(in); break;
                case 3: demoClosedChain(in); break;
                case 4: demoShapes(in); break;
                case 5: demoSumLength(in); break;
                case 6: demoUnite(in); break;
                case 7: demoChainEquals(in); break;
                case 8: demoPointClone(in); break;
                case 9: demoPower(in, args); break;
                case 0:
                    System.out.println("До свидания!");
                    return;
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("-= Лабораторная работа №3 =-");
        System.out.println("1 - Квадрат и сторона квадрата      (задание 1.3)");
        System.out.println("2 - Бинарное дерево                 (задание 2.4)");
        System.out.println("3 - Замкнутая ломаная               (задание 3.2)");
        System.out.println("4 - Фигуры и их площадь             (задание 4.4)");
        System.out.println("5 - Измерение длины                 (задание 5.5)");
        System.out.println("6 - Ломай меня полностью            (задание 5.7)");
        System.out.println("7 - Сравнение ломаных линий         (задание 6.4)");
        System.out.println("8 - Клонирование точки              (задание 8.4)");
        System.out.println("9 - Возведение в степень            (задание 7.3)");
        System.out.println("0 - Выход");
    }


    // 1.3 - квадрат и его ломаная
    private static void demoSquare(Input in) {
        System.out.println("=== Квадрат и сторона квадрата ===");
        System.out.println("(по заданию: точка {5;3}, сторона 23)");
        Square square = readSquare(in);
        System.out.println("Создан: " + square);

        PolygonalChain chain = square.getPolygonalChain();
        System.out.println(chain);
        System.out.printf("Длина ломаной: %.2f%n", chain.getLength());

        System.out.println("Сдвигаем последнюю точку ломаной (по заданию: {15;25})");
        Point newPoint = readPoint(in, "Новое положение последней точки");
        chain.setPoint(chain.getPointsCount() - 1, newPoint);
        System.out.println(chain);
        System.out.printf("Длина ломаной: %.2f%n", chain.getLength());
        System.out.println("Сам квадрат не изменился: " + square);

        System.out.println("Проверяем изменение стороны (попробуйте ввести 0 или отрицательное число).");
        int newSide = in.readInt("Новая сторона квадрата: ");
        try {
            square.setSide(newSide);
            System.out.println("Сторона изменена. Теперь: " + square + ", сторона = " + square.getSide());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Сторона осталась прежней: " + square.getSide());
        }
    }

    // 2.4 - бинарное дерево
    private static void demoTree(Input in) {
        System.out.println("=== Бинарное дерево ===");
        System.out.println("(по заданию: числа 3 5 4 7 1 2)");
        Node tree = new Node();
        int count = in.readIntInRange("Сколько чисел добавить (1..50): ", 1, 50);
        for (int i = 1; i <= count; i++) {
            tree.add(in.readInt("Число №" + i + ": "));
        }
        System.out.println("Дерево (обход в глубину): " + tree);

        int search = in.readInt("Какое число проверить на наличие: ");
        if (tree.contains(search)) {
            System.out.println("Число " + search + " есть в дереве.");
        } else {
            System.out.println("Числа " + search + " в дереве нет.");
        }

        int remove = in.readInt("Какое число удалить: ");
        if (tree.contains(remove)) {
            tree.remove(remove);
            System.out.println("Удалено. Дерево теперь: " + tree);
        } else {
            System.out.println("Такого числа нет, удалять нечего.");
        }
    }

    // 3.2 - замкнутая ломаная
    private static void demoClosedChain(Input in) {
        System.out.println("=== Замкнутая ломаная ===");
        Point[] points = readPoints(in);
        PolygonalChain open = new PolygonalChain(points);
        ClosedPolygonalChain closed = new ClosedPolygonalChain(points);
        System.out.println(open);
        System.out.printf("Длина обычной ломаной: %.2f%n", open.getLength());
        System.out.println(closed);
        System.out.printf("Длина замкнутой ломаной: %.2f%n", closed.getLength());
    }

    // 4.4 - фигуры и площади
    private static void demoShapes(Input in) {
        System.out.println("=== Фигуры и их площадь ===");
        Shape[] shapes = {readCircle(in), readSquare(in), readRectangle(in), readTriangle(in)};
        System.out.println();
        for (Shape shape : shapes) {
            System.out.printf("%s, площадь = %.2f%n", shape, shape.getArea());
        }
    }

    // 5.5 - сумма длин
    private static void demoSumLength(Input in) {
        System.out.println("=== Измерение длины ===");
        Line line = readLine(in);
        Point[] points = readPoints(in);
        PolygonalChain chain = new PolygonalChain(points);
        ClosedPolygonalChain closed = new ClosedPolygonalChain(points);
        System.out.println();
        System.out.printf("%s, длина = %.2f%n", line, line.getLength());
        System.out.printf("%s, длина = %.2f%n", chain, chain.getLength());
        System.out.printf("%s, длина = %.2f%n", closed, closed.getLength());
        System.out.printf("Сумма длин: %.2f%n", Methods.sumLength(line, chain, closed));
    }

    // 5.7 - объединение ломаных
    private static void demoUnite(Input in) {
        System.out.println("=== Ломай меня полностью ===");
        Square square = readSquare(in);
        Triangle triangle = readTriangle(in);
        Line line = readLine(in);
        PolygonalChain chain = new PolygonalChain(readPoints(in));
        PolygonalChain all = Methods.unite(square, triangle, line, chain);
        System.out.println();
        System.out.println("Общая ломаная из " + all.getPointsCount() + " точек:");
        System.out.println(all);
        System.out.printf("Её длина: %.2f%n", all.getLength());
    }

    // 6.4 - сравнение ломаных
    private static void demoChainEquals(Input in) {
        System.out.println("=== Сравнение ломаных линий ===");
        System.out.println("Первая ломаная:");
        PolygonalChain first = new PolygonalChain(readPoints(in));
        System.out.println("Вторая ломаная:");
        PolygonalChain second = new PolygonalChain(readPoints(in));
        System.out.println(first);
        System.out.println(second);
        System.out.println("Ссылки на один объект (==): " + (first == second));
        System.out.println("Ломаные одинаковы (equals): " + first.equals(second));
    }

    // 8.4 - клон точки
    private static void demoPointClone(Input in) {
        System.out.println("=== Клонирование точки ===");
        Point original = readPoint(in, "Точка");
        Point copy = original.clone();
        System.out.println("Оригинал: " + original + ", копия: " + copy);
        System.out.println("Это один и тот же объект (==): " + (original == copy));
        System.out.println("Координаты равны (equals): " + original.equals(copy));

        int newX = in.readInt("Новая координата x для оригинала: ");
        original.setX(newX);
        System.out.println("После изменения оригинала: " + original + ", копия: " + copy);
    }

    // 7.3 - степень, параметры из командной строки
    private static void demoPower(Input in, String[] args) {
        System.out.println("=== Возведение в степень ===");
        String x;
        String y;
        if (args.length >= 2) {
            x = args[0];
            y = args[1];
            System.out.println("Взяты параметры командной строки: X = " + x + ", Y = " + y);
        } else {
            System.out.println("Параметров командной строки нет, введите числа с клавиатуры.");
            x = in.readString("X: ");
            y = in.readString("Y: ");
        }
        try {
            System.out.println(x + " в степени " + y + " = " + Methods.power(x, y));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: X и Y должны быть целыми числами.");
        }
    }


    // дальше методы ввода объектов, при ошибке спрашиваем заново
    private static Point readPoint(Input in, String title) {
        System.out.println(title + ":");
        int x = in.readInt("  x = ");
        int y = in.readInt("  y = ");
        return new Point(x, y);
    }

    private static Point[] readPoints(Input in) {
        int count = in.readIntInRange("Сколько точек у ломаной (2..10): ", 2, 10);
        Point[] points = new Point[count];
        for (int i = 0; i < count; i++) {
            points[i] = readPoint(in, "Точка №" + (i + 1));
        }
        return points;
    }

    private static Square readSquare(Input in) {
        System.out.println("--- Квадрат ---");
        while (true) {
            Point topLeft = readPoint(in, "Левый верхний угол");
            int side = in.readInt("Сторона: ");
            try {
                return new Square(topLeft, side);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }

    private static Circle readCircle(Input in) {
        System.out.println("--- Круг ---");
        while (true) {
            Point center = readPoint(in, "Центр");
            double radius = in.readDouble("Радиус: ");
            try {
                return new Circle(center, radius);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }

    private static Rectangle readRectangle(Input in) {
        System.out.println("--- Прямоугольник ---");
        while (true) {
            Point topLeft = readPoint(in, "Левый верхний угол");
            int width = in.readInt("Ширина: ");
            int height = in.readInt("Высота: ");
            try {
                return new Rectangle(topLeft, width, height);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }

    private static Triangle readTriangle(Input in) {
        System.out.println("--- Треугольник ---");
        while (true) {
            Point a = readPoint(in, "Вершина A");
            Point b = readPoint(in, "Вершина B");
            Point c = readPoint(in, "Вершина C");
            try {
                return new Triangle(a, b, c);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }

    private static Line readLine(Input in) {
        System.out.println("--- Линия ---");
        Point start = readPoint(in, "Начало линии");
        Point end = readPoint(in, "Конец линии");
        return new Line(start, end);
    }

    @Override
    public String toString() {
        return "Main: точка входа программы";
    }
}
