package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {

    // Создание корзины с продуктами
    ProductBasket basket = new ProductBasket();

    // Создание продуктов
        Product meet1 = new Product("Мясо", 750);
        Product water = new Product("Вода", 120);
        Product potato = new Product("Картофель", 80);
        Product salt = new Product("Соль", 100);
        Product salad = new Product("Салат", 150);

    // добавление продуктов в корзину
        basket.addProduct(meet1);
        basket.addProduct(water);
        basket.addProduct(potato);
        basket.addProduct(salt);
        basket.addProduct(salad);

    // расчёт общей стоимости корзины
        basket.printBasketContain();

    // поиск продукта, который есть в корзине
        String CheckProductName1 = "Мясо";
        boolean found = basket.checkProductContain(CheckProductName1);
        System.out.println("Продукт '" + CheckProductName1 + "' в корзине: " + found);

    // поиск продукта, которого нет в корзине
        String searchName2 = "Сок";
        boolean found2 = basket.checkProductContain(searchName2);
        System.out.println("Продукт '" + searchName2 + "' в корзине: " + found2);

    // очистка корзины
        basket.clearBasket();

    // печать содержимого и общей стоимости пустой корзины
        basket.printBasketContain();

    // получение стоимости пустой корзины
        basket.getTotalCost();

    //  поиск продукта, в пустой корзине
        String searchName3 = "Перец";
        boolean found3 = basket.checkProductContain(searchName3);
        System.out.println("Продукт '" + searchName3 + "' в корзине: " + found3);
        }
    }
