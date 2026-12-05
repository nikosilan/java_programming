package view;

import controller.PetController;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class PetView extends Application {
    private static final int CANVAS_WIDTH = 600;
    private static final int CANVAS_HEIGHT = 400;

    private PetController controller;
    private GraphicsContext gc;
    private Image petImage;

    @Override
    public void init() {
        controller = new PetController(CANVAS_WIDTH, CANVAS_HEIGHT);
    }

    @Override
    public void start(Stage stage) {
        petImage = new Image(getClass().getResourceAsStream("/pet.png"));

        Canvas canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        gc = canvas.getGraphicsContext2D();

        canvas.setOnMouseMoved(event -> controller.setTarget(event.getX(), event.getY()));
        canvas.setOnMouseDragged(event -> controller.setTarget(event.getX(), event.getY()));
        canvas.setOnMouseExited(event -> controller.clearTarget());

        StackPane root = new StackPane(canvas);
        stage.setTitle("Virtual Pet");
        stage.setScene(new Scene(root, CANVAS_WIDTH, CANVAS_HEIGHT));
        stage.setResizable(false);
        stage.show();

        draw();

        new AnimationTimer() {
            private long last = 0;

            @Override
            public void handle(long now) {
                if (last != 0) {
                    controller.update((now - last) / 1_000_000_000.0);
                }
                last = now;
                draw();
            }
        }.start();
    }

    private void draw() {
        gc.setFill(Color.web("#dff3d9"));
        gc.fillRect(0, 0, CANVAS_WIDTH, CANVAS_HEIGHT);

        double x = controller.getPetX() - petImage.getWidth() / 2;
        double y = controller.getPetY() - petImage.getHeight() / 2;
        gc.drawImage(petImage, x, y);
    }
}
