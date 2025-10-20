Padrão MVVM
Trata-se de um padrão de projeto arquitetural, as camadas são divididas em Model, View e View-Model.
        Model: Responsável pela manipulação dos dados. Nesta parte compreendem as classes que representam as entidades e que realizam as persistências no banco de dados.
View: Parte visual do projeto. A View relaciona-se com o ViewModel e não conhece diretamente o Model.
ViewModel: Camada intermediária entre a View e o Model. O ViewModel pode ter acesso ao Model diretamente. O ViewModel atualiza o objeto LiveData através da atualização do Model. O LiveData usa o método observe para atualizar a View.
Para mais detalhes sobre MVVM acesse o material: SOUTO, Thiago. Arquiteturas em Android: MVVM + Kotlin + Android Architecture Components (Databinding, Lifecycle, LiveData, Room). 2019. Disponível em: https://medium.com/android-dev-br/arquiteturas-em-android-mvvm-kotlin-android-architecture-components-databinding-lifecycle-d5e7a9023cf3.Acessao em 25 ago. 2025.
Responsabilidades de alguns componentes dentro do MVVM:
DataBinding: permite o vínculo da View (por exemplo, um TextView) com um ViewModel. O vínculo é feito de forma declarativa no XML.
        LiveData: é um tipo que pode ser observado. Isso significa que os componentes da UI (como Activities e Fragments) podem se inscrever para receber atualizações sobre mudanças nos dados. Notifica apenas os observadores que estão em um estado ativo.
O MVVM garante que a interface do usuário seja sempre atualizada de acordo com o ciclo de vida do componente.
Exemplo prático 01 (com DataBinding e ViewModel):
Inicialmente no projeto criado habilite o DataBinding, no arquivo gradle a nível de app, acrescente as seguintes linhas:
android{ ...
    buildFeatures {
        dataBinding = true
    }
}
activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<layout xmlns:android="http://schemas.android.com/apk/res/android">
    <data>
        <variable
name="viewModel"
type="nomeDoPacote.CalculadoraViewModel" />
    </data>
    <LinearLayout
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">
        <EditText
android:id="@+id/editTextN1"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Número 1"
android:inputType="numberDecimal" />
        <EditText
android:id="@+id/editTextN2"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Número 2"
android:inputType="numberDecimal" />
        <EditText
android:id="@+id/editTextOperador"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Operador (+, -, *, /)"
android:inputType="text" />
        <Button
android:id="@+id/buttonCalcular"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Calcular" />
        <TextView
android:id="@+id/textViewResultado"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="@{viewModel.resultado}" />
    </LinearLayout>
</layout>
Calculadora.java
public class Calculadora {
    public double calcular(double value1, double value2, String operator) {
        switch (operator) {
            case "+":
                return value1 + value2;
            case "-":
                return value1 - value2;
            case "*":
                return value1 * value2;
            case "/":
                return value1 / value2;
            default:
                return 0;
        }
    }
}
CalculadoraViewModel.java
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
public class CalculadoraViewModel extends ViewModel {
    private final Calculadora calculadora;
    private final MutableLiveData<String> resultado;
    public CalculadoraViewModel(){
        calculadora = new Calculadora();
        resultado = new MutableLiveData<>();
    }
    public LiveData<String> getResultado() {
        return resultado;
    }
    public void calcular(double n1, double n2, String op) {
        double calculationResult = calculadora.calcular(n1, n2, op);
        resultado.setValue(String.valueOf(calculationResult));
    }
}
MainActivity.java
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.databinding.DataBindingUtil;
import nomeDoPacote.ActivityMainBinding;
public class MainActivity extends AppCompatActivity {
    private CalculadoraViewModel viewModel;
    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        viewModel = new ViewModelProvider(this).get(CalculadoraViewModel.class);
        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(this);
        binding.buttonCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double n1 = Double.parseDouble(binding.editTextN1.getText().toString());
                double n2 = Double.parseDouble(binding.editTextN2.getText().toString());
                String op = binding.editTextOperador.getText().toString().trim();
                viewModel.calcular(n1, n2, op);
            }
        });
    }
}
Exemplo prático 02 (sem DataBinding e com ViewModel):
activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">
    <EditText
