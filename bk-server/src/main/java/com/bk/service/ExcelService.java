package com.bk.service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface ExcelService {
    void exportExcel(HttpServletResponse response) throws IOException;
}
