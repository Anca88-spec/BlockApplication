package AdministrationApplication.controller;

import AdministrationApplication.service.ApartmentService;
import AdministrationApplication.service.WaterIndexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class WaterIndexController {

    @Autowired
    private WaterIndexService waterIndexService;

    @Autowired
    private ApartmentService apartmentService;

    @GetMapping("/water-index/list")
    public String showIndexList(Model model) {
        model.addAttribute("indexes", waterIndexService.getAllLatestConsumptions());
        return "water-index-list";
    }

    @GetMapping("/water-index/add")
    public String showAddForm(Model model) {
        model.addAttribute("apartments", apartmentService.findAll());
        return "water-index-add-form";
    }

    @PostMapping("/water-index/save")
    public String saveWaterIndex(
            @RequestParam Long apartmentId,
            @RequestParam Double newIndex,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate readingDate,
            RedirectAttributes redirectAttributes) {

        try {
            waterIndexService.updateOrCreateWaterIndex(apartmentId, newIndex, readingDate);
            redirectAttributes.addFlashAttribute("successMessage", "Index saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving: " + e.getMessage());
        }

        return "redirect:/water-index/list";
    }
}




























