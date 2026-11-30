package com.example.shop.repository;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryProductRepository implements ProductRepository{
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;
    public InMemoryProductRepository() {

// TODO: create your seed products here and save() each one
    }
    @Override
    public Product save(Product product) {
        if (product.getId == null)
            product.setId(nextId++);

        products.add(product);
        return product;
    }
    @Override
    public List<Product> findAll() {
// TODO: return a copy of store.values()

        return new ArrayList<>(store.values());
    }
    @Override
    public Optional<Product> findById(Long id) {

// TODO: one line, using Optional.ofNullable
        return Optional.OfNullable(store.get(id));
    }
    @Override
    public void delete(Long id) {
// TODO: one line
        store.remove(id);
    }
}

}
