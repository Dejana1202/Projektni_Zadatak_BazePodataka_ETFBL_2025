package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.DispecerController;
import com.example.dbcontroller.KlijentController;
import com.example.dbcontroller.TelefonController;
import com.example.dbcontroller.ZaposleniController;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Telefon;
import com.example.model.Zaposleni;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerZaposleni implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private TableColumn<Zaposleni, String> column_adresaStanovanja;

    @FXML
    private TableColumn<Zaposleni, String> column_ime;

    @FXML
    private TableColumn<Zaposleni, String> column_jmb;

    @FXML
    private TableColumn<Zaposleni, String> column_pozicija;

    @FXML
    private TableColumn<Zaposleni, String> column_prezime;
    @FXML
    private TableColumn <Zaposleni, String> column_brojTelefonaZaposlenog;

    @FXML
    private TableView<Zaposleni> tableZaposleni;

    @FXML
    private TextField textField_pretraga;
    @FXML
    private TextField textField_adresaStanovanja;

    @FXML
    private TextField textField_ime;

    @FXML
    private TextField textField_jmb;

    @FXML
    private TextField textField_pozicija;
    @FXML
    private TextField textField_prezime;
    @FXML
    private TextField textField_brojTelefona;

    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public void dispeceri(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("dispecer.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
        filter();
    }
    @FXML
    void dodajZaposlenog(ActionEvent event) {

        String jmb = textField_jmb.getText();
        String ime = textField_ime.getText();
        String prezime=textField_prezime.getText();
        String adresaStanovanja=textField_adresaStanovanja.getText();
        String pozicija=textField_pozicija.getText();
        String brojTelefonaZaposlenog=textField_brojTelefona.getText();

        Zaposleni zaposlen = new Zaposleni(jmb, ime,prezime,adresaStanovanja,pozicija, brojTelefonaZaposlenog);
        Telefon telefon=new Telefon(jmb,brojTelefonaZaposlenog);

        ZaposleniController.dodajNovogZaposlenog(zaposlen, telefon);

        initializePomocna();
        filter();
    }
    public void initializePomocna() {
        List<Zaposleni> zaposleni = ZaposleniController.selectAll();
        ObservableList<Zaposleni> obsD = FXCollections.observableArrayList(zaposleni);
        tableZaposleni.setItems(obsD);
        column_jmb.setCellValueFactory(new PropertyValueFactory<>("jmb"));
        column_ime.setCellValueFactory(new PropertyValueFactory<>("ime"));
        column_prezime.setCellValueFactory(new PropertyValueFactory<>("prezime"));
        column_adresaStanovanja.setCellValueFactory(new PropertyValueFactory<>("adresaStanovanja"));
        column_pozicija.setCellValueFactory(new PropertyValueFactory<>("pozicija"));
        column_brojTelefonaZaposlenog.setCellValueFactory(new PropertyValueFactory<>("brojTelefonaZaposlenog"));
    }
    public void filter()
    {
        List<Zaposleni> zaposleni = ZaposleniController.selectAll();
        ObservableList<Zaposleni> obsD = FXCollections.observableArrayList(zaposleni);
        tableZaposleni.setItems(obsD);
        column_jmb.setCellValueFactory(new PropertyValueFactory<>("jmb"));
        column_ime.setCellValueFactory(new PropertyValueFactory<>("ime"));
        column_prezime.setCellValueFactory(new PropertyValueFactory<>("prezime"));
        column_adresaStanovanja.setCellValueFactory(new PropertyValueFactory<>("adresaStanovanja"));
        column_pozicija.setCellValueFactory(new PropertyValueFactory<>("pozicija"));

        FilteredList<Zaposleni> fld = new FilteredList<>(obsD, b -> true);
        textField_pretraga.textProperty().addListener((observable, oldValue, newValue) -> {
            fld.setPredicate(zaposlen -> {
                if(newValue == null || newValue.isEmpty())
                {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();

                if(zaposlen.getIme().toLowerCase().indexOf(lowerCaseFilter) != -1)
                    return true;
                else
                    return false;
            });
            SortedList<Zaposleni> slp = new SortedList<>(fld);
            slp.comparatorProperty().bind(tableZaposleni.comparatorProperty());
            tableZaposleni.setItems(slp);
        });
    }
}
