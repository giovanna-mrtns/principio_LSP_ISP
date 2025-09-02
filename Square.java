public class Square {
    private int side;
    private Rectangle rectangle; // composição

    public Square(int side) {
        this.side = side;
        this.rectangle = new Rectangle(side, side);
    }

    public int getArea() {
        return rectangle.getArea();
    }

    public int getSide() {
        return side;
    }
}