android:id="@+id/editTextN1"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Número 1"
android:inputType="numberDecimal"
android:padding="8dp"
android:textSize="16sp" />
    <EditText
android:id="@+id/editTextN2"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Número 2"
android:inputType="numberDecimal"
android:padding="8dp"
android:textSize="16sp" />
    <EditText
android:id="@+id/editTextOp"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Operador (+, -, *, /)"
android:inputType="text"
android:padding="8dp"
android:textSize="16sp" />
    <Button
android:id="@+id/buttonCalculadora"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Calcular"
android:layout_marginTop="12dp"
android:padding="8dp"
android:textSize="16sp" />
    <TextView
android:id="@+id/textViewResultado"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:text="Resultado: "
android:textSize="18sp"
android:paddingTop="16dp"
android:textStyle="bold" />
</LinearLayout>
Calculadora.java
public class Calculadora {
    public double calcular(double n1, double n2, String op) {
        switch (op) {
            case "+":
                return n1 + n2;
            case "-":
                return n1 - n2;
            case "*":
                return n1 * n2;
            case "/":
                return n1 / n2;
            default:
                return 0;
        }
    }
}
CalculadoraViewModel.java
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
public class CalculadoraViewModel extends ViewModel {
    private final Calculadora modelo = new Calculadora();
    private final MutableLiveData<String> resultado = new MutableLiveData<>();
    public LiveData<String> getResultado() {
        return resultado;
    }
    public void calculate(double n1, double n2, String op) {
        double calculationResult = modelo.calcular(n1, n2, op);
        resultado.setValue("Resultado: " + calculationResult);
    }
}
MainActivity.java
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcopat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
public class MainActivity extends AppCompatActivity {
    private CalculadoraViewModel viewModel;
    private TextView textViewResultado;
    private EditText editTextN1, editTextN2, editTextOp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textViewResultado = findViewById(R.id.textViewResultado);
        Button buttonCalculadora = findViewById(R.id.buttonCalculadora);
        editTextN1 = findViewById(R.id.editTextN1);
        editTextN2 = findViewById(R.id.editTextN2);
        editTextOp = findViewById(R.id.editTextOp);
        viewModel = new ViewModelProvider(this).get(CalculadoraViewModel.class);
        viewModel.getResultado().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String result) {
                textViewResultado.setText(result);
            }
        });
        buttonCalculadora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = editTextN1.getText().toString().trim();
                String s2 = editTextN2.getText().toString().trim();
                String op = editTextOp.getText().toString().trim();
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                viewModel.calculate(n1, n2, op);
            }
        });
    }
}
Exemplo prático 03:
        Aluno.java (Model)
public class Aluno {
    private String nome;
    private int nota;
    public Aluno(String nome, int nota) {
        this.nome = nome;
        this.nota = nota;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getNota() {
        return nota;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", nota=" + nota +
                '}';
    }
}
AlunoRepositorio.java (Model)
import java.util.ArrayList;
import java.util.List;
public class AlunoRepositorio {
    public List<Aluno> obterDadosAlunos() {
        List<Aluno> listaAlunos = new ArrayList<>();
        listaAlunos.add(new Aluno("Ana", 6));
        listaAlunos.add(new Aluno("Rodrigo", 8));
        listaAlunos.add(new Aluno("Paulo", 7));
        return listaAlunos;
    }
}
AlunoAdapter.java (Controller)
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;
public class AlunoAdapter extends ArrayAdapter<Aluno> {
    public AlunoAdapter(Context context, List<Aluno> alunos) {
        super(context, 0, alunos);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Aluno aluno = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_aluno, parent, false);
        }
        TextView textViewNome = convertView.findViewById(R.id.textViewNome);
        TextView textViewNota = convertView.findViewById(R.id.textViewNota);
        if (aluno != null) {
            textViewNome.setText(aluno.getNome());
            textViewNota.setText("Nota: " + aluno.getNota());
        }
        return convertView;
    }
}
AlunoViewModel.java (Controller)
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
public class AlunoViewModel extends ViewModel {
    private final MutableLiveData<List<Aluno>> alunos;
    private final AlunoRepositorio alunoRepositorio;
    public AlunoViewModel() {
        alunos = new MutableLiveData<>();
        alunoRepositorio = new AlunoRepositorio();
        alunos.setValue(alunoRepositorio.obterDadosAlunos());
    }
    public LiveData<List<Aluno>> getAlunos() {
        return alunos;
    }
}
activity_main.xml (View)
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">
    <ListView
