package com.checkmarx.demo;

import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

public final class ForeignProjectSink {
    public Process run(HttpServletRequest request) throws IOException {
        return Runtime.getRuntime().exec(request.getParameter("foreignCommand"));
    }
}
