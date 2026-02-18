package org.practice;
import org.practice.Service.DataRetriever;
public class Main {
    public static void main(String[] args) {
        DataRetriever data = new DataRetriever();
        System.out.println(data.findInvoiceTotals());
        System.out.println(data.findConfirmedAndPaidInvoiceTotals());
    }
}