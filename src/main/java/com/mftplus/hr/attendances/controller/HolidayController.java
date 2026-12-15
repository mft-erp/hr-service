package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.service.HolidayService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolidayController {

    //region زیرساخت

    private final HolidayService service;

    public HolidayController(HolidayService service) {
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
