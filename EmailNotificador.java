public class EmailNotificador implements Notificador {
    @Override
    public void notificar(Cliente cliente, String mensagem) {
        // Lógica para enviar email
        System.out.println("Enviando email para " + cliente.getEmail() + ": " + mensagem);
    }

}
