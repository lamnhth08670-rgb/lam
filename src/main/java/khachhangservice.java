import java.util.ArrayList;
import java.util.List;

public class khachhangservice {
    private List<khachhang> ds = new ArrayList<>();
    public void validate(khachhang kh){
        if (kh == null) {
            throw new IllegalArgumentException("Khách hàng không được null");
        }

        //  các trường không được để trống
        if (kh.getMakh() == null || kh.getMakh().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã Không được để trống");
        }

        if (kh.getHoten() == null || kh.getHoten().trim().isEmpty()) {
            throw new IllegalArgumentException("Ho ten khong duoc de trong");
        }

        if (kh.getHangthanhvien() == null || kh.getHangthanhvien().trim().isEmpty()) {
            throw new IllegalArgumentException("Hang thanh vien k dc de trong");
        }


        if (kh.getDiemtichluy() < 0 || kh.getDiemtichluy() > 10000) {
            throw new IllegalArgumentException("Điểm tích lũy phải từ 0 đến 10000");
        }
    }
    public boolean them(khachhang kh){
        validate(kh);
        for(khachhang s : ds){
            if (s.getMakh().equals(kh.getMakh())){
                throw new IllegalArgumentException("khong duoc trung ma");
            }
        }
        ds.add(kh);
        return true;
    }
    public boolean sua(khachhang khm){
        validate(khm);
        for(khachhang s : ds){
            if (s.getMakh().equals(khm.getMakh())){
                s.setHoten(khm.getHoten());
                return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay ma can sua");
    }
}
//jjjj