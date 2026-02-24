package com.example.simpleappapi.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.simpleappapi.model.Todo;
import com.example.simpleappapi.network.ApiService;
import com.example.simpleappapi.network.RetrofitClient;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TodoRepository {

    private final ApiService api = RetrofitClient.getInstance();

    public MutableLiveData<List<Todo>> getTodos() {

        MutableLiveData<List<Todo>> data = new MutableLiveData<>();

        api.getTodos().enqueue(new Callback<List<Todo>>() {
            @Override
            public void onResponse(Call<List<Todo>> call, Response<List<Todo>> response) {

                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<List<Todo>> call, Throwable t) {
                data.setValue(null);
            }
        });

        return data;
    }

    public void deleteTodo(int id) {
        api.deleteTodo(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) { }

            @Override
            public void onFailure(Call<Void> call, Throwable t) { }
        });
    }

    public void updateTodo(int id, Todo todo) {
        api.updateTodo(id, todo).enqueue(new Callback<Todo>() {
            @Override
            public void onResponse(Call<Todo> call, Response<Todo> response) { }

            @Override
            public void onFailure(Call<Todo> call, Throwable t) { }
        });
    }
}