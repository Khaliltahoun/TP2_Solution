package tp2;

import static org.junit.Assert.assertEquals;
import static org.mockito.AdditionalMatchers.gt;
import static org.mockito.AdditionalMatchers.leq;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class InterfaceIMockTest {
  @Mock
  private I mockI;

  @Test
  public void valeurParDefautMethodeInt() throws Exception {
    assertEquals(0, mockI.methodeInt());
  }

  @Test
  public void retoursSuccessifsEtVerify() throws Exception {
    when(mockI.methodeInt()).thenReturn(1, 2, 3, 4);

    assertEquals(1, mockI.methodeInt());
    assertEquals(2, mockI.methodeInt());
    assertEquals(3, mockI.methodeInt());
    assertEquals(4, mockI.methodeInt());

    verify(mockI, times(4)).methodeInt();

    assertEquals(4, mockI.methodeInt());
    assertEquals(4, mockI.methodeInt());
  }

  @Test(expected = Exception.class)
  public void methodeIntLanceException() throws Exception {
    when(mockI.methodeInt()).thenThrow(new Exception("boom"));
    mockI.methodeInt();
  }

  @Test(expected = Exception.class)
  public void methodeVoidLanceException() throws Exception {
    doThrow(new Exception("boom")).when(mockI).methodeVoid();
    mockI.methodeVoid();
  }

  @Test
  public void parametresSpecifiques() {
    when(mockI.methodeParam(3)).thenReturn(3);
    when(mockI.methodeParam(5)).thenReturn(10);

    assertEquals(0, mockI.methodeParam(1));
    assertEquals(3, mockI.methodeParam(3));
    assertEquals(10, mockI.methodeParam(5));
  }

  @Test
  public void matchersEntiers() {
    when(mockI.methodeParam(gt(10))).thenReturn(42);
    when(mockI.methodeParam(leq(10))).thenReturn(0);

    assertEquals(0, mockI.methodeParam(10));
    assertEquals(42, mockI.methodeParam(11));
  }

  @Test
  public void matchersListes() {
    when(mockI.methodeParamArrayList(argThat(l -> l != null && (l.contains("42") || l.size() == 1))))
        .thenReturn(42);

    ArrayList<String> listeTailleUn = new ArrayList<String>();
    listeTailleUn.add("x");

    ArrayList<String> listeAvec42 = new ArrayList<String>();
    listeAvec42.add("42");
    listeAvec42.add("x");

    ArrayList<String> listeVide = new ArrayList<String>();

    assertEquals(42, mockI.methodeParamArrayList(listeTailleUn));
    assertEquals(42, mockI.methodeParamArrayList(listeAvec42));
    assertEquals(0, mockI.methodeParamArrayList(listeVide));
  }
}
