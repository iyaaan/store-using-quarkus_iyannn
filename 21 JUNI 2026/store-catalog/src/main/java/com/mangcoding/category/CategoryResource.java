package com.mangcoding.category;
import java.util.List;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {
    @GET
    public List<Category> getAll() {
        return Category.listAll();
    }

    @POST
    @Transactional
    public Category create(Category category) {
        category.persist();
        return category;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Category update(@PathParam("id") Long id, Category request) {
        Category category = Category.findById(id);
        if (category == null) throw new NotFoundException();

        category.name = request.name;
        return category;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        Category.deleteById(id);
    }
}