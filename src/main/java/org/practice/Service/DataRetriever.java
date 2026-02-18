package org.practice.Service;

import org.practice.Config.DBConnection;
import org.practice.Entity.InvoiceStatus;
import org.practice.Entity.InvoiceTotal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<InvoiceTotal> findInvoiceTotals(){
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement("select i.id, i.customer_name, sum(il.unit_price * il.quantity) as total_amount\n" +
                    "from invoice i\n" +
                    "join invoice_line il on i.id = il.invoice_id\n" +
                    "group by i.id, i.customer_name;");

        ){
            ResultSet rs = ps.executeQuery();
            List<InvoiceTotal> invoiceTotals = new ArrayList<InvoiceTotal>();
            while(rs.next()){
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setId_client(rs.getInt("id"));
                invoiceTotal.setName_client(rs.getString("customer_name"));
                invoiceTotal.setStatus(InvoiceStatus.valueOf(rs.getString("status")));
                invoiceTotals.add(invoiceTotal);
            }
            return invoiceTotals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
