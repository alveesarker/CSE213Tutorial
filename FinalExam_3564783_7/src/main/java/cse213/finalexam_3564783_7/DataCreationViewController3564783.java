package cse213.finalexam_3564783_7;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class DataCreationViewController3564783 {
    @javafx.fxml.FXML
    private TextField userNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private TextField userIDTextField;
    @javafx.fxml.FXML
    private CheckBox isEmployeeCheckBox;
    @javafx.fxml.FXML
    private DatePicker dateOfBirthDatePicker;
    @javafx.fxml.FXML
    private DatePicker dateOfExpiryDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> bloodGroupComboBox;
    @javafx.fxml.FXML
    private Label dummyLabelNOTtoUse;

    @javafx.fxml.FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Student", "Faculty", "NonFaculty", "Trustee");
        bloodGroupComboBox.getItems().addAll("A+", "B+", "AB+", "O+");
    }

    @javafx.fxml.FXML
    public void goToNextSceneButton(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplication.class.getResource("DataProcessingView1234567.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage nextStage =(Stage) ((Node) actionEvent.getSource()).getScene().getWindow() ;
            nextStage.setTitle("Data Processing View");
            nextStage.setScene(nextScene);
            nextStage.show();
        }
        catch(Exception e){
            //
        }
    }

    @javafx.fxml.FXML
    public void validateAndNewIUBSmartCardButton(ActionEvent actionEvent) {
        //Validation
        if (userTypeComboBox.getValue().equals("Student") || userTypeComboBox.getValue().equals("Trustee")) {
            if (isEmployeeCheckBox.isSelected()) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("For Student or Trustee isEmployee cannot be true!");
                a.showAndWait();
                return;
            }
        }

        if (dateOfExpiryDatePicker.getValue() == null || dateOfExpiryDatePicker.getValue().isBefore(LocalDate.now())) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("dateOfExpiry can’t be empty or a previous date");
                a.showAndWait();
                return;
        }

//        String userId, String name, String userType, LocalDate dateOfBirth,
//                LocalDate dateOfExpiry, String bloodGroup, boolean isEmployee
        IUBSmartCard iubSmartCard = new IUBSmartCard(
                userIDTextField.getText(),
                userNameTextField.getText(),
                userTypeComboBox.getValue(),
                dateOfBirthDatePicker.getValue(),
                dateOfExpiryDatePicker.getValue(),
                bloodGroupComboBox.getValue(),
                isEmployeeCheckBox.isSelected()
        );




        File file = new File("IUBSmartCard.bin");
        boolean exists = file.exists();

        try {
            FileOutputStream fos = new FileOutputStream(file, true);
            ObjectOutputStream oos = exists ? new AppendableObjectOutputStream(fos) : new ObjectOutputStream(fos);
            oos.writeObject(iubSmartCard);

        } catch (IOException e) {
            //
        }
    }
}