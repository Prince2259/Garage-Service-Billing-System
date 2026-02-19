package service;

import config.DbConfig;
import entity.Customer;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    public int addCustomer(Customer customer) throws SQLException {

    int generatedId = 0;

    String sql = "INSERT INTO customers (name,phone) VALUES (?,?)";

    try(Connection conn = DbConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        ps.setString(1, customer.getName());
        ps.setString(2, customer.getPhone());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if(rs.next()){
            generatedId = rs.getInt(1);
        }
    }

    return generatedId;
}


    public List<Customer> getAllCustomers() throws SQLException
    {
        List<Customer> list = new ArrayList<>();
        Connection conn = DbConfig.getConnection();
        Statement st= conn.createStatement();
        ResultSet rs= st.executeQuery("SELECT * from customers");
        while(rs.next())
        {
            list.add(new Customer(rs.getInt("id"),
                    rs.getString("name"),rs.getString("phone")));
        }
        return list;
    }

    public Customer getCustomersBasesOnNum(String number) throws SQLException
    {

        Customer customer=new Customer();
        Connection conn = DbConfig.getConnection();
        Statement st= conn.createStatement();
        ResultSet rs= st.executeQuery("SELECT * from customers where phone = "+number);
        while(rs.next())
        {
             customer = new Customer(rs.getInt("id"),
                    rs.getString("name"), rs.getString("phone"));
        }
        return customer;
    }
}