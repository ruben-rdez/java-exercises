package todocode;

class Boxx {
    int width, height, depth;

    // Constructor 1: sin parámetros
    Boxx() {
        this(1); // llama al Constructor 2
        System.out.println("Box created with default size");
    }

    // Constructor 2: un parámetro (cubo)
    Boxx(int size) {
        this(size, size, size); // llama al Constructor 3
        System.out.println("Box created as cube of size " + size);
    }

    // Constructor 3: tres parámetros
    Boxx(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        System.out.println("Box created with dimensions: " + width + "x" + height + "x" + depth);
    }
}

