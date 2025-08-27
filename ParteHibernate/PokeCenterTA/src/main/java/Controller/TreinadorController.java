package Controller;

import Model.Treinador;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class TreinadorController {
    public TreinadorController() {
    }

    public void cadastrarTreinador(String Nome, String Cidade) throws Exception {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            if (Nome == null || Nome.trim().isEmpty()) {
                throw new Exception("Nome é Obrigatorio.");
            }
            if (Cidade == null || Cidade.trim().isEmpty()) {
                throw new Exception("A cidade é obrigatoria.");
            }

            Treinador treinador = new Treinador(Nome, Cidade);
            session.merge(treinador);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new Exception("Erro ao cadastrar Treinador: " + e.getMessage());
        }
    }

    public void atualizarTreinador(Treinador treinador) throws Exception {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            if (treinador.getNome() == null || treinador.getNome().trim().isEmpty()) {
                throw new Exception("O nome é Obrigatorio.");
            }
            if (treinador.getCidade() == null || treinador.getCidade().trim().isEmpty()) {
                throw new Exception("A cidade é Obrigatoria.");
            }
            transaction = session.beginTransaction();
            session.merge(treinador);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new Exception("Erro ao Atualizar Treinador: " + e.getMessage());
        }
    }
    public void apagarTreinador(int id){
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            Treinador treinador=session.get(Treinador.class,id);
            if(treinador!=null){
                session.remove(treinador);
            }
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException("Erro ao remover Treinador"+e);
        }
    }

    public List<Treinador> listarTodosTreinadores() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Treinador> query = session.createQuery("From Treinador", Treinador.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public Treinador buscarTreinadorPorId(int Id){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return session.get(Treinador.class,Id);
        }
    }
    public boolean treinadorExiste(int id){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            Treinador treinador=session.get(Treinador.class,id);

            if(treinador==null){
                return false;
            }else{
                return true;
            }
        }

    }

}


