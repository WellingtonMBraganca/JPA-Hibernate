package program;

import dominio.Pessoa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Application {
    static void main() {
        /*
        Pessoa p1 = new Pessoa(null, "Jeronimo", "jeronzinho@jeronzinhu.com");
        Pessoa p2 = new Pessoa(null, "Cleitin", "cleitin@arromba.com");
        Pessoa p3 = new Pessoa(null, "Frederico", "frederico@juritjci.com");

        //Instanciamos EMF desta forma, o argumento é o nome da unidade persistente no arquivo persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistent-jpa");
        //Agora criamos o gerenciador de entidades do BD.
        EntityManager em = emf.createEntityManager();

        //.getTransaction().begin; inicia transação com banco de dados.
        em.getTransaction().begin();
        //.persist() pega obj e salva no BD.
        em.persist(p1);
        em.persist(p2);
        em.persist(p3);
        //confirma ação com banco de dados.
        em.getTransaction().commit();
        */

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistent-jpa");

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        //encontra por id
        Pessoa p = em.find(Pessoa.class, 2);

        System.out.println(p);

        //deleta do banco, porem a entidade deve estar monitorada, ou recuperada do banco...
        em.remove(p);
        em.getTransaction().commit();

    }
}
