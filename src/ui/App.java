package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import model.Graph;
import model.Vertex;

public class App extends Application {
    private final Graph graph = new Graph();
    private final GraphLayout layout = new GraphLayout();

    @Override
    public void start(Stage stage) {
        Pane canvas = new Pane();
        // меню


        canvas.setOnMouseClicked(e -> {
            Vertex v = graph.addVertex();
            layout.set(v.getId(), e.getX(), e.getY());
            canvas.getChildren().add(new Circle(e.getX(), e.getY(), 15));
        });

        stage.setScene(new Scene(canvas, 800, 600));
        stage.setTitle("Graph Visualizer");
        MenuItem clear = new MenuItem("Очистить");
        clear.setOnAction(e -> {
            graph.clear();
            layout.clear();
            canvas.getChildren().clear();
        });

        Menu fileMenu = new Menu("Файл");
        fileMenu.getItems().add(clear);
        MenuBar menuBar = new MenuBar(fileMenu);

// панель кнопок
        Button kruskal = new Button("Краскал");
        Button prim = new Button("Прим");
        ToolBar toolBar = new ToolBar(kruskal, prim);

        BorderPane root = new BorderPane();
        root.setTop(new VBox(menuBar, toolBar));
        root.setCenter(canvas);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
