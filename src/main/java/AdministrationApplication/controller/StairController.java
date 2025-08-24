package AdministrationApplication.controller;

import AdministrationApplication.entity.Stair;
import AdministrationApplication.service.StairService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stairs")
@RequiredArgsConstructor
public class StairController {

    private final StairService stairService;

    @GetMapping
    public List<Stair> getAll() {
        return stairService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stair> getById(@PathVariable Long id) {
        return stairService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Stair save(@RequestBody Stair stair) {
        return stairService.save(stair);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        stairService.delete(id);
    }
}


