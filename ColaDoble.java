import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Usamos una cola doble usando lista doblemente enlazada.
 * @author kenne
 * @param <Item> es el tipo de dato
 */
public class ColaDoble<Item> implements Iterable<Item> {
    private Nodo inicio;
    private Nodo fin;
    private int tamanio = 0;
/**
 *  Nodo de la lista doblemente enlazada.
 */
    private class Nodo {
        private Item item;
        private Nodo siguiente, anterior;
        /**
         * Construye el nuevo nodo con el dato enviado.
         * @param dato es el elemento a almacenar
         */
        Nodo(Item dato) {
            setItem(dato);
        }
        /**
         * @return the siguiente
         */
        public Nodo getSiguiente() {
            return siguiente;
        }
        /**
         * @param elSiguiente the siguiente to set
         */
        public void setSiguiente(Nodo elSiguiente) {
            this.siguiente = elSiguiente;
        }
        /**
         * @return the anterior
         */
        public Nodo getAnterior() {
            return anterior;
        }
        /**
         * @param elAnterior the anterior to set
         */
        public void setAnterior(Nodo elAnterior) {
            this.anterior = elAnterior;
        }
        /**
         * @return the item
         */
        public Item getItem() {
            return item;
        }
        /**
         * @param elItem the item to set
         */
        public void setItem(Item elItem) {
            this.item = elItem;
        }
    }
    /**
     * Construye una cola vacia.
     */
    public ColaDoble() {
        inicio = null;
        fin = null;
    }
    /**
     * Verifica si la cola se encuentra vacia.
     * @return true si la cola esta vacia
     */
    public boolean estaVacia() { //¿Esta vacia la cola?
        return tamanio == 0;
    }
    /**
     * Regresa el numero de elementos de la cola.
     * @return el numero de elementos de la cola
     */
    public int tamanyo() { //¿Cuántos elemento hay?
        return tamanio;
    }
    /**
     * Inserta el dato al inicio de la cola.
     * @param item elemento a insertar
     * @throws NullPointerException si el
     * elemento tiene valor de nulo
     */
    public void insertaInicio(Item item) { //Encolar un dato generico
        if (item == null) {
            throw new NullPointerException("No se puede insertar nulo");
        }
        Nodo nuevoNodo;
        nuevoNodo = new Nodo(item);

         if (estaVacia()) {
            inicio = nuevoNodo;
            fin = nuevoNodo;
        } else {
             nuevoNodo.setSiguiente(inicio);
             inicio.setAnterior(nuevoNodo);
                inicio = nuevoNodo;
            }
        tamanio++;
    }
    /**
     * Inserta el dato al final de la cola.
     * @param item elemento a insertar
     * @throws NullPointerException si el
     * elemento tiene valor de nulo
     */
    public void insertaFinal(Item item) { //Encolar un dato generico
        if (item == null) {
            throw new NullPointerException("No se puede insertar nulo");
        }
        Nodo nuevoNodo;
        nuevoNodo = new Nodo(item);
        if (estaVacia()) {
            inicio = nuevoNodo;
            fin = nuevoNodo;
        } else {
            nuevoNodo.setAnterior(fin);
            fin.setSiguiente(nuevoNodo);
                fin = nuevoNodo;
            }
        tamanio++;
    }
    /**
     * Elimina y regresa el elemento del inicio de la cola.
     * @return elemento que se elimina del inicio
     * @throws NoSuchElementException si ya no
     * hay elementos en la cola
     */
    public Item suprimeInicio() { //Desencolar un dato generico
        if (estaVacia()) {
          throw new NoSuchElementException("Cola vacia");
        }
        Item nuevoItem = inicio.getItem();
        if (tamanio == 1) {
            inicio = null;
            fin = null;
        } else {
            inicio = inicio.getSiguiente();
            inicio.setAnterior(null);
        }
        tamanio--;
        return nuevoItem;
    }
    /**
     * Elimina y regresa el elemento del final de la cola.
     * @return elemento que se elimina del final
     * @throws NoSuchElementException si ya no
     * hay elementos en la cola
     */
    public Item suprimeFinal() { //Desencolar un dato generico
         if (estaVacia()) {
          throw new NoSuchElementException("Cola vacia");
        }
        Item nuevoItem = fin.getItem();
        if (tamanio == 1) {
            inicio = null;
            fin = null;
        } else {
        fin = fin.getAnterior();
        fin.setSiguiente(null);
        }
        tamanio--;
        return nuevoItem;
    }
    /**
     * Regersa un iterador independiente sobre los
     * elementos de la cola desde el frente al final.
     * @return un iterador en orden de frente al final
     */
    public Iterator<Item> iterator() {
        return new IteradorColaDoble();
    }
    /**
     * Iterador para la cola doble.
     */
    private class IteradorColaDoble implements Iterator<Item> {
        private Nodo actual = inicio;
        /**
         * Verifica si hay elementos por iterar.
         * @return true si hya mas elementos
         */
        public boolean hasNext() {
                return actual != null;
        }
        /**
         * Retorna el siguiente elemento de la iteracion.
         * @return el siguiente elemento
         * @throws NoSuchElementException di no hay elementos
         */
        public Item next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Cola vacia");
            }
            Item aux = actual.getItem();
            actual = actual.getSiguiente();
            return aux;
        }
    }
}
