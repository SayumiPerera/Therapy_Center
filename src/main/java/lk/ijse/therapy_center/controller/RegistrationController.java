package lk.ijse.therapy_center.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import lk.ijse.therapy_center.bo.BOFactory;
import lk.ijse.therapy_center.bo.custom.PatientBO;
import lk.ijse.therapy_center.bo.custom.RegistrationBO;
import lk.ijse.therapy_center.bo.custom.TherapyProgramBO;
import lk.ijse.therapy_center.tm.RegistrationTM;
import org.w3c.dom.Text;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class RegistrationController {

//    @FXML
//    private Button BtnDelete;
//
//    @FXML
//    private Button BtnPayment;
//
//    @FXML
//    private Button BtnRegister;
//
//    @FXML
//    private Button BtnReset;
//
//    @FXML
//    private Button BtnUpdate;
//
//    @FXML
//    private Button BtnViewAll;
//
//    @FXML
//    private ComboBox<String > CmbPatient;
//
//    @FXML
//    private ComboBox<String> CmbTherapyPrograms;
//
//    @FXML
//    private TableColumn<RegistrationTM, Double> ColAdvance;
//
//    @FXML
//    private TableColumn<RegistrationTM, LocalDate> ColDate;
//
//    @FXML
//    private TableColumn<RegistrationTM, String> ColFee;
//
//    @FXML
//    private TableColumn<RegistrationTM, String> ColId;
//
//    @FXML
//    private TableColumn<RegistrationTM, String> ColPatient;
//
//    @FXML
//    private TableColumn<RegistrationTM, String> ColPatientId;
//
//
//    @FXML
//    private TableColumn<RegistrationTM, String> ColProgram;
//    @FXML
//    private TableColumn<RegistrationTM, String> ColProgramId;
//
//    @FXML
//    private TableView<RegistrationTM> TblRegistration;
//
//    @FXML
//    private Text TextDate;
//
//    @FXML
//    private TextField TxtBalance;
//
//    @FXML
//    private TextField TxtIdName;
//
//    @FXML
//    private Text TxtProId;
//
//    @FXML
//    private Text TxtFee;
//
//    @FXML
//    private Text TxtRegId;
//
//    @FXML
//    private AnchorPane root;
//
//    TherapyProgramBO therapyProgramBO = BOFactory.getBoFactory().getBO(BOFactory.BOTypes.THERAPY_PROGRAM);
//    RegistrationBO registrationBO = BOFactory.getBoFactory().getBO(BOFactory.BOTypes.REGISTRATION);
//    PatientBO patientBO = BOFactory.getBoFactory().getBO(BOFactory.BOTypes.PATIENT);
//
//    @FXML
//    void BtnDeleteOnAction(ActionEvent event) {
//    }
//
//    @FXML
//    void BtnPaymentOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void BtnRegisterOnAction(ActionEvent event) {
//    }
//
//    @FXML
//    void BtnResetOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void BtnUpdateOnAction(ActionEvent event) {
//    }
//
//    @FXML
//    void BtnViewAllOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void CmbPatientOnAction(ActionEvent event) {
//    }
//
//    @FXML
//    void CmbTherapyProgramsOnAction(ActionEvent event) {
//    }
//
//    @FXML
//    void TblRegistrationOnAction(MouseEvent event) {
//    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//    }
//    private void refreshPage() {
//    }
//
//    private void loadTableData() {
//    }
//
//    private void loadNextRegistrationId() {
//        String nextRegistrationId = registrationBO.getNextRegistrationId();
//        TxtRegId.setText(nextRegistrationId);
//    }
//
//    private void loadProgramNames() {
//        ArrayList<String> programNames = therapyProgramManageBO.getAllProgramsNames();
//        CmbTherapyPrograms.setItems(FXCollections.observableArrayList(programNames));
//    }
//
//    private void loadPatientNames() {
//        ArrayList<String> patientNames = patientManageBO.getAllPatientNames();
//        CmbPatient.setItems(FXCollections.observableArrayList(patientNames));
//    }

}
