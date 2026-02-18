package org.practice.Service;

import org.practice.Config.DBConnection;
import org.practice.Entity.InvoiceStatus;
import org.practice.Entity.InvoiceStatusTotal;
import org.practice.Entity.InvoiceTaxSummary;
import org.practice.Entity.InvoiceTotal;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<InvoiceTotal> findInvoiceTotals(){
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement(
                    "select i.id, i.customer_name, i.status as status, sum(il.unit_price * il.quantity) as total_amount from invoice i join invoice_line il on i.id = il.invoice_id group by i.id, i.customer_name;");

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

    public List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals(){
        String sql = """
                select i.id, i.customer_name,i.status, sum(il.unit_price * il.quantity) as total_amount from invoice i
                join invoice_line il on
                i.id = il.invoice_id
                where i.status = 'CONFIRMED' or i.status = 'PAID'
                group by i.id, i.customer_name
                """;
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ){
            ResultSet rs = ps.executeQuery();
            List<InvoiceTotal> invoiceTotalsPayedOrConfirmed = new ArrayList<>();
            while(rs.next()){
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setId_client(rs.getInt("id"));
                invoiceTotal.setName_client(rs.getString("customer_name"));
                invoiceTotal.setStatus(InvoiceStatus.valueOf(rs.getString("status")));
                invoiceTotalsPayedOrConfirmed.add(invoiceTotal);
            }
            return invoiceTotalsPayedOrConfirmed;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public InvoiceStatusTotal computeStatusTotals(){
        String sql = """
                select status, sum(quantity * unit_price) as total_amount  from invoice i
                join invoice_line il on i.id = il.invoice_id group by status;
                """;
        try(Connection connection = new DBConnection().getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ){
            ResultSet rs = ps.executeQuery();
            InvoiceStatusTotal invoiceStatusTotal = new InvoiceStatusTotal();
            while(rs.next()){
                if(rs.getString("status").equals("CONFIRMED")){
                    invoiceStatusTotal.setTotal_confirmed(rs.getDouble("total_amount"));
                } else if(rs.getString("status").equals("PAID")){
                    invoiceStatusTotal.setTotal_paid(rs.getDouble("total_amount"));
                } else if(rs.getString("status").equals("CANCELLED")){
                    invoiceStatusTotal.setTotal_draft(rs.getDouble("total_amount"));
                }
            }
            return invoiceStatusTotal;

        } catch (RuntimeException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Double computeWeightedTurnover(){
        String sql = """
                    select sum (case when status = 'CONFIRMED' then 0.5 * quantity * unit_price
                    when status = 'PAID' then quantity * unit_price
                    else 0 end) as weighted_turnover from invoice i
                    join invoice_line il on i.id = il.invoice_id;
                """;
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ){
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getDouble("weighted_turnover");
            }
            return 0.0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<InvoiceTaxSummary>  findInvoiceTaxSummaries() {
        String sql = """
                select i.id as invoice_id, sum(il.quantity * il.unit_price) as total_without_tax,
                       sum(il.quantity * il.unit_price) * (tc.rate / 100) as tax,
                       sum(il.quantity * il.unit_price) * (1 + (tc.rate / 100)) as total_with_tax
                from invoice i
                         join invoice_line il on i.id = il.invoice_id
                         join tax_config tc on i.id_tax_config = tc.id
                group by i.id, tc.rate
                order by i.id;
                """;
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ){
            ResultSet rs = ps.executeQuery();
            List<InvoiceTaxSummary> invoiceTaxSummaries = new ArrayList<>();
            while(rs.next()){
                InvoiceTaxSummary invoiceTaxSummary = new InvoiceTaxSummary();
                invoiceTaxSummary.setId_invoice(rs.getInt("invoice_id"));
                invoiceTaxSummary.setNo_tax(rs.getInt("total_without_tax"));
                invoiceTaxSummary.setTax(rs.getInt("tax"));
                invoiceTaxSummary.setTotalWithTax(rs.getInt("total_with_tax"));
                invoiceTaxSummaries.add(invoiceTaxSummary);
            }
            return invoiceTaxSummaries;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public BigDecimal computeWeightedTurnoverTtc(){
        String sql = """
                select sum (case when status = 'CONFIRMED' then 0.5 * quantity * unit_price * (1 + tc.rate / 100)
                when status = 'PAID' then quantity * unit_price * (1 + tc.rate / 100)
                else 0 end) as weighted_turnover_ttc from invoice i
                join invoice_line il on i.id = il.invoice_id
                join tax_config tc on i.id_tax_config = tc.id;
                """;
        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);)
        {
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getBigDecimal("weighted_turnover_ttc");
            }
            return BigDecimal.ZERO;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }}
