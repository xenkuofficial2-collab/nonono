package defpackage;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class UI_qy implements y10, q10 {
    public final UI_zs AAWjF6fH;
    public final Context ADIKda;
    public final vQk05GH ETXmI;
    public boolean LyrUgTu;
    public final zm0 QVd7WzeM;
    public final UI_ke0 wZgCypW;
    public le0 yzolvGg;

    public UI_qy(Context context, UI_zs zsVar, zm0 zm0Var, vQk05GH vqk05gh, UI_ke0 ke0Var) {
        this.ADIKda = context;
        this.AAWjF6fH = zsVar;
        this.QVd7WzeM = zm0Var;
        this.ETXmI = vqk05gh;
        this.wZgCypW = ke0Var;
    }

    public final synchronized void f6rOkeW() {
        UI_zs zsVar;
        int i;
        int i2;
        try {
            zm0 zm0Var = this.QVd7WzeM;
            if (zm0Var.UhKhm3qDn && (zsVar = this.AAWjF6fH) != null) {
                Context context = this.ADIKda;
                h32 h32Var = h32.YjE2wtb2;
                h32Var.kYyJL6z.getClass();
                if (UI_ap.ul9uLJUM(context)) {
                    vQk05GH vqk05gh = this.ETXmI;
                    int i3 = vqk05gh.AAWjF6fH;
                    int i4 = vqk05gh.QVd7WzeM;
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 1 + String.valueOf(i4).length());
                    sb.append(i3);
                    sb.append(".");
                    sb.append(i4);
                    String sb2 = sb.toString();
                    l10 l10Var = zm0Var.ABtCvv;
                    String str = l10Var.Nz1TwXGk() + (-1) != 1 ? "javascript" : null;
                    if (l10Var.Nz1TwXGk() == 1) {
                        i = 2;
                        i2 = 3;
                    } else if (zm0Var.l844Z == 1) {
                        i = 3;
                        i2 = 1;
                    } else {
                        i = 1;
                        i2 = 1;
                    }
                    le0 QVd7WzeM = UI_ap.QVd7WzeM(i, i2, zsVar.f6rOkeW(), sb2, str, zm0Var.RJNeFuOXC);
                    this.yzolvGg = QVd7WzeM;
                    if (QVd7WzeM != null) {
                        MLInfer_pr0 pr0Var = QVd7WzeM.f6rOkeW;
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xcKpPL)).booleanValue()) {
                            UI_ap apVar = h32Var.kYyJL6z;
                            WebView f6rOkeW = zsVar.f6rOkeW();
                            apVar.getClass();
                            UI_ap.AAWjF6fH(pr0Var, f6rOkeW);
                            ArrayList u7AVZt5 = zsVar.u7AVZt5();
                            int size = u7AVZt5.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = u7AVZt5.get(i5);
                                i5++;
                                h32.YjE2wtb2.kYyJL6z.getClass();
                                UI_ap.VqSO4Lt(new UI_qs(pr0Var, 15, (View) obj));
                            }
                        } else {
                            View EdgpIq = zsVar.EdgpIq();
                            h32Var.kYyJL6z.getClass();
                            UI_ap.AAWjF6fH(pr0Var, EdgpIq);
                        }
                        zsVar.KGq6Kc274(this.yzolvGg);
                        h32.YjE2wtb2.kYyJL6z.getClass();
                        UI_ap.pCMOplmOO(pr0Var);
                        this.LyrUgTu = true;
                        zsVar.ezDzCv6("onSdkLoaded", new KSuEbfVb(0));
                    }
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:6:0x0015, B:10:0x001a, B:13:0x0025, B:17:0x002e, B:21:0x0034, B:24:0x001d, B:28:0x0021, B:8:0x0016), top: B:2:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:6:0x0015, B:10:0x001a, B:13:0x0025, B:17:0x002e, B:21:0x0034, B:24:0x001d, B:28:0x0021, B:8:0x0016), top: B:2:0x0001, inners: #1 }] */
    @Override // defpackage.y10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void l844Z() {
        boolean Ads_z;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue()) {
            UI_ke0 ke0Var = this.wZgCypW;
            synchronized (ke0Var) {
                if (ke0Var.UgSSdblux != null) {
                    Ads_z = true;
                }
            }
            if (!Ads_z) {
                this.wZgCypW.whjgU();
                return;
            } else {
                if (this.LyrUgTu) {
                    return;
                }
                f6rOkeW();
                return;
            }
        }
        Ads_z = false;
        if (!Ads_z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0014, B:6:0x0016, B:10:0x001b, B:13:0x0026, B:17:0x002f, B:19:0x0033, B:20:0x0036, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:31:0x001e, B:35:0x0022, B:8:0x0017), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0014, B:6:0x0016, B:10:0x001b, B:13:0x0026, B:17:0x002f, B:19:0x0033, B:20:0x0036, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:31:0x001e, B:35:0x0022, B:8:0x0017), top: B:2:0x0001, inners: #0 }] */
    @Override // defpackage.q10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void mGCpGuKJ() {
        boolean Ads_z;
        UI_zs zsVar;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue()) {
            UI_ke0 ke0Var = this.wZgCypW;
            synchronized (ke0Var) {
                if (ke0Var.UgSSdblux != null) {
                    Ads_z = true;
                }
            }
            if (!Ads_z) {
                this.wZgCypW.ezDzCv6();
                return;
            }
            if (!this.LyrUgTu) {
                f6rOkeW();
            }
            if (!this.QVd7WzeM.UhKhm3qDn || this.yzolvGg == null || (zsVar = this.AAWjF6fH) == null) {
                return;
            }
            zsVar.ezDzCv6("onSdkImpression", new KSuEbfVb(0));
            return;
        }
        Ads_z = false;
        if (!Ads_z) {
        }
    }
}
