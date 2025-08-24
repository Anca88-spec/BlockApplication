package AdministrationApplication.service;

import AdministrationApplication.dto.WaterIndexViewDTO;
import AdministrationApplication.entity.Apartment;
import AdministrationApplication.entity.WaterIndex;
import AdministrationApplication.repository.ApartmentRepository;
import AdministrationApplication.repository.WaterIndexRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WaterIndexServiceImpl implements WaterIndexService {

    private final WaterIndexRepository waterIndexRepository;
    private final ApartmentRepository apartmentRepository;

    private static final double COST_PER_UNIT = 5.0;


    @Override
    public List<WaterIndex> findAll() {
        return List.of();
    }

    @Override
    public List<WaterIndex> findByApartment(Apartment apartment) {
        return waterIndexRepository.findByApartment(apartment);
    }

    @Override
    public Optional<WaterIndex> findById(Long id) {
        return waterIndexRepository.findById(id);
    }

    @Override
    public boolean deleteById(Long id) {
        if (waterIndexRepository.existsById(id)) {
            waterIndexRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public void saveWaterIndex(WaterIndex waterIndex) {
        waterIndexRepository.save(waterIndex);
    }

    @Override
    public List<WaterIndex> findByApartmentId(Long apartmentId) {
        return waterIndexRepository.findByApartmentIdOrderByReadingDateDesc(apartmentId);
    }

    @Override
    public List<WaterIndex> findByApartmentIdOrdered(Long apartmentId) {

        return waterIndexRepository.findByApartmentIdOrderByReadingDateDesc(apartmentId);
    }

    @Override
    public Map<YearMonth, Double> calculateMonthlyConsumption(Apartment apartment) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Map<YearMonth, Double> calculateMonthlyPayment(Apartment apartment) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<WaterIndexViewDTO> getAllLatestConsumptions() {
        List<WaterIndex> waterIndices = waterIndexRepository.findAll();

        return waterIndices.stream()
                .map(index -> {
                    Apartment apt = index.getApartment();

                    Double previousIndex = apt.getPreviousWaterIndex() != null ? apt.getPreviousWaterIndex() : 0.0;
                    Double consumption = index.getConsumption() != null ? index.getConsumption() : 0.0;
                    Double cost = index.getCost() != null ? index.getCost() : 0.0;

                    return new WaterIndexViewDTO(
                            apt.getId(),
                            apt.getNumber(),
                            previousIndex,
                            index.getIndexValue(),
                            (int) Math.round(consumption),
                            cost
                    );
                })
                .sorted((dto1, dto2) -> {

                    int n1 = extractNumber(dto1.getApartmentNumber());
                    int n2 = extractNumber(dto2.getApartmentNumber());
                    return Integer.compare(n1, n2);
                })
                .toList();
    }

    private int extractNumber(String apartmentNumber) {
        try {
            return Integer.parseInt(apartmentNumber.replaceAll("\\D", ""));
        } catch (NumberFormatException e) {
            return Integer.MAX_VALUE;
        }
    }

    @Override
    public void updateOrCreateWaterIndex(Long apartmentId, Double newIndex, LocalDate readingDate) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("\n" + "The apartment does not exist"));

        List<WaterIndex> existingIndexes = waterIndexRepository.findByApartmentIdOrderByReadingDateDesc(apartmentId);

        if (!existingIndexes.isEmpty()) {
            WaterIndex existing = existingIndexes.get(0);

            Double previousIndexValue = existing.getIndexValue() != null ? existing.getIndexValue() : 0.0;
            Double consumption = newIndex - previousIndexValue;
            if (consumption < 0) {
                throw new IllegalArgumentException("The new index must be greater than or equal to the previous index.");
            }
            Double cost = consumption * COST_PER_UNIT;

            existing.setIndexValue(newIndex);
            existing.setConsumption(consumption);
            existing.setCost(cost);
            existing.setReadingDate(readingDate != null ? readingDate : LocalDate.now());

            waterIndexRepository.save(existing);

            apartment.setPreviousWaterIndex(previousIndexValue);
            apartment.setLastWaterIndex(newIndex);
            apartment.setConsumption(consumption);
            apartment.setCost(cost);
            apartmentRepository.save(apartment);

        } else {

            WaterIndex newWaterIndex = WaterIndex.builder()
                    .apartment(apartment)
                    .indexValue(newIndex)
                    .consumption(0.0)
                    .cost(0.0)
                    .readingDate(readingDate != null ? readingDate : LocalDate.now())
                    .build();

            waterIndexRepository.save(newWaterIndex);

            apartment.setPreviousWaterIndex(0.0);
            apartment.setLastWaterIndex(newIndex);
            apartment.setConsumption(0.0);
            apartment.setCost(0.0);
            apartmentRepository.save(apartment);
        }
    }

    @Override
    public void createWaterIndexWithDate(Long apartmentId, Double newIndex, LocalDate readingDate) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("\n" + "The apartment does not exist"));

        WaterIndex waterIndex = WaterIndex.builder()
                .apartment(apartment)
                .indexValue(newIndex)
                .consumption(0.0)
                .cost(0.0)
                .readingDate(readingDate != null ? readingDate : LocalDate.now())
                .build();

        waterIndexRepository.save(waterIndex);
    }
}
















