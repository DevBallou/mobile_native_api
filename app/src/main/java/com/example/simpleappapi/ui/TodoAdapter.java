package com.example.simpleappapi.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.simpleappapi.R;
import com.example.simpleappapi.model.Todo;
import com.example.simpleappapi.viewmodel.TodoViewModel;

import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.ViewHolder> {
    private final Context context;
    private final List<Todo> todos;
    private final TodoViewModel viewModel;

    // =========================
    // CONSTRUCTEUR
    // =========================
    public TodoAdapter(Context context, List<Todo> todos, TodoViewModel viewModel) {
        this.context = context;
        this.todos = todos;
        this.viewModel = viewModel;
    }

    // =========================
    // VIEW HOLDER
    // =========================
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtCompleted;
        Button btnEdit, btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtCompleted = itemView.findViewById(R.id.txtCompleted);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    // =========================
    // onCreateViewHolder
    // =========================
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(context)
                .inflate(R.layout.item_todo, parent, false);

        return new ViewHolder(view);
    }

    // =========================
    // onBindViewHolder
    // =========================
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Todo todo = todos.get(position);

        holder.txtTitle.setText(todo.getTitle());
        holder.txtCompleted.setText(todo.isCompleted() ? "Terminé" : "Non terminé");

        // 🔹 Bouton MODIFIER
        holder.btnEdit.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                showEditDialog(pos);
            }
        });

        // 🔹 Bouton SUPPRIMER
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                deleteTodo(pos);
            }
        });
    }

    // =========================
    // getItemCount
    // =========================
    @Override
    public int getItemCount() {
        return todos.size();
    }

    // =========================
    // MÉTHODE : SUPPRESSION
    // =========================
    private void deleteTodo(int position) {

        Todo todo = todos.get(position);

        viewModel.deleteTodo(todo.getId());

        todos.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, todos.size());
    }

    // =========================
    // MÉTHODE : DIALOG MODIFIER
    // =========================
    private void showEditDialog(int position) {

        Todo todo = todos.get(position);

        View view = LayoutInflater
                .from(context)
                .inflate(R.layout.dialog_edit_todo, null);

        EditText edtTitle = view.findViewById(R.id.edtTitle);
        EditText edtCompleted = view.findViewById(R.id.chkCompleted);

        edtTitle.setText(todo.getTitle());
        edtCompleted.setText(todo.isCompleted() ? "true" : "false");

        new AlertDialog.Builder(context)
                .setTitle("Modifier Todo")
                .setView(view)
                .setPositiveButton("Enregistrer",
                        (dialog, which) -> {

                            Todo updatedTodo = new Todo();
                            updatedTodo.setId(todo.getId());
                            updatedTodo.setTitle(edtTitle.getText().toString());
                            updatedTodo.setCompleted(
                                    Boolean.parseBoolean(
                                            edtCompleted.getText().toString()
                                    )
                            );

                            viewModel.updateTodo(todo.getId(), updatedTodo);

                            todos.set(position, updatedTodo);
                            notifyItemChanged(position);
                        })
                .setNegativeButton("Annuler", null)
                .show();
    }
}