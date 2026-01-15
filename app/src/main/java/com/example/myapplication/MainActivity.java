package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    EditText dlugosc;
    CheckBox maleLitery;
    CheckBox duzeLitery;
    CheckBox cyfry;
    CheckBox znakiSpecjalne;
    TextView mocHasla;
    TextView hasloText;
    Button generujHaslo
    ;@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dlugosc = findViewById(R.id.editTextNumberDlugosc);
        maleLitery = findViewById(R.id.checkBoxMaleLitery);
        duzeLitery = findViewById(R.id.checkBoxDuzeLitery);
        cyfry = findViewById(R.id.checkBoxCyfry);
        znakiSpecjalne = findViewById(R.id.checkBoxZnakiSpecjalne);
        mocHasla = findViewById(R.id.textViewMocHasla);
        hasloText = findViewById(R.id.textViewHaslo);
        generujHaslo = findViewById(R.id.buttonGeneruj);
        generujHaslo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        boolean czyMaleLitery = maleLitery.isChecked();
                        boolean czyDuzeLitery = duzeLitery.isChecked();
                        boolean czyCyfry = cyfry.isChecked();
                        boolean czyZnaki = znakiSpecjalne.isChecked();
                        int dlugoscHasla = Integer.parseInt(dlugosc.getText().toString());
                        String haslo = generujHaslo(dlugoscHasla,czyMaleLitery,czyDuzeLitery,czyCyfry,czyZnaki);
                        haslo = fryfalnie(haslo);
                        hasloText.setText(haslo);
                        int liczbaSpelnionychWarunkow = 0;
                        if(czyMaleLitery){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyDuzeLitery){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyCyfry){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyZnaki){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(liczbaSpelnionychWarunkow == 4 && haslo.length() >= 12){
                            mocHasla.setText("Silne hasło");
                            hasloText.setTextColor(Color.GREEN);
                        }else if(liczbaSpelnionychWarunkow >= 3 && haslo.length() >8){
                            mocHasla.setText("Średnie hasło");
                            hasloText.setTextColor(Color.YELLOW);
                        }else{
                            mocHasla.setText("Hasło słabe");
                            hasloText.setTextColor(Color.RED);
                        }

                    }
                }
        );
    }

    /**
     * Nazwa metody: generujHaslo
     * opis - metoda służąca do generowania hasła o określonej długośći o różnych zawartościach
     * Parametry:
     * liczbaLiter - liczba całkowita przechowująca długość hasła
     * czymale - zmienna logiczna określająca czy w haśle występują małe litery
     * czyduze - zmienna logiczna określająca czy w haśle występują duże litery
     * czycyfry - zmienna logiczna określająca czy w haśle występują liczby
     * czyznakiSpecjalne - zmienna logiczna określająca czy w haśle występują znaki specjalne
     * zwracana wartość - zwracana jest zmienna tekstowa przechowująca hasło
     */
    private String generujHaslo(int liczbaLiter, boolean czymale, boolean czyduze, boolean czycyfry , boolean czyznakiSpecjalne){
        String haslo = "";
        String maleLitery = "qwertyuiopasdfghjklzxcvbnm";
        String duzeLitery = "QWERTYUIOPASDFGHJKLZXCVBNM";
        String cyfry = "1234567890";
        String wszystkieZnaki = "";
        String znakiSpejcalne = "!@#$%^&*()<>?:|{}|";
        Random random = new Random();

        if(czymale){
            int i = random.nextInt((maleLitery.length()));
            haslo+= maleLitery.charAt(i);
            wszystkieZnaki += maleLitery;
        }
        if(czycyfry){
            int i = random.nextInt((cyfry.length()));
            haslo+= cyfry.charAt(i);
            wszystkieZnaki += cyfry;
        }
        if(czyduze){
            int i = random.nextInt((duzeLitery.length()));
            haslo+= duzeLitery.charAt(i);
            wszystkieZnaki += duzeLitery;
        }
        if(czyznakiSpecjalne){
            int i = random.nextInt((znakiSpejcalne.length()));
            haslo+= znakiSpejcalne.charAt(i);
            wszystkieZnaki += znakiSpejcalne;
        }
        while(haslo.length() < liczbaLiter){
            int i = random.nextInt(wszystkieZnaki.length());
            haslo+= wszystkieZnaki.charAt(i);
        }
        Toast.makeText(this, haslo, Toast.LENGTH_SHORT).show();
        return haslo;
    }

    /**
     * Nazwa metody: fryfyrlanie
     * opis: metoda służąca do przestawiania znaków w haśle, tak aby hasło było jak najbardzije losowe
     * parametry:
     * slowo - zmienna teksotowa w której będa mieszane znaki
     * zwraca - tekst w którym są wymieszane znaki
     *
     */
    private String fryfalnie(String haslo){
        String wyfyrlane = "";
        Random random = new Random();
        while(haslo.length()>2){
            int i = random.nextInt(haslo.length() - 2)+1;
            wyfyrlane += haslo.charAt(i);
            haslo = haslo.substring(0,i) + haslo.substring(i+1);
        }
        int index1 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index1) + haslo.charAt(0) + wyfyrlane.substring(index1,wyfyrlane.length());
        int index2 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index2) + haslo.charAt(1) + wyfyrlane.substring(index2,wyfyrlane.length());
        Toast.makeText(this, wyfyrlane, Toast.LENGTH_SHORT).show();
        return wyfyrlane;
    }
}