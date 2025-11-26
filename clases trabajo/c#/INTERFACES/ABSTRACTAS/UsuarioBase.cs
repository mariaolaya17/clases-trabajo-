namespace Streaming.Abstractas {
    public abstract class UsuarioBase {
        public string UserId { get; set; }
        public string Nombre { get; set; }
        public string Plan { get; set; }
        protected UsuarioBase() {}
        protected UsuarioBase(string userId,string nombre,string plan) { UserId=userId; Nombre=nombre; Plan=plan; }
        public abstract void Login();
        public abstract void Logout();
        public virtual void Finalizar() => System.Console.WriteLine($"Usuario '{Nombre}' session closed.");
    }
}
