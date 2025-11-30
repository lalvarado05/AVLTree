public class AVL {

    //Atributos.
    private NodoAVL raiz;

    //Métodos.
    //Constructor.
    public AVL() {
        raiz = null;
    }

    // Getter para la raíz (permite accesos desde la clase de menú)
    public NodoAVL getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public NodoAVL buscar(int llaveBuscar) {
        if (estaVacio()) {
            System.out.println("El árbol está vacío.\n");
            return null;
        }
        NodoAVL nodoTemp = raiz;
        while (nodoTemp.getLlave() != llaveBuscar) {
            if (llaveBuscar < nodoTemp.getLlave()) {
                nodoTemp = nodoTemp.getHijoIzquierdo();
            } else {
                nodoTemp = nodoTemp.getHijoDerecho();
            }
            if (nodoTemp == null) {
                System.out.println("El nodo buscado no está en el árbol.\n");
                return null;
            }
        }
        return nodoTemp;
    }

    //public void insertar(int raizEliminar) { ... }

    public void insertar(int llave) {
        raiz = insertarRec(raiz, llave);
    }

    //Inserción recursiva
    private NodoAVL insertarRec(NodoAVL nodo, int llave) {
        if (nodo == null) {
            return new NodoAVL(llave);
        }
        if (llave < nodo.getLlave()) {
            nodo.setHijoIzquierdo(insertarRec(nodo.getHijoIzquierdo(), llave));
        } else if (llave > nodo.getLlave()) {
            nodo.setHijoDerecho(insertarRec(nodo.getHijoDerecho(), llave));
        } else {
            // Llave duplicada: no insertamos
            return nodo;
        }

        // Actualizar altura
        nodo.actualizarAltura();

        // Re-balancear
        int balance = nodo.balancear();

        // Left Left
        if (balance > 1 && llave < nodo.getHijoIzquierdo().getLlave()) {
            return nodo.rotarDerecha(nodo);
        }

        // Right Right
        if (balance < -1 && llave > nodo.getHijoDerecho().getLlave()) {
            return nodo.rotarIzquierda(nodo);
        }

        // Left Right
        if (balance > 1 && llave > nodo.getHijoIzquierdo().getLlave()) {
            nodo.setHijoIzquierdo(nodo.getHijoIzquierdo().rotarIzquierda(nodo.getHijoIzquierdo()));
            return nodo.rotarDerecha(nodo);
        }

        // Right Left
        if (balance < -1 && llave < nodo.getHijoDerecho().getLlave()) {
            nodo.setHijoDerecho(nodo.getHijoDerecho().rotarDerecha(nodo.getHijoDerecho()));
            return nodo.rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void enOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            enOrden(raizTemp.getHijoIzquierdo());
            System.out.print(raizTemp.getLlave() + " ");
            enOrden(raizTemp.getHijoDerecho());
        }
    }

    public void preOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            System.out.print(raizTemp.getLlave() + " ");
            preOrden(raizTemp.getHijoIzquierdo());
            preOrden(raizTemp.getHijoDerecho());
        }
    }

    public void postOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            postOrden(raizTemp.getHijoIzquierdo());
            postOrden(raizTemp.getHijoDerecho());
            System.out.print(raizTemp.getLlave() + " ");
        }
    }

    private NodoAVL getSucesor(NodoAVL nodoBorrar) {
        NodoAVL padreSucesor = nodoBorrar;
        NodoAVL sucesor = nodoBorrar;
        NodoAVL nodoActual = nodoBorrar.getHijoDerecho();
        while (nodoActual != null) {
            padreSucesor = sucesor;
            sucesor = nodoActual;
            nodoActual = nodoActual.getHijoIzquierdo();
        }
        if (sucesor != nodoBorrar.getHijoDerecho()) {
            padreSucesor.setHijoIzquierdo(sucesor.getHijoDerecho());
            sucesor.setHijoDerecho(nodoBorrar.getHijoDerecho());
        }
        return sucesor;
    }

    public NodoAVL eliminar(int raizEliminar) {
        NodoAVL nodoBorrado = buscar(raizEliminar);
        if (nodoBorrado == null) {
            return null;
        }
        raiz = eliminarRec(raiz, raizEliminar);
        return nodoBorrado;
    }

    private NodoAVL eliminarRec(NodoAVL nodo, int llave) {
        if (nodo == null) {
            return nodo;
        }

        if (llave < nodo.getLlave()) {
            nodo.setHijoIzquierdo(eliminarRec(nodo.getHijoIzquierdo(), llave));
        } else if (llave > nodo.getLlave()) {
            nodo.setHijoDerecho(eliminarRec(nodo.getHijoDerecho(), llave));
        } else {
            // Nodo encontrado
            if (nodo.getHijoIzquierdo() == null || nodo.getHijoDerecho() == null) {
                NodoAVL temp = (nodo.getHijoIzquierdo() != null) ? nodo.getHijoIzquierdo() : nodo.getHijoDerecho();

                if (temp == null) {
                    // Sin hijos
                    nodo = null;
                } else {
                    // Un hijo
                    nodo = temp;
                }
            } else {
                // Dos hijos: obtener sucesor (menor en subárbol derecho)
                NodoAVL sucesor = getSucesor(nodo);
                // Reemplazar nodo por sucesor
                sucesor.setHijoIzquierdo(nodo.getHijoIzquierdo());
                nodo = sucesor;
            }
        }

        // Si el árbol quedó vacío
        if (nodo == null) {
            return nodo;
        }

        // Actualizar altura
        nodo.actualizarAltura();

        // Re-balanceo
        int balance = nodo.balancear();

        // Left Left
        if (balance > 1 && nodo.getHijoIzquierdo() != null && nodo.getHijoIzquierdo().balancear() >= 0) {
            return nodo.rotarDerecha(nodo);
        }

        // Left Right
        if (balance > 1 && nodo.getHijoIzquierdo() != null && nodo.getHijoIzquierdo().balancear() < 0) {
            nodo.setHijoIzquierdo(nodo.getHijoIzquierdo().rotarIzquierda(nodo.getHijoIzquierdo()));
            return nodo.rotarDerecha(nodo);
        }

        // Right Right
        if (balance < -1 && nodo.getHijoDerecho() != null && nodo.getHijoDerecho().balancear() <= 0) {
            return nodo.rotarIzquierda(nodo);
        }

        // Right Left
        if (balance < -1 && nodo.getHijoDerecho() != null && nodo.getHijoDerecho().balancear() > 0) {
            nodo.setHijoDerecho(nodo.getHijoDerecho().rotarDerecha(nodo.getHijoDerecho()));
            return nodo.rotarIzquierda(nodo);
        }

        return nodo;
    }
}