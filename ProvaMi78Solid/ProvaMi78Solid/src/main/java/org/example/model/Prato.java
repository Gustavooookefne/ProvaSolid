package org.example.model;

public class Prato {
    private String[] pratoNomes = new String[20];
    private double[] pratoPrecos = new double[20];
    private int[] pratoEstoque = new int[20];
    private String pratoTotal = "0";

    public class validarNomePrato{
        public boolean validar(Prato prato){
            return prato.pratoNomes.length < 20;
        }
    }

    public class validarPreco{
        public boolean validar(Prato prato){
            return prato.pratoPrecos.length < 20;
        }
    }

    public class validarEstoque{
        public boolean validar(Prato prato){
            return prato.pratoEstoque.length < 20;
        }
    }

    public class validarTotal{
        public boolean validar(Prato prato){
            return prato.pratoTotal.length() < 10;
        }
    }

}
