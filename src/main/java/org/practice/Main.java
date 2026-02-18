package org.practice;
import org.practice.Entity.InvoiceStatusTotal;
import org.practice.Entity.InvoiceTaxSummary;
import org.practice.Entity.InvoiceTotal;
import org.practice.Service.DataRetriever;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever data = new DataRetriever();
        List<InvoiceTotal> invoiceTotalList = data.findInvoiceTotals();
        List<InvoiceTotal> invoiceTotalListPayedOrConfirmed = data.findConfirmedAndPaidInvoiceTotals();
        InvoiceStatusTotal invoiceStatusTotal = data.computeStatusTotals();
        Double weightedTurnover = data.computeWeightedTurnover();
        List<InvoiceTaxSummary> invoiceTaxSummaries = data.findInvoiceTaxSummaries();

        invoiceTotalList.forEach(System.out::println);
        invoiceTotalListPayedOrConfirmed.forEach(System.out::println);
        System.out.println(invoiceStatusTotal);
        System.out.println("Weighted Turnover: " + weightedTurnover);
        invoiceTaxSummaries.forEach(System.out::println);


    }
}