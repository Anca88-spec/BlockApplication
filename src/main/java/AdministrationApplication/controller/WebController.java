package AdministrationApplication.controller;

import AdministrationApplication.entity.WaterIndex;
import AdministrationApplication.service.ApartmentService;
import AdministrationApplication.service.WaterIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/water")
@RequiredArgsConstructor
public class WebController {

    private final WaterIndexService waterIndexService;
    private final ApartmentService apartmentService;

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("waterIndex", new WaterIndex());
        model.addAttribute("apartments", apartmentService.findAll());
        return "water_index_form";
    }

    @PostMapping("/new")
    public String addNewIndex(@ModelAttribute WaterIndex waterIndex) {

        Long apartmentId = waterIndex.getApartment().getId();
        Double newIndex = waterIndex.getIndexValue();
        LocalDate readingDate = waterIndex.getReadingDate();

        waterIndexService.updateOrCreateWaterIndex(apartmentId, newIndex, readingDate);

        return "redirect:/water/list";
    }

    @GetMapping("/list")
    public String listAllIndexes(Model model) {
        List<WaterIndex> allIndexes = waterIndexService.findAll();
        model.addAttribute("waterIndexes", allIndexes);
        return "water_index_list";
    }
}








