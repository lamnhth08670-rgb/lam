import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class namnhuanTest {
    private namnhuan nn;
@BeforeEach
    void setup(){
    nn = new namnhuan();
}
@Test
    public void hople(){
    assertTrue(nn.namnhuan(2024));
}
@Test
    public void khonghople(){
    assertThrows(IllegalArgumentException.class,() -> nn.namnhuan(99999));
}
@Test
    public void khonghople1(){
    assertFalse(nn.namnhuan(1999));
}
@Test
    public void hople1(){
    assertTrue(nn.namnhuan(2044));
}
@Test
    public void hople2(){
    assertTrue(nn.namnhuan(4444));
}
}