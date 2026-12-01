package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController {

    @FXML
    private TableView<Mahasiswa> tblMhs;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    private ObservableList<Mahasiswa> data = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        data.addAll(
                new Mahasiswa(1, "Muhammad Rizky", "2510817210004"),
                new Mahasiswa(2, "Aulia", "2510817210005"),
                new Mahasiswa(3, "Fikri", "2510817210006"),
                new Mahasiswa(4, "Dinda", "2510817210007"),
                new Mahasiswa(5, "Rafi", "2510817210008"),
                new Mahasiswa(6, "Nabila", "2510817210009"),
                new Mahasiswa(7, "Farhan", "2510817210010"),
                new Mahasiswa(8, "Putri", "2510817210011"),
                new Mahasiswa(9, "Aditya", "2510817210012"),
                new Mahasiswa(10, "Nadya", "2510817210013")
        );

        tblMhs.setItems(data);
    }
}