package AdministrationApplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Floor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int number;

    @ManyToOne
    @JoinColumn(name = "stair_id")
    private Stair stair;

    @OneToMany(mappedBy = "floor", cascade = CascadeType.ALL)
    private List<Apartment> apartments;
}

