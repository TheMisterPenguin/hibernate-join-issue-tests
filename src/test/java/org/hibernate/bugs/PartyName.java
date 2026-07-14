/*
 * Copyright (c) 2026
 * Lavigne – Groupe Exacompta Clairefontaine.
 * Tous droits réservés.
 * Siège social : 6 Rue Dewoitine, 78140 Vélizy-Villacoublay, France
 */

package org.hibernate.bugs;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


/**
 */
@Entity
@Table(name="party_name")
public abstract class PartyName extends Base{

    @Column(name="full_name")
    private String fullName;
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    @Column(name="short_name")
    private String shortName;
    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

}

