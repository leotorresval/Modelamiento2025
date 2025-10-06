package market.service;

import market.model.Category;
import market.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    public CategoryRepository categoryRepository;

    public Category save(Category c){
        return categoryRepository.save(c);
    }

    public Optional<Category> findById(Long id){
        return categoryRepository.findById(id);
    }

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public void deleteById(Long id){
        categoryRepository.deleteById(id);
    }

}
