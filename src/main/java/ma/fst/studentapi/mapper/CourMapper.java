package ma.fst.studentapi.mapper;

import ma.fst.studentapi.dto.CourRequestDTO;
import ma.fst.studentapi.dto.CourResponseDTO;
import  ma.fst.studentapi.entity.Cour;
import org.springframework.stereotype.Component;

@Component
public class CourMapper {



    public Cour toEntity(CourRequestDTO dto) {
        Cour cour = new Cour();
        cour.setTitre(dto.titre());
        cour.setDescription(dto.description());
        cour.setDateDebut(dto.dateDebut());
        cour.setDateFin(dto.dateFin());
        return cour;
    }

    public CourResponseDTO toResponseDTO(Cour cour) {
        return new CourResponseDTO(
                cour.getId(),
                cour.getTitre(),
                cour.getDescription(),
                cour.getDateDebut(),
                cour.getDateFin()

        );
    }

    public void updateEntityFromDTO(CourRequestDTO dto, Cour cour) {
        cour.setTitre(dto.titre());
        cour.setDescription(dto.description());
        cour.setDateDebut(dto.dateDebut());
        cour.setDateFin(dto.dateFin());
    }
}