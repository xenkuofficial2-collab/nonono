package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* loaded from: classes2.dex */
public final class Ads_tb0 implements d12, zt {
    public final vQk05GH AAWjF6fH;
    public final Context ADIKda;
    public UI_zs ETXmI;
    public j30 K9OlLG;
    public boolean LyrUgTu;
    public sb0 QVd7WzeM;
    public boolean VqSO4Lt;
    public long wZgCypW;
    public boolean yzolvGg;

    public Ads_tb0(Context context, vQk05GH vqk05gh) {
        this.ADIKda = context;
        this.AAWjF6fH = vqk05gh;
    }

    @Override // defpackage.d12
    public final synchronized void HFMOOd6dn() {
        this.LyrUgTu = true;
        whjgU();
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

    public final synchronized boolean ezDzCv6(j30 j30Var) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue()) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Ad inspector had an internal error.");
            try {
                j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.QVd7WzeM == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Ad inspector had an internal error.");
            try {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InspectorUi.shouldOpenUi", new NullPointerException("InspectorManager null"));
                j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.yzolvGg && !this.LyrUgTu) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            if (System.currentTimeMillis() >= this.wZgCypW + ((Integer) r1.ezDzCv6.f6rOkeW(PoseTrack_tc.l5YgV1)).intValue()) {
                return true;
            }
        }
        int i3 = s90.whjgU;
        s90.HFMOOd6dn("Ad inspector cannot be opened because it Net_is already open.");
        try {
            j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    public final synchronized void f6rOkeW(j30 j30Var, zg zgVar, Ads_ng ngVar, zg zgVar2) {
        if (ezDzCv6(j30Var)) {
            try {
                h32 h32Var = h32.YjE2wtb2;
                un unVar = h32Var.ul9uLJUM;
                UI_zs pCMOplmOO = un.pCMOplmOO(this.ADIKda, new C9ZOf8Kr8(0, 0, 0), "", false, false, null, null, this.AAWjF6fH, null, null, new ja(), null, null, null, null, null);
                this.ETXmI = pCMOplmOO;
                Graphics_xt WfEYtijf = pCMOplmOO.WfEYtijf();
                if (WfEYtijf == null) {
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("Failed to obtain a web view for the ad inspector");
                    try {
                        h32Var.pCMOplmOO.ul9uLJUM("InspectorUi.openInspector 2", new NullPointerException("Failed to obtain a web view for the ad inspector"));
                        j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(17, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException e) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InspectorUi.openInspector 3", e);
                        return;
                    }
                }
                this.K9OlLG = j30Var;
                Context context = this.ADIKda;
                WfEYtijf.rGxYDgGQl(null, null, null, null, null, false, null, null, null, null, null, null, null, zgVar, null, new Ads_ng(6, context), ngVar, zgVar2, null, null, null, null, null);
                WfEYtijf.wZgCypW = this;
                this.ETXmI.loadUrl((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bb8rji));
                Ads_wa1.pCMOplmOO(context, new AdOverlayInfoParcel(this, this.ETXmI, this.AAWjF6fH), true, null);
                h32Var.QVd7WzeM.getClass();
                this.wZgCypW = System.currentTimeMillis();
            } catch (ht e2) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
                try {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InspectorUi.openInspector 0", e2);
                    j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(17, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException e3) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InspectorUi.openInspector 1", e3);
                }
            }
        }
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
    }

    @Override // defpackage.d12
    public final synchronized void nEZWLFa(int i) {
        this.ETXmI.destroy();
        if (!this.VqSO4Lt) {
            s90.f6rOkeW("Inspector closed.");
            j30 j30Var = this.K9OlLG;
            if (j30Var != null) {
                try {
                    j30Var.tPiw8(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.LyrUgTu = false;
        this.yzolvGg = false;
        this.wZgCypW = 0L;
        this.VqSO4Lt = false;
        this.K9OlLG = null;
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

    @Override // defpackage.zt
    public final synchronized void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        if (Ads_z) {
            s90.f6rOkeW("Ad inspector loaded.");
            this.yzolvGg = true;
            whjgU();
            return;
        }
        int i2 = s90.whjgU;
        s90.HFMOOd6dn("Ad inspector failed to load.");
        try {
            eq eqVar = h32.YjE2wtb2.pCMOplmOO;
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 46 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
            sb.append("Failed to load UI. Error code: ");
            sb.append(i);
            sb.append(", Description: ");
            sb.append(str);
            sb.append(", Failing URL: ");
            sb.append(str2);
            eqVar.ul9uLJUM("InspectorUi.onAdWebViewFinishedLoading 0", new Exception(sb.toString()));
            j30 j30Var = this.K9OlLG;
            if (j30Var != null) {
                j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(17, null, null));
            }
        } catch (RemoteException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InspectorUi.onAdWebViewFinishedLoading 1", e);
        }
        this.VqSO4Lt = true;
        this.ETXmI.destroy();
    }

    @Override // defpackage.d12
    public final void ubMtR() {
    }

    public final synchronized void whjgU() {
        if (this.yzolvGg && this.LyrUgTu) {
            kq.UgSSdblux.execute(new UI_n50(4, this));
        }
    }
}
