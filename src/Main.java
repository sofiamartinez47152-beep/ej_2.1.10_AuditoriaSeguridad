public class Main {
    public static void main(String[] args){
        //Distintos módulos de la aplicación de alta seguridad acceden al auditor único
        AuditoriaSeguridad auditor1 = AuditoriaSeguridad.getInstance();
        auditor1.registrarAccion("Sofia", "Modificación de privilegios de usuario");

        AuditoriaSeguridad auditor2 = AuditoriaSeguridad.getInstance();
        auditor2.registrarAccion("Carlos", "Transferencia bancaria de alto monto");

        //Consultamos la traza completa desde cualquier punto
        auditor2.mostrarTrazaCompleta();

        //Verificamos el total de registros y que se comparta la misma instancia
        System.out.println("Total de eventos auditados: " + auditor1.obtenerCantidadRegistros());
        System.out.println("\n¿Es exactamente la misma instancia?: " + (auditor1 == auditor2));
    }
}
