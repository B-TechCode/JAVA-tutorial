


// import javafx.application.Application;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.GridPane;
// import javafx.stage.Stage;

// public class HelloFX extends Application {

//     @Override
//     public void start(Stage stage) {

//         TextField num1 = new TextField();
//         TextField num2 = new TextField();
//         TextField result = new TextField();

//         result.setEditable(false);

//         Button add = new Button("Add");
//         Button sub = new Button("Subtract");
//         Button mul = new Button("Multiply");
//         Button div = new Button("Divide");

//         add.setOnAction(e -> calculate(num1, num2, result, "+"));
//         sub.setOnAction(e -> calculate(num1, num2, result, "-"));
//         mul.setOnAction(e -> calculate(num1, num2, result, "*"));
//         div.setOnAction(e -> calculate(num1, num2, result, "/"));

//         GridPane grid = new GridPane();
//         grid.setPadding(new Insets(20));
//         grid.setVgap(10);
//         grid.setHgap(10);

//         grid.add(new Label("Number 1:"), 0, 0);
//         grid.add(num1, 1, 0);

//         grid.add(new Label("Number 2:"), 0, 1);
//         grid.add(num2, 1, 1);

//         grid.add(add, 0, 2);
//         grid.add(sub, 1, 2);
//         grid.add(mul, 0, 3);
//         grid.add(div, 1, 3);

//         grid.add(new Label("Result:"), 0, 4);
//         grid.add(result, 1, 4);

//         Scene scene = new Scene(grid, 300, 300);
//         stage.setTitle("JavaFX Calculator");
//         stage.setScene(scene);
//         stage.show();
//     }

//     private void calculate(TextField n1, TextField n2, TextField res, String op) {
//         try {
//             double a = Double.parseDouble(n1.getText());
//             double b = Double.parseDouble(n2.getText());
//             double r = 0;

//             switch (op) {
//                 case "+" -> r = a + b;
//                 case "-" -> r = a - b;
//                 case "*" -> r = a * b;
//                 case "/" -> r = a / b;
//             }

//             res.setText(String.valueOf(r));
//         } catch (Exception e) {
//             res.setText("Error");
//         }
//     }

//     public static void main(String[] args) {
//         launch();
//     }
// }
