package tp2;

public class Argent {
  private final int montant;
  private final String devise;

  public Argent(int montant, String devise) {
    if (devise == null || devise.trim().isEmpty()) {
      throw new IllegalArgumentException("devise obligatoire");
    }
    this.montant = montant;
    this.devise = devise;
  }

  public int getMontant() {
    return montant;
  }

  public String getDevise() {
    return devise;
  }
}
