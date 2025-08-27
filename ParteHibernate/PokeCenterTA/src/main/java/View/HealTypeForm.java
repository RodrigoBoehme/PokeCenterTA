package View;

import Controller.PokeController;

import javax.swing.*;
import java.awt.*;

import static java.lang.Integer.valueOf;

public class HealTypeForm extends JInternalFrame {
    private PokeController controller;
    private JTextField txtTipo,txtHpMax;
    private JButton  btnAlterar;

    public HealTypeForm(PokeController controller){
        super("Alterar HP maximo",true,true,true,true);
        this.controller=controller;

        setSize(600, 400);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 45, 5, 45);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;


        // Nome
        gbc.gridx = 0; gbc.gridy = row;
        add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1; gbc.gridy = row; gbc.gridwidth = 2;
        txtTipo = new JTextField(25);
        add(txtTipo, gbc);
        row++;

        // Cidade
        gbc.gridx = 0; gbc.gridy = row;
        add(new JLabel("Novo HP:"), gbc);
        gbc.gridx = 1; gbc.gridy = row; gbc.gridwidth = 2;
        txtHpMax = new JTextField(25);
        add(txtHpMax, gbc);
        row++;

        // Botão Salvar
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 3;
        btnAlterar = new JButton("Alterar");
        btnAlterar.addActionListener(e -> alterarHp());
        add(btnAlterar, gbc);

    }

    public void alterarHp() {
        try {
            String tipo = txtTipo.getText().trim();
            int newhp = Integer.parseInt(txtHpMax.getText());

            this.controller.curarPokemonsPorTipo(tipo,newhp);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nível ou HP Máximo inválido. Por favor, insira valores numéricos válidos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.dispose();
    }


}
