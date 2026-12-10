package com.unionprogers.codovayapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.unionprogers.codovayapp.R;
import com.unionprogers.codovayapp.fragments.ForgotPasswordFragment;
import com.unionprogers.codovayapp.fragments.LoginFragment;
import com.unionprogers.codovayapp.fragments.RegistrationFragment;

public class AuthActivity extends AppCompatActivity {
    private Fragment fragment;           // Класс для фрагмента
    private FragmentManager fragmentManager; // Класс для управлнием фрагментов

    // Жизненный цикл активити: onCreate() - onDestroy()
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("Состояние: ", "onCreate()");
        setContentView(R.layout.activity_auth);

        fragmentManager = getSupportFragmentManager();  // Привязываемся к менеджеру фрагментов для активити

        if (fragment == null) {                         // Проверяем есть ли фрагментЮ если нет, идем в if
            fragment = new LoginFragment();             // Загружаю приветсвенный фрагмент в первый экран
            fragmentManager.beginTransaction()          // Отображаю его на экране
                    .add(R.id.auth_container, fragment)      // Показываю где его отобразить
                    .commit();                          // Провожу транзакцию
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Состояние: ", "onStart()");

    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Состояние: ", "onResume()");
    }


    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Состояние: ", "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Состояние: ", "onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Состояние: ", "onDestroy()");
    }


    /**
     * Метод, который вызывается при нажатии на графический элемент, если ему назначен слушатель
     * @param view
     */
    public void onAuthClick(View view) {
        int id = view.getId();    // Получаем id

        if(id == R.id.btn_enter){
            Intent intent = new Intent(this, MainActivity.class); // Указываем откуда(this) и куда  нужно перейти
            startActivity(intent); // Запускаем другую активити
            finish();  // После входа в другую активити завершаем работу текущей

        }
        else if (id == R.id.btn_registration) {
            fragment = new RegistrationFragment();
            fragmentManager.beginTransaction()
                    .addToBackStack("")            // Сохраняем предыдущий фрагмент, кнопка назад вернет к нему
                    .replace(R.id.auth_container, fragment)
                    .commit();
        }
        else if (id == R.id.txt_forgot_password) {
            fragment = new ForgotPasswordFragment();
            fragmentManager.beginTransaction()
                    .addToBackStack("")
                    .replace(R.id.auth_container, fragment)
                    .commit();
        }

    }
}