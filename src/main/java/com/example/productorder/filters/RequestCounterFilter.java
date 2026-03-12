package com.example.productorder.filters;

import jakarta.servlet.*;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RequestCounterFilter implements Filter {

    private int counter = 0;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        System.out.println("Filter--> RequestCounterFilter -->PreProcessing in filters");
        counter++;
        request.setAttribute("requestCounter:-", counter);
        chain.doFilter(request, response);
        // response.getWriter().write(counter+"");

        System.out.println("Filter--> RequestCounterFilter -->PostProcessing in filters");
    }
}
