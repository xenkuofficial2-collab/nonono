package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public final class Graphics_d10 implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public /* synthetic */ Graphics_d10(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    private final void ezDzCv6() {
        zo zoVar = (zo) this.AAWjF6fH;
        Bitmap bitmap = (Bitmap) this.QVd7WzeM;
        zoVar.getClass();
        nm1 nm1Var = pm1.AAWjF6fH;
        om1 om1Var = new om1();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, om1Var);
        synchronized (zoVar.pCMOplmOO) {
            ip1 ip1Var = zoVar.f6rOkeW;
            zp1 nccOKIk2y = aq1.nccOKIk2y();
            pm1 f6rOkeW = om1Var.f6rOkeW();
            nccOKIk2y.whjgU();
            ((aq1) nccOKIk2y.AAWjF6fH).wG8XtF(f6rOkeW);
            nccOKIk2y.whjgU();
            ((aq1) nccOKIk2y.AAWjF6fH).efpUr("image/png");
            nccOKIk2y.whjgU();
            ((aq1) nccOKIk2y.AAWjF6fH).YjE2wtb2(2);
            aq1 aq1Var = (aq1) nccOKIk2y.ezDzCv6();
            ip1Var.whjgU();
            ((jq1) ip1Var.AAWjF6fH).IexGxNR(aq1Var);
        }
    }

    private final void f6rOkeW() {
        bn bnVar = (bn) this.AAWjF6fH;
        Runnable runnable = (Runnable) this.QVd7WzeM;
        if (((IInterface) bnVar.rj2oTU) != null || bnVar.ADIKda) {
            if (!bnVar.ADIKda) {
                runnable.run();
                return;
            }
            Log.isLoggable("ServiceConnMgrImpl", 4);
            ArrayList arrayList = (ArrayList) bnVar.ETXmI;
            synchronized (arrayList) {
                arrayList.add(runnable);
            }
            return;
        }
        Log.isLoggable("ServiceConnMgrImpl", 4);
        ArrayList arrayList2 = (ArrayList) bnVar.ETXmI;
        synchronized (arrayList2) {
            arrayList2.add(runnable);
        }
        ic2VA ic2va = new ic2VA(2, bnVar);
        bnVar.qLct9R1Ik = ic2va;
        bnVar.ADIKda = true;
        if (((Context) bnVar.QVd7WzeM).bindService((Intent) bnVar.LyrUgTu, ic2va, 65)) {
            return;
        }
        Log.isLoggable("ServiceConnMgrImpl", 4);
        bnVar.ADIKda = false;
        ArrayList arrayList3 = (ArrayList) bnVar.ETXmI;
        synchronized (arrayList3) {
            arrayList3.clear();
        }
    }

    private final void whjgU() {
        boolean booleanValue;
        ck ckVar = (ck) this.AAWjF6fH;
        String str = (String) this.QVd7WzeM;
        synchronized (EffectDef_uz.class) {
            if (EffectDef_uz.f6rOkeW == null) {
                try {
                    ckVar.evaluateJavascript("(function(){})()", null);
                    EffectDef_uz.f6rOkeW = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    EffectDef_uz.f6rOkeW = Boolean.FALSE;
                }
            }
            booleanValue = EffectDef_uz.f6rOkeW.booleanValue();
        }
        if (booleanValue) {
            ckVar.evaluateJavascript(str, null);
        } else {
            ckVar.loadUrl("javascript:".concat(str));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable whjgU;
        iP4RzVyB e32Var;
        MediaPlayer.TrackInfo[] trackInfoArr;
        MediaFormat format;
        int i = 3;
        int i2 = 25;
        Application application = null;
        Object s8Var = null;
        boolean Ads_z = false;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        switch (this.ADIKda) {
            case 0:
                kYvkGUN kyvkgun = (kYvkGUN) this.QVd7WzeM;
                i30 i30Var = (i30) this.AAWjF6fH;
                if ((i30Var instanceof fx) && (whjgU = ((fx) i30Var).whjgU()) != null) {
                    kyvkgun.pCMOplmOO(whjgU);
                    return;
                }
                try {
                    if (!i30Var.isDone()) {
                        throw new IllegalStateException(EffectDef_s4NUsDJA4.LjzdkTaiR("Future was expected to be done: %s", i30Var));
                    }
                    while (true) {
                        try {
                            Object obj = i30Var.get();
                            if (Ads_z) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            wz wzVar = (wz) kyvkgun.yzolvGg;
                            if (intValue <= 0) {
                                ((Runnable) kyvkgun.ETXmI).run();
                                return;
                            }
                            int i6 = kyvkgun.AAWjF6fH;
                            int intValue2 = num.intValue();
                            wzVar.getClass();
                            BemFWjc f6rOkeW = Billing_l20.f6rOkeW(intValue2, "Billing override value was set by a license tester.");
                            wzVar.BeCsUfuE(93, i6, f6rOkeW);
                            ((ndJKljr9) kyvkgun.QVd7WzeM).f6rOkeW(f6rOkeW);
                            return;
                        } catch (InterruptedException unused) {
                            Ads_z = true;
                        } catch (Throwable th) {
                            if (Ads_z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    kyvkgun.pCMOplmOO(e.getCause());
                    return;
                } catch (Throwable th2) {
                    kyvkgun.pCMOplmOO(th2);
                    return;
                }
                break;
            case 1:
                WorkMgr_ODfsaj oDfsaj = (WorkMgr_ODfsaj) this.AAWjF6fH;
                Typeface typeface = (Typeface) this.QVd7WzeM;
                UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) oDfsaj.AAWjF6fH;
                if (gvdxcga4 != null) {
                    gvdxcga4.QVd7WzeM(typeface);
                    return;
                }
                return;
            case 2:
                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                int i7 = oxiWmg.l844Z;
                WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) this.AAWjF6fH;
                wDcZsq.getClass();
                ((oxiWmg) this.QVd7WzeM).f6rOkeW.l844Z(jfxwV);
                return;
            case 3:
                Guu1sJ guu1sJ = (Guu1sJ) this.QVd7WzeM;
                FNuV1kd fNuV1kd = guu1sJ.ETXmI;
                while (true) {
                    try {
                        ((Runnable) this.AAWjF6fH).run();
                    } catch (Throwable th3) {
                        Timeline_vOY1MgJ.efpUr(eNIMli.ADIKda, th3);
                    }
                    Runnable wG8XtF = guu1sJ.wG8XtF();
                    if (wG8XtF == null) {
                        return;
                    }
                    this.AAWjF6fH = wG8XtF;
                    i4++;
                    if (i4 >= 16 && fNuV1kd.nccOKIk2y(guu1sJ)) {
                        fNuV1kd.kYyJL6z(guu1sJ, this);
                        return;
                    }
                }
                break;
            case 4:
                ((PoseTrack_fPHcPXCO) this.QVd7WzeM).JDp16((ypHWXh) this.AAWjF6fH);
                return;
            case 5:
                try {
                    ((Runnable) this.QVd7WzeM).run();
                    synchronized (((ZZggHg) this.AAWjF6fH).ETXmI) {
                        ((ZZggHg) this.AAWjF6fH).f6rOkeW();
                    }
                    return;
                } catch (Throwable th4) {
                    synchronized (((ZZggHg) this.AAWjF6fH).ETXmI) {
                        ((ZZggHg) this.AAWjF6fH).f6rOkeW();
                        throw th4;
                    }
                }
            case 6:
                if (((BS7ZrDz) this.QVd7WzeM).ADIKda.ADIKda instanceof xzWoyMrVq) {
                    return;
                }
                try {
                    bNDn8 bndn8 = (bNDn8) ((takxJWGp5) this.AAWjF6fH).get();
                    if (bndn8 == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((BS7ZrDz) this.QVd7WzeM).QVd7WzeM.ezDzCv6 + ") but did not provide ForegroundInfo");
                    }
                    DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                    int Ads_i8 = BS7ZrDz.wZgCypW;
                    String str = ((BS7ZrDz) this.QVd7WzeM).QVd7WzeM.ezDzCv6;
                    wDcZsq2.getClass();
                    BS7ZrDz bS7ZrDz = (BS7ZrDz) this.QVd7WzeM;
                    takxJWGp5 takxjwgp5 = bS7ZrDz.ADIKda;
                    WorkMgr_vahYiNtn vahyintn = bS7ZrDz.yzolvGg;
                    Context context = bS7ZrDz.AAWjF6fH;
                    UUID id = bS7ZrDz.ETXmI.getId();
                    vahyintn.getClass();
                    takxJWGp5 takxjwgp52 = new takxJWGp5();
                    vahyintn.f6rOkeW.f6rOkeW(new UI_b3zS3vS(vahyintn, takxjwgp52, id, bndn8, context, 0));
                    takxjwgp5.ETXmI(takxjwgp52);
                    return;
                } catch (Throwable th5) {
                    ((BS7ZrDz) this.QVd7WzeM).ADIKda.QVd7WzeM(th5);
                    return;
                }
            case 7:
                if (((WorkMgr_vCFGrxQ) this.QVd7WzeM).u7AVZt5.ADIKda instanceof xzWoyMrVq) {
                    return;
                }
                try {
                    ((h2YQEP) this.AAWjF6fH).get();
                    DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                    int UI_i9 = WorkMgr_vCFGrxQ.efpUr;
                    String str2 = ((WorkMgr_vCFGrxQ) this.QVd7WzeM).ETXmI.ezDzCv6;
                    wDcZsq3.getClass();
                    WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.QVd7WzeM;
                    vcfgrxq.u7AVZt5.ETXmI(vcfgrxq.yzolvGg.startWork());
                    return;
                } catch (Throwable th6) {
                    ((WorkMgr_vCFGrxQ) this.QVd7WzeM).u7AVZt5.QVd7WzeM(th6);
                    return;
                }
            case 8:
                gqQv0 gqqv0 = (gqQv0) this.AAWjF6fH;
                Bundle bundle = (Bundle) this.QVd7WzeM;
                nhEnV nhenv = gqqv0.UgSSdblux;
                nhenv.getClass();
                if (((Boolean) nhenv.whjgU(new MediaCodec_khwFzL(nhenv, 14, bundle))).booleanValue()) {
                    gqqv0.HFMOOd6dn.f6rOkeW();
                    return;
                }
                return;
            case 9:
                ((ROaJSeDg) this.AAWjF6fH).whjgU.whjgU((Intent) this.QVd7WzeM);
                return;
            case 10:
                IGrrIq iGrrIq = (IGrrIq) this.AAWjF6fH;
                XwL4mat xwL4mat = (XwL4mat) this.QVd7WzeM;
                iGrrIq.f6rOkeW.f6rOkeW(xwL4mat.ETXmI, xwL4mat.yzolvGg, (String) xwL4mat.AAWjF6fH);
                return;
            case 11:
                dtIRv5X2 dtirv5x2 = (dtIRv5X2) this.QVd7WzeM;
                rxQUJ6e7 rxquj6e7 = (rxQUJ6e7) this.AAWjF6fH;
                NmSZyOoG nmSZyOoG = rxquj6e7.AAWjF6fH;
                if (nmSZyOoG.AAWjF6fH == 0) {
                    MpMHw1J mpMHw1J = rxquj6e7.QVd7WzeM;
                    GLRender_Nah0nt.rj2oTU(mpMHw1J);
                    NmSZyOoG nmSZyOoG2 = mpMHw1J.QVd7WzeM;
                    if (nmSZyOoG2.AAWjF6fH != 0) {
                        String valueOf = String.valueOf(nmSZyOoG2);
                        new Exception();
                        "Sign-in succeeded with resolve account failure: ".concat(valueOf);
                        dtirv5x2.K9OlLG.whjgU(nmSZyOoG2);
                        dtirv5x2.wZgCypW.wZgCypW();
                        return;
                    }
                    CoGiQC coGiQC = dtirv5x2.K9OlLG;
                    IBinder iBinder = mpMHw1J.AAWjF6fH;
                    if (iBinder == null) {
                        e32Var = null;
                    } else {
                        int i10 = hhLkmiN.AAWjF6fH;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        e32Var = queryLocalInterface instanceof iP4RzVyB ? (iP4RzVyB) queryLocalInterface : new e32(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                    }
                    Set set = dtirv5x2.yzolvGg;
                    coGiQC.getClass();
                    if (e32Var == null || set == null) {
                        new Exception();
                        coGiQC.whjgU(new NmSZyOoG(4, null, null));
                    } else {
                        coGiQC.ETXmI = e32Var;
                        coGiQC.yzolvGg = set;
                        if (coGiQC.ADIKda) {
                            ((l79ozV) coGiQC.AAWjF6fH).ETXmI(e32Var, set);
                        }
                    }
                } else {
                    dtirv5x2.K9OlLG.whjgU(nmSZyOoG);
                }
                dtirv5x2.wZgCypW.wZgCypW();
                return;
            case 12:
                MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) this.AAWjF6fH;
                zi ziVar = (zi) this.QVd7WzeM;
                String str3 = to0.f6rOkeW;
                su1 su1Var = (su1) khwfzl.QVd7WzeM;
                su1Var.getClass();
                UI_c30 c30Var = new UI_c30(10, ziVar);
                kc0 kc0Var = su1Var.ADIKda.O6GpiiET;
                kc0Var.ezDzCv6(25, c30Var);
                kc0Var.ul9uLJUM();
                return;
            case 13:
                MediaCodec_khwFzL khwfzl2 = (MediaCodec_khwFzL) this.AAWjF6fH;
                at1 at1Var = (at1) this.QVd7WzeM;
                khwfzl2.getClass();
                String str4 = to0.f6rOkeW;
                ((su1) khwfzl2.QVd7WzeM).ADIKda.jFnKp.LyrUgTu(at1Var);
                return;
            case 14:
                Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.AAWjF6fH;
                UI_UCRH6ME ucrh6me = (UI_UCRH6ME) this.QVd7WzeM;
                BemFWjc bemFWjc = Billing_l20.QVd7WzeM;
                rcvrrkq.rj2oTU(24, 3, bemFWjc);
                ucrh6me.LjzdkTaiR(bemFWjc);
                return;
            case 15:
                x xVar = (x) this.AAWjF6fH;
                jq jqVar = (jq) this.QVd7WzeM;
                h32 h32Var = h32.YjE2wtb2;
                m2 m2Var = h32Var.wZgCypW;
                Context context2 = xVar.f6rOkeW;
                if (m2Var.whjgU(context2, xVar.ul9uLJUM, xVar.l844Z)) {
                    jqVar.execute(new yUAlgnD(xVar, i));
                    return;
                } else {
                    h32Var.wZgCypW.ezDzCv6(context2, xVar.ul9uLJUM, xVar.l844Z);
                    return;
                }
            case 16:
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.AAWjF6fH;
                View view = (View) this.QVd7WzeM;
                try {
                    if (view.getParent() != null) {
                        ((WindowManager) m1A8Hm7.QVd7WzeM).removeView(view);
                    }
                } catch (RuntimeException unused2) {
                }
                m1A8Hm7.ETXmI = null;
                return;
            case 17:
                ((EAVuhBs) ((f8) this.AAWjF6fH).ezDzCv6).whjgU.evaluateJavascript((String) this.QVd7WzeM, null);
                return;
            case 18:
                f6rOkeW();
                return;
            case 19:
                UI_i9 i9Var = (UI_i9) this.QVd7WzeM;
                View view2 = (View) this.AAWjF6fH;
                i9Var.getClass();
                try {
                    e9 e9Var = new e9(i9Var.LyrUgTu, i9Var.wZgCypW, i9Var.K9OlLG, i9Var.VqSO4Lt, i9Var.qLct9R1Ik, i9Var.rj2oTU, i9Var.rGxYDgGQl, i9Var.LjzdkTaiR);
                    JFQRMx jFQRMx = h32.YjE2wtb2.HFMOOd6dn;
                    synchronized (jFQRMx.QVd7WzeM) {
                        try {
                            Ads_f9 f9Var = (Ads_f9) jFQRMx.ETXmI;
                            if (f9Var != null) {
                                application = f9Var.AAWjF6fH;
                            }
                        } finally {
                        }
                    }
                    if (application != null) {
                        String str5 = i9Var.O6GpiiET;
                        if (!TextUtils.isEmpty(str5)) {
                            String str6 = (String) view2.getTag(application.getResources().getIdentifier((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.OOSfM96gc), "id", application.getPackageName()));
                            if (str6 != null && str6.equals(str5)) {
                                return;
                            }
                        }
                    }
                    tmR69jjw0 f6rOkeW2 = i9Var.f6rOkeW(view2, e9Var);
                    e9Var.whjgU();
                    if (f6rOkeW2.whjgU == 0 && f6rOkeW2.ezDzCv6 == 0) {
                        return;
                    }
                    int i11 = f6rOkeW2.ezDzCv6;
                    if (i11 == 0 && e9Var.QVd7WzeM == 0) {
                        return;
                    }
                    if (i11 == 0) {
                        WorkMgr_w0 w0Var = i9Var.ETXmI;
                        synchronized (w0Var.QVd7WzeM) {
                            try {
                                if (((LinkedList) w0Var.ETXmI).contains(e9Var)) {
                                    return;
                                }
                            } finally {
                            }
                        }
                    }
                    i9Var.ETXmI.vnhhF08tq(e9Var);
                    return;
                } catch (Exception e2) {
                    int i12 = s90.whjgU;
                    s90.l844Z();
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ContentFetchTask.fetchContent", e2);
                    return;
                }
            case 20:
                Billing_rcvRrKq rcvrrkq2 = (Billing_rcvRrKq) this.AAWjF6fH;
                UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.QVd7WzeM;
                BemFWjc bemFWjc2 = Billing_l20.QVd7WzeM;
                rcvrrkq2.rj2oTU(24, 7, bemFWjc2);
                rk rkVar = km.AAWjF6fH;
                mr mrVar = mr.yzolvGg;
                bemFWjc2.getClass();
                PoseTrack_fPHcPXCO fphcpxco = (PoseTrack_fPHcPXCO) ld9agrp2i.AAWjF6fH;
                if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                    fphcpxco.resumeWith(new DataModel_yluye(bemFWjc2, mrVar));
                    return;
                }
                return;
            case 21:
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JobcrRZ)).booleanValue();
                Context context3 = (Context) this.QVd7WzeM;
                JFQRMx jFQRMx2 = (JFQRMx) this.AAWjF6fH;
                if (booleanValue) {
                    try {
                        try {
                            IBinder whjgU2 = PoseTrack_uoUWWh.v1apS(context3).whjgU("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger");
                            int i13 = t8.ADIKda;
                            if (whjgU2 != null) {
                                IInterface queryLocalInterface2 = whjgU2.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
                                s8Var = queryLocalInterface2 instanceof u8 ? (u8) queryLocalInterface2 : new s8(whjgU2, "com.google.android.gms.ads.clearcut.IClearcut", 4);
                            }
                            jFQRMx2.QVd7WzeM = s8Var;
                            ((s8) ((u8) jFQRMx2.QVd7WzeM)).ubMtR(new Pb4JcqXq(context3));
                            jFQRMx2.AAWjF6fH = true;
                            return;
                        } catch (RemoteException | e12 | NullPointerException unused3) {
                            s90.ezDzCv6("Cannot dynamite load clearcut");
                            return;
                        }
                    } catch (Exception e3) {
                        throw new e12(e3);
                    }
                }
                return;
            case 22:
                whjgU();
                return;
            case 23:
                oi oiVar = (oi) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                UI_zs zsVar = oiVar.ADIKda;
                if (zsVar != null) {
                    zsVar.loadData(str7, "text/html", "UTF-8");
                    return;
                }
                return;
            case 24:
                try {
                    ((Billing_rcvRrKq) ((Analytics_xm) this.AAWjF6fH).QVd7WzeM).wG8XtF.l844Z((BemFWjc) this.QVd7WzeM);
                    return;
                } catch (Throwable unused4) {
                    Billing_xl.pCMOplmOO("BillingClient");
                    return;
                }
            case 25:
                wi wiVar = (wi) this.QVd7WzeM;
                HbE13TyMD hbE13TyMD = (HbE13TyMD) this.AAWjF6fH;
                h32.YjE2wtb2.QVd7WzeM.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                try {
                    s90.f6rOkeW("loadJavascriptEngine > Before createJavascriptEngine");
                    Context context4 = (Context) hbE13TyMD.ezDzCv6;
                    vQk05GH vqk05gh = (vQk05GH) hbE13TyMD.l844Z;
                    oi oiVar2 = new oi();
                    UI_zs pCMOplmOO = un.pCMOplmOO(context4, new C9ZOf8Kr8(0, 0, 0), "", false, false, null, null, vqk05gh, null, null, new ja(), null, null, null, null, null);
                    oiVar2.ADIKda = pCMOplmOO;
                    pCMOplmOO.EdgpIq().setWillNotDraw(true);
                    s90.f6rOkeW("loadJavascriptEngine > After createJavascriptEngine");
                    s90.f6rOkeW("loadJavascriptEngine > Before setting new engine loaded listener");
                    ui uiVar = new ui(hbE13TyMD, arrayList, currentTimeMillis, wiVar, oiVar2);
                    UI_zs zsVar2 = oiVar2.ADIKda;
                    if (zsVar2 != null) {
                        zsVar2.WfEYtijf().K9OlLG = new Ads_rg0(27, uiVar);
                    }
                    s90.f6rOkeW("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
                    oiVar2.UgSSdblux("/jsLoaded", new qi(hbE13TyMD, currentTimeMillis, wiVar, oiVar2));
                    g6 g6Var = new g6(i2, Ads_z);
                    MLInfer_ri riVar = new MLInfer_ri(hbE13TyMD, oiVar2, g6Var);
                    g6Var.AAWjF6fH = riVar;
                    s90.f6rOkeW("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
                    if (!((Boolean) ae.ul9uLJUM.udFZ2CUi()).booleanValue() || TextUtils.equals(((Context) hbE13TyMD.ezDzCv6).getPackageName(), "com.google.android.gms")) {
                        oiVar2.UgSSdblux("/requestReload", riVar);
                    }
                    String str8 = (String) hbE13TyMD.ul9uLJUM;
                    s90.f6rOkeW("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str8)));
                    if (str8.endsWith(".js")) {
                        s90.f6rOkeW("loadJavascriptEngine > Before newEngine.loadJavascript");
                        s90.f6rOkeW("loadJavascript on adWebView from path: ".concat(str8));
                        oi.wZgCypW(new li(oiVar2, "<!DOCTYPE html><html><head><script src=\"" + str8 + "\"></script></head><body></body></html>", Ads_z ? 1 : 0));
                        s90.f6rOkeW("loadJavascriptEngine > After newEngine.loadJavascript");
                    } else if (str8.startsWith("<html>")) {
                        s90.f6rOkeW("loadJavascriptEngine > Before newEngine.loadHtml");
                        s90.f6rOkeW("loadHtml on adWebView from html");
                        oi.wZgCypW(new Graphics_d10(oiVar2, 23, str8));
                        s90.f6rOkeW("loadJavascriptEngine > After newEngine.loadHtml");
                    } else {
                        s90.f6rOkeW("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
                        s90.f6rOkeW("loadHtmlWrapper on adWebView from path: ".concat(str8));
                        oi.wZgCypW(new li(oiVar2, str8, 1));
                        s90.f6rOkeW("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
                    }
                    s90.f6rOkeW("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
                    UI_d22.ETXmI.postDelayed(new ti(hbE13TyMD, wiVar, oiVar2, arrayList, currentTimeMillis, 0), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.l844Z)).intValue());
                    return;
                } catch (Throwable th7) {
                    int i14 = s90.whjgU;
                    s90.l844Z();
                    qc qcVar = PoseTrack_tc.lpcPh4q;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        wiVar.LyrUgTu("SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine", th7);
                        return;
                    } else if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.aaN98VJ)).booleanValue()) {
                        h32.YjE2wtb2.pCMOplmOO.l844Z("SdkJavascriptFactory.loadJavascriptEngine", th7);
                        wiVar.ETXmI();
                        return;
                    } else {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SdkJavascriptFactory.loadJavascriptEngine", th7);
                        wiVar.ETXmI();
                        return;
                    }
                }
            case 26:
                w42 w42Var = (w42) this.AAWjF6fH;
                boolean z2 = w42Var.ul9uLJUM;
                oz ozVar = (oz) this.QVd7WzeM;
                if (z2) {
                    ozVar.ETXmI.wZgCypW();
                    return;
                }
                try {
                    ((oz) this.QVd7WzeM).ETXmI.ETXmI(ozVar.QVd7WzeM.HFMOOd6dn(w42Var));
                    return;
                } catch (ih1LEig e4) {
                    boolean z3 = e4.getCause() instanceof Exception;
                    oz ozVar2 = (oz) this.QVd7WzeM;
                    if (z3) {
                        ozVar2.ETXmI.LyrUgTu((Exception) e4.getCause());
                        return;
                    } else {
                        ozVar2.ETXmI.LyrUgTu(e4);
                        return;
                    }
                } catch (Exception e5) {
                    ((oz) this.QVd7WzeM).ETXmI.LyrUgTu(e5);
                    return;
                }
            case 27:
                ezDzCv6();
                return;
            case 28:
                UI_wq wqVar = (UI_wq) this.QVd7WzeM;
                MediaPlayer mediaPlayer = (MediaPlayer) this.AAWjF6fH;
                UI_zs zsVar3 = wqVar.QVd7WzeM;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() && zsVar3 != null && mediaPlayer != null) {
                    try {
                        MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
                        if (trackInfo != null) {
                            HashMap hashMap = new HashMap();
                            while (i3 < trackInfo.length) {
                                MediaPlayer.TrackInfo trackInfo2 = trackInfo[i3];
                                if (trackInfo2 != null) {
                                    int trackType = trackInfo2.getTrackType();
                                    if (trackType == i5) {
                                        MediaFormat format2 = trackInfo2.getFormat();
                                        if (format2 != null) {
                                            if (format2.containsKey("frame-rate")) {
                                                try {
                                                    hashMap.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                                } catch (ClassCastException unused5) {
                                                    hashMap.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                                }
                                            }
                                            if (format2.containsKey("bitrate")) {
                                                Integer valueOf2 = Integer.valueOf(format2.getInteger("bitrate"));
                                                wqVar.efpUr = valueOf2;
                                                hashMap.put("bitRate", String.valueOf(valueOf2));
                                            }
                                            if (format2.containsKey("width") && format2.containsKey("height")) {
                                                int integer = format2.getInteger("width");
                                                int integer2 = format2.getInteger("height");
                                                trackInfoArr = trackInfo;
                                                StringBuilder sb = new StringBuilder(np0.ezDzCv6(integer, 1) + String.valueOf(integer2).length());
                                                sb.append(integer);
                                                sb.append("x");
                                                sb.append(integer2);
                                                hashMap.put("resolution", sb.toString());
                                            } else {
                                                trackInfoArr = trackInfo;
                                            }
                                            if (format2.containsKey("mime")) {
                                                hashMap.put("videoMime", format2.getString("mime"));
                                            }
                                            if (Build.VERSION.SDK_INT >= 30 && format2.containsKey("codecs-string")) {
                                                hashMap.put("videoCodec", format2.getString("codecs-string"));
                                            }
                                            i3++;
                                            trackInfo = trackInfoArr;
                                            i5 = 1;
                                        }
                                    } else if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                                        if (format.containsKey("mime")) {
                                            hashMap.put("audioMime", format.getString("mime"));
                                        }
                                        if (Build.VERSION.SDK_INT >= 30 && format.containsKey("codecs-string")) {
                                            hashMap.put("audioCodec", format.getString("codecs-string"));
                                        }
                                    }
                                }
                                trackInfoArr = trackInfo;
                                i3++;
                                trackInfo = trackInfoArr;
                                i5 = 1;
                            }
                            if (!hashMap.isEmpty()) {
                                zsVar3.ezDzCv6("onMetadataEvent", hashMap);
                            }
                        }
                    } catch (RuntimeException PoseTrack_e6) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMediaPlayerView.reportMetadata", PoseTrack_e6);
                    }
                }
                Graphics_cr crVar = wqVar.u7AVZt5;
                if (crVar != null) {
                    crVar.l844Z();
                    return;
                }
                return;
            default:
                UI_pr prVar = (UI_pr) this.AAWjF6fH;
                String str9 = (String) this.QVd7WzeM;
                Graphics_cr crVar2 = prVar.wZgCypW;
                if (crVar2 != null) {
                    crVar2.ezDzCv6("exception", "what", "ExoPlayerAdapter exception", "extra", str9);
                    return;
                }
                return;
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(Graphics_d10.class.getSimpleName(), 4);
                kYvkGUN kyvkgun = (kYvkGUN) this.QVd7WzeM;
                MediaCodec_y40 y40Var = new MediaCodec_y40(16);
                ((MediaCodec_y40) sfPYoFu.ETXmI).QVd7WzeM = y40Var;
                sfPYoFu.ETXmI = y40Var;
                y40Var.AAWjF6fH = kyvkgun;
                return sfPYoFu.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ Graphics_d10(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }
}
