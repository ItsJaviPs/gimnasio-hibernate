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

    public void cerrar() {
        sessionFactory.close();
    }
}