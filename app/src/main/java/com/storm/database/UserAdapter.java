package com.storm.database;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {

    private final List<User> users;
    private final Context context;
    public UserAdapter(Context context,List<User>users){
        this.users = users;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context)
                .inflate(R.layout.user_list_item,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        User user = users.get(position);
        holder.txtVId.setText(String.valueOf(user.id));
        holder.txtVName.setText(user.name);
        holder.txtVEmail.setText(user.email);
        holder.txtVPhone.setText(user.phone);
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public void clear(){
        users.clear();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        final TextView txtVId,txtVName,txtVEmail,txtVPhone;
        public ViewHolder(View view){
            super(view);
            txtVId = view.findViewById(R.id.txtVId);
            txtVName =view.findViewById(R.id.txtVName);
            txtVEmail = view.findViewById(R.id.txtVEmail);
            txtVPhone = view.findViewById(R.id.txtVPhone);
        }
    }

}
