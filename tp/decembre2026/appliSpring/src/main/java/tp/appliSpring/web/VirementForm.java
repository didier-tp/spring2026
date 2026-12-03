package tp.appliSpring.web;

import lombok.*;

@Getter @Setter
@ToString @NoArgsConstructor
@AllArgsConstructor
public class VirementForm {

    private Double montant;
    private Long numCptDeb;
    private Long numCptCred;
}
