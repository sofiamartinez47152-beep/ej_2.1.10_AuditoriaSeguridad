import java.util.ArrayList;
import java.util.List;

public class AuditoriaSeguridad {
    //Atributo estático privado que almacena la única instancia
    private static AuditoriaSeguridad instanciaUnica;
    //Estructura: lista para guardar los eventos cronológicamente
    private List<String> registroEventos;
    //Constructor privado para evitar que usen 'new AuditoriaSeguridad()' afuera
    private AuditoriaSeguridad(){
        this.registroEventos = new ArrayList<>();
        System.out.println("\nSistema de Auditoria de Seguridad inicializado.");
    }
    //Metodo estático de acceso público
    public static AuditoriaSeguridad getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new AuditoriaSeguridad();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para registrar un evento de auditoría de forma cronológica
    public void registrarAccion(String operador, String accionCritica) {
        String evento = "Operador: " +operador+ " | Acción: " +accionCritica;
        registroEventos.add(evento);
        System.out.println("[AUDITORÍA] Evento registrado con éxito.");
    }

    //Metodo para consultar la cantidad total de registros almacenados
    public int obtenerCantidadRegistros() {
        return registroEventos.size();
    }

    //Metodo para mostrar la traza completa de eventos de seguridad
    public void mostrarTrazaCompleta() {
        System.out.println("\nTRAZA COMPLETA DE AUDITORÍA");
        if(registroEventos.isEmpty()) {
            System.out.println("No hay eventos registrados todavía.");
        }else{
            for(int i = 0; i < registroEventos.size(); i++){
                System.out.println((i + 1) + ". " + registroEventos.get(i));
            }
        }
    }
}

