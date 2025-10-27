package com.example.e_commerce.Product;

import com.example.e_commerce.ErrorHandler.ProductNotFound;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public String addProductToStore(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setAvailable(product.isAvailable());
        product.setQuantityAvailable(productDTO.getQuantityAvailable());
        product.setCategory(ProductCategory.valueOf(productDTO.getCategory()).name());
        productRepository.save(product);
        return "Product added successfully.";
    }

    public Product findProductById(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFound("No such product exists"));
    }
    public String updateProduct(String productId, ProductDTO productDTO) {
        Product product =
                productRepository.findById(productId).get();
        BeanUtils.copyProperties(productDTO, product);
        productRepository.save(product);
        return "Product updated successfully.";
    }

    public String deleteProduct(String productId) {
        productRepository.deleteById(productId);
        return "Product deleted.";
    }

    public String deleteProducts() {
        productRepository.deleteAll();
        return "All products have been deleted.";
    }

    public List<Product> findProductsByCategory(String category) {
        return productRepository.findAllByCategory(category);
    }

    public List<Product> searchProductsByName(String name) {
        return productRepository.findAllByNameContainingIgnoreCase(name);
    }

    public List<ProductDTO> findAllProducts(HttpServletRequest request) {
        List<ProductDTO> productDTOList = new ArrayList<>();
        List<Product> productList = productRepository.findAll();
        for (Product product: productList) {
            ProductDTO productDTO = new ProductDTO();
            productDTO.setName(product.getName());
            productDTO.setPrice(product.getPrice());
            productDTO.setDescription(product.getDescription());
            productDTO.setCategory(product.getCategory());
            productDTO.setQuantityAvailable(product.getQuantityAvailable());
            productDTOList.add(productDTO);
        }
        return productDTOList;
    }

    public List<ProductDTO> addBulkProductsToStock(List<ProductDTO> productDTOList) {
        List<Product> productList = new ArrayList<>();

        for (ProductDTO productDTO: productDTOList) {
            Product product = new Product();
            product.setName(productDTO.getName());
            product.setDescription(productDTO.getDescription());
            product.setPrice(productDTO.getPrice());
            product.setCategory(ProductCategory.valueOf(productDTO.getCategory()).name());
            product.setAvailable(productDTO.isAvailable());
            product.setQuantityAvailable(productDTO.getQuantityAvailable());
            productList.add(product);
        }
        productRepository.saveAll(productList);
        return productDTOList;
    }


    public List<Product> addProductsUsingCSVFile(MultipartFile fileUpload) throws IOException {

        List<Product> productList = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(fileUpload.getInputStream()));
            String line;
            String[] headers = null;
            while ((line = bufferedReader.readLine()) != null) {
                String[] values = line.split(",");
                if (headers == null)
                    headers = values;
                else {
                    Product product = new Product();
                    product.setName(values[0].trim());
                    product.setDescription(values[1].trim());
                    product.setPrice(Integer.valueOf(values[2].trim()));
                    product.setCategory(ProductCategory.valueOf(values[3].trim()).name());
                    product.setAvailable(Boolean.parseBoolean(values[4].trim()));
                    product.setQuantityAvailable(Integer.valueOf(values[5].trim()));
                    productList.add(product);
                }
            }

        }
        catch (IOException e) {
            throw new RuntimeException("Fail to read file");
        }
        productRepository.saveAll(productList);
        return productList;
    }

    public String addQuantity(String product, Integer quantity) {
        Product prod = productRepository.findById(product)
                .orElseThrow(()-> new ProductNotFound("No such product exists."));
        prod.setQuantityAvailable(prod.getQuantityAvailable() + quantity);
        productRepository.save(prod);
        return "Product Quantity updated.";
    }
}
