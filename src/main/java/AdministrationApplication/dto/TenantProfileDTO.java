package AdministrationApplication.dto;

import AdministrationApplication.entity.Tenant;
import AdministrationApplication.entity.WaterIndex;
import AdministrationApplication.service.WaterIndexService;
import lombok.Data;

import java.util.List;

@Data
public class TenantProfileDTO {
    private String tenantName;
    private String phone;
    private String email;
    private String apartmentNumber;
    private List<WaterIndex> waterIndexes;

    public static TenantProfileDTO fromEntity(Tenant tenant, WaterIndexService waterIndexService) {
        TenantProfileDTO dto = new TenantProfileDTO();
        dto.setTenantName(tenant.getName());
        dto.setPhone(tenant.getPhone());
        dto.setEmail(tenant.getEmail());

        if (tenant.getApartment() != null) {
            dto.setApartmentNumber(tenant.getApartment().getNumber());
            dto.setWaterIndexes(waterIndexService.findByApartment(tenant.getApartment()));
        }

        return dto;
    }
}

