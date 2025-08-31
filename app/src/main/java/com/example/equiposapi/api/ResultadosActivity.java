package com.example.equiposapi.api;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.equiposapi.R;
import com.example.equiposapi.api.models.Match;
import com.example.equiposapi.api.models.MatchesResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ResultadosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ResultadoAdapter adapter;
    private final List<Match> items = new ArrayList<>();

    private String COMPETITION_CODE = "PL";
    private Integer SEASON = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);

        recyclerView = findViewById(R.id.recyclerResultados);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ResultadoAdapter(items);
        recyclerView.setAdapter(adapter);

        String extra = getIntent().getStringExtra("ligaCode");
        if (extra != null && !extra.trim().isEmpty()) {
            COMPETITION_CODE = extra.trim();
        }

        FootballApi api = ApiClient.getClient().create(FootballApi.class);
        api.getMatchesByCompetition(COMPETITION_CODE, SEASON)
                .enqueue(new Callback<MatchesResponse>() {
                    @Override
                    public void onResponse(Call<MatchesResponse> call, Response<MatchesResponse> res) {
                        if (res.isSuccessful() && res.body() != null) {
                            items.clear();
                            items.addAll(res.body().getMatches());
                            adapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(ResultadosActivity.this, "HTTP " + res.code(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<MatchesResponse> call, Throwable t) {
                        Toast.makeText(ResultadosActivity.this, "Fallo de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
