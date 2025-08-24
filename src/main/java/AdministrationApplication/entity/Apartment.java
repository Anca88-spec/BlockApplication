package AdministrationApplication.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String number;

    private Double lastWaterIndex;
    private Double previousWaterIndex;
    private Double consumption;
    private Double cost;

    @ManyToOne
    @JoinColumn(name = "floor_id")
    private Floor floor;

    @ManyToOne
    private Block block;

    @OneToOne(mappedBy = "apartment", cascade = CascadeType.ALL)
    private Tenant tenant;

    public void updateWaterData(Double newIndexValue, Double previousIndexValue, Double consumptionValue, Double costValue) {
        this.previousWaterIndex = previousIndexValue;
        this.lastWaterIndex = newIndexValue;
        this.consumption = consumptionValue;
        this.cost = costValue;
    }
}



