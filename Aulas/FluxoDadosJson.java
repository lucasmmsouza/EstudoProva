Visão Geral do Aplicativo 📱
Este é um aplicativo Android simples com duas telas que demonstra um fluxo de dados fundamental:
Tela Principal (MainActivity): O usuário insere dados de estudantes (nome, disciplina, nota), que são adicionados a uma lista.
Geração de JSON: A lista de objetos Estudante é convertida (serializada) para uma string no formato JSON usando a biblioteca Gson.
Navegação e Envio de Dados: A string JSON é enviada para uma segunda tela (SegundaActivity).
Leitura de JSON: A segunda tela recebe a string, a converte de volta (desserializa) para uma lista de objetos Estudante e a exibe em uma ListView.

        1. Estudante.java - O Molde dos Dados (Model)
Este arquivo é a planta baixa, o modelo que define o que é um "Estudante" no nosso aplicativo. É uma classe POJO (Plain Old Java Object).
Java
// Define a classe que servirá como modelo para cada estudante.
public class Estudante {
    // Atributos privados. Só podem ser acessados diretamente de dentro desta classe.
    private String nome;
    private String disciplina;
    private int nota;

    // Construtor com parâmetros: um atalho para criar um objeto Estudante já com todos os dados.
    // Ex: new Estudante("Ana", "Matemática", 10);
    public Estudante(String nome, String disciplina, int nota) {
        this.nome = nome;
        this.disciplina = disciplina;
        this.nota = nota;
    }

    // Construtor vazio: é obrigatório para que bibliotecas como a Gson consigam criar objetos
    // desta classe de forma automática ao ler um JSON.
    public Estudante() {}

    // --- Métodos Getters e Setters ---
    // Permitem que outras classes leiam (get) e modifiquem (set) os atributos privados.

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    // Método `toString()`: Sobrescreve o comportamento padrão.
    // **MUITO IMPORTANTE:** O `ArrayAdapter` da segunda tela usará este método
    // para saber qual texto deve ser exibido para cada item na lista.
    @Override
    public String toString() {
        return nome + " - " + disciplina + " (" + nota + ")";
    }
}


2. activity_main.xml - A Interface da Primeira Tela
Este é o arquivo de layout que desenha a tela de entrada de dados.
XML
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">

    <EditText
android:id="@+id/editTextNome" android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Digite seu Nome" /> <EditText
android:id="@+id/editTextDisciplina"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Digite a Disciplina" />

    <EditText
android:id="@+id/editTextNota"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Digite a Nota"
android:inputType="number" /> <LinearLayout
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:layout_marginTop="12dp">

        <Button
android:id="@+id/buttonAdd"
android:layout_width="0dp"
android:layout_height="wrap_content"
android:layout_weight="1" android:onClick="criarLista" android:text="Adicionar" />

        <Button
android:id="@+id/buttonGerar"
android:layout_width="0dp"
android:layout_height="wrap_content"
android:layout_weight="1"
android:onClick="gerarJSON" android:text="Gerar JSON" />

        <Button
android:id="@+id/buttonConsumir"
android:layout_width="0dp"
android:layout_height="wrap_content"
android:layout_weight="1"
android:onClick="abrirTela" android:text="Consumir" />
    </LinearLayout>

    <TextView
android:id="@+id/textViewResultado"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:text="Resultado aparecerá aqui"
android:layout_marginTop="12dp" />
</LinearLayout>


        3. MainActivity.java - A Lógica da Primeira Tela
Este arquivo controla a activity_main.xml. Ele captura os dados, cria o JSON e inicia a próxima tela.
        Java
// Importações necessárias de classes do Android e da biblioteca Gson.
import ...

public class MainActivity extends AppCompatActivity {
    // Variáveis para referenciar os componentes da tela (Views).
    private EditText editTextNome, editTextDisciplina, editTextNota;
    private TextView textViewResultado;
    // Uma lista para armazenar os objetos Estudante na memória.
    private List<Estudante> lista;
    // Uma string para guardar o JSON gerado.
    private String retorno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // **CONEXÃO:** Liga este arquivo Java ao seu layout XML.
        setContentView(R.layout.activity_main);

        // **CONEXÃO:** Encontra cada View no XML pelo seu ID e a atribui a uma variável.
        editTextNome = findViewById(R.id.editTextNome);
        editTextDisciplina = findViewById(R.id.editTextDisciplina);
        editTextNota = findViewById(R.id.editTextNota);
        textViewResultado = findViewById(R.id.textViewResultado);

