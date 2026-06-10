package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    // TRUCO: Declaramos las escenas aquí fuera para que cualquier botón pueda usarlas
    Scene escena1;
    Scene escena2;

    @Override
    public void start(Stage stage) {

        // ==========================================
        // PANTALLA 1 (Tu código original)
        // ==========================================
        Label etiquetaBienvenida = new Label("¡Bienvenido a la aplicación!");
        Label etiqueta = new Label("Escribe tu nombre:");

        TextField etiquetaTexto = new TextField();

        // 2. El cableado especial para la tecla ENTER
        etiquetaTexto.setOnAction(e -> {
            // Leemos lo que hay en la caja y lo imprimimos
            String textoEscrito = etiquetaTexto.getText();
            System.out.println("Has pulsado Enter. Texto: " + textoEscrito);
        });
        Button botonAceptar = new Button("Ir a la Pantalla 2");
        Button escribirTexto = new Button("Escribir consola");
        Button botonCancelar = new Button("Cancelar");

        // ACCIÓN 1: Imprimir en consola (¡Lo hiciste perfecto!)
        escribirTexto.setOnAction(e -> {
            System.out.println("adrian");
        });

        // ACCIÓN 2: Cambiar de pantalla
        botonAceptar.setOnAction(e -> {
            stage.setScene(escena2); // Solo necesitas esta línea para cambiar
        });

        // Montamos la pantalla 1
        VBox contenedorPrincipal = new VBox(15);
        contenedorPrincipal.setAlignment(Pos.CENTER);
        contenedorPrincipal.setPadding(new Insets(30));
        contenedorPrincipal.getChildren().addAll(
                etiquetaBienvenida, etiqueta, etiquetaTexto,
                botonAceptar, escribirTexto, botonCancelar
        );

        // Guardamos la pantalla 1 lista para usar
        escena1 = new Scene(contenedorPrincipal, 350, 450);


        // ==========================================
        // PANTALLA 2 (La que te faltaba construir)
        // ==========================================
        Label textoPantalla2 = new Label("¡Has llegado a la segunda pantalla!");
        Button botonVolver = new Button("Volver al Inicio");

        // ACCIÓN 3: Volver atrás
        botonVolver.setOnAction(e -> {
            stage.setScene(escena1); // Volvemos al canal 1
        });


        // Montamos la pantalla 2
        VBox contenedorPantalla2 = new VBox(20);
        contenedorPantalla2.setAlignment(Pos.CENTER);
        contenedorPantalla2.getChildren().addAll(textoPantalla2, botonVolver);

        // Guardamos la pantalla 2 lista para usar
        escena2 = new Scene(contenedorPantalla2, 350, 450);


        // ==========================================
        // ARRANQUE DEL MOTOR
        // ==========================================
        stage.setTitle("Examen Interfaces");
        stage.setScene(escena1); // Le decimos que arranque con la 1
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}