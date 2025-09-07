package com.negocio.peluqueriacanina.persistencia;

import com.negocio.peluqueriacanina.logica.Mascota;
import java.io.Serializable;
import java.util.List;
import jakarta.persistence.EntityManager;//En las versiones más nuevas de JPA se usa jakarta.persistence
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class MascotaJpaController {

	public MascotaJpaController(EntityManagerFactory emf) {// administrador de entidades,recibe una entidad.No se usa
		this.emf = emf;
	}

	private EntityManagerFactory emf = null;

	public MascotaJpaController() {//
		emf = Persistence.createEntityManagerFactory("PeluqueriaPU");//no recibe una entidad,la crea

	}

	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	public void create(Mascota mascota) {
		EntityManager em = null;

		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(mascota);
			em.getTransaction().commit();;
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	public void edit(Mascota mascota) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction();
			mascota = em.merge(mascota);
			em.getTransaction().commit();

		} catch (Exception ex) {
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0) {
				int id = mascota.getIdPet();
				if (findDuenio(id) == null) {
					System.out.println("The Owner with id" + id + "Do longer exists");
					System.exit(1);
				}
			}
			em.remove(mascota);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	public List<Mascota> findMascotaEntities() {
		return findMascotaEntities(true, -1, -1);
	}

	public List<Mascota> findMascotaEntities(int maxResults, int firtsResult) {
		return findMascotaEntities(false, maxResults, firtsResult);
	}

	public List<Mascota> findMascotaEntities(boolean all, int maxResults, int firtsResult) {
		EntityManager em = getEntityManager();
		try {
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(Mascota.class));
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

	public Mascota findDuenio(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Mascota.class, id);
		} finally {
			em.close();
		}
	}

	public int getDuenioCount() {
		EntityManager em = getEntityManager();
		try {
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<Mascota> rt = cq.from(Mascota.class);
			cq.select(em.getCriteriaBuilder().count(rt));
			Query q = em.createQuery(cq);
			return ((Long) q.getSingleResult()).intValue();
		} finally {
			em.close();
		}

	}

}
