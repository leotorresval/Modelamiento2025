package market.rest;

import market.model.Category;
import market.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/category/")
public class CategoryRest {
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> save(@RequestBody Category c){
        Category category = categoryService.save(c);
        try {
            return ResponseEntity.created(new URI("/category/"+category.getId())).body(category);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

    }

    @GetMapping
    public ResponseEntity<List<Category>> getAll(){
        List<Category> lista = categoryService.findAll();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("{id}")
    public ResponseEntity<Category> getById(@PathVariable Long id){
        Optional<Category> c = categoryService.findById(id);
        if(c.isEmpty()){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(c.get());
        }

    }



}
