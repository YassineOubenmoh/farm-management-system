package com.farm.farm_management.models;

import com.farm.farm_management.enums.Role;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.UUID;

@EqualsAndHashCode(callSuper=true)
@SuperBuilder
@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    private String adminName;
    public Admin() {

    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminName='" + adminName + '\'' +
                '}';
    }




    @JsonManagedReference("admin_farm")
    @OneToMany(mappedBy = "admin")
    private List<Farm> farms;

    @JsonManagedReference("admin_node")
    @OneToMany(mappedBy = "admin")
    private List<Node> nodes;


    @JsonManagedReference("admin_sensor")
    @OneToMany(mappedBy = "admin")
    private List<Sensor> sensors;
}
