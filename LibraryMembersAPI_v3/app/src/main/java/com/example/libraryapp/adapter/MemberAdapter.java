package com.example.libraryapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libraryapp.R;
import com.example.libraryapp.model.Member;

import java.util.ArrayList;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.VH> {
    public interface OnClick { void onClick(Member m); }
    private final List<Member> data = new ArrayList<>();
    private final OnClick click;
    public MemberAdapter(OnClick click){ this.click = click; }

    public void setData(List<Member> list){
        data.clear();
        if(list != null) data.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_member, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Member m = data.get(position);
        h.title.setText(m.firstname + " " + m.lastname);
        h.subtitle.setText(m.username + (m.email != null ? (" • " + m.email) : ""));
        h.itemView.setOnClickListener(v -> { if (click != null) click.onClick(m); });
    }

    @Override
    public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, subtitle;
        VH(View v){
            super(v);
            title = v.findViewById(R.id.tvTitle);
            subtitle = v.findViewById(R.id.tvSubtitle);
        }
    }
}
