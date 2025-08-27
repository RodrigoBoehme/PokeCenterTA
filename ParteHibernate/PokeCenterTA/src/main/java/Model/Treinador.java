package Model;

import jakarta.persistence.*;

@Entity
@Table(name="treinador")
public class Treinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nomeTreinador")
    private String Nome;

    @Column(name="cidade")
    private String Cidade;

    public Treinador() {
    }
    public Treinador(int id,String nome,String cidade){
        this.id=id;
        this.Nome=nome;
        this.Cidade=cidade;
    }
    public Treinador(String nome,String cidade){
        this.Cidade=cidade;
        this.Nome=nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return Nome;
    }

    public String getCidade() {
        return Cidade;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public void setCidade(String cidade) {
        Cidade = cidade;
    }
}
