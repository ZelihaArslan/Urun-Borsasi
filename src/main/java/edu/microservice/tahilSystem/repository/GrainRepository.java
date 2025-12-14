package edu.microservice.tahilSystem.repository;

import edu.microservice.tahilSystem.model.Grain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrainRepository extends JpaRepository<Grain, Long> {
}
