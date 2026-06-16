package ar.edu.unpsjb.gimnasio.servicios.integracion.rfid;

// Simula el lector físico para la demo.
// La vista llama setUidSimulado(uid) antes de invocar al controlador,
// manteniendo la firma de tarjetaDetectada() idéntica a la del adaptador real.
public class LectorRFIDMock implements ILectorRFID {

    private String uidSimulado;

    public void setUidSimulado(String uid) {
        this.uidSimulado = uid;
    }

    @Override
    public void iniciar() {
        // Sin hardware real; la vista captura el UID desde un campo de texto.
    }

    @Override
    public String tarjetaDetectada() {
        return uidSimulado;
    }
}