android:id="@+id/listViewAlunos"
android:layout_width="match_parent"
android:layout_height="match_parent" />
</LinearLayout>
        item_aluno.xml (View)
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="vertical"
android:padding="12dp">
    <TextView
android:id="@+id/textViewNome"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Nome"
android:textSize="18sp"
android:textStyle="bold" />
    <TextView
android:id="@+id/textViewNota"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Nota"
android:textSize="16sp" />
</LinearLayout>
        MainActivity.java (View)
import android.os.Bundle;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.List;
public class MainActivity extends AppCompatActivity {
    private AlunoViewModel alunoViewModel;
    private ListView listViewAlunos;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listViewAlunos = findViewById(R.id.listViewAlunos);
        alunoViewModel = new ViewModelProvider(this).get(AlunoViewModel.class);
        final AlunoAdapter adapter = new AlunoAdapter(this, new ArrayList<Aluno>());
        listViewAlunos.setAdapter(adapter);
        alunoViewModel.getAlunos().observe(this, new Observer<List<Aluno>>() {
            @Override
            public void onChanged(List<Aluno> alunos) {
                adapter.clear();
                adapter.addAll(alunos);
                adapter.notifyDataSetChanged();
            }
        });
    }
}
Exemplo prático 04:
Bolo.java
public class Bolo {
    private String nome;
    private String receita;
    public Bolo(String nome, String receita) {
        this.nome = nome;
        this.receita = receita;
    }
    public String getNome() {
        return nome;
    }
    public String getReceita() {
        return receita;
    }
}
BoloRepositorio.java
import java.util.ArrayList;
import java.util.List;
public class BoloRepositorio {
    public List<Bolo> getBolos() {
        List<Bolo> bolos = new ArrayList<>();
        bolos.add(new Bolo("Bolo de Fubá", "Receita: Fubá, leite, ovos..."));
        bolos.add(new Bolo("Bolo de Chocolate", "Receita: Chocolate, leite, ovos..."));
        bolos.add(new Bolo("Bolo de Mandioca", "Receita: Mandioca, leite, ovos..."));
        return bolos;
    }
}
BoloViewModel.java
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
public class BoloViewModel extends ViewModel {
    private final BoloRepositorio repository = new BoloRepositorio();
    private final MutableLiveData<List<Bolo>> bolos = new MutableLiveData<>();
    public BoloViewModel() {
        loadBolos();
    }
    private void loadBolos() {
        bolos.setValue(repository.getBolos());
    }
    public LiveData<List<Bolo>> getBolos() {
        return bolos;
    }
}
BoloAdapter.java
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;
public class BoloAdapter extends ArrayAdapter<Bolo> {
    public BoloAdapter(Context context, List<Bolo> bolos) {
        super(context, 0, bolos);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Bolo bolo = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_bolo, parent, false);
        }
        TextView textViewNome = convertView.findViewById(R.id.textViewNome);
        if (bolo != null) {
            textViewNome.setText(bolo.getNome());
        }
        return convertView;
    }
}
ReceitaFragment.java
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public class ReceitaFragment extends Fragment {
    private static final String ARG_RECEITA = "receita";
    public static ReceitaFragment newInstance(String receita) {
        ReceitaFragment fragment = new ReceitaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_RECEITA, receita);
        fragment.setArguments(args);
        return fragment;
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_receita, container, false);
        TextView textViewReceita = view.findViewById(R.id.textViewReceita);
        if (getArguments() != null) {
            String receita = getArguments().getString(ARG_RECEITA);
            textViewReceita.setText(receita);
        }
        return view;
    }
}
item_bolo.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="vertical"
android:padding="16dp">
    <TextView
android:id="@+id/textViewNome"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Nome do bolo"
android:textSize="18sp" />
</LinearLayout>
fragment_receita.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">
    <TextView
android:id="@+id/textViewReceita"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Receita"
android:textSize="18sp" />
</LinearLayout>
activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent">
    <ListView
android:id="@+id/listViewBolos"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:layout_alignParentTop="true" />
    <FrameLayout
