package org.practice.Entity;

import java.util.Objects;

public class InvoiceStatusTotal {
    private double total_paid;
    private double total_confirmed;
    private double total_draft;

    public InvoiceStatusTotal(double total_paid, double total_confirmed, double total_draft) {
        this.total_paid = total_paid;
        this.total_confirmed = total_confirmed;
        this.total_draft = total_draft;
    }

    public InvoiceStatusTotal() {
    }

    public double getTotal_paid() {
        return total_paid;
    }

    public void setTotal_paid(double total_paid) {
        this.total_paid = total_paid;
    }

    public double getTotal_confirmed() {
        return total_confirmed;
    }

    public void setTotal_confirmed(double total_confirmed) {
        this.total_confirmed = total_confirmed;
    }

    public double getTotal_draft() {
        return total_draft;
    }

    public void setTotal_draft(double total_draft) {
        this.total_draft = total_draft;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InvoiceStatusTotal that = (InvoiceStatusTotal) o;
        return Double.compare(total_paid, that.total_paid) == 0 && Double.compare(total_confirmed, that.total_confirmed) == 0 && Double.compare(total_draft, that.total_draft) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(total_paid, total_confirmed, total_draft);
    }

    @Override
    public String toString() {
        return "InvoiceStatusTotal{" +
                "total_paid=" + total_paid +
                ", total_confirmed=" + total_confirmed +
                ", total_draft=" + total_draft +
                '}';
    }
}
