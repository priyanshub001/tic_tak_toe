package com.example.x_o_x;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class maingame extends AppCompatActivity {

    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,gorestart,gohome;
    TextToSpeech t;
    int a=0;
    TextView t1,t2;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maingame);


        b1=findViewById(R.id.b1);
        b2=findViewById(R.id.b2);
        b3=findViewById(R.id.b3);
        b4=findViewById(R.id.b4);
        b5=findViewById(R.id.b5);
        b6=findViewById(R.id.b6);
        b7=findViewById(R.id.b7);
        b8=findViewById(R.id.b8);
        b9=findViewById(R.id.b9);
        t1=findViewById(R.id.p1);
        t2=findViewById(R.id.p2);
        gorestart=findViewById(R.id.restart);
        gohome=findViewById(R.id.home);

        Intent intent=getIntent();
        String playerone=intent.getStringExtra("player1");
        String playertwo=intent.getStringExtra("player2");

//        if (playerone.isEmpty() && playertwo.isEmpty()){
//            t1.setText("Player1".toUpperCase());
//            t2.setText("player2");
//        }

        t1.setText(playerone.toUpperCase());
        t2.setText(playertwo.toUpperCase());


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                check(b1);
            }


        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b2);

            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b3);

            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b4);

            }
        });
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b5);

            }
        });
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b6);

            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b7);

            }
        });
        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b8);

            }
        });
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check(b9);

            }
        });

        gorestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               restart();
            }
        });

        gohome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), MainActivity.class);

                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);

            }
        });

        t = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status==TextToSpeech.SUCCESS){
                    t.setLanguage(Locale.US);
                }
            }
        });





    }




    private void check(Button btn) {
        if(btn.getText().toString().equals("") ) {

            if (a%2==0) {
                btn.setText("X");
                btn.setTextColor(Color.parseColor("#FD1B6A"));


            } else {
                btn.setText("O");
                btn.setTextColor(Color.parseColor("#E2F616"));

            }
            a++;
            checkWinner();

        }
    }



    private void checkWinner() {
        String bb1 = b1.getText().toString();
        String bb2 = b2.getText().toString();
        String bb3 = b3.getText().toString();
        String bb4 = b4.getText().toString();
        String bb5 = b5.getText().toString();
        String bb6 = b6.getText().toString();
        String bb7 = b7.getText().toString();
        String bb8 = b8.getText().toString();
        String bb9 = b9.getText().toString();

        // Horizontal

        if (bb1.equals(bb2) && bb2.equals(bb3) && !bb1.equals("")) {
            showWinner(bb1);
        } else if (bb4.equals(bb5) && bb5.equals(bb6) && !bb4.equals("")) {
            showWinner(bb4);
        } else if (bb7.equals(bb8) && bb8.equals(bb9) && !bb7.equals("")) {
            showWinner(bb7);
        }
        // Vertical

        else if (bb1.equals(bb4) && bb4.equals(bb7) && !bb1.equals("")) {
            showWinner(bb1);
        } else if (bb2.equals(bb5) && bb5.equals(bb8) && !bb2.equals("")) {
            showWinner(bb2);
        } else if (bb3.equals(bb6) && bb6.equals(bb9) && !bb3.equals("")) {
            showWinner(bb3);
        }
        // Diagonal

        else if (bb1.equals(bb5) && bb5.equals(bb9) && !bb1.equals("")) {
            showWinner(bb1);
        } else if (bb3.equals(bb5) && bb5.equals(bb7) && !bb3.equals("")) {
            showWinner(bb3);
        } else if (a==9) {


            draw();

            
        }
    }



    private void showWinner(String winner) {
        String winnerName = "";
        if (winner.equals("X")) {
            winnerName = t1.getText().toString(); // Player 1
        } else if (winner.equals("O")) {
            winnerName = t2.getText().toString(); // Player 2
        }

        String finalWinner = winnerName; // Needed for lambda expression
        new Handler().postDelayed(() -> {
            Toast.makeText(this, "Winner is: " + finalWinner, Toast.LENGTH_LONG).show();
            t.speak("Congratulation! Winner is "+ finalWinner,TextToSpeech.QUEUE_FLUSH,null);
            restart();
        }, 700);

        disableButtons();
    }


    private void draw(){
        new Handler().postDelayed(() -> {
            restart();
            Toast.makeText(this, "Draw game", Toast.LENGTH_SHORT).show();

                },700);
        t.speak("oops! it's draw game",TextToSpeech.QUEUE_FLUSH,null);


    }



    private void restart(){
        b1.setText("");
        b2.setText("");
        b3.setText("");
        b4.setText("");
        b5.setText("");
        b6.setText("");
        b7.setText("");
        b8.setText("");
        b9.setText("");
        a=0;
        enableButtons();


    }

    private void disableButtons() {
        b1.setEnabled(false);
        b2.setEnabled(false);
        b3.setEnabled(false);
        b4.setEnabled(false);
        b5.setEnabled(false);
        b6.setEnabled(false);
        b7.setEnabled(false);
        b8.setEnabled(false);
        b9.setEnabled(false);
    }

    private void enableButtons() {
        b1.setEnabled(true);
        b2.setEnabled(true);
        b3.setEnabled(true);
        b4.setEnabled(true);
        b5.setEnabled(true);
        b6.setEnabled(true);
        b7.setEnabled(true);
        b8.setEnabled(true);
        b9.setEnabled(true);
    }



}