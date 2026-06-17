package projectWorldDiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import projectWorldDiary.model.Memory;

public interface MemoryRepository extends JpaRepository <Memory,Long> {

}
