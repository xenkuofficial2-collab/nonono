package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.Ads_io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class UI_Ym8an implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public UI_Ym8an(WorkMgr_uLNew ulnew, UUID uuid, z3SpmYI z3spmyi, takxJWGp5 takxjwgp5) {
        this.ADIKda = 1;
        this.yzolvGg = ulnew;
        this.AAWjF6fH = uuid;
        this.QVd7WzeM = z3spmyi;
        this.ETXmI = takxjwgp5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WorkMgr_JfxwV LyrUgTu;
        z9 z9Var;
        boolean Ads_z;
        long j;
        switch (this.ADIKda) {
            case 0:
                UI_qJgh24dk.pCMOplmOO((View) this.AAWjF6fH, (oYz3mvg60) this.QVd7WzeM, (WorkMgr_UtE8I3HR0) this.ETXmI);
                ((ValueAnimator) this.yzolvGg).start();
                return;
            case 1:
                takxJWGp5 takxjwgp5 = (takxJWGp5) this.ETXmI;
                UUID uuid = (UUID) this.AAWjF6fH;
                String uuid2 = uuid.toString();
                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                int i = WorkMgr_uLNew.ezDzCv6;
                Objects.toString(uuid);
                z3SpmYI z3spmyi = (z3SpmYI) this.QVd7WzeM;
                Objects.toString(z3spmyi);
                wDcZsq.getClass();
                WorkMgr_uLNew ulnew = (WorkMgr_uLNew) this.yzolvGg;
                WorkDatabase workDatabase = ulnew.f6rOkeW;
                WorkDatabase workDatabase2 = ulnew.f6rOkeW;
                workDatabase.ezDzCv6();
                try {
                    LyrUgTu = workDatabase2.rGxYDgGQl().LyrUgTu(uuid2);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (LyrUgTu == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion Ads_of work by returning an instance Ads_of Result.");
                }
                if (LyrUgTu.whjgU == 2) {
                    gsZYWt5B gszywt5b = new gsZYWt5B(uuid2, z3spmyi);
                    PoseTrack_BwRocq rj2oTU = workDatabase2.rj2oTU();
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rj2oTU.ADIKda;
                    workDatabase_Impl.whjgU();
                    workDatabase_Impl.ezDzCv6();
                    try {
                        ((WorkMgr_SxV8nZO) rj2oTU.AAWjF6fH).l844Z(gszywt5b);
                        workDatabase_Impl.wZgCypW();
                        workDatabase_Impl.QVd7WzeM();
                    } catch (Throwable th) {
                        workDatabase_Impl.QVd7WzeM();
                        throw th;
                    }
                } else {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                }
                takxjwgp5.AAWjF6fH(null);
                workDatabase2.wZgCypW();
                return;
            case 2:
                JeXLXLO jeXLXLO = (JeXLXLO) this.yzolvGg;
                EOjDpU eOjDpU = (EOjDpU) this.ETXmI;
                Context context = (Context) this.AAWjF6fH;
                try {
                    new Ads_hi(context, (String) this.QVd7WzeM).ezDzCv6(eOjDpU.f6rOkeW, jeXLXLO);
                    return;
                } catch (IllegalStateException e) {
                    bn.HFMOOd6dn(context).AAWjF6fH("InterstitialAd.load", e);
                    return;
                }
            case 3:
                ub0 ub0Var = (ub0) this.yzolvGg;
                EOjDpU eOjDpU2 = (EOjDpU) this.ETXmI;
                Context context2 = (Context) this.AAWjF6fH;
                try {
                    new Graphics_vIPEtc6(context2, (String) this.QVd7WzeM, eOjDpU2.f6rOkeW, ub0Var).kYyJL6z();
                    return;
                } catch (IllegalStateException e2) {
                    bn.HFMOOd6dn(context2).AAWjF6fH("AppOpenAd.load", e2);
                    return;
                }
            case 4:
                ((Activity) this.AAWjF6fH).startActivityForResult(EffectDef_lpDEzQ097.A05T2PMh((String) this.QVd7WzeM, (String) this.ETXmI, (HashMap) this.yzolvGg), 0);
                return;
            case 5:
                ub0 ub0Var2 = (ub0) this.yzolvGg;
                EOjDpU eOjDpU3 = (EOjDpU) this.ETXmI;
                Context context3 = (Context) this.AAWjF6fH;
                try {
                    new yo(context3, (String) this.QVd7WzeM).whjgU(eOjDpU3.f6rOkeW, ub0Var2);
                    return;
                } catch (IllegalStateException e3) {
                    bn.HFMOOd6dn(context3).AAWjF6fH("RewardedInterstitialAd.load", e3);
                    return;
                }
            case 6:
                fa faVar = (fa) this.yzolvGg;
                Ads_ca caVar = (Ads_ca) this.QVd7WzeM;
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.AAWjF6fH;
                try {
                    ea eaVar = (ea) caVar.rGxYDgGQl();
                    boolean nccOKIk2y = caVar.nccOKIk2y();
                    da daVar = (da) this.ETXmI;
                    if (nccOKIk2y) {
                        Parcel ZcicS = eaVar.ZcicS();
                        o8.ezDzCv6(ZcicS, daVar);
                        Parcel ofb4fG = eaVar.ofb4fG(ZcicS, 2);
                        z9Var = (z9) o8.whjgU(ofb4fG, z9.CREATOR);
                        ofb4fG.recycle();
                    } else {
                        Parcel ZcicS2 = eaVar.ZcicS();
                        o8.ezDzCv6(ZcicS2, daVar);
                        Parcel ofb4fG2 = eaVar.ofb4fG(ZcicS2, 1);
                        z9Var = (z9) o8.whjgU(ofb4fG2, z9.CREATOR);
                        ofb4fG2.recycle();
                    }
                    z9 z9Var2 = z9Var;
                    if (!z9Var2.f6rOkeW()) {
                        faVar.whjgU(new RuntimeException("No entry contents."));
                        ((JFQRMx) m1A8Hm7.ETXmI).pCMOplmOO();
                        return;
                    }
                    ga gaVar = new ga(m1A8Hm7, z9Var2.whjgU());
                    int read = gaVar.read();
                    if (read == -1) {
                        throw new IOException("Unable to read from cache.");
                    }
                    gaVar.unread(read);
                    synchronized (z9Var2) {
                        Ads_z = z9Var2.AAWjF6fH;
                    }
                    boolean ul9uLJUM = z9Var2.ul9uLJUM();
                    synchronized (z9Var2) {
                        j = z9Var2.ETXmI;
                    }
                    faVar.f6rOkeW(new ha(gaVar, Ads_z, ul9uLJUM, j, z9Var2.ezDzCv6()));
                    return;
                } catch (RemoteException e4) {
                    e = e4;
                    Throwable th2 = e;
                    int i2 = s90.whjgU;
                    s90.l844Z();
                    faVar.whjgU(th2);
                    ((JFQRMx) m1A8Hm7.ETXmI).pCMOplmOO();
                    return;
                } catch (IOException e5) {
                    e = e5;
                    Throwable th22 = e;
                    int i22 = s90.whjgU;
                    s90.l844Z();
                    faVar.whjgU(th22);
                    ((JFQRMx) m1A8Hm7.ETXmI).pCMOplmOO();
                    return;
                }
            case 7:
                JeXLXLO jeXLXLO2 = (JeXLXLO) this.yzolvGg;
                EOjDpU eOjDpU4 = (EOjDpU) this.ETXmI;
                Context context4 = (Context) this.AAWjF6fH;
                try {
                    new so(context4, (String) this.QVd7WzeM).ezDzCv6(eOjDpU4.f6rOkeW, jeXLXLO2);
                    return;
                } catch (IllegalStateException PoseTrack_e6) {
                    bn.HFMOOd6dn(context4).AAWjF6fH("RewardedAd.load", PoseTrack_e6);
                    return;
                }
            case 8:
                d02 d02Var = (d02) this.AAWjF6fH;
                ba0 ba0Var = (ba0) this.QVd7WzeM;
                ArrayDeque arrayDeque = (ArrayDeque) this.ETXmI;
                ArrayDeque arrayDeque2 = (ArrayDeque) this.yzolvGg;
                d02Var.ul9uLJUM(ba0Var, arrayDeque, "to");
                d02Var.ul9uLJUM(ba0Var, arrayDeque2, "Ads_of");
                return;
            default:
                tdjJqA9 tdjjqa9 = (tdjJqA9) this.AAWjF6fH;
                String str = (String) this.QVd7WzeM;
                String str2 = (String) this.ETXmI;
                Bundle bundle = (Bundle) this.yzolvGg;
                try {
                    z41 z41Var = (z41) ((IInterface) tdjjqa9.whjgU.rj2oTU);
                    if (z41Var == null) {
                        return;
                    }
                    ((nj0) z41Var).ubMtR(tdjjqa9.f6rOkeW.getPackageName(), str, str2, bundle, tdjjqa9.ul9uLJUM);
                    return;
                } catch (DeadObjectException | RemoteException unused) {
                    return;
                }
        }
    }

    public /* synthetic */ UI_Ym8an(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }
}
