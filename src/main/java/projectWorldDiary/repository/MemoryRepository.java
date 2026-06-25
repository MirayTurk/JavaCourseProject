package projectWorldDiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projectWorldDiary.model.Memory;
import java.util.List; 

public interface MemoryRepository extends JpaRepository<Memory, Long> {
    
    List<Memory> findByCategoriesId(Long categoryId);
    
}