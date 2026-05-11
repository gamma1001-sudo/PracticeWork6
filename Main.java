public class Main {

    public static void main(String[] args) {

        MovableRectangle rect =
                new MovableRectangle(
                        0, 0,
                        10, 10,
                        2, 2
                );

        System.out.println(rect);

        System.out.println(
                "Speed test: "
                        + rect.speedTest()
        );

        rect.moveRight();
        rect.moveUp();

        System.out.println(rect);
    }
}