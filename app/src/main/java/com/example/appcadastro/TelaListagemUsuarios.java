package com.example.appcadastro;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

public class TelaListagemUsuarios {
    MainActivity act;
    TelaPrincipal tela_principal;
    Button btanterior;
    Button btproximo;
    Button btfechar;
    TextView txtnome;
    TextView txttelefone;
    TextView txtendereco;
    TextView txtstatus;
    int index;

    public TelaListagemUsuarios(MainActivity act, TelaPrincipal tela_principal) {
        this.act = act;
        this.tela_principal = tela_principal;
    }

    public void CarregarTela() {
        if (act.getRegistros().size() == 0) {
            new AlertDialog.Builder(act)
                    .setTitle("Aviso")
                    .setMessage("Não existe nenhum registro cadastrado.")
                    .setNeutralButton("OK", null)
                    .show();
            return;
        }

        index = 0;
        act.setContentView(R.layout.listagem_usuarios_cadastrados);

        btanterior = act.findViewById(R.id.btanterior);
        btproximo = act.findViewById(R.id.btproximo);
        btfechar = act.findViewById(R.id.btfechar);
        txtnome = act.findViewById(R.id.txtnome);
        txtendereco = act.findViewById(R.id.txtendereco);
        txttelefone = act.findViewById(R.id.txttelefone);
        txtstatus = act.findViewById(R.id.txtstatus);

        PreencheCampos(index);
        AtualizaStatus(index);

        btanterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (index > 0) {
                    index--;
                    PreencheCampos(index);
                    AtualizaStatus(index);
                }
            }
        });

        btproximo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (index < act.getRegistros().size() - 1) {
                    index++;
                    PreencheCampos(index);
                    AtualizaStatus(index);
                }
            }
        });

        btfechar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tela_principal.CarregarTela();
            }
        });
    }

    private void PreencheCampos(int idx) {
        Registro registro = act.getRegistros().get(idx);
        txtnome.setText("Nome: " + registro.getNome());
        txttelefone.setText("Telefone: " + registro.getTelefone());
        txtendereco.setText("Endereço: " + registro.getEndereco());
    }

    private void AtualizaStatus(int idx) {
        int total = act.getRegistros().size();
        txtstatus.setText("Registros: " + (idx + 1) + "/" + total);
    }
}
