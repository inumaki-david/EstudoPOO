package Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Model.Aluno;
import Model.Professor;

public class CursoController {
    //classe que vai realizar a interação entre os modelos e a interface view
    //atributos
    private String nomeCurso;
    private Professor professor; //instanciar um obj da classe professor
    private List<Aluno> alunosList;


    //métodos
    //construtor
    public CursoController (String nomeCurso, Professor professor) {
        this.nomeCurso = nomeCurso;
        this.professor = professor;
        this.alunosList = new ArrayList<>();
    }

    //Cruds

    //adicionar um aluno (Create)
    public void adicionarAluno (Aluno aluno) {
        alunosList.add(aluno);
    }

    //exibir curso (Read)
    public void infoCurso() {
        System.out.println("Nome do Curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("=============================");
        //imprimir lista de alunos
        for (Aluno aluno: alunosList) {
            System.out.println(aluno.getNome());
        }
        System.out.println("=============================");
    }

    //lançar notas (Uptade) //lançar notas de alunos já cadastrados
    public void notaAlunos() {
        //Scanner aqui
        Scanner sc = new Scanner(System.in); //ler o terminal
        for (Aluno aluno : alunosList) {
            System.out.println("Informe a nota do aluno "+aluno.getNome());
            aluno.setNota(sc.nextDouble());
        }
    }

    //ver notas dos alunos
    public void statusCurso() {
        System.out.println("Nome Curso: "+nomeCurso);
        System.out.println("Professor : "+professor.getNome());
        System.out.println("=============================");
        //imprimir lista de alunos
        for (Aluno aluno : alunosList) {
            System.out.println(aluno.getNome()+" - Nota: "+aluno.getNota());
        }
        System.out.println("=============================");


    }

}


