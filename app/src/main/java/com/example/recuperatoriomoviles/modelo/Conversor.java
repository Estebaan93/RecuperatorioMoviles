package com.example.recuperatoriomoviles.modelo;

public class Conversor {
  private static final double EURO_DOLAR= 1.07;

  public static double euroADolar(double euro){
    return euro * EURO_DOLAR;
  }

  public static double dolarAEuro(double dolar){
    return dolar/EURO_DOLAR;
  }


}
