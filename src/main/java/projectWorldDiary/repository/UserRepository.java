package projectWorldDiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import projectWorldDiary.model.User;

public interface UserRepository extends JpaRepository <User,Long>{
	
}
