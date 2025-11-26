package java.INTERFACES.CONCRETAS;

import java.INTERFACES.recomendable;

public class usuarioPremium extends usuarioBase implements recomendable {
    private String pagoId;

    public usuarioPremium() { super(); }
    public usuarioPremium(String userId,String nombre,String plan,String pagoId) { super(); this.pagoId = pagoId; }

    public String getPagoId() { return pagoId; } public void setPagoId(String pagoId) { this.pagoId = pagoId; }

    @Override public void login() { String nombre = null;
    System.out.println("Usuario premium " + nombre + " logged in."); }
    @Override public void logout() { String nombre = null;
    System.out.println("Usuario premium " + nombre + " logged out."); }
    @Override public String recomendar() { String nombre = null;
    return "Recomendación básica para " + nombre; }
}
