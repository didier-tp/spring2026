package tp.appliSpring.dto;


import jakarta.validation.constraints.Min;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    private Long numero;

    @Length(min=2, max=30, message = "Invalid label, length should be in [2,30]")
    private String label;

    @Min(value = -99999)
    private Double solde;
}

/*
public record Compte(Long numero,String label, Double solde){
}
 */