package com.mftplus.hr.payrolls.controller;

import com.mftplus.hr.payrolls.dto.response.PayrollPeriodResponse;
import com.mftplus.hr.payrolls.model.PayrollPeriod;
import com.mftplus.hr.payrolls.service.PayrollPeriodService;
import jakarta.validation.Valid;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * کنترلر REST مدیریت دوره حقوقی.
 * فقط دریافت درخواست و تولید پاسخ HTTP؛ منطق کسب و کار در Service است.
 * @since 1.0.0
 * @see PayrollPeriodService
 */

@RestController
@RequestMapping(
        path = "/api/v1/payrolls-period",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class PayRollPeriodController {
    /**
     * اعمال وابستگی ها
     */
    private final PayrollPeriodService service;

    public PayRollPeriodController(PayrollPeriodService service) {
        this.service = service;
    }

    //==================================
    //   Get ALL
    //==================================

    /**
     *دریافت لیست صفحات1(
     * دریافت لیست صفحات براساس صفحه و مشخصات2(
     */

    @GetMapping("/paged")
    public ResponseEntity <List<PayrollPeriodResponse>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    public ResponseEntity<List<PayrollPeriodResponse>> findAllPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return ResponseEntity.ok(service.findAll(page,size));
    }



    //=====================================
    // GetByID
    //=====================================

    /**
     *دریافت جزئیات یک دوره حقوقی براساس شناسه
     */



    @GetMapping("/{id}")
    @SneakyThrows
    //todo:عوض کردن پارامتر PayrollPeriod
    // به پارامتر PayrollPeriodResponse
    public ResponseEntity<PayrollPeriod> findById(@PathVariable UUID id){
        return ResponseEntity.ok(service.findById(id));
    }



    //======================================
    //POST
    //======================================

    /**
     *ایجاد دوره حقوقی جدید
     */

    //todo:عوض کردن پارامتر PayrollPeriod
    // به پارامتر PayrollPeriodRequest
    public ResponseEntity<PayrollPeriod> create(@Valid @RequestBody PayrollPeriod request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }


    //======================================
    //PUT
    //======================================

    /**
     *ویرایش کامل دوره حقوقی
     */

    //todo:عوض کردن پارامتر PayrollPeriod
    // به پارامتر PayrollPeriodRequest
    @PutMapping("/{id}")
    @SneakyThrows
    public ResponseEntity<PayrollPeriod> update(
        @PathVariable UUID id,
        @Valid @RequestBody PayrollPeriod request
    ) {
        return ResponseEntity.ok(service.update(id,request));
    }


    //=======================================
    //PATCH
    //=======================================

    /**
     *ویرایش جزئی دوره حقوقی
     */

    //todo:ساخت PayrollPeriodPatchRequest
    // وجایگزین کردن عبارت زیر با آن
    @PatchMapping("{id}")
    @SneakyThrows
    public ResponseEntity<PayrollPeriod> patch(
            @PathVariable UUID id,
            @Valid @RequestBody PayrollPeriod request
    ){
        //todo:استفاده از patch
        // به جای update
        return ResponseEntity.ok(service.update(id,request));
    }


    //========================================
    //DELETE
    //========================================

    /**
     *حذف نرم دوره حقوقی
     */
    public ResponseEntity<Void> delete(
            @PathVariable UUID id
    ){
        service.deletedById(id);
        return ResponseEntity.noContent().build();
    }

    //endregion


}
