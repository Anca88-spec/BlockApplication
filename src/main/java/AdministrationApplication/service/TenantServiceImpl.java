package AdministrationApplication.service;

import AdministrationApplication.entity.Tenant;
import AdministrationApplication.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;
    private final UserService userService;

    @Override
    public Tenant save(Tenant tenant) {
        Tenant savedTenant = tenantRepository.save(tenant);

        String baseUsername = tenant.getName().replaceAll("\\s+", "").toLowerCase();
        String username = baseUsername + savedTenant.getId();

        String rawPassword = (savedTenant.getApartment() != null && savedTenant.getApartment().getNumber() != null)
                ? savedTenant.getApartment().getNumber()
                : "defaultPass123";

        userService.createUserFromTenantWithCredentials(savedTenant, username, rawPassword);

        return savedTenant;
    }

    @Override
    public void delete(Long id) {
        tenantRepository.deleteById(id);
    }

    @Override
    public List<Tenant> findAll() {
        return tenantRepository.findAll();
    }

    @Override
    public Optional<Tenant> findById(Long id) {
        return tenantRepository.findById(id);
    }
}
