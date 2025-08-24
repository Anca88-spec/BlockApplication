package AdministrationApplication.controller;

import AdministrationApplication.entity.Tenant;
import AdministrationApplication.service.ApartmentService;
import AdministrationApplication.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final TenantService tenantService;
    private final ApartmentService apartmentService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/tenants/list")
    public String tenantsList(Model model) {
        model.addAttribute("tenants", tenantService.findAll());
        return "tenants_list";
    }

    // Add new tenant form
    @GetMapping("/tenants/nou")
    public String addTenantForm(Model model) {
        model.addAttribute("tenant", new Tenant());
        model.addAttribute("apartments", apartmentService.findAll());
        return "tenant_form";
    }

    // Edit tenant form
    @GetMapping("/tenants/edit/{id}")
    public String editTenantForm(@PathVariable Long id, Model model) {
        Optional<Tenant> tenantOpt = tenantService.findById(id);
        if (tenantOpt.isEmpty()) {
            return "redirect:/tenants/list";
        }
        model.addAttribute("tenant", tenantOpt.get());
        model.addAttribute("apartments", apartmentService.findAll());
        return "tenant_form";
    }
}