android:id="@+id/fragment_container"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:layout_below="@id/listViewBolos" />
</RelativeLayout>
MainActivity.java
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.List;
public class MainActivity extends AppCompatActivity {
    private BoloViewModel boloViewModel;
    private ListView listViewBolos;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listViewBolos = findViewById(R.id.listViewBolos);
        boloViewModel = new ViewModelProvider(this).get(BoloViewModel.class);
        final BoloAdapter adapter = new BoloAdapter(this, new ArrayList<Bolo>());
        listViewBolos.setAdapter(adapter);
        boloViewModel.getBolos().observe(this, new Observer<List<Bolo>>() {
            @Override
            public void onChanged(List<Bolo> bolos) {
                adapter.clear();
                adapter.addAll(bolos);
                adapter.notifyDataSetChanged();
            }
        });
        listViewBolos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Bolo bolo = adapter.getItem(position);
                if (bolo != null) {
                    ReceitaFragment fragment = ReceitaFragment.newInstance(bolo.getReceita());
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, fragment)
                            .addToBackStack(null)
                            .commit();
                }
            }
        });
    }
}


Guia Completo para Trabalhar com MVVM no Android
O MVVM (Model-View-ViewModel) é um padrão de arquitetura que separa a lógica da interface do usuário (UI) da lógica de negócios e dos dados. Isso torna o código mais organizado, testável e fácil de manter.
Pense em um restaurante 🍽️:
Model: É a cozinha. Contém os ingredientes (dados) e a lógica para preparar os pratos (regras de negócio). A cozinha não sabe para quem está cozinhando.
View: É o cliente na mesa. Ele só vê o cardápio e o prato pronto (a UI). Ele não interage com a cozinha.
ViewModel: É o garçom. Ele anota o pedido do cliente (eventos da View), leva para a cozinha (interage com o Model) e traz o prato pronto (dados) para a mesa. O garçom sobrevive mesmo que o cliente troque de mesa (sobrevive a mudanças de configuração, como rotação de tela).
As Peças do Quebra-Cabeça
1. Model
É a camada responsável pelos dados e pela lógica de negócio.
        Responsabilidades: Buscar dados de um banco de dados, de uma API na internet, ou de qualquer outra fonte.
        Características: Não tem nenhuma referência à View ou ao ViewModel. É totalmente independente da interface. No seu exemplo, Calculadora.java e AlunoRepositorio.java são parte do Model.
2. View
É a camada de interface com o usuário (UI).
Responsabilidades: Exibir os dados na tela e capturar as interações do usuário (cliques, digitação).
Características: É a parte "burra" do app. Ela apenas mostra o que o ViewModel manda e avisa o ViewModel quando o usuário faz algo. Exemplos: Activity, Fragment e seus arquivos XML.
3. ViewModel
É o intermediário que prepara os dados para a View.
Responsabilidades: Manter os dados que a View precisa exibir, lidar com a lógica de apresentação e chamar o Model para obter ou salvar dados.
Características: Ele expõe os dados através de LiveData, que a View pode "observar". O ViewModel não conhece os detalhes da View (como TextViews ou Buttons), ele apenas disponibiliza os dados. Uma grande vantagem é que o ViewModel sobrevive a mudanças de configuração (como girar a tela), mantendo o estado da UI sem precisar buscar os dados novamente.
A Comunicação: LiveData
O LiveData é o "mensageiro" que permite a comunicação reativa entre o ViewModel e a View.
        ViewModel: Possui um MutableLiveData (que pode ser modificado) para guardar um dado.
View: "Observa" uma versão pública e imutável desse dado, o LiveData.
Quando o dado no MutableLiveData muda, o LiveData notifica automaticamente a View, que atualiza a interface. Isso garante que a UI esteja sempre sincronizada com os dados do ViewModel.

Novo Exemplo Prático: Perfil de Usuário
Vamos criar um aplicativo simples que exibe o nome e a idade de um usuário e permite atualizar a idade com um clique de botão. Usaremos View Binding em vez de findViewById, que é a abordagem moderna e mais segura.
Passo 1: Configurar o Projeto
No seu arquivo build.gradle (a nível de módulo app), habilite o viewBinding:
Groovy
android {
    // ... outras configurações
    buildFeatures {
        viewBinding = true
    }
}

