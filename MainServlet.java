package com.wipro.pos.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.pos.bean.PosBean;
import com.wipro.pos.service.Administrator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    public String addRecord(HttpServletRequest request) {
        PosBean bean = new PosBean();
        try {
            bean.setCustomerName(request.getParameter("customerName"));
            bean.setItemName(request.getParameter("itemName"));

            String dateStr = request.getParameter("transDate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date transDate = sdf.parse(dateStr);
            bean.setTransDate(transDate);

            bean.setQuantity(Integer.parseInt(request.getParameter("quantity")));
            bean.setPrice(Double.parseDouble(request.getParameter("price")));
            bean.setRemarks(request.getParameter("remarks"));

        } catch (Exception e) {
            return "FAIL";
        }
        return admin.addRecord(bean);
    }

    public PosBean viewRecord(HttpServletRequest request) {
        try {
            String customerName = request.getParameter("customerName");
            String dateStr = request.getParameter("transDate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date transDate = sdf.parse(dateStr);
            return admin.viewRecord(customerName, transDate);
        } catch (Exception e) {
            return null;
        }
    }

    public List<PosBean> viewAllRecords(HttpServletRequest request) {
        return admin.viewAllRecords();
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String operation = req.getParameter("operation");

        if (operation.equals("newRecord")) {
            String result = addRecord(req);
            if (result.equals("FAIL") || result.startsWith("INVALID") || result.equals("ALREADY EXISTS")) {
            	resp.sendRedirect("error.html");
            } else {
                resp.sendRedirect("success.html");
            }
        

        } else if (operation.equals("viewRecord")) {
            PosBean bean = viewRecord(req);
            if (bean == null) {
                req.setAttribute("message", "No matching records exists! Please try again!");
                req.getRequestDispatcher("displayTransaction.jsp").forward(req, resp);
            } else {
                req.setAttribute("bean", bean);
                req.getRequestDispatcher("displayTransaction.jsp").forward(req, resp);
            }

        } else if (operation.equals("viewAllRecords")) {
            List<PosBean> list = viewAllRecords(req);
            if (list.isEmpty()) {
                req.setAttribute("message", "No records available!");
            } else {
                req.setAttribute("list", list);
            }
            req.getRequestDispatcher("displayAllTransactions.jsp").forward(req, resp);
        }
    }
}