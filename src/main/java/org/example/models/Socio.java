package org.example.models;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "socio")
public class Socio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String plan;
    private String telefono;

    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Pago> pagos = new ArrayList<>();

    public Socio() {
    }

    public Socio(String nombre, String plan, String telefono) {
        this.nombre = nombre;
        this.plan = plan;
        this.telefono = telefono;
    }

    public void addPago(Pago pago) {
        pago.setSocio(this);
        this.pagos.add(pago);
    }
}