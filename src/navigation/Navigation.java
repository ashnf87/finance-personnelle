package navigation;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class Navigation {

    @FXML
    private StackPane rootPane;

    private static StackPane contentPane;

    @FXML
    public void initialize() {
        contentPane = rootPane;
    }

    public static void go(String path) {
        try {
            System.out.println("👉 Tentative chargement : " + path);

            var url = Navigation.class.getResource(path);

            if (url == null) {
                System.out.println("❌ FXML INTROUVABLE : " + path);
                System.out.println("Classpath : " + Navigation.class.getResource("/"));
                return;
            } else {
                System.out.println("✅ FXML TROUVÉ : " + url);
            }

            FXMLLoader loader = new FXMLLoader(url);
            Node view = loader.load();
            contentPane.getChildren().setAll(view);

        } catch (Exception e) {
            System.out.println("❌ ERREUR NAVIGATION : " + path);
            e.printStackTrace();
        }
    }


}
