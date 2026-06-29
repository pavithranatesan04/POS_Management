package com.wipro.pos.dao;

import com.wipro.pos.bean.PosBean;
import com.wipro.pos.util.DBUtil;
 import java.sql.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PosDAO {
    public String generateTransID(String customerName, Date transDate) {
        String transId = "";
        try {
            DateFormat format = new SimpleDateFormat("yyyyMMdd");
            String temp = format.format(transDate);
            String initials = customerName.substring(0, 2).toUpperCase();
            Connection con = DBUtil.getDBConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT POS_SEQ.NEXTVAL FROM DUAL");
            rs.next();
            int seqNo = rs.getInt(1);
            transId = temp + initials + seqNo;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return transId;
    }

    public boolean recordExists(String customerName, Date transDate) {
        boolean exists = false;
        try {
            Connection con = DBUtil.getDBConnection();
            String sql = "SELECT COUNT(*) FROM POS_TB WHERE CUSTOMER_NAME=? AND TRANS_DATE=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, customerName);
            ps.setDate(2, new java.sql.Date(transDate.getTime()));
            ResultSet rs = ps.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) exists = true;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    public String createRecord(PosBean bean) {
        try {
            Connection con = DBUtil.getDBConnection();
            String sql = "INSERT INTO POS_TB VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bean.getTransId());
            ps.setString(2, bean.getCustomerName());
            ps.setString(3, bean.getItemName());
            ps.setDate(4, new java.sql.Date(bean.getTransDate().getTime()));
            ps.setInt(5, bean.getQuantity());
            ps.setDouble(6, bean.getPrice());
            ps.setDouble(7, bean.getTotalAmount());
            ps.setString(8, bean.getRemarks());
            ps.executeUpdate();
            con.close();
            return bean.getTransId();
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

    public PosBean fetchRecord(String customerName, Date transDate) {
        PosBean bean = null;
        try {
            Connection con = DBUtil.getDBConnection();
            String sql = "SELECT * FROM POS_TB WHERE CUSTOMER_NAME=? AND TRANS_DATE=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, customerName);
            ps.setDate(2, new java.sql.Date(transDate.getTime()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                bean = new PosBean();
                bean.setTransId(rs.getString("TRANS_ID"));
                bean.setCustomerName(rs.getString("CUSTOMER_NAME"));
                bean.setItemName(rs.getString("ITEM_NAME"));
                bean.setTransDate(rs.getDate("TRANS_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getDouble("PRICE"));
                bean.setTotalAmount(rs.getDouble("TOTAL_AMOUNT"));
                bean.setRemarks(rs.getString("REMARKS"));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    public List<PosBean> fetchAllRecords() {
        List<PosBean> list = new ArrayList<>();
        try {
            Connection con = DBUtil.getDBConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM POS_TB");
            while (rs.next()) {
                PosBean bean = new PosBean();
                bean.setTransId(rs.getString("TRANS_ID"));
                bean.setCustomerName(rs.getString("CUSTOMER_NAME"));
                bean.setItemName(rs.getString("ITEM_NAME"));
                bean.setTransDate(rs.getDate("TRANS_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getDouble("PRICE"));
                bean.setTotalAmount(rs.getDouble("TOTAL_AMOUNT"));
                bean.setRemarks(rs.getString("REMARKS"));
                list.add(bean);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}