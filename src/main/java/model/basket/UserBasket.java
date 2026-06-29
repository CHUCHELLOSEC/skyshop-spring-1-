package model.basket;

import java.util.List;

public class UserBasket {
    private final List<BasketItem> items;
    private final int total;

    public UserBasket(List<BasketItem> items) {
        this.items = List.copyOf(items);
        this.total = items.stream()
                .mapToInt(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    public List<BasketItem> getItems() {
        return items;
    }

    public int getTotal() {
        return total;
    }
}
public UserBasket getUserBasket() {
    List<BasketItem> items = basket.getItems().entrySet().stream()
            .map(entry -> {
                UUID id = entry.getKey();
                int quantity = entry.getValue();
                Product product = storageService.getProductById(id)
                        .orElseThrow(() -> new IllegalStateException("Продукт с id " + id + " не найден в хранилище"));
                return new BasketItem(product, quantity);
            })
            .toList(); // или .collect(Collectors.toList()) если Java < 16
    return new UserBasket(items);
}
private final BasketService basketService;

public ShopController(StorageService storageService,
                      SearchService searchService,
                      BasketService basketService) {
    this.storageService = storageService;
    this.searchService = searchService;
    this.basketService = basketService;
}
@GetMapping("/basket/{id}")
public String addProduct(@PathVariable UUID id) {
    basketService.addToBasket(id);
    return "Продукт успешно добавлен";
}

@GetMapping("/basket")
public UserBasket getUserBasket() {
    return basketService.getUserBasket();
}