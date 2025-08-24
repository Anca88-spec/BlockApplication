package AdministrationApplication.controller;

import AdministrationApplication.dto.TenantProfileDTO;
import AdministrationApplication.entity.Tenant;
import AdministrationApplication.entity.User;
import AdministrationApplication.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DashboardRestController {

    private final UserService userService;
    private final TenantService tenantService;
    private final WaterIndexService waterIndexService;

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {

            return ResponseEntity.ok(userService.findAll());
        } else {
            String username = authentication.getName();
            User user = userService.findByUsername(username).orElse(null);
            if (user == null || user.getTenant() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Tenant not found");
            }

            Tenant tenant = user.getTenant();

            TenantProfileDTO profile = TenantProfileDTO.fromEntity(tenant, waterIndexService);
            return ResponseEntity.ok(profile);
        }
    }
}
