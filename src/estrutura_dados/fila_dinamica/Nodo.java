package estrutura_dados.fila_dinamica;

public class Nodo {

    int matricula;
    int idade;

    Nodo seguinte;
    Nodo anterior;

    public Nodo(int matricula, int idade) {

        this.matricula = matricula;
        this.idade = idade;

        this.seguinte = null;
        this.anterior = null;
    }
}
