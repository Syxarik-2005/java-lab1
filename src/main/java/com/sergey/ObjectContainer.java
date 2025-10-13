package com.sergey;
/**
 * Простой класс-контейнер для хранения объектов.
 * Реализован на основе динамического массива.
 * @param <T> Тип объектов, которые будут храниться в контейнере.
 */
public class ObjectContainer<T> {

    /**
     * Внутренний массив для хранения элементов.
     */
    private Object[] elements;

    /**
     * Текущее количество элементов в контейнере.
     */
    private int size;

    /**
     * Начальная емкость контейнера по умолчанию.
     */
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * Конструктор по умолчанию. Создает контейнер с начальной емкостью 10.
     */
    public ObjectContainer() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Добавляет элемент в конец контейнера.
     * Если массив заполнен, его емкость удваивается.
     * @param item Элемент для добавления.
     */
    public void add(T item) {
        if (size == elements.length) {
            increaseCapacity();
        }
        elements[size++] = item;
    }

    /**
     * Увеличивает емкость внутреннего массива в два раза.
     */
    private void increaseCapacity() {
        int newCapacity = elements.length * 2;
        Object[] newElements = new Object[newCapacity];
        System.arraycopy(elements, 0, newElements, 0, size);
        elements = newElements;
    }

    /**
     * Возвращает элемент по указанному индексу.
     * @param index Индекс элемента.
     * @return Элемент по указанному индексу.
     * @throws IndexOutOfBoundsException если индекс выходит за пределы допустимого диапазона.
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) elements[index];
    }

    /**
     * Удаляет элемент по указанному индексу.
     * Все последующие элементы сдвигаются влево.
     * @param index Индекс удаляемого элемента.
     * @return Удаленный элемент.
     * @throws IndexOutOfBoundsException если индекс выходит за пределы допустимого диапазона.
     */
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T removedElement = (T) elements[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null; // Очищаем ссылку на последний элемент
        return removedElement;
    }

    /**
     * Возвращает текущее количество элементов в контейнере.
     * @return Количество элементов.
     */
    public int size() {
        return size;
    }
}