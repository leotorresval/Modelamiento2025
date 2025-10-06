package market.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import market.model.Product;
import market.service.ProductService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductRestIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductService productService;

    @BeforeEach
    void setUp(){
        Product p = create();
        Product p1 = create();
        p1.setName("New Test product");
        productService.saveProduct(p);
        productService.saveProduct(p1);
    }
    @AfterEach
    void endTest(){
        //productService.delete();
        List<Product> lista = productService.findAllProduct();
        for(Product p :lista){
            productService.deleteProductById(p.getId());
        }

    }

    public Product create(){
        Product p = new Product();
        p.setName("Test");
        p.setDescription("Test Description");
        p.setPrice(10);
        p.setStock(5);
        return p;
    }

    @Test
    void saveProduct()throws Exception{
        Product p = new Product();
        p.setName("ProductoMvc");
        mockMvc.perform(post("/product/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(p)))
                .andExpect(status().isCreated());
    }

    @Test
    void updateProduct()throws Exception{
        Product p = new Product();
        p.setName("ProductMvc");
        mockMvc.perform(put("/product/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(p)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("ProductMvc"));
    }

    @Test
    void updateProductNotFound()throws Exception{
        Product p = new Product();
        p.setName("ProductMvc");
        mockMvc.perform(put("/product/100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(p)))
                .andExpect(status().isNotFound());
    }



    @Test
    void getAllProduct()throws Exception{
        mockMvc.perform(get("/product/"))
                .andExpect(jsonPath("$.length()")
                        .value(2));

    }

    @Test
    void getProductById()throws  Exception{
        mockMvc.perform(get("/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Test"));
    }

    @Test
    void deleteById()throws Exception{
        mockMvc.perform(delete("/product/16"))
                .andExpect(status().isOk());
    }
}
