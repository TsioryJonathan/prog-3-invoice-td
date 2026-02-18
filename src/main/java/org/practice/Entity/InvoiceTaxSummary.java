package org.practice.Entity;

import java.util.Objects;

public class InvoiceTaxSummary {
    private int id_invoice;
    private int no_tax;
    private int tax;
    private int totalWithTax;

    public InvoiceTaxSummary() {
    }

    public int getId_invoice() {
        return id_invoice;
    }

    public void setId_invoice(int id_invoice) {
        this.id_invoice = id_invoice;
    }

    public int getNo_tax() {
        return no_tax;
    }

    public void setNo_tax(int no_tax) {
        this.no_tax = no_tax;
    }

    public int getTax() {
        return tax;
    }

    public void setTax(int tax) {
        this.tax = tax;
    }

    public int getTotalWithTax() {
        return totalWithTax;
    }

    public void setTotalWithTax(int totalWithTax) {
        this.totalWithTax = totalWithTax;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InvoiceTaxSummary that = (InvoiceTaxSummary) o;
        return id_invoice == that.id_invoice && no_tax == that.no_tax && tax == that.tax && totalWithTax == that.totalWithTax;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_invoice, no_tax, tax, totalWithTax);
    }

    @Override
    public String toString() {
        return "InvoiceTaxSummary{" +
                "id_invoice=" + id_invoice +
                ", no_tax=" + no_tax +
                ", tax=" + tax +
                ", totalWithTax=" + totalWithTax +
                '}';
    }
}
