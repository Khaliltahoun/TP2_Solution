package tp2;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

@RunWith(PowerMockRunner.class)
@PrepareForTest(TauxDeChange.class)
public class SommeArgentsTest {
  @Test
  public void totalAvecConvertisseurMocke() {
    ConvertisseurTaux convertisseur = mock(ConvertisseurTaux.class);
    when(convertisseur.taux("USD", "EUR")).thenReturn(0.5);

    SommeArgents somme = new SommeArgents("EUR", convertisseur);

    ArrayList<Argent> argents = new ArrayList<Argent>();
    argents.add(new Argent(10, "EUR"));
    argents.add(new Argent(10, "USD"));

    assertEquals(15, somme.total(argents));
  }

  @Test
  public void totalAvecTauxStatiqueMocke() {
    PowerMockito.mockStatic(TauxDeChange.class);
    when(TauxDeChange.taux("USD", "EUR")).thenReturn(2.0);

    SommeArgents somme = new SommeArgents("EUR");

    ArrayList<Argent> argents = new ArrayList<Argent>();
    argents.add(new Argent(10, "USD"));

    assertEquals(20, somme.total(argents));
  }
}
