package by.javaguru.jdmik18.promotionservice.persistence.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "promotion_requests")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String surname;

    @Column(name = "cv_uuid", nullable = false)
    private UUID cvUuid;

    @Column(name = "position_id", nullable = false)
    private Long positionId;

    @Column(nullable = false)
    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private PromotionStatus status;

}
