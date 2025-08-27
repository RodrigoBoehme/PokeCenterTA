package Model;

import jakarta.persistence.*;

import static java.lang.Integer.valueOf;

@Entity
@Table(name = "pokemons")
public class Pokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome",nullable = false)
    private String nome;

    @Column(name = "tipo_primario",nullable = false)
    private String tipoPrimario;

    @Column(name = "tipo_secundario",nullable = true)
    private String tipoSecundario; // Pode ser null

    @Column(name = "nivel",nullable = false)
    private int nivel;

    @Column(name = "hp_maximo",nullable = false)
    private int hpMaximo;

    @Column(name="id_trainer",nullable = true)
    private Integer id_treinador=null;

    public Pokemon() {
    }

    public Pokemon(Integer id, String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo) {
        this.id = id;
        this.nome = nome;
        this.tipoPrimario = tipoPrimario;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
    }
    public Pokemon(Integer id, String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo,Integer id_treinador) {
        this.id = id;
        this.nome = nome;
        this.tipoPrimario = tipoPrimario;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
        this.id_treinador=id_treinador;
    }
    public Pokemon(Integer id, String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo,int id_treinador) {
        this.id = id;
        this.nome = nome;
        this.tipoPrimario = tipoPrimario;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
        this.id_treinador=id_treinador;
    }

    public Pokemon(String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo) {
        this.nome = nome;
        this.tipoPrimario = tipoPrimario;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
        this.id=-1;
    }
    public Pokemon(String nome, String tipoPrimario, String tipoSecundario, int nivel, int hpMaximo,Integer id_treinador) {
        this.nome = nome;
        this.tipoPrimario = tipoPrimario;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.hpMaximo = hpMaximo;
        this.id=-1;
        this.id_treinador=id_treinador;
    }
    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTipoPrimario() { return tipoPrimario; }
    public String getTipoSecundario() { return tipoSecundario; }
    public int getNivel() { return nivel; }
    public int getHpMaximo() { return hpMaximo; }
    public int getId_treinador() {
        if(id_treinador==null){
            return -1;
        }else {
            return id_treinador;
        }
    }

    // Setters com validação (implementadas aqui!)
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTipoPrimario(String tipoPrimario) { this.tipoPrimario = tipoPrimario; }
    public void setTipoSecundario(String tipoSecundario) { this.tipoSecundario = tipoSecundario; }
    public void setId_treinador(int id_treinador) {this.id_treinador =id_treinador;}

    public void setNivel(int nivel) {
        if (nivel < 1 || nivel > 100) {
            throw new IllegalArgumentException("O Nível do Pokémon deve estar entre 1 e 100.");
        }
        this.nivel = nivel;
    }

    public void setHpMaximo(int hpMaximo) {
        if (hpMaximo <= 0) {
            throw new IllegalArgumentException("O HP Máximo do Pokémon deve ser maior que 0.");
        }
        this.hpMaximo = hpMaximo;
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipoPrimario='" + tipoPrimario + '\'' +
                ", tipoSecundario='" + tipoSecundario + '\'' +
                ", nivel=" + nivel +
                ", hpMaximo=" + hpMaximo +
                '}';
    }
}
