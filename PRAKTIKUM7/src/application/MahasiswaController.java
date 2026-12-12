package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MahasiswaController implements Initializable {

    @FXML
    private TextField txtNama;

    @FXML
    private TextField txtNim;

    @FXML
    private Button btnSimpan;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnHapus;

    @FXML
    private TableView<Mahasiswa> tblMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, Integer> colId;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    private ObservableList<Mahasiswa> data =
            FXCollections.observableArrayList();

    private int selectedId = -1;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idMahasiswa"));

        colNama.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        colNim.setCellValueFactory(
                new PropertyValueFactory<>("nim"));

        loadData();

        tblMahasiswa.setOnMouseClicked(event -> {

            Mahasiswa mahasiswa =
                    tblMahasiswa.getSelectionModel()
                            .getSelectedItem();

            if (mahasiswa != null) {

                selectedId =
                        mahasiswa.getIdMahasiswa();

                txtNama.setText(
                        mahasiswa.getNama());

                txtNim.setText(
                        mahasiswa.getNim());
            }
        });

        btnSimpan.setOnAction(
                event -> simpanData());

        btnUpdate.setOnAction(
                event -> updateData());

        btnHapus.setOnAction(
                event -> hapusData());
    }

    private void simpanData() {

        String nama = txtNama.getText();
        String nim = txtNim.getText();

        if (nama.isEmpty() || nim.isEmpty()) {
            return;
        }

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO mahasiswa(nama,nim) VALUES (?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, nim);

            ps.executeUpdate();

            txtNama.clear();
            txtNim.clear();

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateData() {

        if (selectedId == -1) {
            return;
        }

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            String sql =
                    "UPDATE mahasiswa SET nama=?, nim=? WHERE id_mahasiswa=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtNim.getText());
            ps.setInt(3, selectedId);

            ps.executeUpdate();

            txtNama.clear();
            txtNim.clear();

            selectedId = -1;

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void hapusData() {

        if (selectedId == -1) {
            return;
        }

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            String sql =
                    "DELETE FROM mahasiswa WHERE id_mahasiswa=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, selectedId);

            ps.executeUpdate();

            txtNama.clear();
            txtNim.clear();

            selectedId = -1;

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadData() {

        data.clear();

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM mahasiswa";

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                data.add(
                        new Mahasiswa(
                                rs.getInt("id_mahasiswa"),
                                rs.getString("nama"),
                                rs.getString("nim")
                        )
                );
            }

            tblMahasiswa.setItems(data);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}