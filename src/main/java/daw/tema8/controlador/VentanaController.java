package daw.tema8.controlador;

import daw.tema8.modelo.Catalogo;
import daw.tema8.modelo.Genero;
import daw.tema8.modelo.Plataforma;
import daw.tema8.modelo.Videojuego;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.List;


public class VentanaController {

    //Componentes del formulario (parte de arriba/izquierda)
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtNota;
    @FXML private ComboBox<Plataforma> cmbPlataforma;
    @FXML private ComboBox<Genero> cmbGenero;

    //Botones
    @FXML private Button btnAnadir;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnFiltrar;
    @FXML private Button btnQuitarFiltro;

    //Tabla con todos los juegos
    @FXML private TableView<Videojuego> tablaJuegos;
    @FXML private TableColumn<Videojuego, String> colTitulo;
    @FXML private TableColumn<Videojuego, Plataforma> colPlataforma;
    @FXML private TableColumn<Videojuego, Genero> colGenero;
    @FXML private TableColumn<Videojuego, Integer> colAnio;
    @FXML private TableColumn<Videojuego, Double> colNota;

    //Lista con el ranking de juegos ordenados por nota
    @FXML private ListView<Videojuego> lstRanking;

    //Combobox del filtro y etiquetas de estadísticas
    @FXML private ComboBox<Genero> cmbFiltro;
    @FXML private Label lblTotal;
    @FXML private Label lblMedia;
    @FXML private Label lblMejor;

    // El modelo
    private Catalogo catalogo;
    // Lista observable que está enlazada con la tabla.
    private ObservableList<Videojuego> datosTabla;

    //Aquí preparo los combobox, las columnas, etc.
    @FXML
    public void initialize() {
        catalogo = new Catalogo();
        datosTabla = FXCollections.observableArrayList();

        // Relleno los comboboxes con los valores de los enums.
        cmbPlataforma.setItems(FXCollections.observableArrayList(Plataforma.values()));
        cmbGenero.setItems(FXCollections.observableArrayList(Genero.values()));
        cmbFiltro.setItems(FXCollections.observableArrayList(Genero.values()));

        // Lo hago con una lambda que devuelve un SimpleStringProperty (o el que toque). Esto
        // también es programación funcional.
        colTitulo.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().titulo()));
        colPlataforma.setCellValueFactory(dato ->
                new SimpleObjectProperty<>(dato.getValue().plataforma()));
        colGenero.setCellValueFactory(dato ->
                new SimpleObjectProperty<>(dato.getValue().genero()));
        colAnio.setCellValueFactory(dato ->
                new SimpleIntegerProperty(dato.getValue().anio()).asObject());
        colNota.setCellValueFactory(dato ->
                new SimpleDoubleProperty(dato.getValue().nota()).asObject());

        tablaJuegos.setItems(datosTabla);

        // Meto unos cuantos juegos de ejemplo para que la app no salga vacía
        // al abrirla.
        cargarDatosDePrueba();

        // Refresco la tabla, el ranking y las estadísticas.
        refrescarTodo();
    }

    // Meto unos juegos de ejemplo en el catálogo.
    private void cargarDatosDePrueba() {
        catalogo.anadir(new Videojuego("The Legend of Zelda: BOTW", Plataforma.SWITCH, Genero.AVENTURA, 2017, 9.7));
        catalogo.anadir(new Videojuego("Elden Ring", Plataforma.PS5, Genero.RPG, 2022, 9.5));
        catalogo.anadir(new Videojuego("FIFA 26", Plataforma.PS5, Genero.DEPORTES, 2026, 7.0));
        catalogo.anadir(new Videojuego("The Last Of Us II", Plataforma.PC, Genero.AVENTURA, 2017, 10));
        catalogo.anadir(new Videojuego("Resident Evil 4", Plataforma.PS5, Genero.TERROR, 2023, 9.0));
    }

    // Botón "Añadir": coge los datos del formulario, hace las validaciones
    // y si está bien lo añade.
    @FXML
    private void onAnadir() {
        String titulo = txtTitulo.getText().trim();
        String anoTexto = txtAnio.getText().trim();
        String notaTexto = txtNota.getText().trim();
        Plataforma plataforma = cmbPlataforma.getValue();
        Genero genero = cmbGenero.getValue();

        // Compruebo que no haya nada vacío.
        if (titulo.isEmpty() || anoTexto.isEmpty() || notaTexto.isEmpty()
                || plataforma == null || genero == null) {
            mostrarAviso("Tienes que rellenar todos los campos.");
            return;
        }

        // Compruebo que el año y la nota sean números válidos. Si el usuario
        // escribe letras lanzan NumberFormatException
        // y lo captura para lanzar un mensaje
        int ano;
        double nota;
        try {
            ano = Integer.parseInt(anoTexto);
            nota = Double.parseDouble(notaTexto.replace(",", "."));
        } catch (NumberFormatException e) {
            mostrarAviso("El año tiene que ser un número entero y la nota un decimal.");
            return;
        }

        if (nota < 0 || nota > 10) {
            mostrarAviso("La nota tiene que estar entre 0 y 10.");
            return;
        }

        if (catalogo.existeTitulo(titulo)) {
            mostrarAviso("Ya existe un juego con ese título.");
            return;
        }

        Videojuego v = new Videojuego(titulo, plataforma, genero, ano, nota);
        catalogo.anadir(v);

        refrescarTodo();
        limpiarFormulario();
    }

    // Botón "Eliminar: borra el juego
    @FXML
    private void onEliminar() {
        Videojuego seleccionado = tablaJuegos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAviso("Selecciona primero un juego de la tabla.");
            return;
        }
        catalogo.eliminar(seleccionado);
        refrescarTodo();
    }

    // Botón Limpiar: deja los campos en blanco del formulario.
    @FXML
    private void onLimpiar() {
        limpiarFormulario();
    }

    // Botón Filtrar: muestra en la tabla solo los juegos del género elegido.
    @FXML
    private void onFiltrar() {
        Genero g = cmbFiltro.getValue();
        if (g == null) {
            mostrarAviso("Elige un género en el desplegable de filtro.");
            return;
        }
        List<Videojuego> filtrados = catalogo.filtrarPorGenero(g);
        datosTabla.setAll(filtrados);

    }

    // Botón Quitar filtro: muestra otra vez todos los juegos.
    @FXML
    private void onQuitarFiltro() {
        cmbFiltro.setValue(null);
        datosTabla.setAll(catalogo.obtenerTodos());
    }


    private void refrescarTodo() {
        datosTabla.setAll(catalogo.obtenerTodos());

        // El ListView muestra los juegos ordenados por nota (de mayor a menor)
        lstRanking.setItems(FXCollections.observableArrayList(catalogo.ordenarPorNota()));

        // Estadísticas
        lblTotal.setText("Total de juegos: " + catalogo.getTamano());

        if (catalogo.getTamano() == 0) {
            lblMedia.setText("Nota media: -");
            lblMejor.setText("Mejor juego: -");
        } else {
            // Uso String.format para mostrar la media con 2 decimales y que no
            // salga 8.299999999...
            lblMedia.setText(String.format("Nota media: %.2f", catalogo.notaMedia()));
            Videojuego mejor = catalogo.mejorJuego();
            lblMejor.setText("Mejor juego: " + mejor.titulo() + " (" + mejor.nota() + ")");
        }
    }

    private void limpiarFormulario() {
        txtTitulo.clear();
        txtAnio.clear();
        txtNota.clear();
        cmbPlataforma.setValue(null);
        cmbGenero.setValue(null);
    }

    // Lo uso para los errores de validación
    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
