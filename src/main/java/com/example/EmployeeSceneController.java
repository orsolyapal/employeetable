package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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
    void initialize() {
        tblColEmpId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblColEmpName.setCellValueFactory(new PropertyValueFactory<>("name"));
        tblColEmpCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        tblColEmpSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        List<Employee> employeeList = new ArrayList<>(); 
        employeeList.add(new Employee(1, "Erős István", "Budapest", 500000));
        employeeList.add(new Employee(2, "Kiss István", "Szeged", 20000));
        employeeList.add(new Employee(3, "Nagy Géza", "Budapest", 1000000));
        employeeList.add(new Employee(4, "Szabó István", "Debrecen", 400000));
        employeeList.add(new Employee(5, "Horváth István", "Budapest", 800000));

        tblEmployee.getItems().addAll(employeeList);
    }
}