Passo 2: Criar o Model
Esta classe representa nossa entidade de dados.
        Usuario.java
        Java
// Pacote: seu.pacote.model
public class Usuario {
    private String nome;
    private int idade;

    public Usuario(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}

UsuarioRepositorio.java (Simula a busca de dados)
Java
// Pacote: seu.pacote.model
public class UsuarioRepositorio {

    // Simula a busca de um usuário de uma fonte de dados (API, DB, etc.)
    public Usuario getUsuario() {
        // Em um app real, aqui haveria uma chamada de rede ou consulta ao banco.
        return new Usuario("Seren", 25);
    }
}

Passo 3: Criar o ViewModel
O ViewModel buscará os dados do repositório e os disponibilizará para a View através do LiveData.
        PerfilViewModel.java
        Java
// Pacote: seu.pacote.viewmodel
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import seu.pacote.model.Usuario;
import seu.pacote.model.UsuarioRepositorio;

public class PerfilViewModel extends ViewModel {

    // LiveData privado e mutável para uso interno
    private final MutableLiveData<Usuario> _usuario = new MutableLiveData<>();

    // LiveData público e imutável para a View observar
    public final LiveData<Usuario> usuario = _usuario;

    private final UsuarioRepositorio repositorio;

    public PerfilViewModel() {
        repositorio = new UsuarioRepositorio();
        carregarUsuario();
    }

    // Ação para carregar os dados iniciais do usuário
    private void carregarUsuario() {
        Usuario dadosDoUsuario = repositorio.getUsuario();
        _usuario.setValue(dadosDoUsuario);
    }

    // Ação acionada pela View para atualizar a idade
    public void celebrarAniversario() {
        Usuario usuarioAtual = _usuario.getValue();
        if (usuarioAtual != null) {
            // Lógica de negócio simples
            int novaIdade = usuarioAtual.getIdade() + 1;
            usuarioAtual.setIdade(novaIdade);

            // Notifica os observadores (a View) sobre a mudança
            _usuario.setValue(usuarioAtual);
        }
    }
}

Passo 4: Criar a View (Layout XML)
Este é o layout que o usuário verá.
activity_main.xml
        XML
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
xmlns:android="http://schemas.android.com/apk/res/android"
xmlns:tools="http://schemas.android.com/tools"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:gravity="center"
android:padding="16dp"
tools:context=".MainActivity">

    <TextView
android:id="@+id/textViewNome"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:textSize="24sp"
android:textStyle="bold"
tools:text="Nome do Usuário" />

    <TextView
android:id="@+id/textViewIdade"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:layout_marginTop="8dp"
android:textSize="20sp"
tools:text="Idade: 25" />

    <Button
android:id="@+id/buttonAniversario"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:layout_marginTop="24dp"
android:text="Celebrar Aniversário" />

</LinearLayout>

Passo 5: Conectar Tudo na View (Activity)
A MainActivity irá instanciar o ViewModel, configurar o View Binding e observar o LiveData.
        MainActivity.java
        Java
// Pacote: seu.pacote
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

// Importa a classe de binding gerada automaticamente
import seu.pacote.databinding.ActivityMainBinding;
import seu.pacote.viewmodel.PerfilViewModel;
import seu.pacote.model.Usuario;

public class MainActivity extends AppCompatActivity {

    private PerfilViewModel viewModel;
    // Declara o objeto de binding
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Infla o layout usando View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 1. Obtém uma instância do ViewModel
        viewModel = new ViewModelProvider(this).get(PerfilViewModel.class);

        // 2. Cria o observador que atualiza a UI
        final Observer<Usuario> usuarioObserver = new Observer<Usuario>() {
            @Override
            public void onChanged(Usuario usuario) {
                // Atualiza a UI sempre que os dados do LiveData mudam
                if (usuario != null) {
                    binding.textViewNome.setText(usuario.getNome());
                    binding.textViewIdade.setText("Idade: " + usuario.getIdade());
                }
            }
        };

        // 3. Registra o observador no LiveData do ViewModel
        viewModel.usuario.observe(this, usuarioObserver);

        // 4. Configura o listener de clique para notificar o ViewModel
        binding.buttonAniversario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // A View apenas informa a ação ao ViewModel. Ela não sabe a lógica por trás.
                viewModel.celebrarAniversario();
            }
        });
    }

