package projectWorldDiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import projectWorldDiary.model.Journey;

public interface JourneyRepository extends JpaRepository <Journey,Long	> {

}
