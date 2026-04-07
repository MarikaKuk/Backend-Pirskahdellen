package backend.pirskahdellen.domain;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity

public class Maincategory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long maincategoryId;
    private String name;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "maincategory")
    private List<Subcategory> subcategories;

    public Maincategory() {
    }

    public Maincategory(String name) {
        this.name = name;
    }

    public Long getMaincategoryId() {
        return maincategoryId;
    }

    public void setMaincategoryId(Long maincategoryId) {
        this.maincategoryId = maincategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
