package AdministrationApplication.controller;

import AdministrationApplication.entity.Tenant;
import AdministrationApplication.service.TenantService;
import AdministrationApplication.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<Tenant> createTenant(@RequestBody Tenant tenant) {

        Tenant savedTenant = tenantService.save(tenant);

        String baseUsername = savedTenant.getName().replaceAll("\\s+", "").toLowerCase();
        String username = baseUsername + savedTenant.getId();

        String rawPassword = savedTenant.getApartment() != null
                ? savedTenant.getApartment().getNumber()
                : "defaultPass123";

        userService.createUserFromTenantWithCredentials(savedTenant, username, rawPassword);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedTenant);
    }

}
