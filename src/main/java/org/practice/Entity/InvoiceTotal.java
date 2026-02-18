package org.practice.Entity;

import java.util.Objects;

public class InvoiceTotal {
    private Integer id_client;
    private String name_client;
    private InvoiceStatus status;

    public InvoiceTotal(Integer id_client, String name_client, InvoiceStatus status) {
        this.id_client = id_client;
        this.name_client = name_client;
        this.status = status;
    }

    public InvoiceTotal() {
    }

    public Integer getId_client() {
        return id_client;
    }

    public void setId_client(Integer id_client) {
        this.id_client = id_client;
    }

    public String getName_client() {
        return name_client;
    }

    public void setName_client(String name_client) {
        this.name_client = name_client;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InvoiceTotal that = (InvoiceTotal) o;
        return Objects.equals(id_client, that.id_client) && Objects.equals(name_client, that.name_client) && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_client, name_client, status);
    }

    @Override
    public String toString() {
        return "InvoiceTotal{" +
                "id_client=" + id_client +
                ", name_client='" + name_client + '\'' +
                ", status=" + status +
                '}';
    }
}
