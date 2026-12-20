package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* loaded from: classes2.dex */
public final class Ads_pkIr2G extends Ads_om implements g9 {
    public final AdOverlayInfoParcel AAWjF6fH;
    public final Activity QVd7WzeM;
    public final boolean wZgCypW;
    public boolean ETXmI = false;
    public boolean yzolvGg = false;
    public boolean LyrUgTu = false;
    public boolean K9OlLG = false;
    public boolean VqSO4Lt = false;

    public Ads_pkIr2G(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        cm cmVar;
        boolean Ads_z = false;
        this.AAWjF6fH = adOverlayInfoParcel;
        this.QVd7WzeM = activity;
        qc qcVar = PoseTrack_tc.LgTHzF;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if ((((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() || ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.JqvipCe)).booleanValue() || ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.fl3mh3)).booleanValue()) && (cmVar = adOverlayInfoParcel.ADIKda) != null && cmVar.qLct9R1Ik && Build.MANUFACTURER.matches((String) scVar2.f6rOkeW(PoseTrack_tc.AU4QBGuS)) && Build.MODEL.matches((String) scVar2.f6rOkeW(PoseTrack_tc.e4BUi9G))) {
            Ads_z = true;
        }
        this.wZgCypW = Ads_z;
    }

    @Override // defpackage.pm
    public final void AAWjF6fH() {
    }

    @Override // defpackage.pm
    public final void ADIKda() {
        this.K9OlLG = false;
        d12 d12Var = this.AAWjF6fH.QVd7WzeM;
        if (d12Var != null) {
            d12Var.owLafKR();
        }
        if (this.QVd7WzeM.isFinishing()) {
            kwUGX();
        }
    }

    @Override // defpackage.pm
    public final void CaRhJh1() {
        if (this.QVd7WzeM.isFinishing()) {
            kwUGX();
        }
    }

    @Override // defpackage.pm
    public final void DVehOvVpO(Bundle bundle) {
        d12 d12Var;
        qc qcVar = PoseTrack_tc.VrcxIKu7L;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        Activity activity = this.QVd7WzeM;
        if (booleanValue && !this.LyrUgTu) {
            activity.requestWindowFeature(1);
        }
        boolean Ads_z = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            Ads_z = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.AAWjF6fH;
        if (adOverlayInfoParcel == null) {
            activity.finish();
            return;
        }
        if (Ads_z) {
            activity.finish();
            return;
        }
        if (bundle == null) {
            HgJy4y4c hgJy4y4c = adOverlayInfoParcel.AAWjF6fH;
            if (hgJy4y4c != null) {
                hgJy4y4c.qKXwb9();
            }
            c40 c40Var = adOverlayInfoParcel.YjE2wtb2;
            if (c40Var != null) {
                c40Var.jaf6vzc1U();
            }
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
                d12Var.HFMOOd6dn();
            }
        }
        if (this.wZgCypW) {
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.fl3mh3)).booleanValue()) {
                h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(this);
            }
        }
        cm cmVar = adOverlayInfoParcel.ADIKda;
        PoFOmwxb poFOmwxb = adOverlayInfoParcel.VqSO4Lt;
        Graphics_gYOzq72AO gyozq72ao = h32.YjE2wtb2.f6rOkeW;
        yJuho yjuho = cmVar.VqSO4Lt;
        Activity activity2 = this.QVd7WzeM;
        if (Graphics_gYOzq72AO.JDp16(activity2, cmVar, poFOmwxb, yjuho, null, "")) {
            return;
        }
        activity2.finish();
    }

    @Override // defpackage.pm
    public final void ETXmI() {
    }

    @Override // defpackage.pm
    public final void EqMcJppq(int i, int i2, Intent intent) {
    }

    @Override // defpackage.pm
    public final void HFMOOd6dn() {
    }

    @Override // defpackage.pm
    public final void JDp16() {
        if (this.QVd7WzeM.isFinishing()) {
            kwUGX();
        }
    }

    @Override // defpackage.pm
    public final void OOSfM96gc() {
        this.LyrUgTu = true;
    }

    @Override // defpackage.pm
    public final void XONlhL95(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.ETXmI);
    }

    @Override // defpackage.pm
    public final void bZnQgG(PXDHu pXDHu) {
    }

    @Override // defpackage.pm
    public final boolean ezDzCv6() {
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JqvipCe)).booleanValue() && this.wZgCypW && this.K9OlLG;
    }

    @Override // defpackage.pm
    public final void iOwM6EM(int i, String[] strArr, int[] iArr) {
    }

    public final synchronized void kwUGX() {
        try {
            if (!this.yzolvGg) {
                d12 d12Var = this.AAWjF6fH.QVd7WzeM;
                if (d12Var != null) {
                    d12Var.nEZWLFa(4);
                }
                this.yzolvGg = true;
                if (this.wZgCypW) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fl3mh3)).booleanValue()) {
                        h32.YjE2wtb2.HFMOOd6dn.ETXmI(this);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.pm
    public final void pCMOplmOO() {
        if (this.ETXmI) {
            s90.f6rOkeW("LauncherOverlay finishing activity");
            this.QVd7WzeM.finish();
            return;
        }
        this.ETXmI = true;
        this.K9OlLG = true;
        d12 d12Var = this.AAWjF6fH.QVd7WzeM;
        if (d12Var != null) {
            d12Var.ofb4fG();
        }
        if (this.wZgCypW) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LgTHzF)).booleanValue()) {
                UI_d22.ETXmI.postDelayed(new UI_Q0IZm(16, this), ((Integer) r1.ezDzCv6.f6rOkeW(PoseTrack_tc.OmUWP)).intValue());
            }
        }
    }

    @Override // defpackage.g9
    public final void rinpGNjq6(boolean Ads_z) {
        if (!Ads_z) {
            this.VqSO4Lt = true;
        } else if (this.VqSO4Lt) {
            int i = s90.whjgU;
            s90.ezDzCv6("Foregrounded: finishing activity from LauncherOverlay");
            this.QVd7WzeM.finish();
        }
    }

    @Override // defpackage.pm
    public final void whjgU() {
        d12 d12Var = this.AAWjF6fH.QVd7WzeM;
        if (d12Var != null) {
            d12Var.ubMtR();
        }
    }
}
