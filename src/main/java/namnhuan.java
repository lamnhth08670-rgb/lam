public class namnhuan {
    public boolean namnhuan(int nn){
        if(nn < 1 || nn > 9999){
            throw new IllegalArgumentException("loi");
        }
        if(nn % 400 == 0 || (nn % 4 == 0 && nn % 100 !=0)){
            return true;
        }else{
            return false;
        }

    }
}
