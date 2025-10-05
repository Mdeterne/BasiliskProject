package com.mateo.projectBasilisk;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class BasiliskApplication extends Application{

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		try {

			Parent root = FXMLLoader.load(getClass().getResource("/scene.fxml"));
			Scene scene = new Scene(root);
			primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/icons/basilisk.png")));
			primaryStage.setScene(scene);
			primaryStage.setTitle("Basilisk");
			primaryStage.show();

		} catch (Exception e) {
			e.printStackTrace();
		}
    }

    public static void main(String[] args) {
        launch(args);
    }
}
