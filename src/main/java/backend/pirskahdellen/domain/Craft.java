package backend.pirskahdellen.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity

public class Craft {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long craftId;

    @NotEmpty(message = "Otsikko ei voi olla tyhjä")
    @Size(min = 4, max = 50, message = "Otsikon pituus 4-50 merkkiä")
    private String title;
    @NotEmpty(message = "Lisätiedot ei voi olla tyhjä")
    @Size(min = 4, max = 250, message = "Lisätietojen pituus 4-250 merkkiä")
    private String notes;
    private String source;

    @ManyToOne
    @JoinColumn(name = "subcategoryId")
    private Subcategory subcategory;

    @ManyToOne
    @JoinColumn(name = "statusId")
    private Status status;

    public Craft() {
    }

    public Craft(String title, String notes, Subcategory subcategory, Status status) {
        this.title = title;
        this.notes = notes;
        this.subcategory = subcategory;
        this.status = status;
    }

    public Craft(String title, String notes, String source, Subcategory subcategory, Status status) {
        this.title = title;
        this.notes = notes;
        this.source = source;
        this.subcategory = subcategory;
        this.status = status;
    }

    public Long getCraftId() {
        return craftId;
    }

    public void setCraftId(Long craftId) {
        this.craftId = craftId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Subcategory getSubcategory() {
        return subcategory;
    }

    public void setSubcategory(Subcategory subcategory) {
        this.subcategory = subcategory;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

}
