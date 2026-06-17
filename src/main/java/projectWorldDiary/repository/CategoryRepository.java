package projectWorldDiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import projectWorldDiary.model.Category;

public interface CategoryRepository extends JpaRepository <Category ,Long>{

}
