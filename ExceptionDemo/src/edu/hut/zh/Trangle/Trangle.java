package edu.hut.zh.Trangle;

public class Trangle {
    private int x;
    private int y;
    private int z;

    public Trangle() {
    }

    public Trangle(int x, int y, int z) {
        if (x <= 0 || y <= 0 || z <= 0) {
            throw new RuntimeException("边长不能为小于等于0的数字");
        } else if (x + y <= z || x + z <= y || y + z <= x) {
            throw new CannotBuildingTrangleException("三边不能构成三角形");
        } else {
            this.x = x;
            this.y = y;
            this.z = z;
        }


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
}
