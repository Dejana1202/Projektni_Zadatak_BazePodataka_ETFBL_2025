package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.DispecerController;
import com.example.dbcontroller.KlijentController;
import com.example.dbcontroller.SkladisteController;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Skladiste;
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
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerSkladiste implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Label IdKlijenta;

    @FXML
    private Button button_azurirajSkladiste;

    @FXML
    private Button button_dodajSkladiste;

    @FXML
    private Button button_pocetna;

    @FXML
    private ChoiceBox<Integer> choiceBox_idKlijenta;

    @FXML
    private TableColumn<Skladiste, String> column_adresaSkladista;

    @FXML
    private TableColumn<Skladiste, Integer> column_idKlijenta;

    @FXML
    private TableColumn<Skladiste, Integer> column_idSkladista;

    @FXML
    private TableColumn<Skladiste, String> column_kontaktTelefonSkladista;

    @FXML
    private Label label_nazivFirmeKlijenta;

    @FXML
    private TableView<Skladiste> table_skladista;

    @FXML
    private TextField textField_adresaSkladista;

    @FXML
    private TextField textField_idSkladista;

    @FXML
    private TextField textField_kontaktTelefon;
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
    initializeNazivaFirmi();
    }
    public void initializePomocna() {
        List<Skladiste> skladista = SkladisteController.selectAll();
        ObservableList<Skladiste> obsD = FXCollections.observableArrayList(skladista);
        table_skladista.setItems(obsD);
        column_idSkladista.setCellValueFactory(new PropertyValueFactory<>("idSkladista"));
        column_kontaktTelefonSkladista.setCellValueFactory(new PropertyValueFactory<>("kontaktTelefonSkladista"));
        column_adresaSkladista.setCellValueFactory(new PropertyValueFactory<>("adresaSkladista"));
        column_idKlijenta.setCellValueFactory(new PropertyValueFactory<>("klijent_idKlijenta"));
    }
    @FXML
    private void initializeNazivaFirmi() {
        ObservableList<String> naziviFirmiKlijenata = vratiNaziveFirmiKlijenata();
        ObservableList<Integer> idSvihKlijenata = vratiIdSvihKlijenata();

        choiceBox_idKlijenta.getItems().addAll(idSvihKlijenata);
        choiceBox_idKlijenta.setOnAction(this::choiceBoxSelected);
    }
    public static ObservableList<String> vratiNaziveFirmiKlijenata()
    {
        List<Klijent> klijenti = KlijentController.selectAll();
        ObservableList<String> imenaKlijenata = FXCollections.observableArrayList();
        for (Klijent klijent : klijenti) {
            imenaKlijenata.add(klijent.getNazivFirme());
        }
        return imenaKlijenata;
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
    @FXML
    private void choiceBoxSelected(ActionEvent event) {
        Integer selektovaniId = choiceBox_idKlijenta.getValue();

        IdKlijenta.setText(String.valueOf(selektovaniId));
        String nazivFirme=ControllerKlijent.pronadjiNazivFirmeKlijentaZaId(KlijentController.selectAll(), selektovaniId);
        label_nazivFirmeKlijenta.setText(nazivFirme);
    }
    @FXML
    void dodajSkladiste(ActionEvent event) {

        String kontaktTelefonSkladista = textField_kontaktTelefon.getText();
        String adresaSkladista = textField_adresaSkladista.getText();
        Integer idKlijenta= Integer.valueOf(IdKlijenta.getText());


        Skladiste skladiste = new Skladiste(kontaktTelefonSkladista, adresaSkladista,idKlijenta);
        SkladisteController.dodajNovoSkladiste(skladiste);

        initializePomocna();

    }
    @FXML
    public void preuzmiIzabranoSkladiste(MouseEvent event)
    {
        int i = table_skladista.getSelectionModel().getSelectedIndex();
        if(i <= -1)
            return;

        textField_idSkladista.setText(column_idSkladista.getCellData(i).toString());
        textField_kontaktTelefon.setText(column_kontaktTelefonSkladista.getCellData(i));
        textField_adresaSkladista.setText(column_adresaSkladista.getCellData(i));
        IdKlijenta.setText(String.valueOf(column_idKlijenta.getCellData(i)));

    }
    @FXML
    void azurirajSkladiste(ActionEvent event) {

        Integer idSkladista = Integer.parseInt(textField_idSkladista.getText());
        String kontaktTelefon = textField_kontaktTelefon.getText();
        String adresaSkladista = textField_adresaSkladista.getText();
        Integer idKlijenta = Integer.valueOf(IdKlijenta.getText());

        Skladiste skladiste = new Skladiste(idSkladista, kontaktTelefon, adresaSkladista, idKlijenta);
        //Klijent klijent=new Klijent(adresa,brojTelefona,nazivFirme, dispecer_zaposleni_jmb);
        SkladisteController.azurirajZadatoSkladiste(skladiste);

        initializePomocna();
    }

}
