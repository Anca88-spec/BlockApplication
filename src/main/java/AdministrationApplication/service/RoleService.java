package AdministrationApplication.service;

import AdministrationApplication.entity.Role;

import java.util.Optional;

public interface RoleService extends GenericService<Role, Long> {
    Optional<Role> findByName(String name);
}



