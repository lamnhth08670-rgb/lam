import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class khachhangserviceTest {
private khachhangservice khs;
    @BeforeEach
    void setUp() {
        khs = new khachhangservice();
    }
    @Test
    public void themthanhcong(){
        khachhang kh = new khachhang("th01", "nam", 16, 500, "vang");
        assertTrue(khs.them(kh));
    }
    @Test
    public void detrong(){
        khachhang kh = new khachhang("th02", "", 16, 500, "vang");
        assertFalse(khs.them(kh));
    }
    @Test
    public void biencong(){
        khachhang kh = new khachhang("th03", "nam", 16, 10001, "vang");
        assertFalse(khs.them(kh));
    }
    @Test
    public void bien(){
        khachhang kh = new khachhang("th04", "nam", 16, 10000, "vang");
        assertTrue(khs.them(kh));
    }
    @Test
    public void min(){
        khachhang kh = new khachhang("th04", "nam", 16, 0, "vang");
        assertTrue(khs.them(kh));
    }
}