package AdministrationApplication.controller;

import AdministrationApplication.entity.Block;
import AdministrationApplication.service.BlockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blocks")
@RequiredArgsConstructor
public class BlockController {

    private final BlockService blockService;

    @GetMapping
    public List<Block> getAll() {
        return blockService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Block> getById(@PathVariable Long id) {
        return blockService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Block save(@RequestBody Block block) {
        return blockService.save(block);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        blockService.delete(id);
    }
}

