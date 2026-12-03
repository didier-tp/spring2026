package tp.appliSpring.web;

import jakarta.validation.constraints.Min;
import lombok.*;

@Getter @Setter
@ToString @NoArgsConstructor
@AllArgsConstructor
public class VirementForm {

    @Min(0)
    private Double montant;

    private Long numCptDeb;
    private Long numCptCred;
}
