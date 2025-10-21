package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.DispecerController;
import com.example.dbcontroller.KlijentController;
import com.example.dbcontroller.PrevoznikController;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Prevoznik;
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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerPrevoznik implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Button button_azurirajPrevoznika;

    @FXML
    private Button button_dodajPrevoznika;

    @FXML
    private Button button_pocetna;

    @FXML
    private ChoiceBox<String> choiceBox_dispecerIme;

    @FXML
    private TableColumn<Prevoznik, String> column_adresaPrevoznika;

    @FXML
    private TableColumn<Prevoznik, String> column_brojTelefonaPrevoznika;

    @FXML
    private TableColumn<Prevoznik, Integer> column_idPrevoznika;

    @FXML
    private TableColumn<Dispecer, String> column_jmbDispecera;

    @FXML
    private TableColumn<Prevoznik, String> column_nazivPrevoznika;
    @FXML
    private TableView<Prevoznik> table_prevoznici;

    @FXML
    private Label label_imeDispecera;

    @FXML
    private Label label_jmbDispecera;

    @FXML
    private TextField textField_adresaPrevoznika;

    @FXML
    private TextField textField_brojTelefonaPrevoznika;

    @FXML
    private TextField textField_idPrevoznika;

    @FXML
    private TextField textField_nazivPrevoznika;

    @FXML
    private TextField textField_pretraga;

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
        filter();
        initializeImena();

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
//        System.out.println("Metoda initialize() je pozvana.");

        choiceBox_dispecerIme.getItems().addAll(jmbSvihDispecera);
        choiceBox_dispecerIme.setOnAction(this::choiceBoxSelected);

    }

    @FXML
    private void choiceBoxSelected(ActionEvent event) {
        String selektovaniJmb = choiceBox_dispecerIme.getValue();
        label_jmbDispecera.setText(selektovaniJmb);
        String ime=ControllerDispecer.pronadjiImeZaJMB(DispecerController.selectAll(), selektovaniJmb);
        label_imeDispecera.setText(ime);
    }
    @FXML
    void dodajPrevoznika(ActionEvent event) {

        String nazivPrevoznika = textField_nazivPrevoznika.getText();
        String brojTelefona = textField_brojTelefonaPrevoznika.getText();
        String adresaPrevoznika=textField_adresaPrevoznika.getText();
        String jmb=label_jmbDispecera.getText();

        Prevoznik prevoznik = new Prevoznik(nazivPrevoznika, brojTelefona,adresaPrevoznika,jmb);
        PrevoznikController.dodajNovogPrevoznika(prevoznik);

        initializePomocna();
        filter();
    }
    @FXML
    public void preuzmiIzabranogPrevoznika(MouseEvent event)
    {
        int i = table_prevoznici.getSelectionModel().getSelectedIndex();
        if(i <= -1)
            return;

        textField_idPrevoznika.setText(column_idPrevoznika.getCellData(i).toString());
        textField_nazivPrevoznika.setText(column_nazivPrevoznika.getCellData(i));
        textField_brojTelefonaPrevoznika.setText(column_brojTelefonaPrevoznika.getCellData(i));
        textField_adresaPrevoznika.setText(column_adresaPrevoznika.getCellData(i));
        label_jmbDispecera.setText(column_jmbDispecera.getCellData(i));

    }
    @FXML
    void azurirajPrevoznika(ActionEvent event) {

        Integer idPrevoznika= Integer.parseInt(textField_idPrevoznika.getText());
        String nazivPrevoznika = textField_nazivPrevoznika.getText();
        String brojTelefonaPrevoznika = textField_brojTelefonaPrevoznika.getText();
        String adresaPrevoznika = textField_adresaPrevoznika.getText();
        String dispecer_zaposleni_jmb = label_jmbDispecera.getText();

        Prevoznik prevoznik = new Prevoznik(idPrevoznika, nazivPrevoznika, brojTelefonaPrevoznika, adresaPrevoznika,dispecer_zaposleni_jmb);

        PrevoznikController.azurirajZadatogPrevoznika(prevoznik);

        initializePomocna();
        filter();
    }

    public void initializePomocna() {
        List<Prevoznik> prevoznici = PrevoznikController.selectAll();
        ObservableList<Prevoznik> obsD = FXCollections.observableArrayList(prevoznici);
        table_prevoznici.setItems(obsD);
        column_idPrevoznika.setCellValueFactory(new PropertyValueFactory<>("idPrevoznika"));
        column_nazivPrevoznika.setCellValueFactory(new PropertyValueFactory<>("nazivPrevoznika"));
        column_brojTelefonaPrevoznika.setCellValueFactory(new PropertyValueFactory<>("brojTelefona"));
        column_adresaPrevoznika.setCellValueFactory(new PropertyValueFactory<>("adresaPrevoznika"));
        column_jmbDispecera.setCellValueFactory(new PropertyValueFactory<>("dispecer_zaposleni_jmb"));
    }
    public void filter()
    {
        List<Prevoznik> prevoznici = PrevoznikController.selectAll();
        ObservableList<Prevoznik> obsD = FXCollections.observableArrayList(prevoznici);
        table_prevoznici.setItems(obsD);
        column_idPrevoznika.setCellValueFactory(new PropertyValueFactory<>("idPrevoznika"));
        column_nazivPrevoznika.setCellValueFactory(new PropertyValueFactory<>("nazivPrevoznika"));
        column_brojTelefonaPrevoznika.setCellValueFactory(new PropertyValueFactory<>("brojTelefona"));
        column_adresaPrevoznika.setCellValueFactory(new PropertyValueFactory<>("adresaPrevoznika"));
        column_jmbDispecera.setCellValueFactory(new PropertyValueFactory<>("dispecer_zaposleni_jmb"));

        FilteredList<Prevoznik> fld = new FilteredList<>(obsD, b -> true);
        textField_pretraga.textProperty().addListener((observable, oldValue, newValue) -> {
            fld.setPredicate(prevoznik -> {
                if(newValue == null || newValue.isEmpty())
                {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if(prevoznik.getNazivPrevoznika().toLowerCase().indexOf(lowerCaseFilter) != -1)
                    return true;
                else
                    return false;
            });

            SortedList<Prevoznik> slp = new SortedList<>(fld);
            slp.comparatorProperty().bind(table_prevoznici.comparatorProperty());
            table_prevoznici.setItems(slp);
        });
    }
}
