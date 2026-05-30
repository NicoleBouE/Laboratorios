public class MainComposite {
    public static void main(String[] args) {
        // 1. Crear el directorio raíz
        Carpeta raiz = new Carpeta("Raiz_Principal");

        // 2. Crear algunos archivos sueltos
        Archivo archivo1 = new Archivo("documento.pdf");
        Archivo archivo2 = new Archivo("imagen.png");

        // 3. Crear una subcarpeta y ponerle archivos dentro
        Carpeta subcarpeta = new Carpeta("Mis_Proyectos");
        Archivo archivo3 = new Archivo("codigo.java");
        Archivo archivo4 = new Archivo("notas.txt");

        subcarpeta.agregar(archivo3);
        subcarpeta.agregar(archivo4);

        // 4. Crear otra subcarpeta anidada dentro de "Mis_Proyectos"
        Carpeta subcarpetaAnidada = new Carpeta("Librerias");
        Archivo archivo5 = new Archivo("lib.jar");
        subcarpetaAnidada.agregar(archivo5);

        subcarpeta.agregar(subcarpetaAnidada); // Agregamos carpeta dentro de carpeta

        // 5. Unir todo
        raiz.agregar(archivo1);
        raiz.agregar(archivo2);
        raiz.agregar(subcarpeta);

        // 6. Correrlo
        System.out.println("Estructura del sistema de archivos simulado:");
        raiz.mostrar("");

        System.out.println("\nCalculando tamaño total (archivos y carpetas)...");

        int totalElementos = raiz.obtenerTamano();
        System.out.println("El tamaño total es: " + totalElementos + " elementos.");
    }
}