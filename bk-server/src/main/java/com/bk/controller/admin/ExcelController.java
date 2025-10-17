package com.bk.controller.admin;

import com.bk.result.Result;
import com.bk.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@RequestMapping("/admin/report")
public class ExcelController {
    @Autowired
    private ExcelService excelService;

    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        excelService.exportExcel(response);

    }
}
