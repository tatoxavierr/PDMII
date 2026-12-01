package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;

    private Button btnVoltar;
    private ImageView imgSom;
    private TextView textoConteudo;

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela03);

        drawerLayout = findViewById(R.id.iddrawer);
        toolbar = findViewById(R.id.toolbar03);
        navigationView = findViewById(R.id.idnavigation);

        DrawerHelper.setupDrawer(this, drawerLayout, toolbar, navigationView, R.id.idtela03);

        viewPager = findViewById(R.id.viewpager);
        btnVoltar = findViewById(R.id.btnVoltar);
        imgSom = findViewById(R.id.imgSom);
        textoConteudo = findViewById(R.id.textoFilosofia);

        lista = new ArrayList<>();

        lista.add(new Slide(
                "",
                R.drawable.img1,
                "Midwest Emo é um estilo ligado ao emo e ao indie rock que ganhou força principalmente durante os anos 1990 no meio-oeste dos Estados Unidos.\n\nO gênero ficou conhecido por combinar guitarras entrelaçadas, melodias delicadas e momentos de maior intensidade. Mais do que uma fórmula musical, o Midwest Emo ficou associado a uma maneira muito pessoal de escrever sobre experiências cotidianas.\n\nAs músicas frequentemente parecem transformar acontecimentos simples em grandes reflexões sobre relacionamentos, memória, insegurança e passagem do tempo."
        ));

        lista.add(new Slide(
                "",
                R.drawable.img2,
                "O Midwest Emo surgiu a partir da cena underground norte-americana, especialmente em cidades e comunidades do meio-oeste dos Estados Unidos.\n\nBandas independentes criavam músicas fora do circuito tradicional da indústria, tocando em pequenos espaços e construindo suas próprias comunidades.\n\nA sonoridade recebeu influência do punk, hardcore, indie rock e do emo dos primeiros anos. Com o tempo, guitarras mais complexas e estruturas menos convencionais se tornaram características marcantes do estilo."
        ));

        lista.add(new Slide(
                "",
                R.drawable.img3,
                "Uma das características mais reconhecíveis do Midwest Emo está nas guitarras. É comum encontrar linhas que se entrelaçam, acordes abertos, dedilhados e mudanças de dinâmica que fazem uma música parecer íntima em um momento e explosiva no seguinte.\n\nOs vocais podem ser frágeis, gritados ou deliberadamente imperfeitos. A intenção muitas vezes não é criar uma performance tecnicamente perfeita, mas transmitir a sensação de que aquela música está sendo cantada por alguém realmente envolvido com aquilo que está dizendo.\n\nO resultado pode soar nostálgico, energético e vulnerável ao mesmo tempo."
        ));

        lista.add(new Slide(
                "",
                R.drawable.img4,
                "As letras do Midwest Emo costumam partir de experiências pessoais. Relacionamentos, amizades, mudanças, inseguranças, lembranças e situações aparentemente banais podem se transformar em matéria-prima para uma música.\n\nExiste uma sensação de vulnerabilidade muito presente. Em vez de esconder sentimentos desconfortáveis, muitas composições colocam essas experiências no centro da narrativa.\n\nPor isso, o gênero frequentemente transmite uma sensação de nostalgia. Não necessariamente porque tudo era melhor no passado, mas porque algumas memórias continuam existindo mesmo depois que as situações que as criaram desapareceram."
        ));

        lista.add(new Slide(
                "",
                R.drawable.img5,
                "A estética associada ao Midwest Emo costuma combinar elementos do underground, do DIY e da nostalgia dos anos 1990 e 2000.\n\nFotos granuladas, câmeras antigas, capas simples, ambientes cotidianos, quartos, porões, estradas e imagens aparentemente comuns aparecem com frequência nesse universo visual.\n\nExiste beleza justamente na imperfeição. Uma fotografia não precisa parecer produzida profissionalmente. Uma gravação não precisa esconder todos os ruídos. O aspecto caseiro pode fazer parte da identidade.\n\nÉ uma estética que transforma o cotidiano em memória."
        ));

        SlideAdapter adapter = new SlideAdapter(lista);

        viewPager.setAdapter(adapter);

        textoConteudo.setText(
                lista.get(0).getTexto()
        );

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {

                        super.onPageSelected(position);

                        textoConteudo.setText(
                                lista.get(position).getTexto()
                        );
                    }
                }
        );

        imgSom.setOnClickListener(v -> {

            if (mediaPlayer == null) {

                mediaPlayer = MediaPlayer.create(
                        Tela03.this,
                        R.raw.m1
                );

                if (mediaPlayer == null) {
                    return;
                }

                mediaPlayer.setOnCompletionListener(mp -> {

                    imgSom.setImageResource(
                            R.drawable.play_circle_48px
                    );

                    pararMusica();
                });

                mediaPlayer.start();

                imgSom.setImageResource(
                        R.drawable.pause_circle_48px
                );

            } else if (mediaPlayer.isPlaying()) {

                mediaPlayer.pause();

                imgSom.setImageResource(
                        R.drawable.play_circle_48px
                );

            } else {

                mediaPlayer.start();

                imgSom.setImageResource(
                        R.drawable.pause_circle_48px
                );
            }
        });

        btnVoltar.setOnClickListener(v -> {

            pararMusica();

            Intent intent = new Intent(
                    Tela03.this,
                    TelaHome.class
            );

            startActivity(intent);

            finish();
        });
    }

    private void pararMusica() {

        if (mediaPlayer != null) {

            try {

                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }

            } catch (Exception ignored) {
            }

            try {
                mediaPlayer.release();
            } catch (Exception ignored) {
            }

            mediaPlayer = null;
        }

        if (imgSom != null) {

            imgSom.setImageResource(
                    R.drawable.play_circle_48px
            );
        }
    }

    @Override
    protected void onPause() {

        super.onPause();

        pararMusica();
    }

    @Override
    protected void onDestroy() {

        pararMusica();

        super.onDestroy();
    }
}