package AdministrationApplication.service;

import AdministrationApplication.dto.WaterIndexViewDTO;
import AdministrationApplication.entity.Apartment;
import AdministrationApplication.entity.WaterIndex;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface WaterIndexService {
    Optional<WaterIndex> findById(Long id);
    boolean deleteById(Long id);
    void saveWaterIndex(WaterIndex waterIndex);
    List<WaterIndex> findByApartmentIdOrdered(Long apartmentId);
    Map<YearMonth, Double> calculateMonthlyConsumption(Apartment apartment);
    Map<YearMonth, Double> calculateMonthlyPayment(Apartment apartment);
    List<WaterIndexViewDTO> getAllLatestConsumptions();
    void updateOrCreateWaterIndex(Long apartmentId, Double newIndex, LocalDate readingDate);

    void createWaterIndexWithDate(Long apartmentId, Double newIndex, LocalDate readingDate);

    List<WaterIndex> findByApartmentId(Long apartmentId);

    List<WaterIndex> findAll();

    List<WaterIndex> findByApartment(Apartment apartment);
}













