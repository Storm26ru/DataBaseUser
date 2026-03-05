package com.storm.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    long insert(User user);
    @Query("SELECT * FROM myTable")
    List<User> getAll();
    @Query("DELETE FROM myTable")
    int clearAll();
    @Query("DELETE FROM myTable WHERE id=:userId")
    int delete(int userId);
    @Query("DELETE FROM sqlite_sequence WHERE name = 'myTable'")
    void resetAutoincrement();

}
