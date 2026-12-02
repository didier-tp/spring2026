package tp.appliSpring.converter;

import org.mapstruct.Mapper;
import tp.appliSpring.dto.Compte;
import tp.appliSpring.entity.CompteEntity;

@Mapper(componentModel = "spring")
public interface MyMapper {

    public Compte compteEntityToCompte(CompteEntity source);
}
