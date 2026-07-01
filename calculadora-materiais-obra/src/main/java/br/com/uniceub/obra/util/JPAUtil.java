package br.com.uniceub.obra.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Fornece uma única instância de EntityManagerFactory para a aplicação,
 * de acordo com a unidade de persistência declarada em
 * src/main/resources/META-INF/persistence.xml.
 */
public final class JPAUtil {

    private static final String PERSISTENCE_UNIT_NAME = "obraPU";
    private static EntityManagerFactory factory;

    private JPAUtil() {
    }

    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (factory == null) {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        }
        return factory;
    }
}
