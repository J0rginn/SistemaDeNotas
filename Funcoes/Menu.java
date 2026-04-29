package Funcoes;

import java.util.Scanner;

public class Menu {
static Scanner sc = new Scanner(System.in);

    public static void menu(){
        int opcao;
        do {
              System.out.println("""
                      
                      -------------------SEJA BEM-VINDO PROFESSOR--------------------
                      1- CADASTRAR UM NOVO ALUNO\s
                      2- CONSULAR ALUNOS\s
                      3- EXCLUIR ALUNO\s
                      4- EDITAR MEDIA E QUANTIDADE DE PROVAS\s
                      5- RELATÓRIO DE APROVADOS E REPROVADOS\s
                      6- RELATÓRIO SOBRE ALUNOS\s
                      7- SAIR\s
                      """);

              opcao = sc.nextInt();
              sc.nextLine();
            switch (opcao){

                case 1:
                    CadastrarAluno.novoAluno();
                    break;

                case 2:
                    ConsultaAlunos.relatorioAlunos();
                    break;
            }
          }while(opcao !=7);
}
}

