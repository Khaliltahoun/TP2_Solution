package tp2;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

@RunWith(PowerMockRunner.class)
@PrepareForTest(C.class)
public class CTestPowerMock {
  @Test
  public void mockStatiqueM1() {
    PowerMockito.mockStatic(C.class);
    when(C.m1()).thenReturn(7);

    assertEquals(7, C.m1());
  }

  @Test
  public void mockFinalM2() {
    C mockC = PowerMockito.mock(C.class);
    when(mockC.m2(3)).thenReturn(99);

    assertEquals(99, mockC.m2(3));
  }
}
