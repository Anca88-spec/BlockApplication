package AdministrationApplication.repository;

import AdministrationApplication.entity.Apartment;
import AdministrationApplication.entity.WaterIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WaterIndexRepository extends JpaRepository<WaterIndex, Long> {

    @Query("SELECT w FROM WaterIndex w JOIN w.apartment a ORDER BY a.number")
    List<WaterIndex> findAllOrderByApartmentNumber();

    List<WaterIndex> findByApartment(Apartment apartment);

    List<WaterIndex> findByApartmentIdOrderByReadingDateDesc(Long apartmentId);

    List<WaterIndex> findAllByOrderByApartmentIdAsc();


}









