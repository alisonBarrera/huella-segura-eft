package cl.huellasegura.util;

import java.time.LocalDate;

public class ValidadorAnimal {
    public static void validar(String nombre, String edadTexto, LocalDate fechaIngreso,
                               String estadoSalud, String estadoAdopcion, String especie,
                               String tamanoPerro) {
        if (nombre == null || nombre.trim().length() < 2) {
            throw new IllegalArgumentException("El nombre es obligatorio y debe tener al menos 2 caracteres.");
        }
        int edad;
        try {
            edad = Integer.parseInt(edadTexto.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new IllegalArgumentException("La edad en meses debe ser un nÃºmero entero vÃ¡lido.");
        }
        if (edad < 0 || edad >= 300) {
            throw new IllegalArgumentException("La edad debe ser mayor o igual a 0 y menor a 300 meses.");
        }
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("La fecha de ingreso es obligatoria.");
        }
        if (fechaIngreso.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser posterior a la fecha actual.");
        }
        if (estadoSalud == null || estadoAdopcion == null || especie == null) {
            throw new IllegalArgumentException("Debe seleccionar especie, estado de salud y estado de adopciÃ³n.");
        }
        if ("En Tratamiento".equalsIgnoreCase(estadoSalud) &&
                ("Disponible".equalsIgnoreCase(estadoAdopcion) || "Adoptado".equalsIgnoreCase(estadoAdopcion))) {
            throw new IllegalArgumentException(
                    "Regla de negocio: Una mascota 'En Tratamiento' no puede marcarse como 'Disponible' ni 'Adoptado'.");
        }
        if ("PERRO".equalsIgnoreCase(especie) && (tamanoPerro == null || tamanoPerro.isBlank())) {
            throw new IllegalArgumentException("Debe seleccionar el tamaÃ±o del perro.");
        }
    }
}
