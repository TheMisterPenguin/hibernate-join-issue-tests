/*
 * Copyright (c) 2026
 * Lavigne – Groupe Exacompta Clairefontaine.
 * Tous droits réservés.
 * Siège social : 6 Rue Dewoitine, 78140 Vélizy-Villacoublay, France
 */

package org.hibernate.bugs;

import jakarta.persistence.*;

/**
 */
@Entity
@Table(name="person_name")
@DiscriminatorValue("PERSON_NAME")
@PrimaryKeyJoinColumn(name="id")
public class PersonName extends PartyName {

    @Column(name="first_name")
    private String firstName;
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    @Column(name="last_name")
    private String lastName;
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
}

