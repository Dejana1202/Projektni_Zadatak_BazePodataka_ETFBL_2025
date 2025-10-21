package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.DispecerController;
import com.example.dbcontroller.KlijentController;
import com.example.dbcontroller.PosiljkaController;
import com.example.dbcontroller.SkladisteController;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Posiljka;
import com.example.model.Skladiste;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerPosiljka implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Button button_pocetna;
    @FXML
    private ChoiceBox<Integer> choiceBox_idSkladista;

    @FXML
    private TableColumn<Posiljka, Date> column_datumIsporuke;

    @FXML
    private TableColumn<Posiljka, Date> column_datumSlanja;

    @FXML
    private TableColumn<Posiljka, Integer> column_idPosiljke;

    @FXML
    private TableColumn<Posiljka, Integer> column_idSkladista;

    @FXML
    private TableColumn<Posiljka, String> column_odrediste;

    @FXML
    private TableColumn<Posiljka, String> column_sifraPosiljke;

    @FXML
    private TableColumn<Posiljka, String> column_stanje;

    @FXML
    private TableColumn<Posiljka, Double> column_tezina;

    @FXML
    private TableColumn<Posiljka, String> column_usloviTransporta;

    @FXML
    private TableColumn<Posiljka, String> column_vrstaRobe;

    @FXML
    private TableColumn<Posiljka, Double> column_zapremina;

    @FXML
    private Label label_idSkladista;

    @FXML
    private Label label_nazivFirmeKlijenta;

    @FXML
    private TableView<Posiljka> table_posiljka;

//    @FXML
//    private TextField textField_datumIsporuke;
//
//    @FXML
//    private TextField textField_datumSlanja;
    @FXML
    private DatePicker datePicker_datumIsporuke;

    @FXML
    private DatePicker datePicker_datumSlanja;
    @FXML
    private TextField textField_idPosiljke;

    @FXML
    private TextField textField_odrediste;

    @FXML
    private TextField textField_sifraPosiljke;

    @FXML
    private TextField textField_stanje;

    @FXML
    private TextField textField_tezina;

    @FXML
    private TextField textField_usloviTransporta;

    @FXML
    private TextField textField_vrstaRobe;

    @FXML
    private TextField textField_zapremina;
    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public void sviUgovoriZaPosiljke(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovori.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }
    public static ObservableList<String> vratiNaziveFirmiKlijenata()
    {
        List<Klijent> klijenti = KlijentController.selectAll();
        ObservableList<String> naziviFirmiKlijenata = FXCollections.observableArrayList();
        for (Klijent klijent : klijenti) {
            naziviFirmiKlijenata.add(klijent.getNazivFirme());
        }
        return naziviFirmiKlijenata;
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
    public static ObservableList<Integer> vratiIdSvihSkladista()
    {
        List<Skladiste> skladista = SkladisteController.selectAll();
        ObservableList<Integer> idSvihSkladista = FXCollections.observableArrayList();
        for (Skladiste skladiste : skladista) {
            idSvihSkladista.add(skladiste.getIdSkladista());
        }
        return idSvihSkladista;
    }

    @FXML
    private void initializeNazivaFirmiKlijenataIidSkladista() {
        ObservableList<Integer> idSvihSkladista=vratiIdSvihSkladista();

        choiceBox_idSkladista.getItems().addAll(idSvihSkladista);
        choiceBox_idSkladista.setOnAction(this::choiceBoxSelected);
    }
    @FXML
    private void choiceBoxSelected(ActionEvent event) {
        Integer selektovaniIdSkladista = choiceBox_idSkladista.getValue();
        label_idSkladista.setText(String.valueOf(selektovaniIdSkladista));
    }

        @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            initializePomocna();

            initializeNazivaFirmiKlijenataIidSkladista();
    }
    public void initializePomocna() {
        List<Posiljka> posiljke = PosiljkaController.selectAll();
        ObservableList<Posiljka> obsD = FXCollections.observableArrayList(posiljke);
        table_posiljka.setItems(obsD);
        column_idPosiljke.setCellValueFactory(new PropertyValueFactory<>("idPosiljke"));
        column_sifraPosiljke.setCellValueFactory(new PropertyValueFactory<>("sifraPosiljke"));
        column_tezina.setCellValueFactory(new PropertyValueFactory<>("tezina"));
        column_zapremina.setCellValueFactory(new PropertyValueFactory<>("zapremina"));
        column_datumSlanja.setCellValueFactory(new PropertyValueFactory<>("datumSlanja"));
        column_datumIsporuke.setCellValueFactory(new PropertyValueFactory<>("datumIsporuke"));
        column_vrstaRobe.setCellValueFactory(new PropertyValueFactory<>("vrstaRobe"));
        column_usloviTransporta.setCellValueFactory(new PropertyValueFactory<>("usloviTransporta"));
        column_stanje.setCellValueFactory(new PropertyValueFactory<>("stanje"));
        column_odrediste.setCellValueFactory(new PropertyValueFactory<>("odrediste"));
        column_idSkladista.setCellValueFactory(new PropertyValueFactory<>("skladiste_idSkladista"));

    }
    @FXML
    void dodajPosiljku(ActionEvent event) {

        String sifraPosiljke = textField_sifraPosiljke.getText();
        BigDecimal tezina = BigDecimal.valueOf(Long.parseLong(textField_tezina.getText()));
        BigDecimal zapremina= BigDecimal.valueOf(Long.parseLong(textField_zapremina.getText()));


        Date datumSlanja= java.sql.Date.valueOf(datePicker_datumSlanja.getValue());
        Date datumIsporuke= java.sql.Date.valueOf(datePicker_datumIsporuke.getValue());

        String vrstaRobe=textField_vrstaRobe.getText();
        String usloviTransporta=textField_usloviTransporta.getText();
        String stanje=textField_stanje.getText();
        String odrediste=textField_odrediste.getText();
        Integer idSkladista= Integer.valueOf(label_idSkladista.getText());

        Posiljka posiljka = new Posiljka(sifraPosiljke, tezina,zapremina, (java.sql.Date) datumSlanja, (java.sql.Date) datumIsporuke,vrstaRobe,
                                            usloviTransporta,stanje,odrediste,idSkladista);
        PosiljkaController.dodajNovuPosiljku(posiljka);

        initializePomocna();

    }
}
