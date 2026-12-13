package com.mftplus.hr.payrolls.service;

import com.mftplus.hr.payrolls.exception.PayrollResourceNotFoundException;
import com.mftplus.hr.payrolls.model.SalaryItemType;
import com.mftplus.hr.payrolls.repository.SalaryItemTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت انواع آیتم های حقوقی
 */

@Service
@Transactional
public class SalaryItemTypeService {
    private SalaryItemTypeRepository salaryItemTypeRepository;

    public SalaryItemTypeService(SalaryItemTypeRepository salaryItemTypeRepository) {
        this.salaryItemTypeRepository = salaryItemTypeRepository;
    }

    public void save(SalaryItemType salaryItemType) {
        salaryItemTypeRepository.save(salaryItemType);
    }

    public void update(SalaryItemType salaryItemType) {
        salaryItemTypeRepository.save(salaryItemType);
    }

    public void deleteById(UUID id) {
        salaryItemTypeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<SalaryItemType> findAll() {
        return salaryItemTypeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public SalaryItemType findById(UUID id) throws PayrollResourceNotFoundException {
        return salaryItemTypeRepository.findById(id).orElseThrow(() -> new PayrollResourceNotFoundException(
                "این آیتم حقوقی با این شناسه یافت نشد" + id
        ));
    }


    //todo:
//    public SalaryItemType create(SalaryItemType salaryItemType) {
//
//    }

    //todo:
//    public SalaryItemType update(UUID id , SalaryItemType updated) throws PayrollResourceNotFoundException {
//
//    }




}
