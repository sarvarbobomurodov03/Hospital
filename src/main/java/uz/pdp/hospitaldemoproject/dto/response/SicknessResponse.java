package uz.pdp.hospitaldemoproject.dto.response;

import lombok.Data;
import uz.pdp.hospitaldemoproject.entity.Sickness;

@Data
public class SicknessResponse {
    private String name;
    private String comment;

    public SicknessResponse(Sickness sickness) {
        this.name = sickness.getName();
        this.comment = sickness.getComment();
    }
}
