package com.example.smart_planner_v2.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Task;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private Context context;
    private List<Task> taskList;
    private DatabaseHelper db;

    public TaskAdapter(Context context, List<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());
        holder.tvDesc.setText(task.getDescription());
        holder.cbCompleted.setChecked(task.isCompleted());
        holder.tvSubject.setText(task.getSubject());

        // Handle checkbox click
        holder.cbCompleted.setOnClickListener(v -> {
            boolean isChecked = holder.cbCompleted.isChecked();
            task.setCompleted(isChecked);
            db.updateTaskStatus(task.getId(), isChecked);
        });
        
        // Show/hide subject if not set
        if (task.getSubject() == null || task.getSubject().isEmpty()) {
            holder.tvSubject.setVisibility(View.GONE);
        } else {
            holder.tvSubject.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvSubject;
        CheckBox cbCompleted;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvDesc = itemView.findViewById(R.id.tvTaskDesc);
            tvSubject = itemView.findViewById(R.id.tvTaskSubject);
            cbCompleted = itemView.findViewById(R.id.cbCompleted);
        }
    }
}