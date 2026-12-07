package bookexamples.chapter14;

class BoundedWildcard_TwoD {
    int x, y;

    BoundedWildcard_TwoD(int a, int b) {
        x = a;
        y = b;
    }
}

class BoundedWildcard_ThreeD extends BoundedWildcard_TwoD {
    int z;

    BoundedWildcard_ThreeD(int a, int b, int c) {
        super(a, b);
        z = c;
    }
}

class BoundedWildcard_FourD extends BoundedWildcard_ThreeD {
    int t;

    BoundedWildcard_FourD(int a, int b, int c, int d) {
        super(a, b, c);
        t = d;
    }
}

class BoundedWildcard_Coords<T extends BoundedWildcard_TwoD> {
    T[] coords;

    BoundedWildcard_Coords(T[] o) {
        coords = o;
    }
}

class BoundedWildcard {
    static void showXY(BoundedWildcard_Coords<?> c) {
        System.out.println("X Y Coordinates:");
        for (int i = 0; i < c.coords.length; i++)
            System.out.println(c.coords[i].x + " " + c.coords[i].y);
        System.out.println();
    }

    static void showXYZ(BoundedWildcard_Coords<? extends BoundedWildcard_ThreeD> c) {
        System.out.println("X Y Z Coordinates:");
        for (int i = 0; i < c.coords.length; i++)
            System.out.println(c.coords[i].x + " " + c.coords[i].y + " " + c.coords[i].z);
        System.out.println();
    }

    static void showAll(BoundedWildcard_Coords<? extends BoundedWildcard_FourD> c) {
        System.out.println("X Y Z T Coordinates:");
        for (int i = 0; i < c.coords.length; i++)
            System.out.println(c.coords[i].x + " " + c.coords[i].y + " " + c.coords[i].z + " " + c.coords[i].t);
        System.out.println();
    }

    public static void main(String args[]) {
        BoundedWildcard_TwoD td[] = {
            new BoundedWildcard_TwoD(0, 0), new BoundedWildcard_TwoD(7, 9),
            new BoundedWildcard_TwoD(18, 4), new BoundedWildcard_TwoD(-1, -23)
        };
        BoundedWildcard_Coords<BoundedWildcard_TwoD> tdlocs = new BoundedWildcard_Coords<BoundedWildcard_TwoD>(td);

        BoundedWildcard_ThreeD threedd[] = {
            new BoundedWildcard_ThreeD(0, 0, 0), new BoundedWildcard_ThreeD(7, 9, 10),
            new BoundedWildcard_ThreeD(18, 4, 23), new BoundedWildcard_ThreeD(-1, -23, 4)
        };
        BoundedWildcard_Coords<BoundedWildcard_ThreeD> threedlocs = new BoundedWildcard_Coords<BoundedWildcard_ThreeD>(threedd);

        BoundedWildcard_FourD fd[] = {
            new BoundedWildcard_FourD(0, 0, 0, 0), new BoundedWildcard_FourD(7, 9, 10, 11),
            new BoundedWildcard_FourD(18, 4, 23,  24), new BoundedWildcard_FourD(-1, -23, 4, -5)
        };
        BoundedWildcard_Coords<BoundedWildcard_FourD> fourdlocs = new BoundedWildcard_Coords<BoundedWildcard_FourD>(fd);

        showXY(tdlocs);
        showXY(threedlocs);
        showXY(fourdlocs);
        showXYZ(threedlocs);
        showXYZ(fourdlocs);
        showAll(fourdlocs);
    }
}
