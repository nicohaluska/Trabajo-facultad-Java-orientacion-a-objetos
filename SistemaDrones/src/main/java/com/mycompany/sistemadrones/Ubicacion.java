package com.mycompany.sistemadrones;

public class Ubicacion {

    int z;
    int y;
    int x;

    public Ubicacion(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public int aumentarX() {
        this.x++;
        return this.x;
    }

    public int aumentarY() {
        this.y++;
        return this.y;
    }

    public int aumentarZ() {
        this.z++;
        return this.z;
    }

    public int disminuirX() {
        this.x--;
        return this.x;
    }

    public int disminuirY() {
        this.y--;
        return this.y;
    }

    public int disminuirZ() {
        this.z--;
        return this.z;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ubicacion ubicacion = (Ubicacion) obj;
        return x == ubicacion.x && y == ubicacion.y && z == ubicacion.z;
    }

    

    @Override
    public String toString() {
        return "Ubicacion{" + "x=" + x + ", y=" + y + ", z=" + z + '}';
    }
}
