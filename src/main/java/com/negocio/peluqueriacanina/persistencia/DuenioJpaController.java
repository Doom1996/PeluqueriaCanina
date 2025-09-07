package com.negocio.peluqueriacanina.persistencia;

import com.negocio.peluqueriacanina.logica.Duenio;
import java.io.Serializable;
import java.util.List;
import jakarta.persistence.EntityManager;//En las versiones más nuevas de JPA se usa jakarta.persistence
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class DuenioJpaController {

	public DuenioJpaController(EntityManagerFactory emf) {// administrador de entidades
		this.emf = emf;
	}

	private EntityManagerFactory emf = null;

	public DuenioJpaController() {
		emf = Persistence.createEntityManagerFactory("PeluqueriaPU");
	}

	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	public void create(Duenio duenio) {
		EntityManager em = null;//si algo falla se queda null

		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(duenio);
			em.getTransaction().commit();
		} finally {
			if (em != null) {//es una verificación de seguridad: evita que se llame a em.close() sobre un objeto que nunca se creó => NullPointerException
				em.close();
			}
		}
	}

	public void edit(Duenio duenio) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction();
			duenio = em.merge(duenio);
			em.getTransaction().commit();

		} catch (Exception ex) {
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0) {
				int id = duenio.getIdOwner();
				if (findDuenio(id) == null) {
					System.out.println("The Owner with id" + id + "Do longer exists");
					System.exit(1);
				}
			}
			em.remove(duenio);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	public List<Duenio> findDuenioEntities() {
		return findDuenioEntities(true, -1, -1);
	}

	public List<Duenio> findDuenioEntities(int maxResults, int firtsResult) {
		return findDuenioEntities(false, maxResults, firtsResult);
	}

	public List<Duenio> findDuenioEntities(boolean all, int maxResults, int firtsResult) {
		EntityManager em = getEntityManager();
		try {
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(Duenio.class));
			Query q = em.createQuery(cq);
			if (!all) {
				q.setMaxResults(maxResults);
				q.setFirstResult(firtsResult);
			}
			return q.getResultList();
		} finally {
			em.close();
		}
	}

	public Duenio findDuenio(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Duenio.class, id);
		} finally {
			em.close();
		}
	}

	public int getDuenioCount() {
		EntityManager em = getEntityManager();
		try {
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<Duenio> rt = cq.from(Duenio.class);
			cq.select(em.getCriteriaBuilder().count(rt));
			Query q = em.createQuery(cq);
			return ((Long) q.getSingleResult()).intValue();
		} finally {
			em.close();
		}

	}

}
