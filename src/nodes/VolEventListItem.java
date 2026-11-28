package nodes;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class VolEventListItem extends BorderPane {
    public VolEventListItem() {
        super();

        Text header = new Text("Example Event");
        header.setStyle("-fx-font-size: 18px;");
        setLeft(header);

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(
            new Text("08/12/2036"), // Date
            new Text("4/12") // Volunteer Count
        );
        setRight(rightNumbers);
    }   
}
