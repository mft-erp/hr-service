package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.service.AttendanceRecordService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AttendanceRecordController {

    //region زیرساخت

    private final AttendanceRecordService service;

    public AttendanceRecordController(AttendanceRecordService service) {
        this.service = service;
    }

    //endregion

    //region GET ALL

    //endregion

    //region GET BY ID

    //endregion

    //region POST

    //endregion

    //region PUT

    //endregion

    //region PATCH

    //endregion

    //region DELETE

    //endregion
}
