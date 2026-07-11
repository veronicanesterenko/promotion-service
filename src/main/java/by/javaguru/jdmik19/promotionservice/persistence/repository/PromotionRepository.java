package by.javaguru.jdmik19.promotionservice.persistence.repository;

import by.javaguru.jdmik19.promotionservice.persistence.model.PromotionRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotionRepository extends JpaRepository<PromotionRequest, Long> {}
