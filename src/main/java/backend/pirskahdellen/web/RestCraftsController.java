package backend.pirskahdellen.web;

import org.springframework.web.bind.annotation.RestController;

import backend.pirskahdellen.domain.Craft;
import backend.pirskahdellen.domain.CraftRepository;

import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController

public class RestCraftsController {

    private final CraftRepository craftRepository;

    public RestCraftsController(CraftRepository craftRepository) {
        this.craftRepository = craftRepository;

    }

    @GetMapping("/crafts")
    public Iterable<Craft> getAllCrafts() {
        return craftRepository.findAll();
    }

    @GetMapping("/crafts/{id}")
    public Optional<Craft> findCraftById(@PathVariable("id") Long craftId) {
        return craftRepository.findById(craftId);
    }

    @PostMapping("/crafts")
    public Craft saveNewCraft(@RequestBody Craft craft) {
        return craftRepository.save(craft);
    }

    @PutMapping("crafts/{id}")
    public Craft saveEditedCraft(@RequestBody Craft editedCraft, @PathVariable("id") Long craftId) {

        editedCraft.setCraftId(craftId);
        return craftRepository.save(editedCraft);

    }

    @DeleteMapping("/crafts/{id}")
    public Iterable<Craft> deleteCraft(@PathVariable("id") Long craftId) {
        craftRepository.deleteById(craftId);
        return craftRepository.findAll();
    }

}
