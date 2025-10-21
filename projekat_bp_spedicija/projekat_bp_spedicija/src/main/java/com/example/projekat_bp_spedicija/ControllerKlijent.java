package com.example.projekat_bp_spedicija;
import com.example.dbcontroller.DispecerController;
import com.example.dbcontroller.KlijentController;
import com.example.model.Dispecer;
import com.example.model.Klijent;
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
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class ControllerKlijent implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private TextField textField_adresa;

    @FXML
    private TextField textField_brojTelefona;

    @FXML
    private TextField textField_idKlijenta;

    @FXML
    private TextField textField_nazivFirme;
    @FXML
    private ChoiceBox<String> choiceBox_dispecerIme;
    @FXML
    private TextArea textArea_imena;
    @FXML
    private Label myLabel;
    @FXML
    private Label myLabelIme;
    @FXML
    private TextField textfield_pretraga;
    @FXML
    private TableColumn<Klijent, String> columnAdresa;

    @FXML
    private TableColumn<Klijent, String> column_brojTelefona;

    @FXML
    private TableColumn<Klijent, Integer> column_idKlijenta;

    @FXML
    private TableColumn<Klijent, String> column_nazivFirme;
    @FXML
    private TableColumn<Klijent, String> column_jmbDispecera;

    @FXML
    private TableView<Klijent> table_klijenti;

    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public void posiljke(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("posiljka.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }
    public static ObservableList<String> vratiImenaDispecera()
    {
        List<Dispecer> dispeceri = DispecerController.selectAll();
        ObservableList<String> imenaDispecera = FXCollections.observableArrayList();
        for (Dispecer dispecer : dispeceri) {
            imenaDispecera.add(dispecer.getIme());
        }
        return imenaDispecera;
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
    private void initializeImena() {
        ObservableList<String> imenaDispecera=vratiImenaDispecera();
        ObservableList<String> jmbSvihDispecera=vratiJmbSvihDispecera();
//        System.out.println(imenaDispecera);
//        System.out.println(jmbSvihDispecera);

        choiceBox_dispecerIme.getItems().addAll(jmbSvihDispecera);
        choiceBox_dispecerIme.setOnAction(this::choiceBoxSelected);

    }

    @FXML
    private void choiceBoxSelected(ActionEvent event) {
        String selektovaniJmb = choiceBox_dispecerIme.getValue();
        myLabel.setText(selektovaniJmb);
        String ime=ControllerDispecer.pronadjiImeZaJMB(DispecerController.selectAll(), selektovaniJmb);
        myLabelIme.setText(ime);
    }
    @FXML
    void dodajKlijenta(ActionEvent event) {

        String nazivFirme = textField_nazivFirme.getText();
        String adresa = textField_adresa.getText();
        String brojTelefona=textField_brojTelefona.getText();
        String jmb=myLabel.getText();

        Klijent klijent = new Klijent(adresa, brojTelefona,nazivFirme,jmb);
        KlijentController.dodajNovogKlijenta(klijent);

        initializePomocna();
        filter();
    }
    @FXML
    public void preuzmiIzabranogKlijenta(MouseEvent event)
    {
        int i = table_klijenti.getSelectionModel().getSelectedIndex();
        if(i <= -1)
            return;

        textField_idKlijenta.setText(column_idKlijenta.getCellData(i).toString());
        textField_adresa.setText(columnAdresa.getCellData(i));
        textField_brojTelefona.setText(column_brojTelefona.getCellData(i));
        textField_nazivFirme.setText(column_nazivFirme.getCellData(i));
        myLabel.setText(column_jmbDispecera.getCellData(i));

    }
    @FXML
    void azurirajKlijenta(ActionEvent event) {

        Integer idKlijenta = Integer.parseInt(textField_idKlijenta.getText());
        String adresa = textField_adresa.getText();
        String brojTelefona = textField_brojTelefona.getText();
        String nazivFirme = textField_nazivFirme.getText();
        String dispecer_zaposleni_jmb = myLabel.getText();

        Klijent klijent = new Klijent(idKlijenta, adresa, brojTelefona, nazivFirme,dispecer_zaposleni_jmb);
        KlijentController.azurirajZadatogKlijenta(klijent);

        initializePomocna();
        filter();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
        filter();
        initializeImena();

    }
    public void initializePomocna() {
        List<Klijent> klijenti = KlijentController.selectAll();
        ObservableList<Klijent> obsD = FXCollections.observableArrayList(klijenti);
        table_klijenti.setItems(obsD);
        column_idKlijenta.setCellValueFactory(new PropertyValueFactory<>("idKlijenta"));
        column_nazivFirme.setCellValueFactory(new PropertyValueFactory<>("nazivFirme"));
        columnAdresa.setCellValueFactory(new PropertyValueFactory<>("adresa"));
        column_brojTelefona.setCellValueFactory(new PropertyValueFactory<>("brojTelefona"));
        column_jmbDispecera.setCellValueFactory(new PropertyValueFactory<>("dispecer_zaposleni_jmb"));
    }
    public void filter()
    {
        List<Klijent> klijenti = KlijentController.selectAll();
        ObservableList<Klijent> obsD = FXCollections.observableArrayList(klijenti);
        table_klijenti.setItems(obsD);
        column_idKlijenta.setCellValueFactory(new PropertyValueFactory<>("idKlijenta"));
        column_nazivFirme.setCellValueFactory(new PropertyValueFactory<>("nazivFirme"));
        columnAdresa.setCellValueFactory(new PropertyValueFactory<>("adresa"));
        column_brojTelefona.setCellValueFactory(new PropertyValueFactory<>("brojTelefona"));

        FilteredList<Klijent> fld = new FilteredList<>(obsD, b -> true);
        textfield_pretraga.textProperty().addListener((observable, oldValue, newValue) -> {
            fld.setPredicate(klijent -> {
                if(newValue == null || newValue.isEmpty())
                {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if(klijent.getNazivFirme().toLowerCase().indexOf(lowerCaseFilter) != -1)
                    return true;
                else
                    return false;
            });

            SortedList<Klijent> slp = new SortedList<>(fld);
            slp.comparatorProperty().bind(table_klijenti.comparatorProperty());
            table_klijenti.setItems(slp);
        });
    }
    public static String pronadjiNazivFirmeKlijentaZaId(List<Klijent> listaKlijenata, Integer trazeniIdKlijenta) {
        for (Klijent klijent : listaKlijenata) {
            if (klijent.getIdKlijenta().equals(trazeniIdKlijenta)) {
                return klijent.getNazivFirme();
            }
        }
        return null;
    }

}
