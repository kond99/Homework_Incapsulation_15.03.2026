package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.ArrayList;
import java.util.List;


public class ProductBasket {
    private Product[] products;

    // конструктор
    public ProductBasket() {
        this.products = new Product[5];
    }

    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        for (int i = 0; i < products.length; i = i + 1) {
            if (products[i] == null) {
                products[i] = product;
                System.out.println("Продукт '" + product.getName() + "' добавлен в ячейку " + i);
                return;
            }
        }
        System.out.println("Корзина заполнена!");
    }

    // Метод получения общей стоимости корзины
    public int getTotalCost() {
        int totalCost = 0;
        for (Product product : products) {
            totalCost = totalCost + product.getPrice();
        }
        return totalCost;
    }

    // Метод, который печатает содержимое корзины и общую стоимость
    public void printBasketContain() {
        boolean isEmpty = true;

        for (Product product : products) {
            if (product != null) {
                System.out.println(product.getName() + ": " + product.getPrice());
                isEmpty = false;
            }
        }
        if (isEmpty) {
            System.out.println("в корзине пусто");
        } else {
            System.out.println("Итого: " + getTotalCost());
        }
    }

    // Метод, проверяющий продукт в корзине по имени
    public boolean checkProductContain(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    // Метод очистки корзины
    public void clearBasket() {
        for (int i = 0; i < products.length; i = i + 1) {
            products[i] = null;
        }
        System.out.println("Корзина очищена");


    }
}
