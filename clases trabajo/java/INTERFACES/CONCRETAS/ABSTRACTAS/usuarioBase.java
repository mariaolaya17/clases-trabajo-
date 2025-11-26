package java.INTERFACES.CONCRETAS.ABSTRACTAS;

public abstract class usuarioBase {
    protected String userId;
    protected String nombre;
    protected String plan;

    public usuarioBase() {}
    public usuarioBase(String userId, String nombre, String plan) { this.userId = userId; this.nombre = nombre; this.plan = plan; }

    public String getUserId() { return userId; } public void setUserId(String userId) { this.userId = userId; }
    public String getNombre() { return nombre; } public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPlan() { return plan; } public void setPlan(String plan) { this.plan = plan; }

    public abstract void login();
    public abstract void logout();

    public void finalizar() { System.out.println("Usuario '"+nombre+"' session closed."); }
}
