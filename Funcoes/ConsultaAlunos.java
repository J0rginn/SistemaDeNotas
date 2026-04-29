package Funcoes;

import static Funcoes.CadastrarAluno.*;

public class ConsultaAlunos {
    public static void relatorioAlunos(){
        //Mostrando quantos alunos possuem e quais são.
        System.out.println("\nQuantidade de alunos cadastrados: "+ qtdAlunos);
        for (int i = 0; i <qtdAlunos ; i++) {
            System.out.println("\n"+alunos[i]);
        }

    }
}
