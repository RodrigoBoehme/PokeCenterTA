package View;

import Controller.PokeController;

import javax.swing.*;
import java.awt.*;

public class LvlTypeForm extends JInternalFrame {
    private PokeController controller;
    private JTextField txtTipo,txtHpMax;
    private JButton  btnAlterar;

    public LvlTypeForm(PokeController controller){
        super("Alterar Lvl por Tipo ",true,true,true,true);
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
        add(new JLabel("Novo Nivel:"), gbc);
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

            this.controller.alterarNivelPorTipo(tipo,newhp);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nível ou HP Máximo inválido. Por favor, insira valores numéricos válidos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.dispose();
    }


}
