package com.example.kartkowka2011;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    protected static ArrayList<Pytanie> pytanieArrayList;

    protected static ArrayList<Integer> imageViewsArray;
    private Button buttonp, buttonz, buttonw, buttond;
    private int ktorezdjecie=0;
    private  int polub=5;
    private TextView textView, textView2;
    private ImageView imageView;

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
        buttonp = findViewById(R.id.buttonP);
        buttonz = findViewById(R.id.buttonZ);
        buttonw = findViewById(R.id.buttonW);
        buttond = findViewById(R.id.buttonD);
        textView = findViewById(R.id.textView);
        imageView = findViewById(R.id.imageView2);
        textView2 = findViewById(R.id.textViewdol);
        wyswietl();
        pokazZdjecie(ktorezdjecie);
        buttonp.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        polub++;
                        textView.setText(polub+"");
                    }
                }
        );

        buttonz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        textView.setText(String.valueOf(0));
                    }
                }
        );
        buttonw.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie--;
                        if (ktorezdjecie<0){
                            textView2.setText("Nie ma zdjec nizej");
                        }
                        else {
//                        wyswietlPytanie(ktorezdjecie);
                            pokazZdjecie(ktorezdjecie);
                        }

                    }
                }
        );
        buttond.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie++;
                        if (ktorezdjecie>2){
                            textView2.setText("Nie ma wiecej zdjec");
                        }
                        else {
//                        wyswietlPytanie(ktorezdjecie);
                            pokazZdjecie(ktorezdjecie);
                        }


                    }
                }
        );




    }
    private void pokazZdjecie(int ktore){
        Pytanie pytanie = pytanieArrayList.get(ktore);
        imageView.setImageResource(pytanie.getIdZdjecia());
        textView.setText(pytanie.getText());
    }
    private void wyswietl(){
        pytanieArrayList = new ArrayList<>();
        pytanieArrayList.add(new Pytanie(R.drawable.zdjecie1, "5"));
        pytanieArrayList.add(new Pytanie(R.drawable.zdjecie2, "2"));
        pytanieArrayList.add(new Pytanie(R.drawable.zdjecie3, "8"));
    }

//    private void pokazZdjecie (int ktore){
//        imageView.setImageResource(imageViewsArray.get(ktore));
//    }
//    private void wyswietl(){
//        imageViewsArray = new ArrayList<>();
//        imageViewsArray.add(R.drawable.zdjecie1);
//        imageViewsArray.add(R.drawable.zdjecie2);
//        imageViewsArray.add(R.drawable.zdjecie3);
//    }



}