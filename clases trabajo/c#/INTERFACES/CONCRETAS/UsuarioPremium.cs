using Streaming.Abstractas;
using Streaming.Interfaces;
namespace Streaming.Concretas {
    public class UsuarioPremium : UsuarioBase, IRecomendable {
        public string PagoId { get; set; }
        public UsuarioPremium() : base() {}
        public UsuarioPremium(string userId,string nombre,string plan,string pagoId) : base(userId,nombre,plan) { PagoId = pagoId; }
        public override void Login() => System.Console.WriteLine($"Usuario premium {Nombre} logged in.");
        public override void Logout() => System.Console.WriteLine($"Usuario premium {Nombre} logged out.");
        public string Recomendar() => $"Recomendación para {Nombre}";
    }
}
