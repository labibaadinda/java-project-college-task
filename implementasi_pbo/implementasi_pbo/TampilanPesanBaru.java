import java.util.*;
public class TampilanPesanBaru{
    public Label labelTo;
    public Label labelFrom;
    public Label labelKetik;
    public Button Bsend;
    public Button Bdelete;
	
    public TampilanPesanBaru() {
		Bdelete = new Button();
		Bsend = new Button();
		labelTo = new Label("pengirim");
		labelFrom = new Label("penerima");
		labelKetik = new Label("pesan");
    }
    public String getPesan() {
        return labelKetik.getText();
    }
    public String getPenerima() {
        return labelTo.getText();
    }
    public String getPengirim() {
        return labelFrom.getText();
    }
    public boolean isBdeleteclicked() {
		return Bdelete.isClicked();
    }
    public boolean isBsendclicked() {
		return Bsend.isClicked();
    }
	public void resetPenerima() {
        labelTo = null;  
    }
    public void resetPengirim() {
        labelFrom = null;  
    }
    public void resetPesan() {
        labelKetik = null; 
    }
}