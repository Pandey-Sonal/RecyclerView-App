package com.droidamsel.practicerecycler;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {
    Context context;
    ArrayList<Model> arrCon;

    Adapter(Context context, ArrayList<Model> arrCon){
      this.context=context;
      this.arrCon=arrCon;

    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v= LayoutInflater.from(context).inflate(R.layout.contact_row, parent,false);
        ViewHolder viewHolder=new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.imgContact.setImageResource(arrCon.get(position).img);
        holder.txtName.setText(arrCon.get(position).name);
        holder.txtNumber.setText(arrCon.get(position).number);

    }

    @Override
    public int getItemCount() {
        return arrCon.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtName, txtNumber;
        ImageView imgContact;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName=itemView.findViewById(R.id.textName);
            txtNumber=itemView.findViewById(R.id.textNumber);
            imgContact=itemView.findViewById(R.id.imgCon);

        }
    }
}
