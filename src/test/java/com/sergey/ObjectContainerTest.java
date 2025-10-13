package com.sergey;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для класса ObjectContainer.
 */
class ObjectContainerTest {

    private ObjectContainer<String> container;
    // Этот метод с аннотацией @BeforeEach будет выполняться
    // перед запуском КАЖДОГО теста. Это удобно для подготовки данных.
    @BeforeEach
    void setUp() {
        // Перед каждым тестом мы создаем новый, пустой контейнер.
        container = new ObjectContainer<>();
        System.out.println("Новый тест запущен, контейнер создан.");
    }

    // Аннотация @Test помечает метод как тест.
    @Test
    void testAddAndGet() {
        // 1. Действие (Act): Добавляем два элемента
        container.add("Первый");
        container.add("Второй");

        // 2. Проверка (Assert): Проверяем, что размер контейнера равен 2
        assertEquals(2, container.size());
        // Проверяем, что элементы на своих местах
        assertEquals("Первый", container.get(0));
        assertEquals("Второй", container.get(1));
    }

    @Test
    void testRemove() {
        // 1. Подготовка (Arrange): Добавляем три элемента
        container.add("A");
        container.add("B");
        container.add("C");

        // 2. Действие (Act): Удаляем средний элемент ("B")
        String removedElement = container.remove(1);

        // 3. Проверка (Assert):
        // Проверяем, что удалился именно элемент "B"
        assertEquals("B", removedElement);
        // Проверяем, что размер уменьшился
        assertEquals(2, container.size());
        // Проверяем, что элемент "C" сдвинулся на место "B"
        assertEquals("C", container.get(1));
    }

    @Test
    void testGetOutOfBounds() {
        container.add("Только один элемент");
        // Проверяем, что при попытке получить элемент с несуществующим индексом
        // будет выброшено исключение IndexOutOfBoundsException.
        // Это специальная конструкция для проверки исключений.
        assertThrows(IndexOutOfBoundsException.class, () -> {
            container.get(5); // Пытаемся получить 6-й элемент, когда есть только один
        });
    }

    @Test
    void testAutoResize() {
        // Проверяем, что наш контейнер автоматически расширяется.
        // Начальная ёмкость - 10. Добавим 11 элементов.
        for (int i = 0; i < 11; i++) {
            container.add("Элемент " + i);
        }
        // Проверяем, что размер стал 11
        assertEquals(11, container.size());
        // Проверяем, что последний добавленный элемент доступен
        assertEquals("Элемент 10", container.get(10));
    }
}