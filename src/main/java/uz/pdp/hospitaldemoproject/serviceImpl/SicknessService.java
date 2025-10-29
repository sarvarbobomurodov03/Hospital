package uz.pdp.hospitaldemoproject.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.hospitaldemoproject.dto.request.SicknessRequest;
import uz.pdp.hospitaldemoproject.dto.response.SicknessResponse;
import uz.pdp.hospitaldemoproject.entity.Sickness;
import uz.pdp.hospitaldemoproject.repository.SicknessRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SicknessService {
    private final SicknessRepository sicknessRepository;

    public SicknessResponse createSickness(SicknessRequest sicknessRequest) {
        Sickness sickness = new Sickness();
        sickness.setName(sicknessRequest.getName());
        sickness.setComment(sicknessRequest.getComment());
        sicknessRepository.save(sickness);
        return new SicknessResponse(sickness);
    }

    public SicknessResponse updateSickness(SicknessRequest sicknessRequest) {
        Sickness sickness = sicknessRepository.findById(sicknessRequest.getId()).orElse(null);
        if (sickness != null) {
            sickness.setName(sicknessRequest.getName());
            sickness.setComment(sicknessRequest.getComment());
            sicknessRepository.save(sickness);
            return new SicknessResponse(sickness);
        }else return null;
    }

    public String delete (Long id) {
        Sickness sickness = sicknessRepository.findById(id).orElse(null);
        if (sickness != null) {
            sicknessRepository.delete(sickness);
            return "Sickness deleted";
        }
        return "Sickness not found";
    }

    public List<SicknessResponse> listAllSickness() {
        List<Sickness> sicknessList = sicknessRepository.findAll();
        List<SicknessResponse> sicknessResponseList = new ArrayList<>();
        for (Sickness sickness : sicknessList) {
            sicknessResponseList.add(new SicknessResponse(sickness));
        }
        return sicknessResponseList;
    }

    public Sickness getSicknessById(Long id) {
        Sickness sickness = sicknessRepository.findById(id).orElse(null);
        if (sickness != null) {
            return sickness;
        }
        return null;
    }

    public SicknessResponse getById(Long id) {
        Sickness sickness = sicknessRepository.findById(id).orElse(null);
        if (sickness != null) {
            return new SicknessResponse(sickness);
        }
        return null;
    }



}
