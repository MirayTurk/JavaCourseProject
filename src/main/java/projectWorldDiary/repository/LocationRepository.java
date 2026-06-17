package projectWorldDiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import projectWorldDiary.model.Location;

public interface LocationRepository extends JpaRepository <Location,Long>{

}
