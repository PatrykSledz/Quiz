package com.example.quiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    int x=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    View view;
    int f=0;



    @Override
    protected void onStart() {
        super.onStart();
        wyswietlPytanie(view, c);
    }
    String[] pytania= {"ile gór jest w polsce?", "Ile to 1+1?", "Ile to 2+2?", "ile to 3+3?"};

    int c = 0;
    String[] odp = {"dużo","mało","trochę",
            "2", "3", "4",
            "3", "2", "4",
            "7", "3", "6"};
    public void wyswietlPytanie(View view, int c){


        TextView pytanie = findViewById(R.id.pytania);
        RadioButton o1= findViewById(R.id.jed);
        RadioButton o2= findViewById(R.id.dwa);
        RadioButton o3= findViewById(R.id.trz);
        if(x == 0) {
            pytanie.setText(pytania[0]);
            o1.setText(odp[0]);
            o2.setText(odp[1]);
            o3.setText(odp[2]);
            if(f==0){
                dzial(view);
            }
        } else if(x == 1){
            pytanie.setText(pytania[1]);
            o1.setText(odp[3]);
            o2.setText(odp[4]);
            o3.setText(odp[5]);
        } else if(x == 2){
            pytanie.setText(pytania[2]);
            o1.setText(odp[6]);
            o2.setText(odp[7]);
            o3.setText(odp[8]);
        } else if(x == 3){
            pytanie.setText(pytania[3]);
            o1.setText(odp[9]);
            o2.setText(odp[10]);
            o3.setText(odp[11]);
        }
    }

    public boolean dzial(View view){

        System.out.println("XD");
        if(f==0){
            f=f+1;
        } else {
            wyswietlPytanie(view, c);
        }
        TextView pytanie = findViewById(R.id.pytania);


        if(x == 0) {
            RadioButton o1 = findViewById(R.id.jed);
            RadioButton o2 = findViewById(R.id.dwa);
            RadioButton o3 = findViewById(R.id.trz);
            if(o1.isChecked()){
                c=c+1;
            }
            x=x+1;
        } else if(x == 1) {
            RadioButton o1 = findViewById(R.id.jed);
            RadioButton o2 = findViewById(R.id.dwa);
            RadioButton o3 = findViewById(R.id.trz);
            if(o1.isChecked()){
                c=c+1;
            }
            x=x+1;
        } else if(x == 2) {
            RadioButton o1 = findViewById(R.id.jed);
            RadioButton o2 = findViewById(R.id.dwa);
            RadioButton o3 = findViewById(R.id.trz);
            if(o3.isChecked()){
                c=c+1;
            }
            x=x+1;
        } else if(x == 3) {
            RadioButton o1 = findViewById(R.id.jed);
            RadioButton o2 = findViewById(R.id.dwa);
            RadioButton o3 = findViewById(R.id.trz);
            if(o3.isChecked()){
                c=c+1;
            }
            x=x+1;
        } else if (x == 4){
            x=0;
            pytanie.setText("Koniec! Zdobyłeś "+c+"/4 punktów!");
        }
        return true;

    }
}