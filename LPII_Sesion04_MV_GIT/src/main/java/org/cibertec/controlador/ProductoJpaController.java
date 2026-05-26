package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import org.cibertec.model.Producto;

import util.JPAUtil;

public class ProductoJpaController implements Serializable {

    private static final long serialVersionUID = 1L;

    private EntityManagerFactory emf = JPAUtil.getEntityManagerFactory();

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // REGISTRAR
    public void registrar(Producto data) {

        EntityManager em = getEntityManager();

        try {

            em.getTransaction().begin();

            em.persist(data);

            em.getTransaction().commit();

        } catch (Exception e) {

            em.getTransaction().rollback();

            e.printStackTrace();

        } finally {

            em.close();
        }
    }

    // LISTAR
    public List<Producto> findAllProducto() {

        EntityManager em = getEntityManager();

        List<Producto> lista = null;

        try {

            TypedQuery<Producto> query =
                    em.createQuery(
                            "SELECT p FROM Producto p",
                            Producto.class);

            lista = query.getResultList();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            em.close();
        }

        return lista;
    }

	public Producto buscarById(int codigo) {
		EntityManager em = getEntityManager();

	    try {

	        return em.find(Producto.class, codigo);

	    } finally {

	        em.close();
	    }
	}
}