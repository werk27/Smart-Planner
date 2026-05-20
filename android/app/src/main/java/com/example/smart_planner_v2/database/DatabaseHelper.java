package com.example.smart_planner_v2.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.smart_planner_v2.models.Task;
import com.example.smart_planner_v2.models.Subject;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "SmartPlanner.db";
    private static final int DATABASE_VERSION = 1;

    // Tables
    public static final String TABLE_TASKS = "tasks";
    public static final String TABLE_SUBJECTS = "subjects";

    // Common columns
    public static final String COLUMN_ID = "id";

    // Task columns
    public static final String COLUMN_TASK_TITLE = "title";
    public static final String COLUMN_TASK_DESC = "description";
    public static final String COLUMN_TASK_DATE = "due_date";
    public static final String COLUMN_TASK_PRIORITY = "priority";
    public static final String COLUMN_TASK_COMPLETED = "is_completed";
    public static final String COLUMN_TASK_SUBJECT = "subject_id";

    // Subject columns
    public static final String COLUMN_SUBJ_NAME = "name";
    public static final String COLUMN_SUBJ_COLOR = "color";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_SUBJECTS_TABLE = "CREATE TABLE " + TABLE_SUBJECTS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_SUBJ_NAME + " TEXT,"
                + COLUMN_SUBJ_COLOR + " TEXT" + ")";

        String CREATE_TASKS_TABLE = "CREATE TABLE " + TABLE_TASKS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TASK_TITLE + " TEXT,"
                + COLUMN_TASK_DESC + " TEXT,"
                + COLUMN_TASK_DATE + " LONG,"
                + COLUMN_TASK_PRIORITY + " INTEGER,"
                + COLUMN_TASK_COMPLETED + " INTEGER DEFAULT 0,"
                + COLUMN_TASK_SUBJECT + " INTEGER" + ")";

        db.execSQL(CREATE_SUBJECTS_TABLE);
        db.execSQL(CREATE_TASKS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TASKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBJECTS);
        onCreate(db);
    }

    // Task Methods
    public long addTask(Task task) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TASK_TITLE, task.getTitle());
        values.put(COLUMN_TASK_DESC, task.getDescription());
        values.put(COLUMN_TASK_DATE, task.getDueDate());
        values.put(COLUMN_TASK_PRIORITY, task.getPriority());
        values.put(COLUMN_TASK_COMPLETED, task.isCompleted() ? 1 : 0);
        return db.insert(TABLE_TASKS, null, values);
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TASKS + " ORDER BY " + COLUMN_TASK_DATE + " ASC", null);

        if (cursor.moveToFirst()) {
            do {
                Task task = new Task();
                task.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                task.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TASK_TITLE)));
                task.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TASK_DESC)));
                task.setDueDate(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_TASK_DATE)));
                task.setPriority(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TASK_PRIORITY)));
                task.setCompleted(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TASK_COMPLETED)) == 1);
                tasks.add(task);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return tasks;
    }

    // Subject Methods
    public long addSubject(Subject subject) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SUBJ_NAME, subject.getName());
        values.put(COLUMN_SUBJ_COLOR, subject.getColor());
        return db.insert(TABLE_SUBJECTS, null, values);
    }

    public List<Subject> getAllSubjects() {
        List<Subject> subjects = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SUBJECTS, null);

        if (cursor.moveToFirst()) {
            do {
                Subject subject = new Subject();
                subject.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                subject.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBJ_NAME)));
                subject.setColor(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBJ_COLOR)));
                subjects.add(subject);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return subjects;
    }

    public void updateTaskStatus(String taskId, boolean isCompleted) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TASK_COMPLETED, isCompleted ? 1 : 0);
        db.update(TABLE_TASKS, values, COLUMN_ID + "=?", new String[]{taskId});
    }
}