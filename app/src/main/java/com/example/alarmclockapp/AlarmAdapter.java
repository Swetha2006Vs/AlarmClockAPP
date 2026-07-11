package com.example.alarmclockapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.ViewHolder> {

    private ArrayList<Alarm> alarmList;
    private OnDeleteClickListener listener;

    public interface OnDeleteClickListener {
        void onDelete(int position);
    }

    public AlarmAdapter(ArrayList<Alarm> alarmList,
                        OnDeleteClickListener listener) {

        this.alarmList = alarmList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.alarmitem, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.tvAlarmTime.setText("⏰ " + alarmList.get(position).getTime());

        holder.btnDelete.setOnClickListener(v -> {
            listener.onDelete(position);
        });
    }

    @Override
    public int getItemCount() {
        return alarmList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvAlarmTime;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvAlarmTime = itemView.findViewById(R.id.tvAlarmTime);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}