public record TrabajoImpresion(String nombreArchivo, String autor) {
    public TrabajoImpresion {
        if (nombreArchivo == null || nombreArchivo.isBlank() || autor == null || autor.isBlank())
            throw new IllegalArgumentException("El documento y el autor son obligatorios");
    }
}
