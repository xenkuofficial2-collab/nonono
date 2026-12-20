package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.Ads_io.IOException;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Ads_vv extends Ads_ey {
    public final vQk05GH AAWjF6fH;
    public final Context ADIKda;
    public final qe0 ETXmI;
    public final d90 K9OlLG;
    public final ec0 LjzdkTaiR;
    public final Ads_eb0 LyrUgTu;
    public final g00 O6GpiiET;
    public final Ads_b90 QVd7WzeM;
    public final sb0 VqSO4Lt;
    public boolean kYyJL6z = false;
    public final xPgZWIjS qLct9R1Ik;
    public final UI_un0 rGxYDgGQl;
    public final lp0 rj2oTU;
    public final Long u7AVZt5;
    public final da0 v1apS;
    public final Analytics_lp wZgCypW;
    public final yg0 yzolvGg;

    public Ads_vv(Context context, vQk05GH vqk05gh, Ads_b90 b90Var, qe0 qe0Var, yg0 yg0Var, Ads_eb0 eb0Var, Analytics_lp lpVar, d90 d90Var, sb0 sb0Var, xPgZWIjS xpgzwijs, lp0 lp0Var, UI_un0 un0Var, g00 g00Var, da0 da0Var, ec0 ec0Var) {
        this.ADIKda = context;
        this.AAWjF6fH = vqk05gh;
        this.QVd7WzeM = b90Var;
        this.ETXmI = qe0Var;
        this.yzolvGg = yg0Var;
        this.LyrUgTu = eb0Var;
        this.wZgCypW = lpVar;
        this.K9OlLG = d90Var;
        this.VqSO4Lt = sb0Var;
        this.qLct9R1Ik = xpgzwijs;
        this.rj2oTU = lp0Var;
        this.rGxYDgGQl = un0Var;
        this.O6GpiiET = g00Var;
        this.v1apS = da0Var;
        this.LjzdkTaiR = ec0Var;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        this.u7AVZt5 = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // defpackage.ly
    public final synchronized float ADIKda() {
        return h32.YjE2wtb2.ADIKda.f6rOkeW();
    }

    @Override // defpackage.ly
    public final synchronized void ChGta(float f) {
        ojGSIEdkY ojgsiedky = h32.YjE2wtb2.ADIKda;
        synchronized (ojgsiedky) {
            ojgsiedky.whjgU = f;
        }
    }

    @Override // defpackage.ly
    public final void Kw4VCW3(boolean Ads_z) {
        try {
            GLRender_qv0.O6GpiiET(this.ADIKda).LjzdkTaiR(Ads_z);
        } catch (IOException e) {
            throw new RemoteException(e.getMessage());
        }
    }

    @Override // defpackage.ly
    public final List LyrUgTu() {
        return this.LyrUgTu.whjgU();
    }

    @Override // defpackage.ly
    public final synchronized boolean QVd7WzeM() {
        boolean Ads_z;
        ojGSIEdkY ojgsiedky = h32.YjE2wtb2.ADIKda;
        synchronized (ojgsiedky) {
            Ads_z = ojgsiedky.f6rOkeW;
        }
        return Ads_z;
    }

    @Override // defpackage.ly
    public final void SdXBdlhcv(PXDHu pXDHu, String str) {
        if (pXDHu == null) {
            int i = s90.whjgU;
            s90.ul9uLJUM("Wrapped context Net_is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        if (context == null) {
            int i2 = s90.whjgU;
            s90.ul9uLJUM("Context Net_is null. Failed to open debug menu.");
        } else {
            x xVar = new x(context);
            xVar.ul9uLJUM = str;
            xVar.l844Z = this.AAWjF6fH.ADIKda;
            xVar.whjgU();
        }
    }

    @Override // defpackage.ly
    public final synchronized void UhKhm3qDn() {
        qc qcVar = PoseTrack_tc.LUtSgM;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            PoseTrack_BwRocq bwRocq = h32.YjE2wtb2.qLct9R1Ik;
            synchronized (bwRocq.ADIKda) {
                try {
                    ej ejVar = (ej) bwRocq.QVd7WzeM;
                    if (ejVar != null) {
                        HbE13TyMD hbE13TyMD = ejVar.f6rOkeW;
                        wi wiVar = (wi) hbE13TyMD.HFMOOd6dn;
                        if (wiVar != null) {
                            wiVar.rj2oTU();
                            hbE13TyMD.HFMOOd6dn = null;
                        }
                        bwRocq.QVd7WzeM = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kcpmEQ)).booleanValue()) {
                Ads_k3.HFMOOd6dn.ezDzCv6 = true;
            }
        }
    }

    @Override // defpackage.ly
    public final synchronized void VIhQS3(boolean Ads_z) {
        ojGSIEdkY ojgsiedky = h32.YjE2wtb2.ADIKda;
        synchronized (ojgsiedky) {
            ojgsiedky.f6rOkeW = Ads_z;
        }
    }

    @Override // defpackage.ly
    public final void Wfzx5PyIL(j30 j30Var) {
        this.VqSO4Lt.l844Z(j30Var, rb0.AAWjF6fH);
    }

    @Override // defpackage.ly
    public final void Zy8sLeM(bp0 bp0Var) {
        Analytics_lp lpVar = this.wZgCypW;
        Context context = this.ADIKda;
        lpVar.getClass();
        Graphics_hp AAWjF6fH = Graphics_hp.AAWjF6fH(context);
        ep epVar = (ep) ((or1) AAWjF6fH.ETXmI).ul9uLJUM();
        ((W5H5um5N) AAWjF6fH.AAWjF6fH).getClass();
        epVar.f6rOkeW(-1, System.currentTimeMillis());
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.eqTAAq9U7)).booleanValue() && lpVar.f6rOkeW(context) && Analytics_lp.HFMOOd6dn(context)) {
            synchronized (lpVar.AAWjF6fH) {
            }
        }
    }

    @Override // defpackage.ly
    public final synchronized void hRkZy9y4(String str) {
        Context context = this.ADIKda;
        PoseTrack_tc.f6rOkeW(context);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WikIoIJI)).booleanValue()) {
                h32.YjE2wtb2.ETXmI.AAWjF6fH(context, this.AAWjF6fH, true, null, str, null, null, this.rj2oTU, null, null, this.VqSO4Lt.UgSSdblux());
            }
        }
    }

    @Override // defpackage.ly
    public final void hpecdqBCZ(pj pjVar) {
        this.rGxYDgGQl.Nz1TwXGk(pjVar);
    }

    @Override // defpackage.ly
    public final void jjkMY231E(ai aiVar) {
        Ads_eb0 eb0Var = this.LyrUgTu;
        eb0Var.getClass();
        eb0Var.l844Z.ADIKda.l844Z(new UI_ut(eb0Var, 12, aiVar), eb0Var.AAWjF6fH);
    }

    @Override // defpackage.ly
    public final void nccOKIk2y() {
        this.LyrUgTu.VqSO4Lt = false;
    }

    @Override // defpackage.ly
    public final void sUIDbO(String str) {
        this.yzolvGg.whjgU(str);
    }

    @Override // defpackage.ly
    public final void w1oFEcp8(String str) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hGdTRFb)).booleanValue()) {
            h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn = str;
        }
    }

    @Override // defpackage.ly
    public final synchronized void whjgU() {
        if (this.kYyJL6z) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Mobile ads Net_is initialized already.");
            return;
        }
        qc qcVar = PoseTrack_tc.kcpmEQ;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            Ads_k3.f6rOkeW();
        }
        Context context = this.ADIKda;
        PoseTrack_tc.f6rOkeW(context);
        vQk05GH vqk05gh = this.AAWjF6fH;
        da0 da0Var = this.v1apS;
        h32 h32Var = h32.YjE2wtb2;
        h32Var.pCMOplmOO.whjgU(context, vqk05gh, da0Var);
        this.O6GpiiET.f6rOkeW();
        h32Var.AAWjF6fH.LyrUgTu(context);
        final int i2 = 1;
        this.kYyJL6z = true;
        this.LyrUgTu.f6rOkeW();
        yg0 yg0Var = this.yzolvGg;
        yg0Var.getClass();
        ms1 HFMOOd6dn = h32Var.pCMOplmOO.HFMOOd6dn();
        final int i3 = 2;
        HFMOOd6dn.ezDzCv6.add(new xg0(yg0Var, 2));
        final int i4 = 0;
        yg0Var.UgSSdblux.execute(new xg0(yg0Var, 0));
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.MgROj4h)).booleanValue()) {
            d90 d90Var = this.K9OlLG;
            if (!d90Var.UgSSdblux.getAndSet(true)) {
                ms1 HFMOOd6dn2 = h32Var.pCMOplmOO.HFMOOd6dn();
                HFMOOd6dn2.ezDzCv6.add(new c90(d90Var, 0));
            }
            d90Var.ezDzCv6.execute(new c90(d90Var, 2));
        }
        this.VqSO4Lt.f6rOkeW();
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
            final int i5 = 3;
            kq.f6rOkeW.execute(new Runnable(this) { // from class: uv
                public final /* synthetic */ Ads_vv AAWjF6fH;

                {
                    this.AAWjF6fH = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String f6rOkeW;
                    te teVar;
                    boolean Ads_z;
                    String str;
                    int i6 = i5;
                    Ads_vv vvVar = this.AAWjF6fH;
                    switch (i6) {
                        case 0:
                            EffectDef_lr.QsFrG(vvVar.ADIKda, true);
                            return;
                        case 1:
                            fd fdVar = h32.YjE2wtb2.LyrUgTu;
                            Context context2 = vvVar.ADIKda;
                            da0 da0Var2 = vvVar.v1apS;
                            if (fdVar.whjgU.getAndSet(true)) {
                                return;
                            }
                            fdVar.ezDzCv6 = context2;
                            fdVar.ul9uLJUM = da0Var2;
                            if (fdVar.UgSSdblux != null || context2 == null || (f6rOkeW = w1fUr94ul.f6rOkeW(context2)) == null || f6rOkeW.equals(context2.getPackageName())) {
                                return;
                            }
                            fdVar.f6rOkeW = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(f6rOkeW)) {
                                intent.setPackage(f6rOkeW);
                            }
                            context2.bindService(intent, fdVar, 33);
                            return;
                        case 2:
                            en enVar = new en("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            xPgZWIjS xpgzwijs = vvVar.qLct9R1Ik;
                            xpgzwijs.getClass();
                            try {
                                try {
                                    IBinder whjgU = PoseTrack_uoUWWh.v1apS(xpgzwijs.AAWjF6fH).whjgU("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (whjgU == null) {
                                        teVar = null;
                                    } else {
                                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        teVar = queryLocalInterface instanceof te ? (te) queryLocalInterface : new te(whjgU, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 4);
                                    }
                                    Parcel ZcicS = teVar.ZcicS();
                                    o8.l844Z(ZcicS, enVar);
                                    teVar.WAs82OgJ(ZcicS, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new e12(e);
                                }
                            } catch (RemoteException e2) {
                                s90.HFMOOd6dn("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                return;
                            } catch (e12 e3) {
                                s90.HFMOOd6dn("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                return;
                            }
                        default:
                            h32 h32Var2 = h32.YjE2wtb2;
                            ms1 HFMOOd6dn3 = h32Var2.pCMOplmOO.HFMOOd6dn();
                            HFMOOd6dn3.ADIKda();
                            synchronized (HFMOOd6dn3.f6rOkeW) {
                                Ads_z = HFMOOd6dn3.u7AVZt5;
                            }
                            if (Ads_z) {
                                ms1 HFMOOd6dn4 = h32Var2.pCMOplmOO.HFMOOd6dn();
                                HFMOOd6dn4.ADIKda();
                                synchronized (HFMOOd6dn4.f6rOkeW) {
                                    str = HFMOOd6dn4.nccOKIk2y;
                                }
                                if (h32Var2.wZgCypW.whjgU(vvVar.ADIKda, str, vvVar.AAWjF6fH.ADIKda)) {
                                    return;
                                }
                                h32Var2.pCMOplmOO.HFMOOd6dn().l844Z(false);
                                h32Var2.pCMOplmOO.HFMOOd6dn().UgSSdblux("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.eBzj9N)).booleanValue()) {
            kq.f6rOkeW.execute(new Runnable(this) { // from class: uv
                public final /* synthetic */ Ads_vv AAWjF6fH;

                {
                    this.AAWjF6fH = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String f6rOkeW;
                    te teVar;
                    boolean Ads_z;
                    String str;
                    int i6 = i3;
                    Ads_vv vvVar = this.AAWjF6fH;
                    switch (i6) {
                        case 0:
                            EffectDef_lr.QsFrG(vvVar.ADIKda, true);
                            return;
                        case 1:
                            fd fdVar = h32.YjE2wtb2.LyrUgTu;
                            Context context2 = vvVar.ADIKda;
                            da0 da0Var2 = vvVar.v1apS;
                            if (fdVar.whjgU.getAndSet(true)) {
                                return;
                            }
                            fdVar.ezDzCv6 = context2;
                            fdVar.ul9uLJUM = da0Var2;
                            if (fdVar.UgSSdblux != null || context2 == null || (f6rOkeW = w1fUr94ul.f6rOkeW(context2)) == null || f6rOkeW.equals(context2.getPackageName())) {
                                return;
                            }
                            fdVar.f6rOkeW = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(f6rOkeW)) {
                                intent.setPackage(f6rOkeW);
                            }
                            context2.bindService(intent, fdVar, 33);
                            return;
                        case 2:
                            en enVar = new en("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            xPgZWIjS xpgzwijs = vvVar.qLct9R1Ik;
                            xpgzwijs.getClass();
                            try {
                                try {
                                    IBinder whjgU = PoseTrack_uoUWWh.v1apS(xpgzwijs.AAWjF6fH).whjgU("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (whjgU == null) {
                                        teVar = null;
                                    } else {
                                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        teVar = queryLocalInterface instanceof te ? (te) queryLocalInterface : new te(whjgU, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 4);
                                    }
                                    Parcel ZcicS = teVar.ZcicS();
                                    o8.l844Z(ZcicS, enVar);
                                    teVar.WAs82OgJ(ZcicS, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new e12(e);
                                }
                            } catch (RemoteException e2) {
                                s90.HFMOOd6dn("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                return;
                            } catch (e12 e3) {
                                s90.HFMOOd6dn("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                return;
                            }
                        default:
                            h32 h32Var2 = h32.YjE2wtb2;
                            ms1 HFMOOd6dn3 = h32Var2.pCMOplmOO.HFMOOd6dn();
                            HFMOOd6dn3.ADIKda();
                            synchronized (HFMOOd6dn3.f6rOkeW) {
                                Ads_z = HFMOOd6dn3.u7AVZt5;
                            }
                            if (Ads_z) {
                                ms1 HFMOOd6dn4 = h32Var2.pCMOplmOO.HFMOOd6dn();
                                HFMOOd6dn4.ADIKda();
                                synchronized (HFMOOd6dn4.f6rOkeW) {
                                    str = HFMOOd6dn4.nccOKIk2y;
                                }
                                if (h32Var2.wZgCypW.whjgU(vvVar.ADIKda, str, vvVar.AAWjF6fH.ADIKda)) {
                                    return;
                                }
                                h32Var2.pCMOplmOO.HFMOOd6dn().l844Z(false);
                                h32Var2.pCMOplmOO.HFMOOd6dn().UgSSdblux("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mtpd5pOCx)).booleanValue()) {
            kq.f6rOkeW.execute(new Runnable(this) { // from class: uv
                public final /* synthetic */ Ads_vv AAWjF6fH;

                {
                    this.AAWjF6fH = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String f6rOkeW;
                    te teVar;
                    boolean Ads_z;
                    String str;
                    int i6 = i4;
                    Ads_vv vvVar = this.AAWjF6fH;
                    switch (i6) {
                        case 0:
                            EffectDef_lr.QsFrG(vvVar.ADIKda, true);
                            return;
                        case 1:
                            fd fdVar = h32.YjE2wtb2.LyrUgTu;
                            Context context2 = vvVar.ADIKda;
                            da0 da0Var2 = vvVar.v1apS;
                            if (fdVar.whjgU.getAndSet(true)) {
                                return;
                            }
                            fdVar.ezDzCv6 = context2;
                            fdVar.ul9uLJUM = da0Var2;
                            if (fdVar.UgSSdblux != null || context2 == null || (f6rOkeW = w1fUr94ul.f6rOkeW(context2)) == null || f6rOkeW.equals(context2.getPackageName())) {
                                return;
                            }
                            fdVar.f6rOkeW = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(f6rOkeW)) {
                                intent.setPackage(f6rOkeW);
                            }
                            context2.bindService(intent, fdVar, 33);
                            return;
                        case 2:
                            en enVar = new en("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            xPgZWIjS xpgzwijs = vvVar.qLct9R1Ik;
                            xpgzwijs.getClass();
                            try {
                                try {
                                    IBinder whjgU = PoseTrack_uoUWWh.v1apS(xpgzwijs.AAWjF6fH).whjgU("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (whjgU == null) {
                                        teVar = null;
                                    } else {
                                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        teVar = queryLocalInterface instanceof te ? (te) queryLocalInterface : new te(whjgU, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 4);
                                    }
                                    Parcel ZcicS = teVar.ZcicS();
                                    o8.l844Z(ZcicS, enVar);
                                    teVar.WAs82OgJ(ZcicS, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new e12(e);
                                }
                            } catch (RemoteException e2) {
                                s90.HFMOOd6dn("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                return;
                            } catch (e12 e3) {
                                s90.HFMOOd6dn("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                return;
                            }
                        default:
                            h32 h32Var2 = h32.YjE2wtb2;
                            ms1 HFMOOd6dn3 = h32Var2.pCMOplmOO.HFMOOd6dn();
                            HFMOOd6dn3.ADIKda();
                            synchronized (HFMOOd6dn3.f6rOkeW) {
                                Ads_z = HFMOOd6dn3.u7AVZt5;
                            }
                            if (Ads_z) {
                                ms1 HFMOOd6dn4 = h32Var2.pCMOplmOO.HFMOOd6dn();
                                HFMOOd6dn4.ADIKda();
                                synchronized (HFMOOd6dn4.f6rOkeW) {
                                    str = HFMOOd6dn4.nccOKIk2y;
                                }
                                if (h32Var2.wZgCypW.whjgU(vvVar.ADIKda, str, vvVar.AAWjF6fH.ADIKda)) {
                                    return;
                                }
                                h32Var2.pCMOplmOO.HFMOOd6dn().l844Z(false);
                                h32Var2.pCMOplmOO.HFMOOd6dn().UgSSdblux("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.TLRZkAio)).booleanValue()) {
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.iU0xvO)).booleanValue()) {
                kq.f6rOkeW.execute(new Runnable(this) { // from class: uv
                    public final /* synthetic */ Ads_vv AAWjF6fH;

                    {
                        this.AAWjF6fH = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String f6rOkeW;
                        te teVar;
                        boolean Ads_z;
                        String str;
                        int i6 = i2;
                        Ads_vv vvVar = this.AAWjF6fH;
                        switch (i6) {
                            case 0:
                                EffectDef_lr.QsFrG(vvVar.ADIKda, true);
                                return;
                            case 1:
                                fd fdVar = h32.YjE2wtb2.LyrUgTu;
                                Context context2 = vvVar.ADIKda;
                                da0 da0Var2 = vvVar.v1apS;
                                if (fdVar.whjgU.getAndSet(true)) {
                                    return;
                                }
                                fdVar.ezDzCv6 = context2;
                                fdVar.ul9uLJUM = da0Var2;
                                if (fdVar.UgSSdblux != null || context2 == null || (f6rOkeW = w1fUr94ul.f6rOkeW(context2)) == null || f6rOkeW.equals(context2.getPackageName())) {
                                    return;
                                }
                                fdVar.f6rOkeW = context2.getApplicationContext();
                                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                                if (!TextUtils.isEmpty(f6rOkeW)) {
                                    intent.setPackage(f6rOkeW);
                                }
                                context2.bindService(intent, fdVar, 33);
                                return;
                            case 2:
                                en enVar = new en("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                xPgZWIjS xpgzwijs = vvVar.qLct9R1Ik;
                                xpgzwijs.getClass();
                                try {
                                    try {
                                        IBinder whjgU = PoseTrack_uoUWWh.v1apS(xpgzwijs.AAWjF6fH).whjgU("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                        if (whjgU == null) {
                                            teVar = null;
                                        } else {
                                            IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                            teVar = queryLocalInterface instanceof te ? (te) queryLocalInterface : new te(whjgU, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 4);
                                        }
                                        Parcel ZcicS = teVar.ZcicS();
                                        o8.l844Z(ZcicS, enVar);
                                        teVar.WAs82OgJ(ZcicS, 1);
                                        return;
                                    } catch (Exception e) {
                                        throw new e12(e);
                                    }
                                } catch (RemoteException e2) {
                                    s90.HFMOOd6dn("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                    return;
                                } catch (e12 e3) {
                                    s90.HFMOOd6dn("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                    return;
                                }
                            default:
                                h32 h32Var2 = h32.YjE2wtb2;
                                ms1 HFMOOd6dn3 = h32Var2.pCMOplmOO.HFMOOd6dn();
                                HFMOOd6dn3.ADIKda();
                                synchronized (HFMOOd6dn3.f6rOkeW) {
                                    Ads_z = HFMOOd6dn3.u7AVZt5;
                                }
                                if (Ads_z) {
                                    ms1 HFMOOd6dn4 = h32Var2.pCMOplmOO.HFMOOd6dn();
                                    HFMOOd6dn4.ADIKda();
                                    synchronized (HFMOOd6dn4.f6rOkeW) {
                                        str = HFMOOd6dn4.nccOKIk2y;
                                    }
                                    if (h32Var2.wZgCypW.whjgU(vvVar.ADIKda, str, vvVar.AAWjF6fH.ADIKda)) {
                                        return;
                                    }
                                    h32Var2.pCMOplmOO.HFMOOd6dn().l844Z(false);
                                    h32Var2.pCMOplmOO.HFMOOd6dn().UgSSdblux("");
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nGnEu0xuK)).booleanValue()) {
            ec0 ec0Var = this.LjzdkTaiR;
            jq jqVar = kq.UgSSdblux;
            Objects.requireNonNull(ec0Var);
            jqVar.execute(new Net_uc(20, ec0Var));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    @Override // defpackage.ly
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ybHySMqe(PXDHu pXDHu, String str) {
        String jFnKp;
        String str2;
        UI_ut utVar;
        Context context = this.ADIKda;
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fmQ84)).booleanValue()) {
            try {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                jFnKp = UI_d22.jFnKp(context);
            } catch (RemoteException | RuntimeException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("NonagonMobileAdsSettingManager_AppId", e);
            }
            int i = 1;
            str2 = true != TextUtils.isEmpty(jFnKp) ? str : jFnKp;
            if (TextUtils.isEmpty(str2)) {
                qc qcVar = PoseTrack_tc.WikIoIJI;
                g5 g5Var = g5.l844Z;
                Ads_sc scVar = g5Var.ezDzCv6;
                Ads_sc scVar2 = g5Var.ezDzCv6;
                boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
                qc qcVar2 = PoseTrack_tc.HumColm;
                int i2 = (booleanValue ? 1 : 0) | (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue() ? 1 : 0);
                if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue()) {
                    utVar = new UI_ut(this, i, (Runnable) Pb4JcqXq.VyNX2(pXDHu));
                } else {
                    utVar = null;
                    i = i2;
                }
                UI_ut utVar2 = utVar;
                if (i != 0) {
                    h32.YjE2wtb2.ETXmI.AAWjF6fH(this.ADIKda, this.AAWjF6fH, true, null, str2, null, utVar2, this.rj2oTU, this.v1apS, this.u7AVZt5, this.VqSO4Lt.UgSSdblux());
                    return;
                }
                return;
            }
            return;
        }
        jFnKp = "";
        int i3 = 1;
        if (true != TextUtils.isEmpty(jFnKp)) {
        }
        if (TextUtils.isEmpty(str2)) {
        }
    }

    @Override // defpackage.ly
    public final String yzolvGg() {
        return this.AAWjF6fH.ADIKda;
    }
}
