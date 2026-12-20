package defpackage;

import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import java.Ads_io.File;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class ja {
    public final boolean ezDzCv6;
    public final JFQRMx f6rOkeW;
    public final fc whjgU;

    public ja(JFQRMx jFQRMx) {
        this.whjgU = gc.BeCsUfuE();
        this.f6rOkeW = jFQRMx;
        this.ezDzCv6 = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JobcrRZ)).booleanValue();
    }

    public final synchronized void ezDzCv6(int i) {
        fc fcVar = this.whjgU;
        fcVar.whjgU();
        ((gc) fcVar.AAWjF6fH).JDp16();
        ArrayList lfEweIeJ = UI_d22.lfEweIeJ();
        fcVar.whjgU();
        ((gc) fcVar.AAWjF6fH).wDcZsq(lfEweIeJ);
        WorkMgr_w0 w0Var = new WorkMgr_w0(this.f6rOkeW, ((gc) fcVar.ezDzCv6()).whjgU());
        int i2 = i - 1;
        w0Var.AAWjF6fH = i2;
        synchronized (w0Var) {
            ((ExecutorService) ((JFQRMx) w0Var.ETXmI).ETXmI).execute(new UI_Q0IZm(29, w0Var));
        }
        s90.f6rOkeW("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i2, 10))));
    }

    public final synchronized void f6rOkeW(ia iaVar) {
        if (this.ezDzCv6) {
            try {
                iaVar.ezDzCv6(this.whjgU);
            } catch (NullPointerException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e);
            }
        }
    }

    public final synchronized String l844Z(int i) {
        StringBuilder sb;
        fc fcVar = this.whjgU;
        String IexGxNR = ((gc) fcVar.AAWjF6fH).IexGxNR();
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String encodeToString = Base64.encodeToString(((gc) fcVar.ezDzCv6()).whjgU(), 3);
        sb = new StringBuilder("id=");
        sb.append(IexGxNR);
        sb.append(",timestamp=");
        sb.append(elapsedRealtime);
        sb.append(",event=");
        sb.append(i - 1);
        sb.append(",data=");
        sb.append(encodeToString);
        sb.append("\n");
        return sb.toString();
    }

    public final synchronized void ul9uLJUM(int i) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(new File(externalStorageDirectory, "clearcut_events.txt").getPath()), true);
            try {
                try {
                    fileOutputStream.write(l844Z(i).getBytes());
                } catch (IOException unused) {
                    s90.f6rOkeW("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                        s90.f6rOkeW("Could not close Clearcut output stream.");
                    }
                }
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                    s90.f6rOkeW("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused4) {
            s90.f6rOkeW("Could not find file for Clearcut");
        }
    }

    public final synchronized void whjgU(int i) {
        if (this.ezDzCv6) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nt2w5kYj)).booleanValue()) {
                ul9uLJUM(i);
            } else {
                ezDzCv6(i);
            }
        }
    }

    public ja() {
        this.whjgU = gc.BeCsUfuE();
        this.ezDzCv6 = false;
        this.f6rOkeW = new JFQRMx(9);
    }
}
