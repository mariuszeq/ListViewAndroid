package com.example.listyniechcemisie;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Button button;
    EditText editText;
    ListView listViewWyswietl;
    ArrayList <Integer> liczbyArrayList = new ArrayList<>();
    ArrayAdapter <Integer> arrayAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        listViewWyswietl = findViewById(R.id.podlaczListView);
        editText = findViewById(R.id.editTextTextPersonName);
        Random random = new Random();
        for(int i =0; i < 50; i++){
            liczbyArrayList.add(random.nextInt(101));
        }
        arrayAdapter  = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, liczbyArrayList);
        listViewWyswietl.setAdapter(arrayAdapter);

        listViewWyswietl.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                view.setBackgroundColor(Color.BLUE);

                TextView textView = (TextView) view;

                if(textView.getPaintFlags() == Paint.STRIKE_THRU_TEXT_FLAG){
                    textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
                }else{
                    textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                }
                Toast.makeText(MainActivity.this, liczbyArrayList.get(i).toString(), Toast.LENGTH_SHORT).show();
            }
        });

        listViewWyswietl.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                liczbyArrayList.remove(i);
                arrayAdapter.notifyDataSetChanged();
                return false;
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Integer liczba  = Integer.parseInt(editText.getText().toString());
                liczbyArrayList.add(liczba);
                arrayAdapter.notifyDataSetChanged();

            }
        });

    }
}


/*
    1. podlacz wszystko 2.dodaj do arrayList 3. widok 4. guziki

 */