package com.atelier.prototype.registry;

import com.atelier.prototype.model.Personnage;
import java.util.HashMap;
import java.util.Map;

/**
 * Registre de prototypes : stocke un prototype par type et fournit des clones.
 */
public class RegistrePrototype {

    private final Map<String, Personnage> prototypes = new HashMap<>();

    public void enregistrer(String cle, Personnage prototype) {
        prototypes.put(cle, prototype);
    }

    public Personnage obtenir(String cle) {
        Personnage proto = prototypes.get(cle);
        if (proto == null) throw new IllegalArgumentException("Prototype inconnu : " + cle);
        return proto.cloner();
    }

    public Map<String, Personnage> getTousLesPrototypes() {
        return prototypes;
    }
}
