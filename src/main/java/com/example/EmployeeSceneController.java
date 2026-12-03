package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class EmployeeSceneController {

    @FXML
    private TableColumn<Employee, String> tblColEmpCity;

    @FXML
    private TableColumn<Employee, Integer> tblColEmpId;

    @FXML
    private TableColumn<Employee, String> tblColEmpName;

    @FXML
    private TableColumn<Employee, Integer> tblColEmpSalary;

    @FXML
    private TableView<Employee> tblEmployee;

    @FXML
    private Button btnAddEmployee;

    @FXML
    private TextField txtFldCity;

    @FXML
    private TextField txtFldId;

    @FXML
    private TextField txtFldName;

    @FXML
    private TextField txtFldSalary;

    @FXML
    void initialize() {
        tblColEmpId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblColEmpName.setCellValueFactory(new PropertyValueFactory<>("name"));
        tblColEmpCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        tblColEmpSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        List<Employee> employeeList = new ArrayList<>(); 

        for(int i = 0; i < 25; i++) {
            employeeList.add(new Employee(i, "FirstName" + i + " LastName" + i, "City00" + i, 1000 * i));
        }

        tblEmployee.getItems().addAll(employeeList);
    }

    @FXML
    void onClickAddEmployeeBtn(ActionEvent event) {
        Employee employee = new Employee();
        
        //int id =tblEmployee.getItems().size();

        employee.setId(Integer.parseInt(txtFldId.getText()));
        employee.setName(txtFldName.getText());
        employee.setCity(txtFldCity.getText());
        employee.setSalary(Integer.parseInt(txtFldSalary.getText()));

        tblEmployee.getItems().add(employee);
        clearTextFields();
    }

    private void clearTextFields() {
        txtFldId.clear();
        txtFldName.clear();
        txtFldCity.clear();
        txtFldSalary.clear();
    }
}
