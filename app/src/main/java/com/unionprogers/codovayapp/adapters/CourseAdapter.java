package com.unionprogers.codovayapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.unionprogers.codovayapp.R;


public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {



    private final LayoutInflater inflater; // объект для заполнения класса элементами верстки


    public CourseAdapter(Context context) {
        this.inflater = LayoutInflater.from(context);
    }

    /**
     * Метод, который вызывается при создании списка
     */
    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.course_item, parent, false);   // Заполняем view элементами верстки
        return new CourseAdapter.CourseViewHolder(view);
    }

    /**
     * Метод для привязки элемента списка к какому-то действию
     */
    @Override
    public void onBindViewHolder(@NonNull CourseAdapter.CourseViewHolder holder, int position) {

    }

    /**
     * Метод, возвращающий количетсво элементов списка
     * @return размер списка
     */
    @Override
    public int getItemCount() {
        return 0;
    }

    public class CourseViewHolder extends RecyclerView.ViewHolder {  // Внутренний класс для связи с элементами верстки
        TextView txtCourseTitle;
        Button btnShowCourse;

        public CourseViewHolder(View view) {
            super(view);               // Ссылка на класс родителя
            txtCourseTitle = view.findViewById(R.id.txt_course_title);
            btnShowCourse = view.findViewById(R.id.btn_show_course_details);
        }
    }
}