        // Inicializa a lista como uma nova ArrayList vazia.
        lista = new ArrayList<>();
    }

    // Método chamado pelo botão "Adicionar".
    public void criarLista(View v) {
        try {
            // Converte o texto da nota para um número inteiro.
            int nota = Integer.parseInt(editTextNota.getText().toString());
            // Cria um novo objeto Estudante com os dados dos EditTexts.
            lista.add(new Estudante(
                    editTextNome.getText().toString(),
                    editTextDisciplina.getText().toString(),
                    nota
            ));
            // Mostra uma mensagem de confirmação para o usuário.
            Toast.makeText(getApplicationContext(), "Item inserido", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            // Se o usuário não digitar um número válido para a nota, mostra um erro.
            Toast.makeText(getApplicationContext(), "Digite uma nota válida", Toast.LENGTH_SHORT).show();
        }
    }

    // Método que converte a lista de objetos para uma string JSON.
    public String criarJSON(List<Estudante> dados) {
        // Cria uma instância da classe Gson.
        Gson gson = new Gson();
        // O método `toJson` faz todo o trabalho pesado de converter a lista em uma string JSON.
        return gson.toJson(dados);
    }

    // Método chamado pelo botão "Gerar JSON".
    public void gerarJSON(View v) {
        // Chama o método anterior para fazer a conversão.
        retorno = criarJSON(lista);
        // Mostra a string JSON gerada no TextView da tela.
        textViewResultado.setText(retorno);
    }

    // Método chamado pelo botão "Consumir".
    public void abrirTela(View v) {
        // Verifica se o JSON já foi gerado antes de tentar abrir a tela.
        if (retorno == null || retorno.isEmpty()) {
            Toast.makeText(this, "Nenhum dado gerado", Toast.LENGTH_SHORT).show();
            return; // Interrompe a execução do método.
        }
        // Cria uma "intenção" de ir da tela atual (getApplicationContext) para a SegundaActivity.
        Intent it = new Intent(getApplicationContext(), SegundaActivity.class);
        // **CONEXÃO:** Adiciona a string JSON ao Intent como um "extra", com a chave "dados".
        it.putExtra("dados", retorno);
        // Inicia a nova activity.
        startActivity(it);
    }
}


4. activity_segunda.xml e SegundaActivity.java - A Tela de Exibição
Este conjunto de arquivos é responsável por receber o JSON, interpretá-lo e exibir os dados em uma lista.
        activity_segunda.xml (A Interface da Segunda Tela)
XML
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:orientation="vertical"
android:padding="16dp">

    <ListView
android:id="@+id/listViewDados" android:layout_width="match_parent"
android:layout_height="match_parent" />
</LinearLayout>

        SegundaActivity.java (A Lógica da Segunda Tela)
Java
// Importações necessárias
import ...

public class SegundaActivity extends AppCompatActivity {
    // Variáveis para guardar a string JSON recebida, a ListView, a lista de objetos e o Adapter.
    private String dadosJSON;
    private ListView listView;
    private List<Estudante> lista;
    private ArrayAdapter<Estudante> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // **CONEXÃO:** Liga este Java ao seu layout XML.
        setContentView(R.layout.activity_segunda);

        // **CONEXÃO:** Pega o Intent que iniciou esta Activity e extrai a string com a chave "dados".
        dadosJSON = getIntent().getStringExtra("dados");
        // **CONEXÃO:** Encontra a ListView no XML.
        listView = findViewById(R.id.listViewDados);

        // Chama o método para converter o JSON de volta para uma lista de objetos.
        lista = consumirJSON();

        // Se a lista não for nula (ou seja, o JSON foi processado com sucesso)...
        if (lista != null) {
            // Cria um ArrayAdapter. Ele é a ponte entre a fonte de dados (a `lista`) e a UI (a `ListView`).
            // `android.R.layout.simple_list_item_1` é um layout padrão do Android para um item de lista simples.
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
            // **CONEXÃO:** Define o adapter na ListView, fazendo com que os dados apareçam na tela.
            listView.setAdapter(adapter);
        }
    }

    // Método que converte a string JSON de volta para uma List<Estudante>.
    private List<Estudante> consumirJSON() {
        if (dadosJSON != null) {
            // Cria uma instância da Gson.
            Gson gson = new Gson();
            // **PONTO-CHAVE:** Devido a uma característica do Java chamada "Type Erasure",
            // não podemos simplesmente usar `List.class`. Precisamos usar um `TypeToken` para
            // dizer ao Gson que queremos uma "Lista DE Estudantes".
            Type type = new TypeToken<List<Estudante>>() {}.getType();

            // O método `fromJson` faz a mágica: pega a string JSON e o tipo desejado,
            // e retorna a lista de objetos Java preenchida.
            List<Estudante> listaEstudantes = gson.fromJson(dadosJSON, type);
            Toast.makeText(getApplicationContext(), "Carregado: " + listaEstudantes.size() + " itens", Toast.LENGTH_SHORT).show();
            return listaEstudantes;
        }
        return null;
    }
}











