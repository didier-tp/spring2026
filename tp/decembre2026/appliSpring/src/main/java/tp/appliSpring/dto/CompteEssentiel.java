package tp.appliSpring.dto;

import lombok.*;

/*
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CompteEssentiel {
    private String label;
    private Double solde;
}
*/
public record CompteEssentiel( String label,   Double solde){
}