package com.example.simpleappapi.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.simpleappapi.R;
import com.example.simpleappapi.viewmodel.TodoViewModel;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TodoAdapter adapter;
    TodoViewModel viewModel;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        viewModel = new ViewModelProvider(this)
                .get(TodoViewModel.class);

        viewModel.getTodos()
                .observe(this, todos -> {
                    adapter = new TodoAdapter(this, todos, viewModel);

                    recyclerView.setAdapter(adapter);
                });
    }
}