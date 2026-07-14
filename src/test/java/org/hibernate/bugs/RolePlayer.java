/*
 * Copyright (c) 2026
 * Lavigne – Groupe Exacompta Clairefontaine.
 * Tous droits réservés.
 * Siège social : 6 Rue Dewoitine, 78140 Vélizy-Villacoublay, France
 */

package org.hibernate.bugs;

import jakarta.persistence.*;


import static jakarta.persistence.CascadeType.PERSIST;

/**
 */
@Entity
@Table(name="role_player")
public abstract class RolePlayer extends Base{

    @ManyToOne(fetch = FetchType.LAZY, cascade = {PERSIST})
    @JoinColumn(name="default_name_id", referencedColumnName="id", nullable = false)
    private PartyName defaultName;
    public PartyName getDefaultName() { return defaultName; }
    public void setDefaultName(PartyName defaultName) { this.defaultName = defaultName; }


}
