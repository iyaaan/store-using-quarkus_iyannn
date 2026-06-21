package com.mangcoding.product;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;
import com.mangcoding.store.Store;
import com.mangcoding.category.Category;

@Entity
public class Product extends PanacheEntity {
    public String name;
    public String description;
    public BigDecimal price;

    @ManyToOne
    public Store store;

    @ManyToOne
    public Category category;
}