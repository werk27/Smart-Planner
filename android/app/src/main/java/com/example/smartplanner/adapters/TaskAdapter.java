package com.example.smartplanner.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import com.example.smartplanner.R;
import com.example.smartplanner.models.Task;
import com.example.smartplanner.utils.DateTimeUtils;

import java.util.List;

public class TaskAdapter extends BaseAdapter {
    private Context context;
    private List<Task> tasks;

    public TaskAdapter(Context context, List<Task> tasks) {
        this.context = context;
        this.tasks = tasks;
    }

    @Override
    public int getCount() {
        return tasks.size();
    }

    @Override
    public Object getItem(int position) {
        return tasks.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        }

        Task task = tasks.get(position);

        CheckBox cbTask = convertView.findViewById(R.id.cbTask);
        TextView tvTitle = convertView.findViewById(R.id.tvTaskTitle);
        TextView tvSubject = convertView.findViewById(R.id.tvTaskSubject);
        TextView tvDueDate = convertView.findViewById(R.id.tvTaskDueDate);
        TextView tvPriority = convertView.findViewById(R.id.tvTaskPriority);

        cbTask.setChecked(task.isCompleted());
        tvTitle.setText(task.getTitle());
        
        if (task.getSubject() != null && !task.getSubject().isEmpty()) {
            tvSubject.setText(task.getSubject());
            tvSubject.setVisibility(View.VISIBLE);
        } else {
            tvSubject.setVisibility(View.GONE);
        }

        tvDueDate.setText(DateTimeUtils.getDaysRemaining(task.getDueDate()));
        tvPriority.setText(task.getPriorityText());

        // Set priority color
        int priorityColor;
        switch (task.getPriority()) {
            case 1: priorityColor = Color.GREEN; break;
            case 2: priorityColor = Color.parseColor("#FFA500"); break; // Orange
            case 3: priorityColor = Color.RED; break;
            default: priorityColor = Color.GRAY;
        }
        tvPriority.setTextColor(priorityColor);

        // Strike through completed tasks
        if (task.isCompleted()) {
            tvTitle.setPaintFlags(tvTitle.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
            tvTitle.setAlpha(0.5f);
        } else {
            tvTitle.setPaintFlags(tvTitle.getPaintFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
            tvTitle.setAlpha(1.0f);
        }

        return convertView;
    }
}