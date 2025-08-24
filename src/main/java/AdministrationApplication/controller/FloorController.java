package AdministrationApplication.controller;

import AdministrationApplication.entity.Floor;
import AdministrationApplication.service.FloorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/floors")
@RequiredArgsConstructor
public class FloorController {

    private final FloorService floorService;

    @GetMapping
    public List<Floor> getAll() {
        return floorService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Floor> getById(@PathVariable Long id) {
        return floorService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Floor save(@RequestBody Floor floor) {
        return floorService.save(floor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        floorService.delete(id);
    }
}


