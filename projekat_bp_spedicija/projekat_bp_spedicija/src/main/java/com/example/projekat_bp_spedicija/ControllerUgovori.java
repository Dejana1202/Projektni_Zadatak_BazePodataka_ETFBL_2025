package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.Ugovor_SPController;
import com.example.dbcontroller.UgovoriController;
import com.example.model.Ugovor_SP;
import com.example.model.UgovoriPodaci;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerUgovori implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Button button_pocetna;

    @FXML
    private TableColumn<UgovoriPodaci, String> column_SifraPosiljke;

    @FXML
    private TableColumn<UgovoriPodaci, BigDecimal> column_cijenaUgovoraKS;

    @FXML
    private TableColumn<UgovoriPodaci, BigDecimal> column_cijenaUgovoraSP;

    @FXML
    private TableColumn<UgovoriPodaci,Integer> column_idKlijenta;

    @FXML
    private TableColumn<UgovoriPodaci, Integer> column_idPosiljke;

    @FXML
    private TableColumn<UgovoriPodaci, Integer> column_idPrevoznika;

    @FXML
    private TableColumn<UgovoriPodaci, Integer> column_idUgovoraKS;

    @FXML
    private TableColumn<UgovoriPodaci, Integer> column_idUgovoraSP;

    @FXML
    private TableColumn<UgovoriPodaci, String> column_jmbDispeceraKS;

    @FXML
    private TableColumn<UgovoriPodaci, String> column_jmbDispeceraSP;

    @FXML
    private TableView<UgovoriPodaci> table_ugovoriPodaci;

    @FXML
    private Label label_idSelektovanePosiljke;

    @FXML
    private TextField textField_zaradaOdIzabranePosiljke;

    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
    }
    public void initializePomocna() {
        List<UgovoriPodaci> ugovori = UgovoriController.selectAll();
        ObservableList<UgovoriPodaci> obsD = FXCollections.observableArrayList(ugovori);
        table_ugovoriPodaci.setItems(obsD);
        column_idPosiljke.setCellValueFactory(new PropertyValueFactory<>("idPosiljke"));
        column_SifraPosiljke.setCellValueFactory(new PropertyValueFactory<>("sifraPosiljke"));
        column_idUgovoraKS.setCellValueFactory(new PropertyValueFactory<>("idUgovoraKS"));
        column_cijenaUgovoraKS.setCellValueFactory(new PropertyValueFactory<>("cijenaUgovoraKS"));
        column_idKlijenta.setCellValueFactory(new PropertyValueFactory<>("idKlijenta"));
        column_jmbDispeceraKS.setCellValueFactory(new PropertyValueFactory<>("jmbDispeceraKS"));

        column_idUgovoraSP.setCellValueFactory(new PropertyValueFactory<>("idUgovoraSP"));
        column_cijenaUgovoraSP.setCellValueFactory(new PropertyValueFactory<>("cijenaUgovoraSP"));
        column_idPrevoznika.setCellValueFactory(new PropertyValueFactory<>("idPrevoznika"));
        column_jmbDispeceraSP.setCellValueFactory(new PropertyValueFactory<>("jmbDispeceraSP"));
    }
    @FXML
    public void preuzmiIzabranuPosiljku(MouseEvent event)
    {
        int i = table_ugovoriPodaci.getSelectionModel().getSelectedIndex();
        if(i <= -1)
            return;

        label_idSelektovanePosiljke.setText(String.valueOf(column_idPosiljke.getCellData(i)));
        BigDecimal cijenaUgovoraKS=column_cijenaUgovoraKS.getCellData(i);
        BigDecimal cijenaUgovoraSP=column_cijenaUgovoraSP.getCellData(i);
        Integer idPosiljke=column_idPosiljke.getCellData(i);

        BigDecimal zarada=UgovoriController.getZaradaZaIzabraniIdPosiljke(idPosiljke);
        textField_zaradaOdIzabranePosiljke.setText(String.valueOf(zarada));

    }

}
