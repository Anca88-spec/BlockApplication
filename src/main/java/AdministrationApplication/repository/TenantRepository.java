package AdministrationApplication.repository;

import AdministrationApplication.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

    @Query("SELECT t FROM Tenant t " +
            "LEFT JOIN FETCH t.apartment a " +
            "LEFT JOIN FETCH a.floor f " +
            "LEFT JOIN FETCH f.stair s " +
            "LEFT JOIN FETCH a.block b")
    List<Tenant> findAllWithDetails();

    Optional<Tenant> findByName(String name);
}



