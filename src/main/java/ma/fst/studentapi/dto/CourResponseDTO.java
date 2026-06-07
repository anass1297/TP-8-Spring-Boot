package ma.fst.studentapi.dto;


import java.util.Date;


public record CourResponseDTO(
        int id,
        String titre,
        String description,
        Date dateDebut,
        Date dateFin
) {
}