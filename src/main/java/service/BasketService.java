package service;

import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BasketService {
    private final ProductBasket basket;
    private final StorageService storageService;

    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    // 1. Добавление товара в корзину
    public void addToBasket(UUID id) {
        // Проверяем, есть ли товар в хранилище
        Product product = storageService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Продукт с id " + id + " не найден"));
        // Добавляем в корзину
        basket.addProduct(id);
    }

    // 2. Пока временная заглушка – полный метод getUserBasket напишем позже
    // (но можно сразу написать полный, если уже создали вспомогательные классы)
}