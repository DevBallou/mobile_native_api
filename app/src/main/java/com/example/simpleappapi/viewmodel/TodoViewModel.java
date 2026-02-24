package com.example.simpleappapi.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.simpleappapi.model.Todo;
import com.example.simpleappapi.repository.TodoRepository;

import java.util.List;

public class TodoViewModel extends ViewModel {

    private final TodoRepository repository = new TodoRepository();

    public LiveData<List<Todo>> getTodos() {
        return repository.getTodos();
    }

    public void deleteTodo(int id) {
        repository.deleteTodo(id);
    }

    public void updateTodo(int id, Todo todo) {
        repository.updateTodo(id, todo);
    }
}
