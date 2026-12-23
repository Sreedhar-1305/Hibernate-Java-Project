package com.Kodnest.DepartmentHibernate;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// @Entity marks this class as a persistent Hibernate/JPA entity
@Entity
// @Table specifies the database table name mapped to this entity
@Table(name = "Department")
public class Department {

    // @Id marks this field as the primary key
    @Id
    // @GeneratedValue with IDENTITY lets MySQL auto-increment the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DepID")
    private int DepID;

    // @Column maps this field to the Depname column in the Department table
    @Column(name = "Depname")
    private String Depname;

    // @Column maps this field to the Deplocation column in the Department table
    @Column(name = "Deplocation")
    private String Deplocation;

    // @Column maps this field to the NumOfEmployees column in the Department table
    @Column(name = "NumOfEmployees")
    private int NumOfEmployees;

    // @Column maps this field to the NumOfBranches column in the Department table
    @Column(name = "NumOfBranches")
    private int NumOfBranches;

    // Default (no-argument) constructor required by Hibernate
    public Department() {
    }

    // Parameterized constructor without DepID (used when creating a new Department)
    public Department(String depname, String deplocation, int numOfEmployees, int numOfBranches) {
        this.Depname = depname;
        this.Deplocation = deplocation;
        this.NumOfEmployees = numOfEmployees;
        this.NumOfBranches = numOfBranches;
    }

    // Parameterized constructor with DepID (all fields)
    public Department(int depID, String depname, String deplocation, int numOfEmployees, int numOfBranches) {
        this.DepID = depID;
        this.Depname = depname;
        this.Deplocation = deplocation;
        this.NumOfEmployees = numOfEmployees;
        this.NumOfBranches = numOfBranches;
    }

    // Getters and Setters
    public int getDepID() {
        return DepID;
    }

    public void setDepID(int depID) {
        this.DepID = depID;
    }

    public String getDepname() {
        return Depname;
    }

    public void setDepname(String depname) {
        this.Depname = depname;
    }

    public String getDeplocation() {
        return Deplocation;
    }

    public void setDeplocation(String deplocation) {
        this.Deplocation = deplocation;
    }

    public int getNumOfEmployees() {
        return NumOfEmployees;
    }

    public void setNumOfEmployees(int numOfEmployees) {
        this.NumOfEmployees = numOfEmployees;
    }

    public int getNumOfBranches() {
        return NumOfBranches;
    }

    public void setNumOfBranches(int numOfBranches) {
        this.NumOfBranches = numOfBranches;
    }

    @Override
    public String toString() {
        return "Department{"
                + "DepID=" + DepID
                + ", Depname='" + Depname + '\''
                + ", Deplocation='" + Deplocation + '\''
                + ", NumOfEmployees=" + NumOfEmployees
                + ", NumOfBranches=" + NumOfBranches
                + '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(DepID, Depname, Deplocation, NumOfEmployees, NumOfBranches);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Department other = (Department) obj;
        return DepID == other.DepID
                && NumOfEmployees == other.NumOfEmployees
                && NumOfBranches == other.NumOfBranches
                && Objects.equals(Depname, other.Depname)
                && Objects.equals(Deplocation, other.Deplocation);
    }
}
