package Pessoas;

import java.util.Random;
import java.util.UUID;

public class Professor {
    private String Nome;
    private int Matricula;
    private String Materia;


    public Professor(String nome, String materia){
        Random random =new Random();
        this.Matricula= 100000+ random.nextInt(9000000);
        this.Nome=nome;
        this.Materia=materia;

    }

    public String getNome() {
        return Nome;
    }

    public String getMateria() {
        return Materia;
    }

    public int getMatricula() {
        return Matricula;
    }

    @Override
    public String toString() {
        return "Nome do Professor: "+Nome+"\nMatricula: "+Matricula+"\nMatéria ministrada: "+Materia+"";
    }
}
