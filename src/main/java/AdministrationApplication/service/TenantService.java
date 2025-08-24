package AdministrationApplication.service;

import AdministrationApplication.entity.Tenant;

import java.util.List;
import java.util.Optional;

public interface TenantService extends GenericService<Tenant, Long> {

    List<Tenant> findAll();
    Optional<Tenant> findById(Long id);
}


