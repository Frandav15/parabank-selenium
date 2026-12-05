package pe.edu.cibertec.parabank.models;

public record Beneficiario(
        String nombre,
        String direccion,
        String ciudad,
        String estado,
        String codigoPostal,
        String telefono,
        String cuenta,
        String verificarCuenta,
        String monto
) {

    public Beneficiario {
        nombre = normalizar(nombre);
        direccion = normalizar(direccion);
        ciudad = normalizar(ciudad);
        estado = normalizar(estado);
        codigoPostal = normalizar(codigoPostal);
        telefono = normalizar(telefono);
        cuenta = normalizar(cuenta);
        verificarCuenta = normalizar(verificarCuenta);
        monto = normalizar(monto);
    }

    private static String normalizar(String valor) {
        return valor == null ? "" : valor;
    }
}