package com.example.mvvm29092025.ui.periodo;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.mvvm29092025.R;
import com.example.mvvm29092025.viewmodel.PeriodoViewModel;

public class PeriodoFragment extends Fragment {

    private static final String ARG_PERIODO = "periodo";
    private PeriodoViewModel periodoViewModel;
    private RecyclerView recyclerView;
    private DisciplinaAdapter adapter;
    

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        periodoViewModel = new ViewModelProvider(this).get(PeriodoViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_periodo, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewDisciplinas);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        return view;
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            int periodo = getArguments().getInt(ARG_PERIODO);
            periodoViewModel.carregarDisciplinas(periodo);
        }

        periodoViewModel.getDisciplinas().observe(getViewLifecycleOwner(), disciplinas -> {
            adapter = new DisciplinaAdapter(disciplinas);
            recyclerView.setAdapter(adapter);
        });
    }
}