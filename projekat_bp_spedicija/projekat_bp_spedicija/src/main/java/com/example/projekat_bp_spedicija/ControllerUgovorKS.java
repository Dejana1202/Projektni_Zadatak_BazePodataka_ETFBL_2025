package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.*;
import com.example.model.*;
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
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerUgovorKS implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Button button_dodajUgovor;

    @FXML
    private Button button_pocetna;

    @FXML
    private ChoiceBox<Integer> choiceBox_idKlijenta;

    @FXML
    private ChoiceBox<Integer> choiceBox_idPosiljke;

    @FXML
    private ChoiceBox<String> choiceBox_jmbDispecera;

    @FXML
    private TableColumn<Ugovor_KS, BigDecimal> column_cijenaUgovoraKS;

    @FXML
    private TableColumn<Ugovor_KS, Date> column_datumIstekaUgovoraKS;

    @FXML
    private TableColumn<Ugovor_KS, Date> column_datumPotpisivanjaUgovoraKS;

    @FXML
    private TableColumn<Ugovor_KS, Integer> column_idKlijenta;

    @FXML
    private TableColumn<Ugovor_KS, Integer> column_idPosiljke;

    @FXML
    private TableColumn<Ugovor_KS, Integer> column_idUgovora;

    @FXML
    private TableColumn<Ugovor_KS, String> column_jmbDispecera;

    @FXML
    private DatePicker datePicker_datumIstekaUgovoraKS;

    @FXML
    private DatePicker datePicker_datumPotpisivanjaUgovoraKS;

    @FXML
    private Label label_idKlijenta;

    @FXML
    private Label label_idPosiljke;

    @FXML
    private Label label_jmbDispecera;

    @FXML
    private TableView<Ugovor_KS> table_ugovorKS;

    @FXML
    private TextField textField_cijenaUgovoraKS;

    @FXML
    private TextField textField_idUgovora;
    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public static ObservableList<Integer> vratiIdSvihKlijenata()
    {
        List<Klijent> klijenti = KlijentController.selectAll();
        ObservableList<Integer> idSvihKlijenata = FXCollections.observableArrayList();
        for (Klijent klijent : klijenti) {
            idSvihKlijenata.add(klijent.getIdKlijenta());
        }
        return idSvihKlijenata;
    }
    public static ObservableList<Integer> vratiIdSvihPosiljki()
    {
        List<Posiljka> posiljke = PosiljkaController.selectAll();
        ObservableList<Integer> idSvihPosiljki = FXCollections.observableArrayList();
        for (Posiljka posiljka : posiljke) {
            idSvihPosiljki.add(posiljka.getIdPosiljke());
        }
        return idSvihPosiljki;
    }
    public static ObservableList<String> vratiJmbSvihDispecera()
    {
        List<Dispecer> dispeceri = DispecerController.selectAll();
        ObservableList<String> jmbSvihDispecera = FXCollections.observableArrayList();
        for (Dispecer dispecer : dispeceri) {
            jmbSvihDispecera.add(dispecer.getJmb());
        }
        return jmbSvihDispecera;
    }
    @FXML
    private void initializeIdDispecera() {
        ObservableList<String> jmbSvihDispecera=vratiJmbSvihDispecera();
        choiceBox_jmbDispecera.getItems().addAll(jmbSvihDispecera);
        choiceBox_jmbDispecera.setOnAction(this::choiceBoxSelectedDispecer);
    }
    private void choiceBoxSelectedDispecer(ActionEvent event) {
        String selektovaniJmbDispecera = String.valueOf(choiceBox_jmbDispecera.getValue());
        label_jmbDispecera.setText(String.valueOf(selektovaniJmbDispecera));
    }
    @FXML
    private void initializeIdKlijenata() {
        ObservableList<Integer> idSvihKlijenata=vratiIdSvihKlijenata();
        choiceBox_idKlijenta.getItems().addAll(idSvihKlijenata);
        choiceBox_idKlijenta.setOnAction(this::choiceBoxSelectedKlijent);
    }
    private void choiceBoxSelectedKlijent(ActionEvent event) {
        Integer selektovaniIdKlijenta = choiceBox_idKlijenta.getValue();
        label_idKlijenta.setText(String.valueOf(selektovaniIdKlijenta));
    }
    @FXML
    private void initializeIdPosiljki() {

        ObservableList<Integer> idSvihPosiljki=vratiIdSvihPosiljki();
        choiceBox_idPosiljke.getItems().addAll(idSvihPosiljki);
        choiceBox_idPosiljke.setOnAction(this::choiceBoxSelectedPosiljka);
    }
    private void choiceBoxSelectedPosiljka(ActionEvent event) {
        Integer selektovaniIdPosiljke = choiceBox_idPosiljke.getValue();
        label_idPosiljke.setText(String.valueOf(selektovaniIdPosiljke));
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
        initializeIdDispecera();
        initializeIdKlijenata();
        initializeIdPosiljki();

    }
    public void initializePomocna() {
        List<Ugovor_KS> ugovoriKS = Ugovor_KSController.selectAll();
        ObservableList<Ugovor_KS> obsD = FXCollections.observableArrayList(ugovoriKS);
        table_ugovorKS.setItems(obsD);
        column_idUgovora.setCellValueFactory(new PropertyValueFactory<>("idUgovora"));
        column_datumPotpisivanjaUgovoraKS.setCellValueFactory(new PropertyValueFactory<>("datumPotpisivanja"));
        column_datumIstekaUgovoraKS.setCellValueFactory(new PropertyValueFactory<>("datumIsteka"));
        column_cijenaUgovoraKS.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        column_jmbDispecera.setCellValueFactory(new PropertyValueFactory<>("dispecer_zaposleni_jmb"));
        column_idKlijenta.setCellValueFactory(new PropertyValueFactory<>("klijent_idKlijenta"));
        column_idPosiljke.setCellValueFactory(new PropertyValueFactory<>("posiljka_idPosiljke"));
    }
    @FXML
    void dodajUgovorKS(ActionEvent event) {

        Date datumPotpisivanja = java.sql.Date.valueOf(datePicker_datumPotpisivanjaUgovoraKS.getValue());
        Date datumIsteka=java.sql.Date.valueOf(datePicker_datumIstekaUgovoraKS.getValue());


        BigDecimal cijena=BigDecimal.valueOf(Double.parseDouble(textField_cijenaUgovoraKS.getText()));
        String jmb=label_jmbDispecera.getText();
        Integer idKlijenta= Integer.valueOf(label_idKlijenta.getText());
        Integer idPosiljke= Integer.valueOf(label_idPosiljke.getText());

        Ugovor_KS ugovorKs = new Ugovor_KS(datumPotpisivanja,datumIsteka,cijena,jmb, idKlijenta, idPosiljke);
        Ugovor_KSController.dodajNoviUgovorKS(ugovorKs);

        initializePomocna();
    }

}
