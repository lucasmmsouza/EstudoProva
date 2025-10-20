package com.example.mvvm29092025.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.mvvm29092025.model.Disciplina;
import com.example.mvvm29092025.repository.DisciplinasRepository;
import java.util.List;

public class PeriodoViewModel extends ViewModel {

    private final MutableLiveData<List<Disciplina>> disciplinas = new MutableLiveData<>();
    private final DisciplinasRepository repository;


    public PeriodoViewModel() {
        this.repository = new DisciplinasRepository();
    }

    public void carregarDisciplinas(int periodo) {
        List<Disciplina> listaDeDisciplinas = repository.getDisciplinas(periodo);
        disciplinas.setValue(listaDeDisciplinas);
    }

    public LiveData<List<Disciplina>> getDisciplinas() {
        return disciplinas;
    }
}