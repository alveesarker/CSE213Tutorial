package cse213.finalexam_3564783_7;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class DataProcessingViewController3564783
{
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, LocalDate> dateOfBirthCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> userTypeCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> bloodGroupCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, LocalDate> dateOfExpiryCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> nameCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, Boolean> isEmployeeCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> userIDCol;
    @javafx.fxml.FXML
    private Label DummyLabelNOTtoUse;
    @javafx.fxml.FXML
    private ComboBox<String> bloodGroupComboBox;
    @javafx.fxml.FXML
    private TableView<IUBSmartCard> smartCardTableView;

    @javafx.fxml.FXML
    public void initialize() {
        bloodGroupCol.setCellValueFactory(new PropertyValueFactory<>("bloodGroup"));
        dateOfBirthCol.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
        dateOfExpiryCol.setCellValueFactory(new PropertyValueFactory<>("dateOfExpiry"));
        isEmployeeCol.setCellValueFactory(new PropertyValueFactory<>("employee"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        userIDCol.setCellValueFactory(new PropertyValueFactory<>("userId"));
        userTypeCol.setCellValueFactory(new PropertyValueFactory<>("userType"));

        userTypeComboBox.getItems().addAll("Student", "Faculty", "NonFaculty", "Trustee");
        bloodGroupComboBox.getItems().addAll("A+", "B+", "AB+", "O+");
    }

    @javafx.fxml.FXML
    public void loadTableWihtMatchedObjectButton(ActionEvent actionEvent) {
        smartCardTableView.getItems().clear();

        File file = new File("IUBSmartCard.bin");
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while(true){
                try{
                    IUBSmartCard iubSmartCard = (IUBSmartCard) ois.readObject();
                    if (userTypeComboBox.getValue().equals(iubSmartCard.getUserType()) && bloodGroupComboBox.getValue().equals(iubSmartCard.getBloodGroup())){
                        smartCardTableView.getItems().add(iubSmartCard);
                    }
                } catch (EOFException e){
                    break;
                }
            }

        } catch (IOException | ClassNotFoundException e){
            //
        }
    }
}