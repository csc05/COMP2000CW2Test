package com.example.libraryapp.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.libraryapp.R;
import com.example.libraryapp.api.ApiClient;
import com.example.libraryapp.api.LibraryApi;
import com.example.libraryapp.model.Member;
import com.example.libraryapp.model.MessageResponse;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.button.MaterialButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddMemberActivity extends AppCompatActivity {

    private TextInputEditText etUsername, etFirst, etLast, etEmail, etContact, etEnd;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_member);

        etUsername = findViewById(R.id.etUsername);
        etFirst = findViewById(R.id.etFirst);
        etLast = findViewById(R.id.etLast);
        etEmail = findViewById(R.id.etEmail);
        etContact = findViewById(R.id.etContact);
        etEnd = findViewById(R.id.etEnd);

        MaterialButton btnAdd = findViewById(R.id.btnAddMember);
        btnAdd.setOnClickListener(v -> submit());
    }

    private void submit() {
        String username = getText(etUsername);
        String first = getText(etFirst);
        String last = getText(etLast);
        String email = getText(etEmail);
        String contact = getText(etContact);
        String end = getText(etEnd);

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(first) || TextUtils.isEmpty(last)) {
            Toast.makeText(this, "Username, first and last name are required", Toast.LENGTH_SHORT).show();
            return;
        }

        Member m = new Member();
        m.username = username;
        m.firstname = first;
        m.lastname = last;
        m.email = email;
        m.contact = contact;
        m.membership_end_date = end;

        LibraryApi api = ApiClient.get().create(LibraryApi.class);
        api.addMember(m).enqueue(new Callback<MessageResponse>() {
            @Override public void onResponse(Call<MessageResponse> call, Response<MessageResponse> response) {
                if (response.isSuccessful()) {
                    String msg = response.body() != null ? response.body().message : "Member added";
                    Toast.makeText(AddMemberActivity.this, msg, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddMemberActivity.this, "API error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }
            @Override public void onFailure(Call<MessageResponse> call, Throwable t) {
                Toast.makeText(AddMemberActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getText(TextInputEditText et) {
        return et != null && et.getText() != null ? et.getText().toString().trim() : "";
    }
}
