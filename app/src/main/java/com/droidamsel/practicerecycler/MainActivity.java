package com.droidamsel.practicerecycler;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
ArrayList<Model> arrContact= new ArrayList<>();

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
        RecyclerView recyclerView=findViewById(R.id.recyclerContact);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        arrContact.add(new Model(R.drawable.bear, "Bear", "8970980900"));
        arrContact.add(new Model(R.drawable.cat, "Cat", "8970980900"));
        arrContact.add(new Model(R.drawable.dog, "Dog", "8970980900"));
        arrContact.add(new Model(R.drawable.duck, "Duck", "8970980900"));
        arrContact.add(new Model(R.drawable.girl, "Girl", "8970980900"));
        arrContact.add(new Model(R.drawable.hacker, "Hacker", "8970980900"));
        arrContact.add(new Model(R.drawable.lion, "Lion", "8970980900"));
        arrContact.add(new Model(R.drawable.man, "Man", "8970980900"));
        arrContact.add(new Model(R.drawable.woman, "Woman", "8970980900"));
        arrContact.add(new Model(R.drawable.bear, "Bear", "8970980900"));
        arrContact.add(new Model(R.drawable.duck, "Duck", "8970980900"));
        arrContact.add(new Model(R.drawable.girl, "Girl", "8970980900"));
        arrContact.add(new Model(R.drawable.hacker, "Hacker", "8970980900"));
        arrContact.add(new Model(R.drawable.lion, "Lion", "8970980900"));
        arrContact.add(new Model(R.drawable.man, "Man", "8970980900"));
        arrContact.add(new Model(R.drawable.woman, "Woman", "8970980900"));
        arrContact.add(new Model(R.drawable.bear, "Bear", "8970980900"));

        Adapter a= new Adapter(this,arrContact);
        recyclerView.setAdapter(a);
    }
}