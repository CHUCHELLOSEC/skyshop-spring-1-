package model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@SessionScope
public class ProductBasket {
    private final Map<UUID, Integer> items = new HashMap<>();

    // Добавить товар (если уже есть – увеличить количество)
    public void addProduct(UUID id) {
        items.put(id, items.getOrDefault(id, 0) + 1);
    }

    // Получить неизменяемую мапу (защита от изменений)
    public Map<UUID, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }
}
public Optional<Product> getProductById(UUID id) {
    return Optional.ofNullable(productMap.get(id));
}