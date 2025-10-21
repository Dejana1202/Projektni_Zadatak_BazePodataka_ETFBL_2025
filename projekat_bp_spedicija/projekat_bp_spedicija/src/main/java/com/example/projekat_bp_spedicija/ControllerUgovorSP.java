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

public class ControllerUgovorSP implements Initializable {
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
    private ChoiceBox<Integer> choiceBox_idPosiljke;

    @FXML
    private ChoiceBox<Integer> choiceBox_idPrevoznika;

    @FXML
    private ChoiceBox<String> choiceBox_jmbDispecera;

    @FXML
    private TableColumn<Ugovor_SP, BigDecimal> column_cijenaUgovoraSP;

    @FXML
    private TableColumn<Ugovor_SP, Date> column_datumIstekaUgovoraSP;

    @FXML
    private TableColumn<Ugovor_SP, Date> column_datumPotpisivanjaUgovoraSP;

    @FXML
    private TableColumn<Ugovor_SP, Integer> column_idPosiljke;

    @FXML
    private TableColumn<Ugovor_SP, Integer> column_idPrevoznika;

    @FXML
    private TableColumn<Ugovor_SP, Integer> column_idUgovora;

    @FXML
    private TableColumn<Ugovor_SP, String> column_jmbDispecera;

    @FXML
    private DatePicker datePicker_datumIstekaUgovoraSP;

    @FXML
    private DatePicker datePicker_datumPotpisivanjaUgovoraSP;

    @FXML
    private Label label_idPosiljke;

    @FXML
    private Label label_idPrevoznika;

    @FXML
    private Label label_jmbDispecera;

    @FXML
    private TableView<Ugovor_SP> table_ugovorSP;

    @FXML
    private TextField textField_cijenaUgovoraSP;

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
    public static ObservableList<Integer> vratiIdSvihPrevoznika()
    {
        List<Prevoznik> prevoznici = PrevoznikController.selectAll();
        ObservableList<Integer> idSvihPrevoznika = FXCollections.observableArrayList();
        for (Prevoznik prevoznik : prevoznici) {
            idSvihPrevoznika.add(prevoznik.getIdPrevoznika());
        }
        return idSvihPrevoznika;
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
    private void initializeIdPosiljki() {

        ObservableList<Integer> idSvihPosiljki=vratiIdSvihPosiljki();
        choiceBox_idPosiljke.getItems().addAll(idSvihPosiljki);
        choiceBox_idPosiljke.setOnAction(this::choiceBoxSelectedPosiljka);
    }
    private void choiceBoxSelectedPosiljka(ActionEvent event) {
        Integer selektovaniIdPosiljke = choiceBox_idPosiljke.getValue();
        label_idPosiljke.setText(String.valueOf(selektovaniIdPosiljke));
    }
    @FXML
    private void initializeIdPrevoznika() {

        ObservableList<Integer> idSvihPrevoznika=vratiIdSvihPrevoznika();
        choiceBox_idPrevoznika.getItems().addAll(idSvihPrevoznika);
        choiceBox_idPrevoznika.setOnAction(this::choiceBoxSelectedPrevoznik);
    }
    private void choiceBoxSelectedPrevoznik(ActionEvent event) {
        Integer selektovaniIdPrevoznika = choiceBox_idPrevoznika.getValue();
        label_idPrevoznika.setText(String.valueOf(selektovaniIdPrevoznika));
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
        initializeIdDispecera();
        initializeIdPrevoznika();
        initializeIdPosiljki();
    }
    public void initializePomocna() {
        List<Ugovor_SP> ugovoriSP = Ugovor_SPController.selectAll();
        ObservableList<Ugovor_SP> obsD = FXCollections.observableArrayList(ugovoriSP);
        table_ugovorSP.setItems(obsD);
        column_idUgovora.setCellValueFactory(new PropertyValueFactory<>("idUgovora"));
        column_datumPotpisivanjaUgovoraSP.setCellValueFactory(new PropertyValueFactory<>("datumPotpisivanja"));
        column_datumIstekaUgovoraSP.setCellValueFactory(new PropertyValueFactory<>("datumIsteka"));
        column_cijenaUgovoraSP.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        column_jmbDispecera.setCellValueFactory(new PropertyValueFactory<>("dispecer_zaposleni_jmb"));
        column_idPrevoznika.setCellValueFactory(new PropertyValueFactory<>("prevoznik_idPrevoznika"));
        column_idPosiljke.setCellValueFactory(new PropertyValueFactory<>("posiljka_idPosiljke"));
    }
    @FXML
    void dodajUgovorSP(ActionEvent event) {

        Date datumPotpisivanja = java.sql.Date.valueOf(datePicker_datumPotpisivanjaUgovoraSP.getValue());
        Date datumIsteka=java.sql.Date.valueOf(datePicker_datumIstekaUgovoraSP.getValue());


        BigDecimal cijena=BigDecimal.valueOf(Double.parseDouble(textField_cijenaUgovoraSP.getText()));
        String jmb=label_jmbDispecera.getText();
        Integer idPrevoznika= Integer.valueOf(label_idPrevoznika.getText());
        Integer idPosiljke= Integer.valueOf(label_idPosiljke.getText());

        Ugovor_SP ugovorSp = new Ugovor_SP(datumPotpisivanja,datumIsteka,cijena,jmb, idPrevoznika, idPosiljke);
        Ugovor_SPController.dodajNoviUgovorSP(ugovorSp);

        initializePomocna();
    }
}
