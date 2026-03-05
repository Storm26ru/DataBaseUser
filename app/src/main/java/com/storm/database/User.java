package com.storm.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "myTable")
public class User {
    @PrimaryKey(autoGenerate = true)
    int id;
    String name;
    String email;
    String phone;
}
