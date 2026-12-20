package defpackage;

import android.os.RemoteException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class vt extends Ads_f90 {
    public final UI_zs ADIKda;
    public final boolean ETXmI;
    public Ads_ha0 LyrUgTu;
    public boolean O6GpiiET;
    public final boolean QVd7WzeM;
    public float VqSO4Lt;
    public float qLct9R1Ik;
    public boolean rGxYDgGQl;
    public float rj2oTU;
    public bg v1apS;
    public boolean wZgCypW;
    public int yzolvGg;
    public final Object AAWjF6fH = new Object();
    public boolean K9OlLG = true;

    public vt(UI_zs zsVar, float f, boolean Ads_z, boolean z2) {
        this.ADIKda = zsVar;
        this.VqSO4Lt = f;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = z2;
    }

    @Override // defpackage.x90
    public final int AAWjF6fH() {
        int i;
        synchronized (this.AAWjF6fH) {
            i = this.yzolvGg;
        }
        return i;
    }

    @Override // defpackage.x90
    public final float ADIKda() {
        float f;
        synchronized (this.AAWjF6fH) {
            f = this.qLct9R1Ik;
        }
        return f;
    }

    public final void HEa3aGKs(String str, Map map) {
        HashMap hashMap = map == null ? new HashMap() : new HashMap(map);
        hashMap.put("action", str);
        kq.UgSSdblux.execute(new UI_ut(this, 0, hashMap));
    }

    @Override // defpackage.x90
    public final boolean HFMOOd6dn() {
        boolean Ads_z;
        synchronized (this.AAWjF6fH) {
            Ads_z = this.K9OlLG;
        }
        return Ads_z;
    }

    @Override // defpackage.x90
    public final void IuQVpu28a(Ads_ha0 ha0Var) {
        synchronized (this.AAWjF6fH) {
            this.LyrUgTu = ha0Var;
        }
    }

    @Override // defpackage.x90
    public final boolean K9OlLG() {
        boolean Ads_z;
        synchronized (this.AAWjF6fH) {
            try {
                Ads_z = false;
                if (this.QVd7WzeM && this.rGxYDgGQl) {
                    Ads_z = true;
                }
            } finally {
            }
        }
        return Ads_z;
    }

    @Override // defpackage.x90
    public final void LyrUgTu() {
        HEa3aGKs("stop", null);
    }

    @Override // defpackage.x90
    public final void RJNeFuOXC(boolean Ads_z) {
        HEa3aGKs(true != Ads_z ? "unmute" : "mute", null);
    }

    public final void RWmEqU2p(mr0 mr0Var) {
        Object obj = this.AAWjF6fH;
        boolean Ads_z = mr0Var.AAWjF6fH;
        boolean z2 = mr0Var.QVd7WzeM;
        synchronized (obj) {
            this.rGxYDgGQl = Ads_z;
            this.O6GpiiET = z2;
        }
        boolean z3 = mr0Var.ADIKda;
        String str = true != Ads_z ? "0" : "1";
        String str2 = true != z2 ? "0" : "1";
        String str3 = true != z3 ? "0" : "1";
        KSuEbfVb kSuEbfVb = new KSuEbfVb(3);
        kSuEbfVb.put("muteStart", str3);
        kSuEbfVb.put("customControlsRequested", str);
        kSuEbfVb.put("clickToExpandRequested", str2);
        HEa3aGKs("initialState", Collections.unmodifiableMap(kSuEbfVb));
    }

    @Override // defpackage.x90
    public final boolean VqSO4Lt() {
        boolean Ads_z;
        Object obj = this.AAWjF6fH;
        boolean K9OlLG = K9OlLG();
        synchronized (obj) {
            Ads_z = false;
            if (!K9OlLG) {
                try {
                    if (this.O6GpiiET && this.ETXmI) {
                        Ads_z = true;
                    }
                } finally {
                }
            }
        }
        return Ads_z;
    }

    @Override // defpackage.x90
    public final void ezDzCv6() {
        HEa3aGKs("pause", null);
    }

    public final void hO8gI(float f, float f2, float f3, int i, boolean Ads_z) {
        boolean z2;
        boolean z3;
        int i2;
        synchronized (this.AAWjF6fH) {
            try {
                z2 = true;
                if (f2 == this.VqSO4Lt && f3 == this.rj2oTU) {
                    z2 = false;
                }
                this.VqSO4Lt = f2;
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xx8Cl)).booleanValue()) {
                    this.qLct9R1Ik = f;
                }
                z3 = this.K9OlLG;
                this.K9OlLG = Ads_z;
                i2 = this.yzolvGg;
                this.yzolvGg = i;
                float f4 = this.rj2oTU;
                this.rj2oTU = f3;
                if (Math.abs(f3 - f4) > 1.0E-4f) {
                    this.ADIKda.EdgpIq().invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            try {
                bg bgVar = this.v1apS;
                if (bgVar != null) {
                    bgVar.WAs82OgJ(bgVar.ZcicS(), 2);
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
        kq.UgSSdblux.execute(new tt(this, i2, i, z3, Ads_z));
    }

    @Override // defpackage.x90
    public final float pCMOplmOO() {
        float f;
        synchronized (this.AAWjF6fH) {
            f = this.VqSO4Lt;
        }
        return f;
    }

    @Override // defpackage.x90
    public final Ads_ha0 qLct9R1Ik() {
        Ads_ha0 ha0Var;
        synchronized (this.AAWjF6fH) {
            ha0Var = this.LyrUgTu;
        }
        return ha0Var;
    }

    @Override // defpackage.x90
    public final void whjgU() {
        HEa3aGKs("play", null);
    }

    @Override // defpackage.x90
    public final float yzolvGg() {
        float f;
        synchronized (this.AAWjF6fH) {
            f = this.rj2oTU;
        }
        return f;
    }
}
