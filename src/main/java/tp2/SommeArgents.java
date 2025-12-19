package tp2;

import java.util.ArrayList;

public class SommeArgents {
  private final ConvertisseurTaux convertisseur;
  private final String deviseCible;

  public SommeArgents(String deviseCible) {
    this(deviseCible, null);
  }

  public SommeArgents(String deviseCible, ConvertisseurTaux convertisseur) {
    if (deviseCible == null || deviseCible.trim().isEmpty()) {
      throw new IllegalArgumentException("devise cible obligatoire");
    }
    this.deviseCible = deviseCible;
    this.convertisseur = convertisseur;
  }

  public int total(ArrayList<Argent> argents) {
    if (argents == null || argents.isEmpty()) {
      return 0;
    }
    double total = 0.0;
    for (Argent argent : argents) {
      if (argent == null) {
        continue;
      }
      if (deviseCible.equals(argent.getDevise())) {
        total += argent.getMontant();
      } else {
        total += argent.getMontant() * taux(argent.getDevise());
      }
    }
    return (int) Math.round(total);
  }

  private double taux(String source) {
    if (convertisseur != null) {
      return convertisseur.taux(source, deviseCible);
    }
    return TauxDeChange.taux(source, deviseCible);
  }
}
