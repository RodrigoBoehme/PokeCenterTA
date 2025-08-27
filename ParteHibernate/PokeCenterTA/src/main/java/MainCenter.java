import Controller.PokeController;
import Controller.TreinadorController;
import Model.Pokemon;
import View.*;

import JSON.JsonReader;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class MainCenter extends JFrame {

    private JDesktopPane desktopPane;
    private PokeController pokeController;
    private TreinadorController treinadorController;


    public MainCenter() {
        super("Sistema de Gerenciamento de Pokémons");
        this.pokeController = new PokeController();
        this.treinadorController=new TreinadorController();

        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        desktopPane = new JDesktopPane();
        setContentPane(desktopPane);

        createMenuBar();
    }


    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menu Pokémons
        JMenu menuPokemons = new JMenu("Pokémons");
        JMenuItem itemCadastrarPokemon = new JMenuItem("Cadastrar Pokémon");
        JMenuItem itemListarPokemons = new JMenuItem("Listar Pokémons");
        JMenuItem inserirJson=new JMenuItem("Inserir Lista");
        JMenuItem itemHP=new JMenuItem("Alterar HP");
        JMenuItem itemLvl=new JMenuItem("Alterar Nivel");
        JMenuItem itemResetarBD=new JMenuItem("Esvaziar BD");

        itemCadastrarPokemon.addActionListener(e -> openPokemonForm(null));
        itemListarPokemons.addActionListener(e -> openListaPokemonsPanel());
        inserirJson.addActionListener(e -> inserirJson() );
        itemHP.addActionListener(e->openHpForm());
        itemLvl.addActionListener(e->openLvlForm());
        itemResetarBD.addActionListener(e->ResetBD("pokemons"));


        menuPokemons.add(itemCadastrarPokemon);
        menuPokemons.add(itemListarPokemons);
        menuPokemons.add(itemHP);
        menuPokemons.add(itemLvl);
        menuPokemons.add(inserirJson);
        menuPokemons.add(itemResetarBD);

        JMenu menuTrainer=new JMenu("Treinador");
        JMenuItem itemCadastrarTreinador=new JMenuItem("Cadastrar Treinador");
        JMenuItem itemListarTreinadores=new JMenuItem("Listar Treinadores");
        JMenuItem itemEsvaziarBD=new JMenuItem("Esvaziar BD");


        itemCadastrarTreinador.addActionListener(e -> openTreinadorForm(null));
        itemListarTreinadores.addActionListener(e -> openListaTreinadorPanel());
        itemEsvaziarBD.addActionListener(e->ResetBD("treinador"));

        menuTrainer.add(itemCadastrarTreinador);
        menuTrainer.add(itemListarTreinadores);
        menuTrainer.add(itemEsvaziarBD);

        menuBar.add(menuPokemons);
        menuBar.add(menuTrainer);


        // Menu Sair
        JMenu menuSair = new JMenu("Sair");
        JMenuItem itemSair = new JMenuItem("Sair do Sistema");
        itemSair.addActionListener(e -> System.exit(0));

        menuSair.add(itemSair);
        menuBar.add(menuSair);

        setJMenuBar(menuBar);
    }

    private void openHpForm(){
        HealTypeForm healTypeForm=new HealTypeForm(pokeController);
        desktopPane.add(healTypeForm);
        healTypeForm.setVisible(true);
        healTypeForm.toFront();
    }
    private void openLvlForm(){
        LvlTypeForm lvlTypeForm=new LvlTypeForm(pokeController);
        desktopPane.add(lvlTypeForm);
        lvlTypeForm.setVisible(true);
        lvlTypeForm.toFront();
    }
    private void openPokemonForm(Integer idPokemon) {
        PokemonForm pokemonForm = new PokemonForm(pokeController, idPokemon);
        desktopPane.add(pokemonForm);
        pokemonForm.setVisible(true);
        pokemonForm.toFront();
    }
    private void ResetBD(String tabela){
        pokeController.EsvaziarBD(tabela);
    }

    private void openTreinadorForm(Integer idTreinador) {
        TreinadorForm treinadorForm = new TreinadorForm(treinadorController, idTreinador);
        desktopPane.add(treinadorForm);
        treinadorForm.setVisible(true);
        treinadorForm.toFront();
    }

    private void openListaTreinadorPanel(){
        ListaTreinadorPanel listaTreinador=new ListaTreinadorPanel(treinadorController);
        desktopPane.add(listaTreinador);
        listaTreinador.setVisible(true);
        listaTreinador.toFront();


    }
    private void openListaPokemonsPanel() {
        ListaPokemonsPanel listaPokemons = new ListaPokemonsPanel(pokeController);
        desktopPane.add(listaPokemons);
        listaPokemons.setVisible(true);
        listaPokemons.toFront();
    }



    public void inserirJson(){
        JsonReader json=new JsonReader();
        try {
            List<Pokemon> pokeList = json.lerPokemonsDoJson();

            pokeController.inserirLista(pokeList);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MainCenter().setVisible(true);



        });
    }
}

