package AdministrationApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WaterIndexViewDTO {

    private Long apartmentId;
    private String apartmentNumber;
    private Double previousIndex;
    private Double currentIndex;
    private Integer consumption;
    private Double cost;
}









