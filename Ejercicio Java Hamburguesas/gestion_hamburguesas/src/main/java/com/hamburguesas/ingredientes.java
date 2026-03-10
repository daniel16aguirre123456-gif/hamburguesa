package com.hamburguesas;

public class ingredientes {

  // 1) ATRIBUTOS (encapsulados -> private)
  private String pan;
  private String carne;
  private String tomate;
  private String lechuga;
  private String queso;
  private String cebolla;
  private String doblecarne;
  private String contodaslassalsas;


  // 2) CONSTRUCTOR VACÍO (opcional pero útil)
  public ingredientes() {}

  // 3) CONSTRUCTOR COMPLETO (para crear objetos con datos)
  public ingredientes(String documento, String nombre, String correo, int edad) {
    this.pan = pan;
    this.carne = carne;
    this.tomate = tomate;
    this.lechuga = lechuga;
    this.queso = queso;
    this.cebolla = cebolla;
    this.doblecarne = doblecarne;
    this.contodaslassalsas = contodaslassalsas;
  }

  // 4) GETTERS (leer datos)
  public String pan() { return pan; }
  public String carne() { return carne; }
  public String tomate() { return tomate; }
  public String lechuga() { return lechuga; }
  public String queso() { return queso; }
  public String cebolla() { return cebolla; }
  public String doblecarne() { return doblecarne}
  public String contodaslassalsas() {return contodaslassalsas}

  // 5) SETTERS (modificar datos) + validaciones
  public void setpan(String pan) {
    this.pan = pan;
  }

  public void setcarne(String carne) {
    this.carne = carne;
  }

   public void settomate(String tomate) {
    this.tomate = tomate;
  }

   public void setlechuga(String lechuga) {
    this.lechuga = lechuga;
  }
   public void setqueso(String queso) {
    this.queso = queso;
   }
   public void setcebolla(String cebolla) {
    this.cebolla = cebolla;
   }
   public void setdoblecarne(String doblecarne){
    this.doblecarne = doblecarne;
   }
   public void setcontodaslassalsas(String contodaslassalsas) {
    this.contodaslassalsas = contodaslassalsas;
   }
}

  // 6) MÉTODO DE COMPORTAMIENTO (lo que el objeto "hace")
  public String presentarse() {
    return "ingredientes{" +
        "pan='" + pan + '\'' +
        ", carne='" + carne + '\'' +
        ", tomate='" + tomate + '\'' +
        ", lechuga=" + lechuga +
        ", queso=" + queso +
        ", cebolla=" + cebolla +
         ", doblecarne=" + doblecarne +
          ", contodaslassalsas=" + contodaslassalsas +
        '}';
  }
