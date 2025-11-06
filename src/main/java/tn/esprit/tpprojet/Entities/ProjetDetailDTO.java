package tn.esprit.tpprojet.Entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjetDetailDTO {
    String description;
    String technology;
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class ProjetDTO {
        String description;
        String technology;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }
}
