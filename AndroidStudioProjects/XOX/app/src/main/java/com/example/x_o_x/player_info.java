package com.example.x_o_x;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class player_info extends AppCompatActivity {

    Button btn1;
    EditText e1,e2;
    TextToSpeech t;
    TextView forskip;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_info);

        btn1=findViewById(R.id.btnsubmit);
        e1=findViewById(R.id.player1);
        e2=findViewById(R.id.player2);
        forskip = findViewById(R.id.skip);

        t=new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status==TextToSpeech.SUCCESS){
                    t.setLanguage(Locale.US);
                    t.speak("Enter your names",TextToSpeech.QUEUE_FLUSH,null);
                }
            }
        });

        forskip.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), maingame.class);
            intent.putExtra("player1", "Player1");
            intent.putExtra("player2", "Player2");
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String s1=e1.getText().toString();
                String s2=e2.getText().toString();

                if (s1.isEmpty() || s2.isEmpty()){
                    Toast.makeText(player_info.this, "Please enter all field", Toast.LENGTH_SHORT).show();
                    t.speak("please enter the all field",TextToSpeech.QUEUE_FLUSH,null);
                } else if (s1.length()>9) {
                    Toast.makeText(player_info.this, "Name is too long", Toast.LENGTH_SHORT).show();
                    t.speak("Name is too long",TextToSpeech.QUEUE_FLUSH,null);
                    e1.setError("Check");
                    e1.requestFocus();

                } else if (s2.length()>9) {
                    Toast.makeText(player_info.this, "Name is too long", Toast.LENGTH_SHORT).show();
                    t.speak("Name is too long",TextToSpeech.QUEUE_FLUSH,null);

                    e2.setError("Check");
                    e2.requestFocus();

                }

                else {


                    Intent intent = new Intent(getApplicationContext(), maingame.class);
                    intent.putExtra("player1",s1);
                    intent.putExtra("player2",s2);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);

                }
            }
        });
    }
}