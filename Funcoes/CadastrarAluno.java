package Funcoes;

import Pessoas.Aluno;

import java.util.*;


public class CadastrarAluno {
    static Scanner sc = new Scanner(System.in);
    static String continuar;
    static int qtdAlunos = 0 ;
    static Aluno[] alunos = new Aluno[qtdAlunos];


    public static void novoAluno(){
        alunos= new Aluno[30];
        do{// Coletando informações do aluno.
            alunos[qtdAlunos]= new Aluno();

            System.out.println("\nInforme o nome do aluno: ");
            alunos[qtdAlunos].setNome(sc.nextLine().toUpperCase());

            System.out.println("Informe a idade do aluno: ");
            alunos[qtdAlunos].setIdade(sc.nextInt());
            sc.nextLine();

            System.out.println("Informe o sexo do aluno: ");
            alunos[qtdAlunos].setSexo(sc.nextLine().toUpperCase());

            System.out.println("Qual ano periodo escolar este aluno está cursando: ");
            alunos[qtdAlunos].setAnoEscolar(sc.nextInt());
            sc.nextLine();

            System.out.println("Deseja cadastrar outro aluno [S/N]? ");
            continuar=sc.nextLine();
            qtdAlunos++;

        }while(continuar.equalsIgnoreCase("S"));


    }

    @Override
    public String toString() {
        return"------------------------------------------------------------"+
                "\nNome do Aluno: "+alunos[qtdAlunos].getNome()+"\nRGM: "+alunos[qtdAlunos].getRGM()+"\nIdade: "+alunos[qtdAlunos].getIdade()+"\nAno escolar atual: "+alunos[qtdAlunos].getAnoEscolar()+"° serie"+"\nSexo: "+alunos[qtdAlunos].getSexo();
    }
}
