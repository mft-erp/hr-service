package com.mftplus.hr.payrolls.controller;

import com.mftplus.hr.payrolls.model.Payslip;
import com.mftplus.hr.payrolls.repository.PayslipRepository;
import com.mftplus.hr.payrolls.service.PaySlipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/v1/payslips",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class PayslipController {

    private PaySlipService service;

    public PayslipController(PaySlipService service) {
        this.service = service;
    }
//==================================
    //   Get ALL
    //==================================

    //todo:تغییر Payslip
    // به PayslipResponse
    public ResponseEntity<List<Payslip>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }










    //=====================================
    // GetByID
    //=====================================






    //======================================
    //POST
    //======================================




    //======================================
    //PUT
    //======================================




    //=======================================
    //PATCH
    //=======================================



    //========================================
    //DELETE
    //========================================
}
