package AdministrationApplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "water_index", uniqueConstraints = @UniqueConstraint(columnNames = "apartment_id"))
public class WaterIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate readingDate;

    private Double indexValue;

    private Double consumption;

    private Double cost;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false, unique = true)
    private Apartment apartment;

    @PrePersist
    public void prePersist() {
        if (readingDate == null) {
            readingDate = LocalDate.now();
        }
        if (consumption == null) {
            consumption = 0.0;
        }
        if (cost == null) {
            cost = 0.0;
        }
    }
}







