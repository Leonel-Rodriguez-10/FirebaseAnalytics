package com.example.equiposapi.api;

import com.example.equiposapi.api.models.MatchesResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface FootballApi {

    @GET("v4/competitions/{code}/matches")
    Call<MatchesResponse> getMatchesByCompetition(
            @Path("code") String competitionCode,
            @Query("season") Integer season
    );
}
