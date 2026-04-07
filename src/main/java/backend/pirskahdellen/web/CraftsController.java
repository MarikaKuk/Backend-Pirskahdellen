package backend.pirskahdellen.web;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import backend.pirskahdellen.domain.Craft;
import backend.pirskahdellen.domain.CraftRepository;
import backend.pirskahdellen.domain.StatusRepository;
import backend.pirskahdellen.domain.SubcategoryRepository;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller

public class CraftsController {

    private final CraftRepository craftRepository;
    private final StatusRepository statusRepository;
    private final SubcategoryRepository subcategoryRepository;

    public CraftsController(CraftRepository craftRepository, StatusRepository statusRepository,
            SubcategoryRepository subcategoryRepository) {
        this.craftRepository = craftRepository;
        this.statusRepository = statusRepository;
        this.subcategoryRepository = subcategoryRepository;
    }

    @GetMapping("/plannedcrafts")
    public String showPlannedCrafts(Model model) {
        model.addAttribute("crafts", craftRepository.findByStatusStatus("Suunnitelma"));
        model.addAttribute("craft", new Craft());
        model.addAttribute("statuses", statusRepository.findAll());
        model.addAttribute("craftSubcategories", subcategoryRepository.findByMaincategoryName("Käsityöt"));
        return "craftlist";
    }

    @GetMapping("/donecrafts")
    public String showDoneCrafts(Model model) {
        model.addAttribute("crafts", craftRepository.findByStatusStatus("Valmis"));
        model.addAttribute("craft", new Craft());
        model.addAttribute("statuses", statusRepository.findAll());
        model.addAttribute("craftSubcategories", subcategoryRepository.findByMaincategoryName("Käsityöt"));
        return "craftlist";
    }

    @PostMapping("/addcraft")
    public String saveNewCraft(@Valid Craft craft, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("craft", craft);
            model.addAttribute("statuses", statusRepository.findAll());
            model.addAttribute("craftSubcategories", subcategoryRepository.findByMaincategoryName("Käsityöt"));
            return "craftlist";
        }
        craftRepository.save(craft);

        String status = craft.getStatus().getStatus();
        if ("Suunnitelma".equals(status)) {
            return "redirect:/plannedcrafts";
        } else
            return "redirect:/donecrafts";
    }

    @GetMapping("/deleteCraft/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteCraft(@PathVariable("id") Long craftId, Model model) {
        if (!craftRepository.existsById(craftId)) {
            return "errorpage";
        }
        craftRepository.deleteById(craftId);
        return "redirect:../plannedcrafts";
    }

    @GetMapping("/editCraft/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String editCraft(@PathVariable("id") Long craftId, Model model) {
        if (!craftRepository.existsById(craftId)) {
            return "errorpage";
        }
        model.addAttribute("craft", craftRepository.findById(craftId));
        model.addAttribute("statuses", statusRepository.findAll());
        model.addAttribute("craftSubcategories", subcategoryRepository.findByMaincategoryName("Käsityöt"));

        return "editcraft";
    }

    @PostMapping("/saveCraftEdit")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String saveCraftEdit(@Valid Craft craft, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("craft", craft);
            model.addAttribute("statuses", statusRepository.findAll());
            model.addAttribute("craftSubcategories", subcategoryRepository.findByMaincategoryName("Käsityöt"));
            return "editcraft";
        }

        craftRepository.save(craft);

        String status = craft.getStatus().getStatus();
        if ("Suunnitelma".equals(status)) {
            return "redirect:/plannedcrafts";
        } else
            return "redirect:/donecrafts";

    }

}
