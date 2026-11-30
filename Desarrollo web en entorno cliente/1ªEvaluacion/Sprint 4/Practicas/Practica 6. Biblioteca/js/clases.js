// Práctica 6: Biblioteca DAW
// Clase Libro

class Libro {
    // Atributos privados: solo se pueden leer desde dentro de la clase
    #idLibro;
    #titulo;
    #autor;
    #genero;
    #ejemplares;

    constructor(idLibro, titulo, autor, genero, ejemplares) {
        this.#idLibro = idLibro;
        this.#titulo = titulo;
        this.#autor = autor;
        this.#genero = genero;
        this.#ejemplares = ejemplares;
    }

    // ---------- Getters ----------
    getIdLibro() {
        return this.#idLibro;
    }

    getTitulo() {
        return this.#titulo;
    }

    getAutor() {
        return this.#autor;
    }

    getGenero() {
        return this.#genero;
    }

    getEjemplares() {
        return this.#ejemplares;
    }

    // ---------- Métodos ----------

    // true si no quedan ejemplares
    estaAgotado() {
        return this.#ejemplares == 0;
    }

    // Resta un ejemplar (nunca baja de 0)
    prestar() {
        if (this.#ejemplares > 0) {
            this.#ejemplares--;
        }
    }

    // Suma un ejemplar
    devolver() {
        this.#ejemplares++;
    }

    // Objeto normal con los nombres del servidor, para JSON.stringify
    // (JSON.stringify de un Libro daría "{}" porque los atributos son privados)
    aObjeto() {
        return {
            idLibro: this.#idLibro,
            titulo: this.#titulo,
            autor: this.#autor,
            genero: this.#genero,
            ejemplares: this.#ejemplares
        };
    }
}
