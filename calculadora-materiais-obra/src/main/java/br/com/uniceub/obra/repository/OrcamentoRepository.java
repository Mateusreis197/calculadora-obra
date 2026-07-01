package br.com.uniceub.obra.repository;

import br.com.uniceub.obra.model.Orcamento;
import br.com.uniceub.obra.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.List;

/**
 * Camada de acesso a dados (DAO/Repository) do Orçamento, isolando
 * o restante da aplicação dos detalhes de JPA/Hibernate (encapsulamento).
 */
public class OrcamentoRepository {

    public Orcamento salvar(Orcamento orcamento) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(orcamento);
            em.getTransaction().commit();
            return orcamento;
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Orcamento buscarPorNumero(String numeroOrcamento) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Orcamento> query = em.createQuery(
                    "SELECT o FROM Orcamento o WHERE o.numeroOrcamento = :numero", Orcamento.class);
            query.setParameter("numero", numeroOrcamento);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public List<Orcamento> buscarPorNomeUsuario(String nomeUsuario) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Orcamento> query = em.createQuery(
                    "SELECT o FROM Orcamento o WHERE LOWER(o.nomeUsuario) LIKE LOWER(:nome) ORDER BY o.dataCriacao DESC",
                    Orcamento.class);
            query.setParameter("nome", "%" + nomeUsuario + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Orcamento> listarTodos() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT o FROM Orcamento o ORDER BY o.dataCriacao DESC", Orcamento.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
