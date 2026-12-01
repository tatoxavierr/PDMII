package com.example.projetopdmii;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TelaQuiz extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener{

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    private TextView txtProgresso;
    private TextView txtPlacar;
    private TextView txtPergunta;
    private TextView txtFeedback;
    private ProgressBar progressBarQuiz;

    private RadioGroup rgOpcoes;
    private RadioButton rbOpcaoA;
    private RadioButton rbOpcaoB;
    private RadioButton rbOpcaoC;
    private RadioButton rbOpcaoD;

    private Button btnVerificar;
    private Button btnProximo;

    private List<Pergunta> listaPerguntas;
    private int posicaoAtual = 0;
    private int acertos = 0;
    private int erros = 0;

    private boolean foiVerificado = false;
    private boolean acertouAtual = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        drawerLayout = findViewById(R.id.iddrawer);
        toolbar = findViewById(R.id.toolbarQuiz);
        navigationView = findViewById(R.id.idnavigation);

        DrawerHelper.setupDrawer(this, drawerLayout, toolbar, navigationView, R.id.idquiz);

        txtProgresso = findViewById(R.id.txtProgresso);
        txtPlacar = findViewById(R.id.txtPlacar);
        txtPergunta = findViewById(R.id.txtPergunta);
        txtFeedback = findViewById(R.id.txtFeedback);
        progressBarQuiz = findViewById(R.id.progressBarQuiz);


        rgOpcoes = findViewById(R.id.rgOpcoes);
        rgOpcoes.setOnCheckedChangeListener(this);
        rbOpcaoA = findViewById(R.id.rbOpcaoA);
        rbOpcaoB = findViewById(R.id.rbOpcaoB);
        rbOpcaoC = findViewById(R.id.rbOpcaoC);
        rbOpcaoD = findViewById(R.id.rbOpcaoD);

        btnVerificar = findViewById(R.id.btnVerificar);
        btnProximo = findViewById(R.id.btnProximo);

        carregarListaPerguntas();

        progressBarQuiz.setMax(listaPerguntas.size());

        carregarPergunta();

        btnVerificar.setOnClickListener(v -> verificarResposta());

        btnProximo.setOnClickListener(v -> proximaPergunta());
    }

    private void carregarListaPerguntas() {
        listaPerguntas = new ArrayList<>();

        listaPerguntas.add(new Pergunta(
                "Em qual década o gênero Midwest Emo começou a ganhar força e destaque nos EUA?",
                "Anos 1990", "Anos 1970", "Anos 2010", "Anos 1950",
                "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual das bandas abaixo é considerada uma das maiores referências e pioneiras do Midwest Emo?",
                "Metallica", "American Football", "Iron Maiden", "Nirvana",
                "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual é uma característica marcante da sonoridade das guitarras no Midwest Emo?",
                "Solos ultrarrápidos de heavy metal", "Sintetizadores eletrônicos e batidas dançantes", "Guitarras limpas com dedilhados entrelaçados e afinações alternativas", "Acordes pesados de reggaeton",
                "C"
        ));

        listaPerguntas.add(new Pergunta(
                "A famosa capa do primeiro álbum autotitulado do American Football (1999) retrata o quê?",
                "Um carro esporte na praia", "Um estádio de futebol americano", "Uma floresta com neve", "Uma casa iluminada em Urbana, Illinois",
                "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual álbum da banda Mom Jeans é considerado um marco no renascimento do Midwest Emo?",
                "Best Buds", "Sports", "Hello Ghost", "Sweet Tooth",
                "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual banda lançou o aclamado álbum 'The Power of Failing' em 1996?",
                "Sunny Day Real Estate", "Mineral", "Blink-182", "Green Day",
                "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual álbum da banda Sunny Day Real Estate (1994) é considerado vital para o início do emo alternativo?",
                "Nevermind", "Dookie", "Diary", "OK Computer",
                "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual é o tema predominante das letras das músicas de Midwest Emo?",
                "Crítica política internacional e economia global", "Histórias de ficção científica e robôs", "Festas ostentatórias e riqueza", "Relacionamentos, nostalgia, insegurança e memórias cotidianas",
                "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual banda de Midwest Emo lançou o álbum 'Nothing Feels Good' em 1997?",
                "The Promise Ring", "Linkin Park", "Red Hot Chili Peppers", "Radiohead",
                "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual público é frequentemente associado às letras e identificação com o Midwest Emo?",
                "Executivos corporativos da alta finança", "Jovens expressando sentimentos profundos, nostalgia e vulnerabilidade", "Atletas profissionais em competições", "Amantes de música eletrônica e rave",
                "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual estilo de voz é frequentemente encontrado nas vocalizações de Midwest Emo?",
                "Canto lírico operístico erudito", "Auto-tune exagerado e robótico", "Vocais expressivos, vulneráveis e às vezes imperfeitos ou gritados", "Gutural constante sem melodia",
                "C"
        ));

        listaPerguntas.add(new Pergunta(
                "O termo 'Midwest' em Midwest Emo refere-se a quê?",
                "À atitude rebelde dos músicos dos anos 80", "A um tipo específico de pedal de efeito de guitarra", "À velocidade do ritmo da bateria", "À região do Meio-Oeste dos EUA onde o gênero se consolidou",
                "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual destas bandas é conhecida por usar trompete e compassos ímpares em suas músicas Emo?",
                "American Football", "AC/DC", "Guns N' Roses", "Ramones",
                "A"
        ));

        listaPerguntas.add(new Pergunta(
                "A banda 'Cap'n Jazz' é originária de qual estado norte-americano, pilar do Midwest Emo?",
                "Flórida", "Illinois", "Havaí", "Nova Iorque",
                "B"
        ));

        listaPerguntas.add(new Pergunta(
                "A capa de álbuns e a estética do Midwest Emo costumam priorizar qual tipo de imagem?",
                "Ilustrações em 3D futuristas", "Fotos de modelos profissionais em estúdios luxuosos", "Fotos caseiras, granuladas, casas, estradas e cotidianos nostálgicos", "Logos dourados brilhantes sobre fundo preto",
                "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual das opções descreve corretamente a dinâmica musical comum no Midwest Emo?",
                "Apenas bateria sem guitarra", "Ritmo constante e idêntico do início ao fim", "Somente instrumentos eletrônicos como sintetizadores", "Alternância entre momentos suaves/melancólicos e explosões de intensidade",
                "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual o nome do aclamado álbum de 1999 da banda The Get Up Kids?",
                "Something to Write Home About", "Abbey Road", "Californication", "Hybrid Theory",
                "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual é o papel principal da melodia e dos dedilhados de guitarra no Midwest Emo?",
                "Servir apenas como fundo sem importância", "Criar uma atmosfera reflexiva e sentimental que guia a música", "Substituir totalmente o vocalista", "Preencher espaço em branco sem qualquer melodia",
                "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual frase descreve a atitude das bandas e fãs da cena Midwest Emo?",
                "Busca por fama e grandes contratos comerciais", "Competição por vendas de discos nas paradas", "Conexão autêntica, simplicidade e valorização da vulnerabilidade emocional", "Foco em danças e performances coreografadas",
                "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual música da banda American Football se tornou um verdadeiro hino cult do Midwest Emo?",
                "Smells Like Teen Spirit", "Wonderwall", "Hotel California", "Never Meant",
                "D"
        ));

        for (Pergunta p : listaPerguntas) {
            embaralharOpcoes(p);
        }

        Collections.shuffle(listaPerguntas);
    }

    private void embaralharOpcoes(Pergunta p) {
        String respostaCorretaText = "";
        switch (p.getGabarito().toUpperCase()) {
            case "A": respostaCorretaText = p.getOpcaoA(); break;
            case "B": respostaCorretaText = p.getOpcaoB(); break;
            case "C": respostaCorretaText = p.getOpcaoC(); break;
            case "D": respostaCorretaText = p.getOpcaoD(); break;
        }

        List<String> opcoes = new ArrayList<>(Arrays.asList(
                p.getOpcaoA(), p.getOpcaoB(), p.getOpcaoC(), p.getOpcaoD()
        ));

        Collections.shuffle(opcoes);

        p.setOpcaoA(opcoes.get(0));
        p.setOpcaoB(opcoes.get(1));
        p.setOpcaoC(opcoes.get(2));
        p.setOpcaoD(opcoes.get(3));

        if (opcoes.get(0).equals(respostaCorretaText)) {
            p.setGabarito("A");
        } else if (opcoes.get(1).equals(respostaCorretaText)) {
            p.setGabarito("B");
        } else if (opcoes.get(2).equals(respostaCorretaText)) {
            p.setGabarito("C");
        } else if (opcoes.get(3).equals(respostaCorretaText)) {
            p.setGabarito("D");
        }
    }

    private void carregarPergunta() {
        foiVerificado = false;
        acertouAtual = false;

        Pergunta p = listaPerguntas.get(posicaoAtual);

        txtProgresso.setText("Pergunta " + (posicaoAtual + 1) + " de " + listaPerguntas.size());
        txtPlacar.setText("Acertos: " + acertos + " | Erros: " + erros);
        progressBarQuiz.setProgress(posicaoAtual + 1);

        txtPergunta.setText(p.getPergunta());
        rbOpcaoA.setText("A) " + p.getOpcaoA());
        rbOpcaoB.setText("B) " + p.getOpcaoB());
        rbOpcaoC.setText("C) " + p.getOpcaoC());
        rbOpcaoD.setText("D) " + p.getOpcaoD());

        rgOpcoes.clearCheck();
        resetarEstiloOpcoes();

        txtFeedback.setVisibility(View.GONE);
    }

    private void resetarEstiloOpcoes() {
        int corPadrao = Color.parseColor("#252323");
        rbOpcaoA.setTextColor(corPadrao);
        rbOpcaoB.setTextColor(corPadrao);
        rbOpcaoC.setTextColor(corPadrao);
        rbOpcaoD.setTextColor(corPadrao);

        rbOpcaoA.setEnabled(true);
        rbOpcaoB.setEnabled(true);
        rbOpcaoC.setEnabled(true);
        rbOpcaoD.setEnabled(true);
    }

    private void desabilitarOpcoes() {
        rbOpcaoA.setEnabled(false);
        rbOpcaoB.setEnabled(false);
        rbOpcaoC.setEnabled(false);
        rbOpcaoD.setEnabled(false);
    }

    private void verificarResposta() {
        if (foiVerificado) {
            Toast.makeText(this, "Você já verificou esta pergunta.", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgOpcoes.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Por favor, selecione uma opção.", Toast.LENGTH_SHORT).show();
            return;
        }

        Pergunta p = listaPerguntas.get(posicaoAtual);
        String opcaoEscolhida = "";
        RadioButton rbEscolhida = null;

        if (selectedId == R.id.rbOpcaoA) {
            opcaoEscolhida = "A";
            rbEscolhida = rbOpcaoA;
        } else if (selectedId == R.id.rbOpcaoB) {
            opcaoEscolhida = "B";
            rbEscolhida = rbOpcaoB;
        } else if (selectedId == R.id.rbOpcaoC) {
            opcaoEscolhida = "C";
            rbEscolhida = rbOpcaoC;
        } else if (selectedId == R.id.rbOpcaoD) {
            opcaoEscolhida = "D";
            rbEscolhida = rbOpcaoD;
        }

        RadioButton rbCorreta = getRadioButtonPorGabarito(p.getGabarito());

        int corVerde = Color.parseColor("#2E7D32");
        int corVermelha = Color.parseColor("#C62828");

        foiVerificado = true;
        desabilitarOpcoes();

        if (opcaoEscolhida.equalsIgnoreCase(p.getGabarito())) {
            acertouAtual = true;
            txtFeedback.setText(" Resposta Correta!");
            txtFeedback.setTextColor(corVerde);

            if (rbEscolhida != null) {
                rbEscolhida.setTextColor(corVerde);
            }
        } else {
            acertouAtual = false;
            txtFeedback.setText(" Resposta Incorreta! A opção correta é a " + p.getGabarito() + ")");
            txtFeedback.setTextColor(corVermelha);

            if (rbEscolhida != null) {
                rbEscolhida.setTextColor(corVermelha);
            }
            if (rbCorreta != null) {
                rbCorreta.setTextColor(corVerde);
            }
        }

        txtFeedback.setVisibility(View.VISIBLE);
    }

    private RadioButton getRadioButtonPorGabarito(String gabarito) {
        switch (gabarito.toUpperCase()) {
            case "A": return rbOpcaoA;
            case "B": return rbOpcaoB;
            case "C": return rbOpcaoC;
            case "D": return rbOpcaoD;
            default: return null;
        }
    }

    private void proximaPergunta() {
        if (!foiVerificado) {
            int selectedId = rgOpcoes.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Selecione e verifique uma opção antes de avançar!", Toast.LENGTH_SHORT).show();
                return;
            } else {
                verificarResposta();
            }
        }

        if (acertouAtual) {
            acertos++;
        } else {
            erros++;
        }

        posicaoAtual++;

        if (posicaoAtual < listaPerguntas.size()) {
            carregarPergunta();
        } else {
            txtProgresso.setText("Quiz Concluído");
            txtPlacar.setText("Acertos: " + acertos + " | Erros: " + erros);
            progressBarQuiz.setProgress(listaPerguntas.size());

            new AlertDialog.Builder(this)
                    .setTitle("Parabéns! Quiz Finalizado!")
                    .setMessage("Você concluiu todas as 20 perguntas do Quiz!\n\n" +
                            " Acertos: " + acertos + "\n" +
                            " Erros: " + erros + "\n\n" +
                            "Pontuação final: " + (acertos * 5) + "%")
                    .setPositiveButton("Reiniciar Quiz", (dialog, which) -> reiniciarQuiz())
                    .setCancelable(false)
                    .show();
        }
    }

    private void reiniciarQuiz() {
        posicaoAtual = 0;
        acertos = 0;
        erros = 0;
        carregarListaPerguntas();
        carregarPergunta();
    }

    @Override
    public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
        if (checkedId == rbOpcaoA.getId()){

        }

    }
}
