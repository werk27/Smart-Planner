package com.example.smartplanner.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.smartplanner.R;
import com.example.smartplanner.models.Subject;

import java.util.List;

public class SubjectAdapter extends BaseAdapter {
    private Context context;
    private List<Subject> subjects;

    public SubjectAdapter(Context context, List<Subject> subjects) {
        this.context = context;
        this.subjects = subjects;
    }

    @Override
    public int getCount() {
        return subjects.size();
    }

    @Override
    public Object getItem(int position) {
        return subjects.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_subject, parent, false);
        }

        Subject subject = subjects.get(position);

        View colorIndicator = convertView.findViewById(R.id.viewColorIndicator);
        TextView tvSubjectName = convertView.findViewById(R.id.tvSubjectName);
        TextView tvStudyHours = convertView.findViewById(R.id.tvStudyHours);

        tvSubjectName.setText(subject.getName());
        tvStudyHours.setText(subject.getTotalStudyHours() + " hours studied");

        try {
            colorIndicator.setBackgroundColor(Color.parseColor(subject.getColor()));
        } catch (Exception e) {
            colorIndicator.setBackgroundColor(Color.BLUE);
        }

        return convertView;
    }
}