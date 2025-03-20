package com.pchousestore.Model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "FAULT")
public class Fault implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FAULT")
    private long idFault;

    @Column(name = "DESCRIPTION")
    private String description;

    public Fault() {
    }

    public Fault(String description) {
        this.description = description;
    }

    public long getIdFault() {
        return idFault;
    }

    public void setIdFault(long idFault) {
        this.idFault = idFault;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Fault{" + "idFault=" + idFault + ", description='" + description + '\'' + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fault fault = (Fault) obj;
        return idFault == fault.idFault;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(idFault);
    }
}
