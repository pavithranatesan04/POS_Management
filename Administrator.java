package com.wipro.pos.service;

import com.wipro.pos.bean.PosBean;
import com.wipro.pos.dao.PosDAO;
import com.wipro.pos.util.InvalidInputException;

import java.util.Date;
import java.util.List;

public class Administrator {

    PosDAO dao = new PosDAO();

    public String addRecord(PosBean bean) {
        try {
            if (bean == null || bean.getCustomerName() == null ||
                bean.getItemName() == null || bean.getTransDate() == null) {
                throw new InvalidInputException("INVALID INPUT");
            }
            if (bean.getCustomerName().length() < 2) {
                throw new InvalidInputException("INVALID CUSTOMER NAME");
            }
            if (bean.getItemName().length() < 2) {
                throw new InvalidInputException("INVALID ITEM NAME");
            }
            if (bean.getQuantity() < 1 || bean.getPrice() <= 0) {
                throw new InvalidInputException("INVALID TRANSACTION DETAILS");
            }
            if (dao.recordExists(bean.getCustomerName(), bean.getTransDate())) {
                throw new InvalidInputException("ALREADY EXISTS");
            }

            String transId = dao.generateTransID(bean.getCustomerName(), bean.getTransDate());
            bean.setTransId(transId);
            bean.setTotalAmount(bean.getQuantity() * bean.getPrice());
            return dao.createRecord(bean);

        } catch (InvalidInputException e) {
            return e.getMessage(); 
        }
    }

    public PosBean viewRecord(String customerName, Date transDate) {
        return dao.fetchRecord(customerName, transDate);
    }

    public List<PosBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}