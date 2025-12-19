package tp2;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

import org.junit.Test;

public class ASpyTest {
  @Test
  public void comportementSpyEtVerification() {
    A spyA = spy(new A());

    assertEquals(42, spyA.m1());
    assertEquals(9, spyA.m2(3));

    verify(spyA).m1();
    verify(spyA).m2(3);
  }

  @Test
  public void m2MockePour42() {
    A spyA = spy(new A());

    doReturn(0).when(spyA).m2(42);

    assertEquals(4, spyA.m2(2));
    assertEquals(0, spyA.m2(42));
    assertEquals(25, spyA.m2(5));
  }
}
