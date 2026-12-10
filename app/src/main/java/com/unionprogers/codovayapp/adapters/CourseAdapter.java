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
import com.unionprogers.codovayapp.model.Course;

import java.util.ArrayList;


public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {



    private ArrayList<Course> courses;

    private final LayoutInflater inflater; // объект для заполнения класса элементами верстки


    public CourseAdapter(Context context, ArrayList<Course> courses) {
        this.inflater = LayoutInflater.from(context);
        this.courses = courses;   // Запоминаем полученные курсы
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
        Course course= courses.get(position);     // Перебираем весь ArrayList, который мы получили и записываем его в item
        holder.txtCourseTitle.setText(course.getCourseTitle());  // Получаем достпу к элементам item-а и выводим в них значения
        holder.txtPrice.setText(String.valueOf(course.getPrice()));
        holder.txtDuration.setText(course.getDuration());
        holder.txtDescription.setText(course.getDescription());

    }

    /**
     * Метод, возвращающий количетсво элементов списка
     * @return размер списка
     */
    @Override
    public int getItemCount() {
        return courses.size();
    }

    public class CourseViewHolder extends RecyclerView.ViewHolder {  // Внутренний класс для связи с элементами верстки
        TextView txtCourseTitle;
        TextView txtDuration;
        TextView txtDirection;
        TextView txtPrice;
        TextView txtAuthor;

        TextView txtDescription;
        Button btnShowCourse;

        public CourseViewHolder(View view) {
            super(view);               // Ссылка на класс родителя

            txtCourseTitle = view.findViewById(R.id.txt_course_title);
            txtDuration = view.findViewById(R.id.txt_course_description);
            txtDirection = view.findViewById(R.id.txt_direction);
            txtPrice = view.findViewById(R.id.txt_price);
            txtAuthor = view.findViewById(R.id.txt_course_author);
            txtDescription = view.findViewById(R.id.txt_course_description);

            btnShowCourse = view.findViewById(R.id.btn_show_course);


        }
    }
}
