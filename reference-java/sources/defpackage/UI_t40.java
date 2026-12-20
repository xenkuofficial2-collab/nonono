package defpackage;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class UI_t40 implements y10, d12, q10 {
    public final UI_zs AAWjF6fH;
    public final Context ADIKda;
    public final vQk05GH ETXmI;
    public le0 LyrUgTu;
    public final zm0 QVd7WzeM;
    public final UI_ke0 yzolvGg;

    public UI_t40(Context context, UI_zs zsVar, zm0 zm0Var, vQk05GH vqk05gh, UI_ke0 ke0Var) {
        this.ADIKda = context;
        this.AAWjF6fH = zsVar;
        this.QVd7WzeM = zm0Var;
        this.ETXmI = vqk05gh;
        this.yzolvGg = ke0Var;
    }

    @Override // defpackage.d12
    public final void HFMOOd6dn() {
        UI_zs zsVar;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bKvTFnzU5)).booleanValue() || (zsVar = this.AAWjF6fH) == null) {
            return;
        }
        if (this.LyrUgTu != null || f6rOkeW()) {
            if (this.LyrUgTu != null) {
                zsVar.ezDzCv6("onSdkImpression", new KSuEbfVb(0));
            } else {
                this.yzolvGg.ezDzCv6();
            }
        }
    }

    @Override // defpackage.d12
    public final void LJVHr() {
    }

    @Override // defpackage.d12
    public final void WAs82OgJ() {
    }

    @Override // defpackage.d12
    public final void ZcicS() {
    }

    public final boolean f6rOkeW() {
        UI_ur0 ur0Var;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue()) {
            return false;
        }
        UI_ke0 ke0Var = this.yzolvGg;
        synchronized (ke0Var) {
            ur0Var = ke0Var.UgSSdblux;
        }
        return ur0Var != null;
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
    }

    @Override // defpackage.y10
    public final void l844Z() {
        UI_zs zsVar;
        zm0 zm0Var = this.QVd7WzeM;
        if (!zm0Var.UhKhm3qDn || (zsVar = this.AAWjF6fH) == null) {
            return;
        }
        h32 h32Var = h32.YjE2wtb2;
        h32Var.kYyJL6z.getClass();
        if (UI_ap.ul9uLJUM(this.ADIKda)) {
            if (f6rOkeW()) {
                this.yzolvGg.whjgU();
                return;
            }
            vQk05GH vqk05gh = this.ETXmI;
            int i = vqk05gh.AAWjF6fH;
            int i2 = vqk05gh.QVd7WzeM;
            int i3 = 1;
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
            sb.append(i);
            sb.append(".");
            sb.append(i2);
            String sb2 = sb.toString();
            l10 l10Var = zm0Var.ABtCvv;
            String str = l10Var.Nz1TwXGk() + (-1) != 1 ? "javascript" : null;
            int i4 = 2;
            if (l10Var.Nz1TwXGk() == 1) {
                i3 = 3;
            } else {
                i4 = zm0Var.Je7HgT == 2 ? 4 : 1;
            }
            le0 QVd7WzeM = UI_ap.QVd7WzeM(i4, i3, zsVar.f6rOkeW(), sb2, str, zm0Var.RJNeFuOXC);
            this.LyrUgTu = QVd7WzeM;
            if (QVd7WzeM != null) {
                MLInfer_pr0 pr0Var = QVd7WzeM.f6rOkeW;
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xcKpPL)).booleanValue();
                UI_ap apVar = h32Var.kYyJL6z;
                if (booleanValue) {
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
                    apVar.getClass();
                    UI_ap.AAWjF6fH(pr0Var, EdgpIq);
                }
                zsVar.KGq6Kc274(this.LyrUgTu);
                h32.YjE2wtb2.kYyJL6z.getClass();
                UI_ap.pCMOplmOO(pr0Var);
                zsVar.ezDzCv6("onSdkLoaded", new KSuEbfVb(0));
            }
        }
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        UI_zs zsVar;
        if (f6rOkeW()) {
            this.yzolvGg.ezDzCv6();
        } else {
            if (this.LyrUgTu == null || (zsVar = this.AAWjF6fH) == null) {
                return;
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bKvTFnzU5)).booleanValue()) {
                zsVar.ezDzCv6("onSdkImpression", new KSuEbfVb(0));
            }
        }
    }

    @Override // defpackage.d12
    public final void nEZWLFa(int i) {
        this.LyrUgTu = null;
    }

    @Override // defpackage.d12
    public final void njk9p() {
    }

    @Override // defpackage.d12
    public final void ofb4fG() {
    }

    @Override // defpackage.d12
    public final void oi1me3gJ() {
    }

    @Override // defpackage.d12
    public final void owLafKR() {
    }

    @Override // defpackage.d12
    public final void ubMtR() {
    }
}
