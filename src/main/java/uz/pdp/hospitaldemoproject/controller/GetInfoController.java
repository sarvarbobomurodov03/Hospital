package uz.pdp.hospitaldemoproject.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uz.pdp.hospitaldemoproject.serviceImpl.IvvService;

import java.util.Map;

import static org.springframework.http.HttpStatus.OK;
import static org.springframework.web.bind.annotation.RequestMethod.GET;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v.1/getInfo/")
public class GetInfoController {
    private final IvvService iivService;


    @RequestMapping(value = "passportUzb3", method = GET)
    public ResponseEntity<Map<String, Object>> passportUzb3(@RequestParam String pinfl, @RequestParam String passNumber) {
        return new ResponseEntity<>(iivService.passportUzb3(pinfl,passNumber), OK);
    }
}
