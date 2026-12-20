package defpackage;

import android.content.Context;
import android.os.Binder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class lp0 implements Runnable {
    public static Boolean O6GpiiET;
    public final vQk05GH AAWjF6fH;
    public final Context ADIKda;
    public final ku K9OlLG;
    public final a90 LyrUgTu;
    public final List wZgCypW;
    public int yzolvGg;
    public static final Object qLct9R1Ik = new Object();
    public static final Object rj2oTU = new Object();
    public static final Object rGxYDgGQl = new Object();
    public final pp0 QVd7WzeM = sp0.efpUr();
    public String ETXmI = "";
    public boolean VqSO4Lt = false;

    public lp0(Context context, vQk05GH vqk05gh, a90 a90Var, un unVar, ku kuVar) {
        this.ADIKda = context;
        this.AAWjF6fH = vqk05gh;
        this.LyrUgTu = a90Var;
        this.K9OlLG = kuVar;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rRSBiCem)).booleanValue()) {
            this.wZgCypW = UI_d22.lfEweIeJ();
        } else {
            d41 d41Var = h41.AAWjF6fH;
            this.wZgCypW = l51.yzolvGg;
        }
    }

    public static boolean f6rOkeW() {
        boolean booleanValue;
        synchronized (qLct9R1Ik) {
            try {
                if (O6GpiiET == null) {
                    if (((Boolean) vd.whjgU.udFZ2CUi()).booleanValue()) {
                        O6GpiiET = Boolean.valueOf(Math.random() < ((Double) vd.f6rOkeW.udFZ2CUi()).doubleValue());
                    } else {
                        O6GpiiET = Boolean.FALSE;
                    }
                }
                booleanValue = O6GpiiET.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] whjgU;
        if (f6rOkeW()) {
            Object obj = rj2oTU;
            synchronized (obj) {
                try {
                    if (((sp0) this.QVd7WzeM.AAWjF6fH).nccOKIk2y() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            pp0 pp0Var = this.QVd7WzeM;
                            whjgU = ((sp0) pp0Var.ezDzCv6()).whjgU();
                            pp0Var.whjgU();
                            ((sp0) pp0Var.AAWjF6fH).YjE2wtb2();
                        }
                        md0 md0Var = new md0((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IFeBVD), 60000, new HashMap(), whjgU, "application/x-protobuf");
                        Context context = this.ADIKda;
                        String str = this.AAWjF6fH.ADIKda;
                        Binder.getCallingUid();
                        new Net_M1A8Hm7(13, context, str, null, false).K9OlLG(md0Var);
                    } catch (Exception e) {
                        if ((e instanceof gc0) && ((gc0) e).ADIKda == 3) {
                            return;
                        }
                        h32.YjE2wtb2.pCMOplmOO.l844Z("CuiMonitor.sendCuiPing", e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void whjgU(jp0 jp0Var) {
        kq.f6rOkeW.f6rOkeW(new UI_ut(this, 21, jp0Var));
    }
}
