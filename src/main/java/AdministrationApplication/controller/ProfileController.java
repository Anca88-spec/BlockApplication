package AdministrationApplication.controller;

import AdministrationApplication.dto.TenantProfileDTO;
import AdministrationApplication.entity.Tenant;
import AdministrationApplication.entity.User;
import AdministrationApplication.service.UserService;
import AdministrationApplication.service.WaterIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;
    private final WaterIndexService waterIndexService;

    @GetMapping("/me")
    public String getLoggedUsername(Authentication authentication) {
        return authentication.getName();
    }

    @GetMapping("/tenant")
    public ResponseEntity<TenantProfileDTO> getTenantProfile(Authentication authentication) {
        String username = authentication.getName();

        User user = userService.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Tenant tenant = user.getTenant();
        if (tenant == null || tenant.getApartment() == null) {
            return ResponseEntity.badRequest().build();
        }

        var apartment = tenant.getApartment();
        var waterIndexes = waterIndexService.findByApartmentIdOrdered(apartment.getId());

        TenantProfileDTO dto = new TenantProfileDTO();
        dto.setTenantName(tenant.getName());
        dto.setPhone(tenant.getPhone());
        dto.setEmail(tenant.getEmail());
        dto.setApartmentNumber(apartment.getNumber());
        dto.setWaterIndexes(waterIndexes);

        return ResponseEntity.ok(dto);
    }
}


