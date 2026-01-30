package com.proteccion;
import javax.swing.JOptionPane;



public class App 
{
    public static void main(String[] args) {
        double notas[] = new double[3];
        

        
        //pedir notas
        for (int i = 0; i < 3; i++) {

            boolean notaValida = false;
            double nota;

            while (!notaValida) {
                String entrada= JOptionPane.showInputDialog("Ingrese la nota " + (i + 1));  
                
                try {
                nota = Double.parseDouble(entrada);
                if (nota >= 0 && nota <= 5) {
                    notas[i] = nota;
                    notaValida = true;
                } else {
                    JOptionPane.showMessageDialog(null,"La nota debe estar entre 0 y 5. Por favor ingrese una nota valida");
                }
                } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un dato numérico.");
                }
                
            }
        }


        //calcular promedio

        double sumaNotas = 0, promedio;
        String categoriaPromedio;

        for(double nota : notas){
            sumaNotas+=nota;
        }
        promedio = sumaNotas/3;

        if(promedio>=4.5){
            categoriaPromedio="Sobresaliente"; 
        }else if(3.5 <= promedio && promedio <=4.4){
            categoriaPromedio="Bueno"; 
        }else if(3 <= promedio && promedio <=3.4){
            categoriaPromedio="Regular"; 
        }else{
            categoriaPromedio="Deficiente"; 
        }

        //identificar nota mas alta y nota mas baja
        double notaMasAlta = 0, notaMasBaja=5;

        for(double nota : notas){
            if(nota > notaMasAlta){
                notaMasAlta=nota;
            }else if(nota < notaMasBaja){
                notaMasBaja=nota;
            }
        }

        //identificar tendencia
        String tendencia;
                
        if(notas[0]>= notas[1] && notas[1]>=notas[2]){
            tendencia="Empeorando";
        }else if(notas[0]<= notas[1] && notas[1]<=notas[2]){
            tendencia="Mejorando";
        }else{
            tendencia="Inestable";
        }

        //Mostrar datos
        String mensaje = "Resultados:\n";
        for (int i = 0; i < 3; i++) {
            mensaje += "Nota asignatura " + (i + 1) + ": " + notas[i] + "\n";
        }

        mensaje += "\nPromedio: " + promedio + " (" + categoriaPromedio + ")";
        mensaje += "\nTendencia: " + tendencia;

        JOptionPane.showMessageDialog(null, mensaje, "Reporte de Calificaciones", JOptionPane.INFORMATION_MESSAGE);

           
    }}