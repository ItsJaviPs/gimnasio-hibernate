package org.example;

import org.example.models.Pago;
import org.example.models.Socio;
import org.example.service.HibernateService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        HibernateService service = new HibernateService();

        System.out.println("===== H1 guardarSocioConPagos =====");
        Socio ana = new Socio("Ana López", "mensual", "600111222");
        ana.addPago(new Pago(LocalDate.of(2026, 10, 1), "Cuota octubre", new BigDecimal("35.00")));
        ana.addPago(new Pago(LocalDate.of(2026, 11, 1), "Cuota noviembre", new BigDecimal("35.00")));
        ana.addPago(new Pago(LocalDate.of(2026, 9, 15), "Matrícula", new BigDecimal("50.00")));

        Socio luis = new Socio("Luis Martín", "anual", "600333444");
        luis.addPago(new Pago(LocalDate.of(2026, 9, 15), "Cuota anual", new BigDecimal("350.00")));

        service.guardarSocioConPagos(ana);
        service.guardarSocioConPagos(luis);
        System.out.println("Socio " + ana.getId() + " guardado con " + ana.getPagos().size() + " pagos");
        System.out.println("Socio " + luis.getId() + " guardado con " + luis.getPagos().size() + " pagos");

        System.out.println("===== H2 buscarFichaCompleta =====");
        mostrarFicha(service, ana.getId());
        mostrarFicha(service, 999);

        System.out.println("===== H3 moverPago =====");
        Integer idMatricula = ana.getPagos().get(2).getId();
        System.out.println("Mover pago " + idMatricula + " a Luis: " + service.moverPago(idMatricula, luis.getId()));
        System.out.println("Mover pago 999: " + service.moverPago(999, luis.getId()));
        System.out.println("Mover a socio 999: " + service.moverPago(idMatricula, 999));
        mostrarFicha(service, ana.getId());
        mostrarFicha(service, luis.getId());

        System.out.println("===== H4 pagosAltos =====");
        service.pagosAltos(new BigDecimal("40")).forEach(pago ->
                System.out.println(pago.getFecha() + " | " + pago.getConcepto() + " | " + pago.getImporte() + " € | " + pago.getSocio().getNombre()));

        System.out.println("===== H5 eliminarPago =====");
        Integer idOctubre = ana.getPagos().get(0).getId();
        System.out.println("Eliminar pago " + idOctubre + ": " + service.eliminarPago(idOctubre));
        System.out.println("Eliminar pago 999: " + service.eliminarPago(999));
        mostrarFicha(service, ana.getId());

        service.cerrar();
    }

    private static void mostrarFicha(HibernateService service, Integer idSocio) {
        service.buscarFichaCompleta(idSocio).ifPresentOrElse(socio -> {
            System.out.println(socio.getId() + " - " + socio.getNombre() + " (" + socio.getPlan() + ") Tel: " + socio.getTelefono());
            socio.getPagos().forEach(pago -> System.out.println("   " + pago));
        }, () -> System.out.println("No existe el socio " + idSocio));
    }
}