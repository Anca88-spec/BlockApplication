package AdministrationApplication.service;

import AdministrationApplication.entity.Apartment;
import AdministrationApplication.repository.ApartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApartmentServiceImpl implements ApartmentService {

    private final ApartmentRepository apartmentRepository;

    private static final double COST_PER_M3 = 10.0;

    @Override
    public void updateWaterIndex(Long apartmentId, Double newIndex) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Non-existent apartment"));

        Double oldIndex = apartment.getLastWaterIndex() != null ? apartment.getLastWaterIndex() : 0.0;

        apartment.setPreviousWaterIndex(oldIndex);
        apartment.setLastWaterIndex(newIndex);

        double consumption = newIndex - oldIndex;
        apartment.setConsumption(consumption > 0 ? consumption : 0.0);

        double cost = apartment.getConsumption() * COST_PER_M3;
        apartment.setCost(cost);

        apartmentRepository.save(apartment);
    }

    @Override
    public Apartment findById(Long id) {
        return apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));
    }

    @Override
    public List<Apartment> findAll() {
        return apartmentRepository.findAll();
    }

    @Override
    public void save(Apartment apartment) {
        apartmentRepository.save(apartment);
    }

    @Override
    public void delete(Long id) {
        apartmentRepository.deleteById(id);
    }
}









