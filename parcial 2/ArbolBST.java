public class ArbolBST {

    // Atributo raíz
    private NodoAnimal raiz;

    // Método público para insertar
    public void insertar(int codigo, String raza, double peso, int edad) {
        raiz = insertarRec(raiz, codigo, raza, peso, edad);
    }

    // Método recursivo de inserción
    private NodoAnimal insertarRec(NodoAnimal actual, int codigo,
                                   String raza, double peso, int edad) {

        // Si el nodo está vacío
        if (actual == null) {
            return new NodoAnimal(codigo, raza, peso, edad);
        }

        // Insertar a la izquierda
        if (codigo < actual.getCodigoChapeta()) {

            actual.setIzquierdo(
                insertarRec(actual.getIzquierdo(), codigo, raza, peso, edad)
            );

        }

        // Insertar a la derecha
        else if (codigo > actual.getCodigoChapeta()) {

            actual.setDerecho(
                insertarRec(actual.getDerecho(), codigo, raza, peso, edad)
            );
        }

        return actual;
    }
 // =========================
 // MÉTODO BUSCAR
 // =========================

 public NodoAnimal buscar(int codigo) {
     return buscarRec(raiz, codigo);
 }

 private NodoAnimal buscarRec(NodoAnimal actual, int codigo) {

     if (actual == null || actual.getCodigoChapeta() == codigo) {
         return actual;
     }

     if (codigo < actual.getCodigoChapeta()) {
         return buscarRec(actual.getIzquierdo(), codigo);
     }

     return buscarRec(actual.getDerecho(), codigo);
 }

 // =========================
 // MÉTODO MODIFICAR
 // =========================

 public boolean modificar(int codigo,
                          double nuevoPeso,
                          int nuevaEdad) {

     NodoAnimal animal = buscar(codigo);

     if (animal != null) {

         animal.setPesoKg(nuevoPeso);
         animal.setEdadMeses(nuevaEdad);

         return true;
     }

     return false;
 }
    // Recorrido inorden
    public void recorrerInorden() {
        recorrerInordenRec(raiz);
    }

    // Método recursivo inorden
    private void recorrerInordenRec(NodoAnimal actual) {

        if (actual != null) {

            // Izquierda
            recorrerInordenRec(actual.getIzquierdo());

            // Mostrar datos
            System.out.println("Código: " + actual.getCodigoChapeta());
            System.out.println("Raza: " + actual.getRaza());
            System.out.println("Peso: " + actual.getPesoKg() + " kg");
            System.out.println("Edad: " + actual.getEdadMeses() + " meses");
            System.out.println("------------------------");

            // Derecha
            recorrerInordenRec(actual.getDerecho());
        }
    }
}