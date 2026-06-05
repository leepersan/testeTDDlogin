public class SistemaLogin {

    public Boolean autenticar(String utilizador, String senha) {
        if (utilizador == null || senha == null) {
            return false;
        }
        return utilizador.equals("admin") && senha.equals("1234");
    }
}
