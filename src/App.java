import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        int opcion = 0;
        ArrayList<Disco> discos = new ArrayList<Disco>();
        discos.add(new Disco("GASA41", "Wim Mertens", "Maximazing the Audience", "Instrumental", 50));
        discos.add(new Disco("ROCK01", "Queen", "A Night at the Opera", "Rock", 43));
        discos.add(new Disco("POP22", "Michael Jackson", "Thriller", "Pop", 42));
        discos.add(new Disco("JAZZ15", "Miles Davis", "Kind of Blue", "Jazz", 46));
        do {
            System.out.print("""
                    COLECCIÓN DE DISCOS
                    ===================
                    1. Listado
                    2. Nuevo disco
                    3. Modificar
                    4. Borrar
                    5. Salir
                    Introduzca un opción:  """);
            opcion = Integer.parseInt(System.console().readLine());

            switch (opcion) {
                case 1:
                    System.out.print("""
                            LISTADO
                            =======
                            """);
                    for (Disco d : discos) {
                        System.out.println("------------------------------------------");
                        System.out.println(d.toString());
                        System.out.println("------------------------------------------");
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("Introduzca los datos del disco.");
                    String codigo = System.console().readLine("Código: ");
                    String autor = System.console().readLine("Autor: ");
                    String titulo = System.console().readLine("Título: ");
                    String genero = System.console().readLine("Género: ");
                    int duracion = Integer.parseInt(System.console().readLine("Duración:"));
                    discos.add(new Disco(codigo, autor, titulo, genero, duracion));
                    break;
                case 3:
                    String codigoElegido = System.console()
                            .readLine("Por favor introduza el código del disco que quiere modificar: ");
                    for (Disco d : discos) {
                        if (d.getCodigo().equals(codigoElegido)) {
                            System.out.println("Introduzca los datos del disco.");
                            d.setCodigo(System.console().readLine("Código: "));
                            d.setAutor(System.console().readLine("Autor: "));
                            d.setTitulo(System.console().readLine("Título: "));
                            d.setGenero(System.console().readLine("Género: "));
                            d.setDuracion(Integer.parseInt(System.console().readLine("Duración: ")));
                            System.out.printf("""
                                    ------------------------------------------
                                    Nuevo código: %s
                                    Nuevo autor: %s
                                    Nuevo título: %s
                                    Nuevo género: %s
                                    Nueva duración: %d
                                    ------------------------------------------
                                    """, d.getCodigo(), d.getAutor(), d.getTitulo(), d.getGenero(), d.getDuracion());
                        }
                    }
                    break;
                case 4:
                    codigoElegido = System.console()
                            .readLine("Por favor introduza el código del disco que quiere borrar: ");
                    for (int i=0; i<discos.size();i++) {
                        if (discos.get(i).getCodigo().equals(codigoElegido)) {
                            discos.remove(i);
                        }
                    }
                    break;
                case 5:
                    break;
                default:
                    break;
            }
        } while (opcion != 5);
    }
}
