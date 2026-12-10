package org.example.models;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "pago")
public class Pago implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate fecha;
    private String concepto;
    private BigDecimal importe;

    @ManyToOne
    @JoinColumn(name = "socio_id")
    private Socio socio;

    public Pago() {
    }

    public Pago(LocalDate fecha, String concepto, BigDecimal importe) {
        this.fecha = fecha;
        this.concepto = concepto;
        this.importe = importe;
    }

    @Override
    public String toString() {
        return id + " | " + fecha + " | " + concepto + " | " + importe + " €";
    }
}