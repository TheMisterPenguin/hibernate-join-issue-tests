/*
 * Copyright (c) 2026
 * Lavigne – Groupe Exacompta Clairefontaine.
 * Tous droits réservés.
 * Siège social : 6 Rue Dewoitine, 78140 Vélizy-Villacoublay, France
 */

package org.hibernate.bugs;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

/**
 */
@Entity
@Table(name="unstructured_name")
@DiscriminatorValue("UNSTRUCTURED_NAME")
@PrimaryKeyJoinColumn(name="id")
public class UnstructuredName extends PartyName {

}


