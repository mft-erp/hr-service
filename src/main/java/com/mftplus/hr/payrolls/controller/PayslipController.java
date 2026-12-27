package com.mftplus.hr.payrolls.controller;

import com.mftplus.hr.core.dto.PageResponse;
import com.mftplus.hr.payrolls.dto.request.PayslipRequest;
import com.mftplus.hr.payrolls.dto.response.PayslipResponse;
import com.mftplus.hr.payrolls.model.Payslip;
import com.mftplus.hr.payrolls.service.PaySlipService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

/**
 * کنترلر REST مدیریت فیش‌های حقوقی.
 *
 * @see PaySlipService
 * @since 1.0.0
 */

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

    @GetMapping
    public ResponseEntity<PageResponse<PayslipResponse>> findAll(
            @RequestParam(defaultValue = "0")@Min(0) int page,
            @RequestParam(defaultValue = "1") @Min(1) @Max(100) int size
    ){
        return ResponseEntity.ok(service.findAll(page , size));
    }



    //=====================================
    // GetByID
    //=====================================

    @GetMapping("/{id}")
    @SneakyThrows
    public ResponseEntity<Payslip> findById(@PathVariable UUID id){
        return ResponseEntity.ok(service.findById(id));
    }




    //======================================
    //POST
    //======================================

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PayslipResponse> create( @Valid @RequestBody PayslipRequest request){
        PayslipResponse response = service.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    //======================================
    //PUT
    //======================================

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "ویرایش و محاسبه مجدد فیش حقوقی")
    public ResponseEntity<PayslipResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody PayslipRequest request
    ) {
        return ResponseEntity.ok(service.update(id, request));
    }



    //=======================================
    //PATCH
    //=======================================

    //todo:




    //========================================
    //DELETE
    //========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }


}
