package com.storm.database;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button btnAdd;
    Button btnClear;
    Button btnRead;

    EditText etName;
    EditText etEmail;
    EditText etPhone;

    AppDatabase db;
    UserDao userDao;
    Button btnDelete;
    EditText edtId;
    RecyclerView rccView;
    UserAdapter adapter = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = findViewById(R.id.btnAdd);
        btnRead = findViewById(R.id.btnRead);
        btnClear = findViewById(R.id.btnClear);
        etEmail = findViewById(R.id.etEmail);
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnDelete = findViewById(R.id.btnDelete);
        edtId = findViewById(R.id.edtId);
        rccView = findViewById(R.id.rccView);

        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class,"myDB").allowMainThreadQueries().build();
        userDao = db.userDao();
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(checkEditText(findViewById(R.id.lnlGroup))){
                    return;
                }

                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();


                User user = new User();
                user.name = name;
                user.email = email;
                user.phone = phone;

                long id = userDao.insert(user);
                Log.d("ROOM", "Inserted with ID " + id);

                etName.setText("");
                etEmail.setText("");
                etPhone.setText("");
            }
        });
        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<User> users = userDao.getAll();
                if (users.isEmpty()) {
                    Toast.makeText(MainActivity.this,"База данных пуста",Toast.LENGTH_SHORT).show();
                    return;
                }
                adapter = new UserAdapter(MainActivity.this,users);
                rccView.setAdapter(adapter);
            }

        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onClick(View view) {
                int count = userDao.clearAll();
                userDao.resetAutoincrement();
                Log.d("ROOM", "Deleted  " + count+" autoincrement reset");
                if(adapter!=null){
                    adapter.clear();
                    adapter.notifyDataSetChanged();
                }
            }

        });
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onClick(View view) {
                if(checkEditText(findViewById(R.id.lnlDelete))){
                    return;
                }
                int id = Integer.parseInt(edtId.getText().toString());
                int count = userDao.delete(id);
                if(count>0){
                    Toast.makeText(MainActivity.this,"Запись с ID "+edtId.getText()+" удалена"
                            ,Toast.LENGTH_SHORT).show();
                    if(userDao.getAll().isEmpty()){
                        btnClear.callOnClick();
                    }
                    btnRead.callOnClick();
                }else {
                    Toast.makeText(MainActivity.this,"Запись с ID "+edtId.getText()+" отсутсвует в базе"
                            ,Toast.LENGTH_SHORT).show();
                }
                edtId.setText("");
            }
        });


    }
        private boolean checkEditText(ViewGroup viewGroup){
            int count = viewGroup.getChildCount();
            for(int i =0; i<count; i++){
                View view = viewGroup.getChildAt(i);
                if(view instanceof EditText){
                    if(((EditText) view).getText().toString().trim().isEmpty()){
                        String name = getResources().getResourceName(view.getId())
                                .replaceFirst("^[^A-ZА-Я]*","");
                        Toast.makeText(this,"Не заполненно поле "+name,Toast.LENGTH_SHORT).show();
                        return true;
                    }
                }
                if(view instanceof ViewGroup){
                    if(checkEditText((ViewGroup) view)){
                        return true;
                    }
                }
            }
            return false ;
        }
}