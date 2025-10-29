package uz.pdp.hospitaldemoproject.dto.request;

import lombok.Data;

@Data
public class SicknessRequest {
    private Long id;
    private String name;
    private String comment;
}
