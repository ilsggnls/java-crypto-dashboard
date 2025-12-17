

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.List;

public class DashboardApp extends Application {

  private final CoinService coinService = new CoinService();
  private ListView<HBox> coinListView;
  private Label statusLabel;

  @Override
  public void start(Stage stage) {
    // UI Layout Setup
    Label title = new Label("Crypto Dashboard");
    title.setFont(new Font("Arial", 26));
    title.setStyle("-fx-font-weight: bold;");

    coinListView = new ListView<>();
    VBox.setVgrow(coinListView, Priority.ALWAYS);

    Button refreshBtn = new Button("Refresh Prices");
    refreshBtn.setPrefWidth(150);
    refreshBtn.setOnAction(e -> loadData());

    statusLabel = new Label("Status: Ready");
    statusLabel.setTextFill(Color.GRAY);

    VBox root = new VBox(20);
    root.setPadding(new Insets(25));
    root.getChildren().addAll(title, refreshBtn, statusLabel, coinListView);

    Scene scene = new Scene(root, 450, 600);
    stage.setTitle("Java Portfolio Project - Crypto Tracker");
    stage.setScene(scene);
    stage.show();

    loadData();
  }

  private void loadData() {
    statusLabel.setText("Status: Fetching data...");

    coinService.getPrices().thenAccept(coins -> {
      // Updating UI on the FX Application Thread
      Platform.runLater(() -> updateUI(coins));
    }).exceptionally(ex -> {
      Platform.runLater(() -> {
        statusLabel.setText("Error: " + ex.getMessage());
        statusLabel.setTextFill(Color.RED);
      });
      return null;
    });
  }

  private void updateUI(List<CryptoCoin> coins) {
    coinListView.getItems().clear();

    for (CryptoCoin coin : coins) {
      HBox row = new HBox(15);

      Label nameLabel = new Label(coin.name() + " (" + coin.symbol().toUpperCase() + ")");
      nameLabel.setPrefWidth(150);
      nameLabel.setStyle("-fx-font-weight: bold;");

      Label priceLabel = new Label("$" + String.format("%,.2f", coin.current_price()));
      priceLabel.setPrefWidth(100);

      double change = coin.price_change_percentage_24h();
      Label changeLabel = new Label(String.format("%.2f%%", change));
      changeLabel.setTextFill(change >= 0 ? Color.GREEN : Color.RED);

      row.getChildren().addAll(nameLabel, priceLabel, changeLabel);
      coinListView.getItems().add(row);
    }
    statusLabel.setText("Last update: " + java.time.LocalTime.now().toString().substring(0, 8));
    statusLabel.setTextFill(Color.GRAY);
  }

  public static void main(String[] args) {
    launch(args);
  }
}