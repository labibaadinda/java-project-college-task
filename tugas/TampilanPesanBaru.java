package implementasi_pbo;
import java.util.*;
import implementasi_pbo.Button;
import implementasi_pbo.Label;



public class TampilanPesanBaru{

    public Label labelTo;
    public Label labelFrom;
    public Label labelKetik;
    public Button Bsend;
    public Button Bdelete;
	
    public TampilanPesanBaru() {
		Bdelete = new Button();
		Bsend = new Button();
		labelTo = new Label("To :");
		labelFrom = new Label("From :");
		labelKetik = new Label("pesan :");
    }

    public Label getPesan() {
        return labelKetik;
    }


    public Label getPenerima() {
        return labelTo;
    }


    public Label getPengirim() {
        return labelFrom;
    }

    public boolean isBdeleteclicked() {
		return Bdelete.setClicked;
    }

    public boolean isBsendclicked() {
		return Bsend.setClicked;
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