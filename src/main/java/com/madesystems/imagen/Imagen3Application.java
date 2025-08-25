package com.madesystems.imagen;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Imagen3Application extends Application {

    @Override
    public void start(Stage stage) throws FileNotFoundException {
        //Creating an image
        Image image = new Image(new FileInputStream("D:\\Mis documentos\\Imagen\\Yuyita.jpeg"));
        int width = (int)image.getWidth();
        int height = (int)image.getHeight();

        //Creating a writable image
        WritableImage wImage = new WritableImage(width, height);

        //Reading color from the loaded image
        PixelReader pixelReader = image.getPixelReader();

        //getting the pixel writer
        PixelWriter writer = wImage.getPixelWriter();

        //Reading the color of the image
        for(int y = 0; y < height; y++) {
            for(int x = 0; x < width; x++) {
                //Retrieving the color of the pixel of the loaded image
                Color color = pixelReader.getColor(x, y);

                Color colorOscurecido = Color.color(
                        color.getRed() * 0.30,
                        color.getGreen() * 0.10,
                        color.getBlue() * 0.5
                );

                writer.setColor(x, y, colorOscurecido);
            }
        }
        //Setting the view for the writable image
        ImageView imageView = new ImageView(wImage);

        //Setting the position of the image
        imageView.setX(50);
        imageView.setY(25);


        //setting the fit height and width of the image view
        imageView.setFitHeight(550);
        imageView.setFitWidth(550);

        //Setting the preserve ratio of the image view
        imageView.setPreserveRatio(true);

        //Creating a Group object
        Group root = new Group(imageView);

        //Creating a scene object
        Scene scene = new Scene(root, 700, 600);

        //Setting title to the Stage
        stage.setTitle("Lectura Y Escritura De Píxeles");

        //Adding scene to the stage
        stage.setScene(scene);

        //Displaying the contents of the stage
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}




