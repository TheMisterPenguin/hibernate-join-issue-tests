/*
 * Copyright (c) 2026
 * Lavigne – Groupe Exacompta Clairefontaine.
 * Tous droits réservés.
 * Siège social : 6 Rue Dewoitine, 78140 Vélizy-Villacoublay, France
 */

package org.hibernate.bugs;

import jakarta.persistence.*;

import java.io.Serializable;

/**
 * documentation
 */
@Entity
@Table(name="base")
@Inheritance(strategy=InheritanceType.JOINED)
@DiscriminatorColumn(name="type_name", discriminatorType=DiscriminatorType.STRING, length=255)
public abstract class Base implements Serializable {

    @Id
    @Column(name="id", length = 36, columnDefinition = "CHAR(36)")
    private String id;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    @Column(name="type_name", insertable=false, updatable=false)
    private String typeName;
    public String getTypeName() { return typeName; }
}
