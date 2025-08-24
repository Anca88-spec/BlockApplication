package AdministrationApplication.controller;

import AdministrationApplication.entity.Apartment;
import AdministrationApplication.service.ApartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/apartments")
@RequiredArgsConstructor
public class ApartmentController {

    private final ApartmentService apartmentService;

    @GetMapping
    public String listApartments(Model model) {
        List<Apartment> apartments = apartmentService.findAll();
        model.addAttribute("apartments", apartments);
        return "apartment/list";
    }

    @PostMapping("/{id}/update-index")
    public String updateWaterIndex(@PathVariable Long id, @RequestParam Double newIndex) {
        apartmentService.updateWaterIndex(id, newIndex);
        return "redirect:/apartments";
    }
}



