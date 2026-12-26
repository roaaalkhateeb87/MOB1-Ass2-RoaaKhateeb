package com.example.ass2_androidversions;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.VersionViewHolder> {

    private final Context context;
    private final List<AndroidVersion> versionList;

    public VersionAdapter(Context context, List<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);

        holder.imgLogo.setImageResource(current.getImageResId());
        holder.tvCodeName.setText(current.getCodeName());
        holder.tvVersionNumber.setText(current.getVersion());

        // تلوين الصفوف بالتناوب
        int rowColor = (position % 2 == 0) ? Color.parseColor("#FFFFFF") : Color.parseColor("#EEF3F8");
        holder.cardView.setCardBackgroundColor(rowColor);

        holder.itemView.setOnClickListener(v -> {
            String msg = "You selected: " + current.getCodeName() + " (" + current.getVersion() + ")";
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(context, MainActivity2.class);
            intent.putExtra("code_name", current.getCodeName());
            intent.putExtra("version_number", current.getVersion());
            intent.putExtra("image_res_id", current.getImageResId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView imgLogo;
        TextView tvCodeName;
        TextView tvVersionNumber;

        VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersionNumber = itemView.findViewById(R.id.tvVersionNumber);
        }
    }
}