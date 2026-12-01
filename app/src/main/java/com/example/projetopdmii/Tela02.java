package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class Tela02 extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Handler handler;

    private SeekBar seekBar;

    private TextView textoMusica;
    private TextView tempoAtual;
    private TextView tempoRestante;

    private ImageView anterior;
    private ImageView proxima;
    private ImageView playPause;
    private ImageView stop;

    private Button btnTela03;

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    private int musicaAtual = 0;

    private int[] musicas = {
            R.raw.m1,
            R.raw.m2,
            R.raw.m3,
            R.raw.m4,
            R.raw.m5
    };

    private String[] nomes = {
            "Midwest Memory",
            "Never Meant",
            "Late Night Drive",
            "Teers Over Beers",
            "Scott Pilgrim vs. My GPA"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela02);

        drawerLayout = findViewById(R.id.iddrawer);
        toolbar = findViewById(R.id.toolbar02);
        navigationView = findViewById(R.id.idnavigation);

        DrawerHelper.setupDrawer(this, drawerLayout, toolbar, navigationView, R.id.idtela02);

        handler = new Handler();

        seekBar = findViewById(R.id.seekBar);

        textoMusica = findViewById(R.id.textView);
        tempoAtual = findViewById(R.id.textView3);
        tempoRestante = findViewById(R.id.textView4);

        anterior = findViewById(R.id.imageView);
        proxima = findViewById(R.id.imageView2);

        playPause = findViewById(R.id.imgPlayPause);
        stop = findViewById(R.id.imgStop);

        btnTela03 = findViewById(R.id.btnTela03);

        findViewById(R.id.card1).setOnClickListener(v -> {
            selecionarMusica(0);
        });

        findViewById(R.id.card2).setOnClickListener(v -> {
            selecionarMusica(1);
        });

        findViewById(R.id.card3).setOnClickListener(v -> {
            selecionarMusica(2);
        });

        findViewById(R.id.card4).setOnClickListener(v -> {
            selecionarMusica(3);
        });

        findViewById(R.id.card5).setOnClickListener(v -> {
            selecionarMusica(4);
        });

        anterior.setOnClickListener(v -> {

            musicaAtual--;

            if (musicaAtual < 0) {
                musicaAtual = musicas.length - 1;
            }

            selecionarMusica(musicaAtual);
        });

        proxima.setOnClickListener(v -> {

            musicaAtual++;

            if (musicaAtual >= musicas.length) {
                musicaAtual = 0;
            }

            selecionarMusica(musicaAtual);
        });

        playPause.setOnClickListener(v -> {

            if (mediaPlayer == null) {

                selecionarMusica(musicaAtual);

            } else if (mediaPlayer.isPlaying()) {

                mediaPlayer.pause();

                playPause.setImageResource(
                        R.drawable.play_circle_48px
                );

            } else {

                try {

                    mediaPlayer.start();

                    playPause.setImageResource(
                            R.drawable.pause_circle_48px
                    );

                    atualizarSeekBar();

                } catch (Exception e) {

                    Toast.makeText(
                            Tela02.this,
                            "Não foi possível continuar a música.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        stop.setOnClickListener(v -> {

            if (mediaPlayer != null) {

                try {

                    mediaPlayer.pause();
                    mediaPlayer.seekTo(0);

                    seekBar.setProgress(0);

                    tempoAtual.setText("00:00");

                    playPause.setImageResource(
                            R.drawable.play_circle_48px
                    );

                } catch (Exception ignored) {
                }
            }
        });

        btnTela03.setOnClickListener(v -> {

            pararMusica();

            Intent intent = new Intent(
                    Tela02.this,
                    Tela03.class
            );

            startActivity(intent);
        });

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser
                    ) {

                        if (fromUser && mediaPlayer != null) {

                            try {
                                mediaPlayer.seekTo(progress);
                            } catch (Exception ignored) {
                            }
                        }
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );
    }

    private void selecionarMusica(int posicao) {

        pararMusica();

        musicaAtual = posicao;

        try {

            mediaPlayer = MediaPlayer.create(
                    this,
                    musicas[musicaAtual]
            );

        } catch (Exception e) {

            mediaPlayer = null;
        }

        if (mediaPlayer == null) {

            playPause.setImageResource(
                    R.drawable.play_circle_48px
            );

            Toast.makeText(
                    this,
                    "Não foi possível reproduzir esta música.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        textoMusica.setText(
                nomes[musicaAtual]
        );

        seekBar.setMax(
                mediaPlayer.getDuration()
        );

        seekBar.setProgress(0);

        tempoAtual.setText("00:00");

        tempoRestante.setText(
                formatarTempo(
                        mediaPlayer.getDuration()
                )
        );

        mediaPlayer.setOnErrorListener((mp, what, extra) -> {

            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }

            playPause.setImageResource(
                    R.drawable.play_circle_48px
            );

            Toast.makeText(
                    Tela02.this,
                    "Erro ao reproduzir esta música.",
                    Toast.LENGTH_SHORT
            ).show();

            try {
                mp.reset();
                mp.release();
            } catch (Exception ignored) {
            }

            mediaPlayer = null;

            return true;
        });

        mediaPlayer.setOnCompletionListener(mp -> {

            seekBar.setProgress(0);

            tempoAtual.setText("00:00");

            tempoRestante.setText(
                    formatarTempo(
                            mp.getDuration()
                    )
            );

            playPause.setImageResource(
                    R.drawable.play_circle_48px
            );
        });

        try {

            mediaPlayer.start();

            playPause.setImageResource(
                    R.drawable.pause_circle_48px
            );

            atualizarSeekBar();

        } catch (Exception e) {

            playPause.setImageResource(
                    R.drawable.play_circle_48px
            );

            Toast.makeText(
                    this,
                    "Não foi possível iniciar esta música.",
                    Toast.LENGTH_SHORT
            ).show();
        }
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

        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void atualizarSeekBar() {

        if (mediaPlayer != null && mediaPlayer.isPlaying()) {

            int atual = mediaPlayer.getCurrentPosition();

            int total = mediaPlayer.getDuration();

            seekBar.setProgress(atual);

            tempoAtual.setText(
                    formatarTempo(atual)
            );

            tempoRestante.setText(
                    formatarTempo(total - atual)
            );

            handler.postDelayed(
                    this::atualizarSeekBar,
                    500
            );
        }
    }

    private String formatarTempo(int tempo) {

        int segundos = tempo / 1000;

        int minutos = segundos / 60;

        segundos = segundos % 60;

        return String.format(
                "%02d:%02d",
                minutos,
                segundos
        );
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