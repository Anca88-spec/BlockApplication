package AdministrationApplication.config;

import AdministrationApplication.entity.*;
import AdministrationApplication.repository.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader {

    private final BlockRepository blockRepository;
    private final StairRepository stairRepository;
    private final FloorRepository floorRepository;
    private final ApartmentRepository apartmentRepository;
    private final TenantRepository tenantRepository;
    private final WaterIndexRepository waterIndexRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    private static final double COST_PER_MC = 10.0;

    @PostConstruct
    public void loadData() {
        if (!apartmentRepository.findAll().isEmpty() || !waterIndexRepository.findAll().isEmpty()) {
            System.out.println("ℹ️ DataLoader: Database is not empty. Data was NOT regenerated..");
            return;
        }

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

        int aptCounter = 1;

        for (int b = 1; b <= 2; b++) {
            Block block = new Block();
            block.setName("Block " + b);
            blockRepository.save(block);

            for (int s = 1; s <= 2; s++) {
                Stair stair = new Stair();
                stair.setName("Stair " + s + " - Block " + b);
                stair.setBlock(block);
                stairRepository.save(stair);

                for (int f = 1; f <= 2; f++) {
                    Floor floor = new Floor();
                    floor.setNumber(f);
                    floor.setStair(stair);
                    floorRepository.save(floor);

                    for (int a = 1; a <= 4; a++) {
                        Apartment apartment = new Apartment();
                        apartment.setNumber("Ap" + aptCounter++);
                        apartment.setFloor(floor);
                        apartmentRepository.save(apartment);

                        Tenant tenant = new Tenant();
                        tenant.setName("Tenant " + apartment.getNumber());
                        tenant.setEmail("tenant" + apartment.getNumber() + "@example.com");
                        tenant.setPhone("07" + String.format("%08d", aptCounter));
                        tenant.setApartment(apartment);
                        tenantRepository.save(tenant);

                        double initialIndexValue = 100.0 + a * 10;
                        double previousIndexValue = 0.0;
                        double consumptionValue = 0.0;
                        double costValue = 0.0;

                        WaterIndex index = new WaterIndex();
                        index.setApartment(apartment);
                        index.setIndexValue(initialIndexValue);
                        index.setReadingDate(LocalDate.now());
                        index.setConsumption(consumptionValue);
                        index.setCost(costValue);
                        waterIndexRepository.save(index);

                        apartment.updateWaterData(initialIndexValue, previousIndexValue, consumptionValue, costValue);
                        apartmentRepository.save(apartment);
                    }
                }
            }
        }

        List<Tenant> allTenants = tenantRepository.findAll();
        for (Tenant tenant : allTenants) {
            if (!userRepository.existsByUsername(tenant.getName())) {
                User tenantUser = new User();
                tenantUser.setUsername(tenant.getName());
                tenantUser.setPassword(passwordEncoder.encode(tenant.getApartment().getNumber()));
                tenantUser.setRoles(Set.of(userRole));
                tenantUser.setTenant(tenant);
                userRepository.save(tenantUser);

                System.out.println("🔑 User tenant created: " + tenantUser.getUsername()
                        + " / " + tenant.getApartment().getNumber());
            }
        }

        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);
            System.out.println("🔐 Admin created: admin / admin");
        }

        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user"));
            user.setRoles(Set.of(userRole));

            Tenant tenant = tenantRepository.findByName("Tenant Ap1").orElse(null);
            user.setTenant(tenant);

            userRepository.save(user);
            System.out.println("👤 User generic created: user / user");
        }

        System.out.println("✅ DataLoader: The database has been successfully populated.");
    }
}






