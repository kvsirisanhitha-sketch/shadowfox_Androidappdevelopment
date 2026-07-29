package com.example.todoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todoapp.adapter.TaskAdapter;
import com.example.todoapp.database.TaskDatabase;
import com.example.todoapp.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    EditText editTask;
    Button btnAdd;
    RecyclerView recyclerView;

    TaskAdapter adapter;
    List<Task> taskList = new ArrayList<>();

    TaskDatabase database;

    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTask = findViewById(R.id.editTask);
        btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);

        database = TaskDatabase.getInstance(this);

        adapter = new TaskAdapter(taskList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadTasks();

        btnAdd.setOnClickListener(v -> {

            String taskName = editTask.getText().toString().trim();

            if (!taskName.isEmpty()) {

                executor.execute(() -> {

                    database.taskDao().insertTask(
                            new Task(taskName, "High", false));

                    runOnUiThread(() -> {
                        editTask.setText("");
                        loadTasks();
                    });

                });

            }

        });

    }

    private void loadTasks() {

        executor.execute(() -> {

            List<Task> tasks = database.taskDao().getAllTasks();

            runOnUiThread(() -> {
                taskList.clear();
                taskList.addAll(tasks);
                adapter.notifyDataSetChanged();
            });

        });

    }
}