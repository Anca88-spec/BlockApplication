package AdministrationApplication.service;

import AdministrationApplication.entity.Apartment;

import java.util.List;

public interface ApartmentService {
    void updateWaterIndex(Long apartmentId, Double newIndex);
    List<Apartment> findAll();
    void save(Apartment apartment);
    void delete(Long id);

    Apartment findById(Long apartmentId);
}







