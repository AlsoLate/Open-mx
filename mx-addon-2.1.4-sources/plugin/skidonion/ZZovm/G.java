package skidonion.ZZovm;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.ResourceBundle;
import java.util.concurrent.ExecutorService;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import skidonion.ZZovm.___.____;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:skidonion/ZZovm/G.class */
public class G extends JPanel {
    private final ResourceBundle pE = ResourceBundle.getBundle("tech.skidonion.verification.lang");
    private final JFrame pF;
    private PipedInputStream pG;
    private PipedOutputStream pH;
    private boolean pI;
    private static final ExecutorService pJ = null;
    private JLabel pK;
    private JTextField pL;
    private JLabel pM;
    private JPasswordField pN;
    private JButton pO;
    private JLabel pP;
    private JLabel pQ;
    private JLabel pR;

    public G(JFrame jFrame) {
        this.pF = jFrame;
        m1590do();
        da();
    }

    private native void da();

    public native int db();

    private native void dc(ActionEvent actionEvent);

    private native void dd();

    private native void de(MouseEvent mouseEvent);

    private native void df(MouseEvent mouseEvent);

    private native void dg(MouseEvent mouseEvent);

    private native void dh(MouseEvent mouseEvent);

    private native void di(MouseEvent mouseEvent);

    private native void dj(MouseEvent mouseEvent);

    private native void dk(MouseEvent mouseEvent);

    private native void dl(MouseEvent mouseEvent);

    private native void dm(MouseEvent mouseEvent);

    private native void dn(KeyEvent keyEvent);

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private native void m1590do();

    private native /* synthetic */ void dp(ActionEvent actionEvent);

    private static native /* synthetic */ Thread dq(Runnable runnable);

    static native /* synthetic */ void dr(G g, KeyEvent keyEvent);

    static native /* synthetic */ void ds(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dt(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void du(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dv(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dw(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dx(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dy(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dz(G g, MouseEvent mouseEvent);

    static native /* synthetic */ void dA(G g, MouseEvent mouseEvent);

    static {
        ___.___(508, G.class);
        ____.___508_280(G.class);
    }
}
