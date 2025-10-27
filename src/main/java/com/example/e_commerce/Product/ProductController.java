package com.example.e_commerce.Product;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/product/")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("viewById/{productId}")
    public Product viewProductById(@PathVariable("productId") String productId){
        return productService.findProductById(productId);
    }

    @GetMapping("viewProductsByCategory/{category}")
    public List<Product> viewProductsByCategory(@PathVariable("category") String category){
        return productService.findProductsByCategory(category);
    }

    @GetMapping("searchProducts/{name}")
    public List<Product> searchProducts(@PathVariable("name") String name){
        return productService.searchProductsByName(name);
    }

    @PostMapping("add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addProduct(@RequestBody ProductDTO productDTO){
        return productService.addProductToStore(productDTO);
    }

    @PutMapping("updateById/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateProductById(@PathVariable("productId") String productId,
                                    @RequestBody ProductDTO productDTO){
        return productService.updateProduct(productId, productDTO);
    }

    @PutMapping("updateProductQuantity/{product}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STORE_OFFICER')")
    public String updateProductQuantity(@PathVariable("product") String product,
                                        @RequestParam("quantity") Integer quantity){
        return productService.addQuantity(product, quantity);
    }

    @DeleteMapping("deleteById/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProductById(@PathVariable("productId") String productId){
        return productService.deleteProduct(productId);
    }

    @DeleteMapping("deleteAll")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteAllProducts(){
        return productService.deleteProducts();
    }

    @GetMapping("viewAllProducts")
    public List<ProductDTO> viewAllProducts(HttpServletRequest request){
        return productService.findAllProducts(request);
    }

    @PostMapping("addBulkProducts")
    public List<ProductDTO> addBulkProducts(@RequestBody List<ProductDTO> productDTOList){
        return productService.addBulkProductsToStock(productDTOList);
    }

    @PostMapping("addBulkProductsUsingCSVFile")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Product> addBulkProductsUsingCSVFile(@RequestParam("file") MultipartFile file)
            throws IOException {
        return productService.addProductsUsingCSVFile(file);
    }
}
