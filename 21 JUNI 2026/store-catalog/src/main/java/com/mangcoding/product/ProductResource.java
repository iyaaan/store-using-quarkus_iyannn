package com.mangcoding.product;

import java.util.List;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.mangcoding.store.Store;
import com.mangcoding.category.Category;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @GET
    public List<Product> getAll() {
        return Product.listAll();
    }

    @GET
    @Path("/search")
    public List<Product> search(@QueryParam("name") String name) {
        return Product.list("LOWER(name) LIKE LOWER(?1)", "%" + name + "%");
    }

    @GET
    @Path("/paged")
    public List<Product> getPaged(@QueryParam("page") int page, @QueryParam("size") int size) {
        return Product.findAll().page(page, size).list();
    }

    @POST
    @Transactional
    public Product create(CreateProductRequest request) {
        Store store = Store.findById(request.storeId);
        Category category = Category.findById(request.categoryId);

        Product product = new Product();
        product.name = request.name;
        product.description = request.description;
        product.price = request.price;
        product.store = store;
        product.category = category;

        product.persist();
        return product;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Product update(@PathParam("id") Long id, CreateProductRequest request) {
        Product product = Product.findById(id);
        if (product == null) throw new NotFoundException();

        product.name = request.name;
        product.description = request.description;
        product.price = request.price;
        product.store = Store.findById(request.storeId);
        product.category = Category.findById(request.categoryId);
        return product;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Product.deleteById(id);
    }
}