package com.example.crud_new.controller;
import com.example.crud_new.models.Products;
import com.example.crud_new.repository.ProductsRepository;

import io.swagger.v3.oas.annotations.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class ProductsController {


    private static final Logger log = LoggerFactory.getLogger(ProductsController.class);
    private ProductsRepository productsRepository;
    public ProductsController(ProductsRepository productsRepository)
    {
        this.productsRepository = productsRepository;
    }


    @Operation(summary = "To create a new product with image upload")
    @PostMapping(value = "/products", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)


    public Products create(
            @RequestParam("name") String name,
            @RequestParam("price") String price,
            @RequestParam("discount") String discount,
            @RequestParam("description") String description,
            @RequestParam("picture") MultipartFile picture
            )
    {

        // file uploading
        String folder = "uploads/";
        String filename = picture.getOriginalFilename();
        Path path = Paths.get(folder, filename);
        try {
            Files.write(path, picture.getBytes());
        } catch (Exception e) {
            log.info("Upload:- "+e.getMessage());
        }

        // store data in database
        Products data = new Products();
        data.setName(name);
        data.setPrice(Long.parseLong(price));
        data.setDiscount(Long.parseLong(discount));
        data.setDescription(description);
        data.setPicture(filename);

        // save
        return productsRepository.save(data);

    }
    @GetMapping("/products")
    public List<Products> getAllProducts() {
        return productsRepository.findAll();
    }
@PutMapping("/products")
    public Products Update(
            @RequestParam("id") String id,
            @RequestParam("name") String name,
            @RequestParam("price") String price,
            @RequestParam("discount") String discount,
            @RequestParam("description") String description,
            @RequestParam(value = "picture" , required = false) MultipartFile picture
)
{
    if(picture == null)
    {
        Products oldData = productsRepository.findById(Long.parseLong(id)).orElse(null);

        Products p1 = new Products();
        p1.setId(Long.parseLong(id));
        p1.setName(name);
        p1.setPrice(Long.parseLong(price));
        p1.setDiscount(Long.parseLong(discount));
        p1.setDescription(description);
        p1.setPicture(oldData.getPicture());
        return productsRepository.save(p1);
    }
    else {
        // file uploading
        String folder = "uploads/";
        String filename =System.currentTimeMillis()+"_"+ picture.getOriginalFilename();
        Path path = Paths.get(folder, filename);
        try {
            Files.write(path, picture.getBytes());
        } catch (Exception ex) {
            log.error("Failed to upload file: " + ex.getMessage());
        }

        // store data in database
        Products p1 = new Products();
        p1.setId(Long.parseLong(id));
        p1.setName(name);
        p1.setPrice(Long.parseLong(price));
        p1.setDiscount(Long.parseLong(discount));
        p1.setDescription(description);
        p1.setPicture(filename);

        // save
        return productsRepository.save(p1);
    }
}

@DeleteMapping("/products/{id}")
    public String delete(@PathVariable Long id)
    {
        Products data = productsRepository.findById(id).orElse(null);
        if(data != null)
        {
            productsRepository.deleteById(id);
            return "Data Deleted";
        }
        else
        {
            return "Unable to Delete";
        }
    }
@GetMapping("/products/{id}")
    public Products getSingleProduct(@PathVariable Long id)
    {
        return productsRepository.findById(id).orElse(null);


    }

}
