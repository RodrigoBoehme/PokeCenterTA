package Controller;

import Model.Pokemon;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class PokeController {

    public PokeController() {}



    public List<Pokemon> listaTodosPokemons(){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            //HQL(hibernate query language) similar ao sql, mas usa o nome da classe
            Query<Pokemon> query=session.createQuery("FROM Pokemon ASC",Pokemon.class);
            return query.list();
        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
    public Pokemon buscarPokemonPorId(int id){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return session.get(Pokemon.class,id);
        }

    }

    public void cadastrarPokemon(String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo)throws Exception{
        Transaction transaction=null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            if(nome==null||nome.trim().isEmpty()){
                throw new Exception("O nome é Obrigatorio");
            }
            if(tipoPrimario==null||tipoPrimario.trim().isEmpty()){
                throw new Exception("O tipo Primario é obrigatorio");
            }
            if(tipoPrimario.equals(tipoSecundario)){
                throw new Exception("O tipo secundario não pode ser igual ao primario.");
            }

            if(tipoSecundario!=null){if(tipoSecundario.trim()==null){tipoSecundario="";}}

            Pokemon poke=new Pokemon(nome.trim(),tipoPrimario.trim(),tipoSecundario,nivel,hpMaximo);
            session.merge(poke);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException("Erro ao cadastrar Pokemon: "+e.getMessage());
        }
    }
    public void cadastrarPokemon(Pokemon poke)throws Exception{
        Transaction transaction=null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();


            session.merge(poke);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException("Erro ao cadastrar Pokemon: "+e.getMessage());
        }
    }
    public void atualizarPokemon(int id,String nome,String tipoPrimario,String tipoSecundario,int lvl,int hpMax){
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();

            session.merge(new Pokemon(id,nome,tipoPrimario,tipoSecundario,lvl,hpMax));
            transaction.commit();
        }catch(Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }
    public void atualizarPokemon(Pokemon poke){
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();

            session.merge(poke);
            transaction.commit();
        }catch(Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }
    public void deletarPokemon(int id){
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            Pokemon pokemon=session.get(Pokemon.class,id);
            if(pokemon!=null){
                session.remove(pokemon); //Remove o objeeto
            }
            transaction.commit();
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException("Erro ao remover Pokemon: "+e.getMessage());
        }

    }
    public void curarPokemonsPorTipo(String tipo,int newHp)throws Exception{

        if(newHp<0){
            throw new Exception("A vida deve ser maior que zero");
        }
        Transaction transaction=null;


        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction= session.beginTransaction();

            Query<Pokemon> query=session.createQuery("from Pokemon  Where tipoPrimario= :para2 or tipoSecundario= :para2", Pokemon.class);
            query.setParameter("para2",tipo);
            List<Pokemon> pokeHue=query.getResultList();
            for(Pokemon poke:pokeHue){
                poke.setHpMaximo(newHp);
                session.merge(poke);
            }
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }

    }
    public void alterarNivelPorTipo(String tipo,int newLevel)throws Exception{

        if(newLevel<0){
            throw new Exception("O nivel deve ser maior que zero");
        }
        if(newLevel>100){
            throw new Exception("O nivel não pode ser maior que 100");
        }
        Transaction transaction=null;


        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction= session.beginTransaction();
            Query<Pokemon> query=session.createQuery("From Pokemon as p Where p.tipoPrimario= :para2 or p.tipoSecundario= :para2", Pokemon.class);
            query.setParameter("para2",tipo);
            List<Pokemon> pokeHue=query.getResultList();
            for(Pokemon poke:pokeHue){
                poke.setNivel(newLevel);
                session.merge(poke);
            }
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }

    }


    public void inserirLista(List<Pokemon> pokemonList)throws Exception{
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            for(Pokemon poke:pokemonList){
                session.merge(poke);
            }

        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            throw new Exception("Erro ao inserir Lista: "+e.getMessage());
        }

    }
    public void EsvaziarBD(String tabela){
        Transaction transaction=null;
        String sql="Truncate table "+tabela+" Restart identity";
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.createNativeQuery(sql).executeUpdate();

        }
    }
}
