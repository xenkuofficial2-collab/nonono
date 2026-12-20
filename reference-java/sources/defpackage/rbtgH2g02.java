package defpackage;

import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final /* synthetic */ class rbtgH2g02 implements Runnable {
    public final /* synthetic */ cqCa4kJ AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ rbtgH2g02(cqCa4kJ cqca4kj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = cqca4kj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        cqCa4kJ cqca4kj = this.AAWjF6fH;
        switch (i) {
            case 0:
                MeRGqQgH meRGqQgH = (MeRGqQgH) cqca4kj.pCMOplmOO.ezDzCv6();
                l9r0jK l9r0jk = cqca4kj.f6rOkeW;
                w42 HFMOOd6dn = meRGqQgH.HFMOOd6dn(l9r0jk.K9OlLG());
                VEpzW vEpzW = cqca4kj.ADIKda;
                HFMOOd6dn.ul9uLJUM((Executor) vEpzW.ezDzCv6(), new UI_UCRH6ME(17, l9r0jk));
                HFMOOd6dn.ezDzCv6((Executor) vEpzW.ezDzCv6(), new PoseTrack_SidGeT8(18));
                break;
            default:
                l9r0jK l9r0jk2 = cqca4kj.f6rOkeW;
                ArrayList UgSSdblux = l9r0jk2.UgSSdblux();
                int size = UgSSdblux.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = UgSSdblux.get(i2);
                    i2++;
                    File file = (File) obj;
                    if (file.listFiles() != null) {
                        for (File file2 : file.listFiles()) {
                            File file3 = new File(file2, "stale.tmp");
                            if (file3.exists() && System.currentTimeMillis() - file3.lastModified() > l9r0jK.l844Z) {
                                l9r0jK.pCMOplmOO(file2);
                            }
                        }
                    }
                }
                ArrayList UgSSdblux2 = l9r0jk2.UgSSdblux();
                int size2 = UgSSdblux2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = UgSSdblux2.get(i3);
                    i3++;
                    File file4 = (File) obj2;
                    if (file4.listFiles() != null) {
                        l9r0jK.HFMOOd6dn(file4);
                        long whjgU = l9r0jK.whjgU(file4, false);
                        if (l9r0jk2.whjgU.f6rOkeW() != whjgU) {
                            try {
                                new File(new File(file4, String.valueOf(whjgU)), "stale.tmp").createNewFile();
                            } catch (IOException unused) {
                                l9r0jK.ezDzCv6.whjgU("Could not write staleness marker.", new Object[0]);
                            }
                        }
                        for (File file5 : file4.listFiles()) {
                            l9r0jK.HFMOOd6dn(file5);
                        }
                    }
                }
                if (new File(l9r0jk2.ul9uLJUM(), "_tmp").exists()) {
                    for (File file6 : new File(l9r0jk2.ul9uLJUM(), "_tmp").listFiles()) {
                        if (System.currentTimeMillis() - file6.lastModified() > l9r0jK.ul9uLJUM) {
                            l9r0jK.pCMOplmOO(file6);
                        } else {
                            l9r0jK.HFMOOd6dn(file6);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
