package org.example.model;

public class Funcionario {
    private String[] funcNomes = new String[10];
    private String[] funcCargos = new String[10];
    private double[] funcSalarios = new double[10];
    private String funcTotal = "0";

    public class validarNome{
        public boolean validar(Funcionario func){
            return func.funcNomes.length < 10;
        }
    }

    public class validarCargo{
        public boolean validar(Funcionario func){
            return func.funcCargos.length < 10;
        }
    }

    public class validarSalario{
        public boolean validar(Funcionario func){
            return func.funcSalarios.length < 10;
        }
    }

    public class validarFuncionariosTotal{
        public boolean validar(Funcionario func){
            return funcTotal.length() < 5;
        }

    }


}
