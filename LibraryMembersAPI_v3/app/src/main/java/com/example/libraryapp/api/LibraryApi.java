package com.example.libraryapp.api;

import com.example.libraryapp.model.Member;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface LibraryApi {
    @GET("members")
    Call<List<Member>> getMembers();

    @GET("members/{username}")
    Call<Member> getMember(@Path("username") String username);

    @POST("members")
    Call<com.example.libraryapp.model.MessageResponse> addMember(@Body com.example.libraryapp.model.Member member);
}
