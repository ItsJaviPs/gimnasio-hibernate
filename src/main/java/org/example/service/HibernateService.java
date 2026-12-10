package org.example.service;

import org.example.models.Pago;
import org.example.models.Socio;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class HibernateService {

    private final SessionFactory sessionFactory;

    public HibernateService() {
        sessionFactory = new Configuration().configure().buildSessionFactory();
    }

    public void guardarSocioConPagos(Socio socio) {
        sessionFactory.inTransaction(session -> session.persist(socio));
    }

    public Optional<Socio> buscarFichaCompleta(Integer idSocio) {
        try (Session session = sessionFactory.openSession()) {
            return Optional.ofNullable(session.find(Socio.class, idSocio));
        }
    }

    public boolean moverPago(Integer idPago, Integer idSocioDestino) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Pago pago = session.find(Pago.class, idPago);
                Socio destino = session.find(Socio.class, idSocioDestino);
                if (pago == null || destino == null) {
                    tx.rollback();
                    return false;
                }
                pago.getSocio().getPagos().remove(pago);
                destino.addPago(pago);
                tx.commit();
                return true;
            } catch (Exception e) {
                tx.rollback();
                throw e;
            }
        }
    }

    public List<Pago> pagosAltos(BigDecimal importeMinimo) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Pago p WHERE p.importe > :minimo ORDER BY p.importe DESC", Pago.class)
                    .setParameter("minimo", importeMinimo)
                    .getResultList();
        }
    }

    public boolean eliminarPago(Integer idPago) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Pago pago = session.find(Pago.class, idPago);
                if (pago == null) {
                    tx.rollback();
                    return false;
                }
                pago.getSocio().getPagos().remove(pago);
                session.remove(pago);
                tx.commit();
                return true;
            } catch (Exception e) {
                tx.rollback();
                throw e;
            }
        }
    }

    public void cerrar() {
        sessionFactory.close();
    }
}