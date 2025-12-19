package tp2;

public final class TauxDeChange {
  private TauxDeChange() {
  }

  public static double taux(String source, String cible) {
    if (source == null || cible == null) {
      throw new IllegalArgumentException("devise manquante");
    }
    if (source.equals(cible)) {
      return 1.0;
    }
    return 2.0;
  }
}
