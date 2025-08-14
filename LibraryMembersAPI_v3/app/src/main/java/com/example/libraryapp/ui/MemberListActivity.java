package com.example.libraryapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libraryapp.R;
import com.example.libraryapp.adapter.MemberAdapter;
import com.example.libraryapp.api.ApiClient;
import com.example.libraryapp.api.LibraryApi;
import com.example.libraryapp.model.Member;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MemberListActivity extends AppCompatActivity {

    private MemberAdapter adapter;   // <-- declare it as a field

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_list);

        RecyclerView rv = findViewById(R.id.rvMembers);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // init adapter and hook row click -> detail screen
        adapter = new MemberAdapter(m -> {
            Intent i = new Intent(this, MemberDetailActivity.class);
            i.putExtra("username", m.username);
            startActivity(i);
        });
        rv.setAdapter(adapter);

        // “Add member” button
        MaterialButton addBtn = findViewById(R.id.btnAddMember);
        if (addBtn != null) {
            addBtn.setOnClickListener(v ->
                    startActivity(new Intent(this, AddMemberActivity.class)));
        }

        loadMembers();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list when coming back from AddMemberActivity
        loadMembers();
    }

    private void loadMembers() {
        LibraryApi api = ApiClient.get().create(LibraryApi.class);
        api.getMembers().enqueue(new Callback<List<Member>>() {
            @Override public void onResponse(Call<List<Member>> call, Response<List<Member>> response) {
                if (response.isSuccessful()) {
                    adapter.setData(response.body());
                } else {
                    Toast.makeText(MemberListActivity.this,
                            "API error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }
            @Override public void onFailure(Call<List<Member>> call, Throwable t) {
                Toast.makeText(MemberListActivity.this,
                        "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
