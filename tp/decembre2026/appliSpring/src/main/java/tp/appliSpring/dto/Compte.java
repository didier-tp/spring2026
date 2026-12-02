package tp.appliSpring.dto;


import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    private Long numero;
    private String label;
    private Double solde;
}

/*
public record Compte(Long numero,String label, Double solde){
}
 */