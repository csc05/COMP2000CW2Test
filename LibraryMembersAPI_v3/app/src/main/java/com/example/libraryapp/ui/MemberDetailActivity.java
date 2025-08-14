package com.example.libraryapp.ui;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.libraryapp.R;
import com.example.libraryapp.api.ApiClient;
import com.example.libraryapp.api.LibraryApi;
import com.example.libraryapp.model.Member;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MemberDetailActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_detail);

        String username = getIntent().getStringExtra("username");

        TextView tvUsername = findViewById(R.id.tvUsername);
        TextView tvFirst = findViewById(R.id.tvFirst);
        TextView tvLast = findViewById(R.id.tvLast);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvContact = findViewById(R.id.tvContact);
        TextView tvEnd = findViewById(R.id.tvEnd);

        tvUsername.setText(username != null ? username : "");

        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "No username provided", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        LibraryApi api = ApiClient.get().create(LibraryApi.class);
        api.getMember(username).enqueue(new Callback<Member>() {
            @Override public void onResponse(Call<Member> call, Response<Member> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Member m = response.body();
                    tvFirst.setText(m.firstname);
                    tvLast.setText(m.lastname);
                    tvEmail.setText(m.email);
                    tvContact.setText(m.contact);
                    tvEnd.setText(m.membership_end_date);
                } else {
                    Toast.makeText(MemberDetailActivity.this, "Not found (" + response.code() + ")", Toast.LENGTH_SHORT).show();
                }
            }
            @Override public void onFailure(Call<Member> call, Throwable t) {
                Toast.makeText(MemberDetailActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
