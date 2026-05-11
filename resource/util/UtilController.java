package com.example.app.resource.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.app.service.util.UtilService;
import springfox.documentation.annotations.ApiIgnore;

import java.text.ParseException;
import java.util.Date;

@RestController
@ApiIgnore
@RequestMapping(value = "/uteis")
public class UtilController {

    @Autowired
    public UtilService service;
    @RequestMapping(value = "/vencimento", method = RequestMethod.GET)
    public ResponseEntity<Date> getDataVencimento(@RequestParam("data") String data) {
        try {
            return ResponseEntity.ok(this.service.getDtVencimento(data));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
