package backend.pirskahdellen.domain;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Subcategory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long subcategoryId;
    private String name;

    @ManyToOne
    @JoinColumn(name = "maincategoryId")
    private Maincategory maincategory;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "subcategory")
    private List<Craft> crafts;

    public Subcategory() {
    }

    public Subcategory(String name, Maincategory maincategory) {
        this.name = name;
        this.maincategory = maincategory;
    }

    public Long getSubcategoryId() {
        return subcategoryId;
    }

    public void setSubcategoryId(Long subcategoryId) {
        this.subcategoryId = subcategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Maincategory getMaincategory() {
        return maincategory;
    }

    public void setMaincategory(Maincategory maincategory) {
        this.maincategory = maincategory;
    }

}
