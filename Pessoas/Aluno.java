package Pessoas;

import java.util.Random;

public class Aluno {
    private String Nome;
    private int Idade;
    private int RGM;
    private String Sexo;
    private int AnoEscolar;


    public Aluno() {
        Random random=new Random();
        this.RGM=1000+ random.nextInt(9000);
    }


    public int getAnoEscolar() {
        return AnoEscolar;
    }

    public void setAnoEscolar(int anoEscolar) {
        AnoEscolar = anoEscolar;
    }

    public String getNome() {
        return Nome;
    }

    public int getIdade() {
        return Idade;
    }

    public int getRGM() {
        return RGM;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public void setIdade(int idade) {
        Idade = idade;
    }

    public void setSexo(String sexo) {
        Sexo = sexo;
    }

    @Override
    public String toString() {
        return "Nome do Aluno: "+Nome+"\nRGM: "+RGM+"\nIdade: "+Idade+"\nAno escolar atual: "+AnoEscolar+"° serie"+"\nSexo: "+Sexo;
    }
}
