package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.security.NetworkSecurityPolicy;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_ut implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public UI_ut(Ads_yq0 yq0Var, Ads_q90 q90Var) {
        this.ADIKda = 22;
        this.AAWjF6fH = q90Var;
        Objects.requireNonNull(yq0Var);
        this.QVd7WzeM = yq0Var;
    }

    private final void ezDzCv6() {
        y41 y41Var = (y41) this.QVd7WzeM;
        synchronized (y41Var.QVd7WzeM) {
            ((F9alLhgA) y41Var.ETXmI).ADIKda((w42) this.AAWjF6fH);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01f2 A[Catch: all -> 0x00bd, TryCatch #3 {all -> 0x00bd, blocks: (B:14:0x009e, B:16:0x00ba, B:20:0x00c1, B:22:0x0184, B:25:0x0189, B:26:0x0190, B:28:0x01f2, B:29:0x0200, B:31:0x0210, B:33:0x0218, B:35:0x0224, B:36:0x022e, B:37:0x0252), top: B:13:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0210 A[Catch: all -> 0x00bd, TryCatch #3 {all -> 0x00bd, blocks: (B:14:0x009e, B:16:0x00ba, B:20:0x00c1, B:22:0x0184, B:25:0x0189, B:26:0x0190, B:28:0x01f2, B:29:0x0200, B:31:0x0210, B:33:0x0218, B:35:0x0224, B:36:0x022e, B:37:0x0252), top: B:13:0x009e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f6rOkeW() {
        String str;
        bl blVar;
        lp0 lp0Var = (lp0) this.AAWjF6fH;
        jp0 jp0Var = (jp0) this.QVd7WzeM;
        synchronized (lp0.rGxYDgGQl) {
            try {
                if (!lp0Var.VqSO4Lt) {
                    lp0Var.VqSO4Lt = true;
                    if (lp0.f6rOkeW()) {
                        try {
                            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                            lp0Var.ETXmI = UI_d22.jFnKp(lp0Var.ADIKda);
                        } catch (RemoteException | RuntimeException e) {
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CuiMonitor.gettingAppIdFromManifest", e);
                        }
                        eOtbc5OOe eotbc5ooe = eOtbc5OOe.whjgU;
                        Context context = lp0Var.ADIKda;
                        eotbc5ooe.getClass();
                        lp0Var.yzolvGg = eOtbc5OOe.f6rOkeW(context);
                        qc qcVar = PoseTrack_tc.OcMvl8qfV;
                        g5 g5Var = g5.l844Z;
                        int intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.D07Uk)).booleanValue()) {
                            long j = intValue;
                            kq.ul9uLJUM.scheduleWithFixedDelay(lp0Var, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j2 = intValue;
                            kq.ul9uLJUM.scheduleAtFixedRate(lp0Var, j2, j2, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VnaAqpU)).booleanValue()) {
                            lp0Var.K9OlLG.f6rOkeW();
                        }
                    }
                }
            } finally {
            }
        }
        if (lp0.f6rOkeW() && jp0Var != null) {
            synchronized (lp0.rj2oTU) {
                try {
                    pp0 pp0Var = lp0Var.QVd7WzeM;
                    int nccOKIk2y = ((sp0) pp0Var.AAWjF6fH).nccOKIk2y();
                    qc qcVar2 = PoseTrack_tc.f0yNULz;
                    g5 g5Var2 = g5.l844Z;
                    if (nccOKIk2y >= ((Integer) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).intValue()) {
                        return;
                    }
                    mp0 wG8XtF = op0.wG8XtF();
                    int i = jp0Var.yzolvGg;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).VIhQS3(i);
                    boolean Ads_z = jp0Var.whjgU;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).YjE2wtb2(Ads_z);
                    long j3 = jp0Var.f6rOkeW;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).wDcZsq(j3);
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).Je7HgT();
                    String str2 = lp0Var.AAWjF6fH.ADIKda;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).rDKpR1(str2);
                    String str3 = lp0Var.ETXmI;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).lfEweIeJ(str3);
                    String str4 = Build.VERSION.RELEASE;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).j8bBm6Bc(str4);
                    int i2 = Build.VERSION.SDK_INT;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).Nz1TwXGk(i2);
                    int i3 = jp0Var.wZgCypW;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).nccOKIk2y(i3);
                    int i4 = jp0Var.ezDzCv6;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).BeCsUfuE(i4);
                    long j4 = lp0Var.yzolvGg;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).jFnKp(j4);
                    int i5 = jp0Var.LyrUgTu;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).efpUr(i5);
                    String str5 = jp0Var.ul9uLJUM;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).HyZdy(str5);
                    String str6 = jp0Var.l844Z;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).DeqBrqJkz(str6);
                    String str7 = jp0Var.UgSSdblux;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).nxY6Wnl(str7);
                    z80 whjgU = lp0Var.LyrUgTu.whjgU(jp0Var.UgSSdblux);
                    if (whjgU != null && (blVar = whjgU.whjgU) != null) {
                        str = blVar.toString();
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).vnhhF08tq(str);
                        String str8 = jp0Var.HFMOOd6dn;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).udFZ2CUi(str8);
                        int i6 = jp0Var.pCMOplmOO;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).EdgpIq(i6);
                        String str9 = jp0Var.QVd7WzeM;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).UhKhm3qDn(str9);
                        String str10 = jp0Var.ADIKda;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).NypfFTf(str10);
                        String str11 = jp0Var.AAWjF6fH;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).w1oFEcp8(str11);
                        long j5 = jp0Var.ETXmI;
                        wG8XtF.whjgU();
                        ((op0) wG8XtF.AAWjF6fH).JDp16(j5);
                        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.rRSBiCem)).booleanValue()) {
                            Collection collection = lp0Var.wZgCypW;
                            wG8XtF.whjgU();
                            ((op0) wG8XtF.AAWjF6fH).IexGxNR((AbstractCollection) collection);
                        }
                        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.VnaAqpU)).booleanValue()) {
                            ku kuVar = lp0Var.K9OlLG;
                            ap1 ap1Var = kuVar.whjgU;
                            String str12 = kuVar.f6rOkeW;
                            if (ap1Var != null) {
                                wG8XtF.whjgU();
                                ((op0) wG8XtF.AAWjF6fH).ABtCvv(ap1Var);
                            }
                            if (str12 != null) {
                                wG8XtF.whjgU();
                                ((op0) wG8XtF.AAWjF6fH).A05T2PMh(str12);
                            }
                        }
                        qp0 nccOKIk2y2 = rp0.nccOKIk2y();
                        nccOKIk2y2.whjgU();
                        ((rp0) nccOKIk2y2.AAWjF6fH).efpUr((op0) wG8XtF.ezDzCv6());
                        pp0Var.whjgU();
                        ((sp0) pp0Var.AAWjF6fH).wG8XtF((rp0) nccOKIk2y2.ezDzCv6());
                    }
                    str = "";
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).vnhhF08tq(str);
                    String str82 = jp0Var.HFMOOd6dn;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).udFZ2CUi(str82);
                    int i62 = jp0Var.pCMOplmOO;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).EdgpIq(i62);
                    String str92 = jp0Var.QVd7WzeM;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).UhKhm3qDn(str92);
                    String str102 = jp0Var.ADIKda;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).NypfFTf(str102);
                    String str112 = jp0Var.AAWjF6fH;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).w1oFEcp8(str112);
                    long j52 = jp0Var.ETXmI;
                    wG8XtF.whjgU();
                    ((op0) wG8XtF.AAWjF6fH).JDp16(j52);
                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.rRSBiCem)).booleanValue()) {
                    }
                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.VnaAqpU)).booleanValue()) {
                    }
                    qp0 nccOKIk2y22 = rp0.nccOKIk2y();
                    nccOKIk2y22.whjgU();
                    ((rp0) nccOKIk2y22.AAWjF6fH).efpUr((op0) wG8XtF.ezDzCv6());
                    pp0Var.whjgU();
                    ((sp0) pp0Var.AAWjF6fH).wG8XtF((rp0) nccOKIk2y22.ezDzCv6());
                } finally {
                }
            }
        }
    }

    private final void whjgU() {
        Object h11Var;
        IInterface iInterface;
        IBinder iBinder = (IBinder) this.QVd7WzeM;
        int i = k11.ADIKda;
        if (iBinder == null) {
            h11Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
            h11Var = queryLocalInterface instanceof l11 ? (l11) queryLocalInterface : new h11(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService", 4);
        }
        ic2VA ic2va = (ic2VA) this.AAWjF6fH;
        Ads_zlwsdO zlwsdo = (Ads_zlwsdO) ic2va.whjgU;
        zlwsdo.qLct9R1Ik = h11Var;
        int i2 = 0;
        ((x91) zlwsdo.ETXmI).f6rOkeW("linkToDeath", new Object[0]);
        try {
            iInterface = (l11) zlwsdo.qLct9R1Ik;
        } catch (RemoteException e) {
            ((x91) ((Ads_zlwsdO) ic2va.whjgU).ETXmI).ul9uLJUM(e, "linkToDeath failed", new Object[0]);
        }
        if (iInterface == null) {
            throw null;
        }
        ((GHzvEz1v) iInterface).AAWjF6fH.linkToDeath((YWP8n3) zlwsdo.K9OlLG, 0);
        Ads_zlwsdO zlwsdo2 = (Ads_zlwsdO) ic2va.whjgU;
        zlwsdo2.ADIKda = false;
        synchronized (((ArrayList) zlwsdo2.LyrUgTu)) {
            try {
                ArrayList arrayList = (ArrayList) zlwsdo2.LyrUgTu;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                ((ArrayList) zlwsdo2.LyrUgTu).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0530 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View view;
        ka0 ka0Var;
        vn0 f6rOkeW;
        Executor executor;
        Ads_eb0 eb0Var;
        boolean Ads_z;
        SharedPreferences.Editor editor;
        int i = 6;
        int i2 = 3;
        int i3 = 5;
        int i4 = 0;
        switch (this.ADIKda) {
            case 0:
                ((vt) this.AAWjF6fH).ADIKda.ezDzCv6("pubVideoCmd", (HashMap) this.QVd7WzeM);
                return;
            case 1:
                kq.UgSSdblux.execute(new UI_qs((Ads_vv) this.AAWjF6fH, i2, (Runnable) this.QVd7WzeM));
                return;
            case 2:
                sw swVar = (sw) this.AAWjF6fH;
                Throwable th = (Throwable) this.QVd7WzeM;
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.knc4Xfd)).booleanValue();
                Context context = swVar.f6rOkeW;
                if (booleanValue) {
                    bn.ADIKda(context).AAWjF6fH("AttributionReporting", th);
                    return;
                } else {
                    bn.HFMOOd6dn(context).AAWjF6fH("AttributionReportingSampled", th);
                    return;
                }
            case 3:
                JSONObject jSONObject = (JSONObject) this.AAWjF6fH;
                String obj = jSONObject.toString();
                String LyrUgTu = lwH0w.LyrUgTu("Calling AFMA_updateActiveView(", obj, ")", new StringBuilder(obj.length() + 31));
                int i5 = s90.whjgU;
                s90.ezDzCv6(LyrUgTu);
                ((UI_zs) this.QVd7WzeM).whjgU("AFMA_updateActiveView", jSONObject);
                return;
            case 4:
                EOjDpU eOjDpU = (EOjDpU) this.QVd7WzeM;
                UI_KnTaQbWEN knTaQbWEN = (UI_KnTaQbWEN) this.AAWjF6fH;
                try {
                    knTaQbWEN.ADIKda.QVd7WzeM(eOjDpU.f6rOkeW);
                    return;
                } catch (IllegalStateException e) {
                    bn.HFMOOd6dn(knTaQbWEN.getContext()).AAWjF6fH("BaseAdView.loadAd", e);
                    return;
                }
            case 5:
                try {
                    ((h30) this.AAWjF6fH).mo5wZgCypW(this.QVd7WzeM);
                    return;
                } catch (Throwable th2) {
                    h32.YjE2wtb2.pCMOplmOO.l844Z("EventEmitter.notify", th2);
                    s90.whjgU();
                    return;
                }
            case 6:
                Graphics_YAHK1u yAHK1u = (Graphics_YAHK1u) this.AAWjF6fH;
                Object apply = ((pu1) this.QVd7WzeM).apply(yAHK1u.UgSSdblux);
                yAHK1u.UgSSdblux = apply;
                UI_qs qsVar = new UI_qs(yAHK1u, 7, apply);
                rm0 rm0Var = (rm0) yAHK1u.ezDzCv6;
                if (rm0Var.f6rOkeW.getLooper().getThread().isAlive()) {
                    rm0Var.HFMOOd6dn(qsVar);
                    return;
                }
                return;
            case 7:
                ((UI_o50) this.AAWjF6fH).pCMOplmOO((UI_r60) this.QVd7WzeM);
                return;
            case 8:
                UI_d60 d60Var = (UI_d60) this.AAWjF6fH;
                ViewGroup viewGroup = (ViewGroup) this.QVd7WzeM;
                mn0 mn0Var = d60Var.whjgU;
                ms1 ms1Var = d60Var.f6rOkeW;
                UI_u50 u50Var = d60Var.ul9uLJUM;
                synchronized (u50Var) {
                    view = u50Var.wZgCypW;
                }
                if (view != null) {
                    boolean z2 = viewGroup != null;
                    if (u50Var.VqSO4Lt() == 2 || u50Var.VqSO4Lt() == 1) {
                        ms1Var.K9OlLG(mn0Var.HFMOOd6dn, String.valueOf(u50Var.VqSO4Lt()), z2);
                        return;
                    } else {
                        if (u50Var.VqSO4Lt() == 6) {
                            String str = mn0Var.HFMOOd6dn;
                            ms1Var.K9OlLG(str, "2", z2);
                            ms1Var.K9OlLG(str, "1", z2);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 9:
                oz ozVar = (oz) this.QVd7WzeM;
                try {
                    w42 w42Var = (w42) ozVar.QVd7WzeM.HFMOOd6dn((w42) this.AAWjF6fH);
                    if (w42Var == null) {
                        ozVar.onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    YX9p0MOML yX9p0MOML = nOrPDso.whjgU;
                    w42Var.ul9uLJUM(yX9p0MOML, ozVar);
                    w42Var.ezDzCv6(yX9p0MOML, ozVar);
                    w42Var.f6rOkeW(yX9p0MOML, ozVar);
                    return;
                } catch (ih1LEig e2) {
                    if (e2.getCause() instanceof Exception) {
                        ozVar.ETXmI.LyrUgTu((Exception) e2.getCause());
                        return;
                    } else {
                        ozVar.ETXmI.LyrUgTu(e2);
                        return;
                    }
                } catch (Exception e3) {
                    ozVar.ETXmI.LyrUgTu(e3);
                    return;
                }
            case 10:
                ((ja0) this.AAWjF6fH).ul9uLJUM.f6rOkeW((String) this.QVd7WzeM, null);
                return;
            case 11:
                final Ads_eb0 eb0Var2 = (Ads_eb0) ((MediaCodec_q20) this.AAWjF6fH).AAWjF6fH;
                String str2 = (String) this.QVd7WzeM;
                Context context2 = eb0Var2.UgSSdblux;
                hp0 pCMOplmOO = hp0.pCMOplmOO(context2, 5);
                pCMOplmOO.f6rOkeW();
                try {
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObject2 = new JSONObject(str2).getJSONObject("initializer_settings").getJSONObject("config");
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        final String next = keys.next();
                        final hp0 pCMOplmOO2 = hp0.pCMOplmOO(context2, i3);
                        pCMOplmOO2.f6rOkeW();
                        pCMOplmOO2.LyrUgTu(next);
                        final Object obj2 = new Object();
                        final pq pqVar = new pq();
                        h2YQEP DeqBrqJkz = PoseTrack_fr1.DeqBrqJkz(pqVar, ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WEXH8)).longValue(), TimeUnit.SECONDS, eb0Var2.QVd7WzeM);
                        eb0Var2.ETXmI.f6rOkeW(next);
                        eb0Var2.wZgCypW.rj2oTU(next);
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        final long elapsedRealtime = SystemClock.elapsedRealtime();
                        DeqBrqJkz.l844Z(new Runnable() { // from class: db0
                            @Override // java.lang.Runnable
                            public final void run() {
                                Ads_eb0 eb0Var3 = eb0Var2;
                                Object obj3 = obj2;
                                pq pqVar2 = pqVar;
                                String str3 = next;
                                long j = elapsedRealtime;
                                hp0 hp0Var = pCMOplmOO2;
                                eb0Var3.getClass();
                                synchronized (obj3) {
                                    try {
                                        if (!pqVar2.ADIKda.isDone()) {
                                            h32.YjE2wtb2.QVd7WzeM.getClass();
                                            eb0Var3.ul9uLJUM((int) (SystemClock.elapsedRealtime() - j), str3, "Timeout.", false);
                                            eb0Var3.ETXmI.ezDzCv6(str3, "timeout");
                                            eb0Var3.wZgCypW.rGxYDgGQl(str3, "timeout");
                                            lp0 lp0Var = eb0Var3.K9OlLG;
                                            hp0Var.vnhhF08tq("Timeout");
                                            hp0Var.whjgU(false);
                                            lp0Var.whjgU(hp0Var.yzolvGg());
                                            pqVar2.f6rOkeW(Boolean.FALSE);
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                        }, eb0Var2.ADIKda);
                        arrayList.add(DeqBrqJkz);
                        Ads_ab0 ab0Var = new Ads_ab0(elapsedRealtime, obj2, next, pqVar, eb0Var2, pCMOplmOO2);
                        JSONObject optJSONObject = jSONObject2.optJSONObject(next);
                        ArrayList arrayList2 = new ArrayList();
                        if (optJSONObject != null) {
                            try {
                                JSONArray jSONArray = optJSONObject.getJSONArray("data");
                                for (int i6 = i4; i6 < jSONArray.length(); i6++) {
                                    JSONObject jSONObject3 = jSONArray.getJSONObject(i6);
                                    String optString = jSONObject3.optString("format", "");
                                    JSONObject optJSONObject2 = jSONObject3.optJSONObject("data");
                                    Bundle bundle = new Bundle();
                                    if (optJSONObject2 != null) {
                                        Iterator<String> keys2 = optJSONObject2.keys();
                                        while (keys2.hasNext()) {
                                            String next2 = keys2.next();
                                            bundle.putString(next2, optJSONObject2.optString(next2, ""));
                                        }
                                    }
                                    arrayList2.add(new bi(optString, bundle));
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        eb0Var2.ul9uLJUM(0, next, "", false);
                        try {
                            f6rOkeW = eb0Var2.pCMOplmOO.f6rOkeW(next, new JSONObject());
                            executor = eb0Var2.AAWjF6fH;
                            try {
                                eb0Var = eb0Var2;
                            } catch (on0 e4) {
                                e = e4;
                            }
                        } catch (on0 e5) {
                            e = e5;
                        }
                        try {
                            eb0Var2 = eb0Var;
                            executor.execute(new UI_b3zS3vS(eb0Var, next, ab0Var, f6rOkeW, arrayList2, 4, false));
                        } catch (on0 PoseTrack_e6) {
                            e = PoseTrack_e6;
                            eb0Var2 = eb0Var;
                            ab0Var = ab0Var;
                            try {
                                String str3 = "Failed to create Adapter.";
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IS9v1DpN)).booleanValue()) {
                                    String message = e.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 26);
                                    sb.append("Failed to create Adapter.");
                                    sb.append(" ");
                                    sb.append(message);
                                    str3 = sb.toString();
                                }
                                ab0Var.kwUGX(str3);
                            } catch (RemoteException unused2) {
                                int i7 = s90.whjgU;
                                s90.l844Z();
                            }
                            i3 = 5;
                            i4 = 0;
                        } catch (JSONException e7) {
                            e = e7;
                            eb0Var2 = eb0Var;
                            s90.whjgU();
                            eb0Var2.wZgCypW.lfEweIeJ("MalformedJson");
                            ka0Var = eb0Var2.ETXmI;
                            synchronized (ka0Var) {
                            }
                        }
                        i3 = 5;
                        i4 = 0;
                    }
                    h41 O6GpiiET = h41.O6GpiiET(arrayList);
                    Billing_n5 n5Var = new Billing_n5(eb0Var2, 7, pCMOplmOO);
                    Executor executor2 = eb0Var2.ADIKda;
                    s71 s71Var = new s71(O6GpiiET, false, false);
                    s71Var.kYyJL6z = new r71(s71Var, n5Var, executor2);
                    s71Var.LjzdkTaiR();
                    return;
                } catch (JSONException e8) {
                    e = e8;
                    s90.whjgU();
                    eb0Var2.wZgCypW.lfEweIeJ("MalformedJson");
                    ka0Var = eb0Var2.ETXmI;
                    synchronized (ka0Var) {
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue()) {
                            HashMap l844Z = ka0Var.l844Z();
                            l844Z.put("action", "aaia");
                            l844Z.put("aair", "MalformedJson");
                            ka0Var.whjgU.add(l844Z);
                        }
                    }
                    eb0Var2.l844Z.whjgU(e);
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdapterInitializer.updateAdapterStatus", e);
                    lp0 lp0Var = eb0Var2.K9OlLG;
                    pCMOplmOO.l844Z(e);
                    pCMOplmOO.whjgU(false);
                    lp0Var.whjgU(pCMOplmOO.yzolvGg());
                    return;
                }
            case 12:
                try {
                    ((ai) this.QVd7WzeM).jtb1B(((Ads_eb0) this.AAWjF6fH).whjgU());
                    return;
                } catch (RemoteException unused3) {
                    int Ads_i8 = s90.whjgU;
                    s90.l844Z();
                    return;
                }
            case 13:
                ((UI_KnTaQbWEN) ((UI_B85RScQ1) this.AAWjF6fH).yzolvGg).addView((View) Pb4JcqXq.VyNX2((PXDHu) this.QVd7WzeM));
                return;
            case 14:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue() && Timeline_xc1.pCMOplmOO.AAWjF6fH) {
                    ((MLInfer_pr0) this.AAWjF6fH).whjgU((View) this.QVd7WzeM);
                    return;
                }
                return;
            case 15:
                UI_ur0 ur0Var = (UI_ur0) this.AAWjF6fH;
                View view2 = (View) this.QVd7WzeM;
                sr0 sr0Var = sr0.ADIKda;
                for (MLInfer_pr0 pr0Var : ur0Var.ETXmI.values()) {
                    if (!pr0Var.UgSSdblux) {
                        pr0Var.whjgU.f6rOkeW(view2, sr0Var);
                    }
                }
                ur0Var.yzolvGg.f6rOkeW(view2, sr0Var);
                return;
            case 16:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.QVd7WzeM).registerReceiver(new YBWyI1m(i, (GLRender_lg0) this.AAWjF6fH), intentFilter);
                return;
            case 17:
                ((lh0) ((UI_SfPYoFu) ((t1) ((Graphics_VfGLH9F) this.AAWjF6fH).LyrUgTu).ETXmI).ETXmI).Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 18:
                ((UI_vl0) this.AAWjF6fH).ul9uLJUM.Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 19:
                ((mm0) ((Graphics_VfGLH9F) this.AAWjF6fH).LyrUgTu).l844Z.Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 20:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.QVd7WzeM;
                InputStream inputStream = (InputStream) this.AAWjF6fH;
                try {
                    try {
                        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                        try {
                            EffectDef_vg0.kYyJL6z(false, inputStream, autoCloseOutputStream);
                            autoCloseOutputStream.close();
                            inputStream.close();
                            return;
                        } finally {
                        }
                    } catch (IOException unused4) {
                        return;
                    }
                } finally {
                }
            case 21:
                f6rOkeW();
                return;
            case 22:
                Ads_yq0 yq0Var = (Ads_yq0) this.QVd7WzeM;
                Ads_q90 q90Var = (Ads_q90) this.AAWjF6fH;
                on onVar = yq0Var.ADIKda;
                if (onVar != null) {
                    try {
                        String str4 = yq0Var.ETXmI;
                        Parcel ZcicS = onVar.ZcicS();
                        ZcicS.writeString(str4);
                        o8.ezDzCv6(ZcicS, q90Var);
                        onVar.WAs82OgJ(ZcicS, 3);
                        return;
                    } catch (RemoteException unused5) {
                        int UI_i9 = s90.whjgU;
                        s90.HFMOOd6dn("Failed to call onAdFailedToPreload");
                        return;
                    }
                }
                return;
            case 23:
                ((pvwaZB) this.QVd7WzeM).f6rOkeW(mu0.f6rOkeW((Context) this.AAWjF6fH, "GLAS"));
                return;
            case 24:
                UI_vz0 vz0Var = (UI_vz0) this.AAWjF6fH;
                InputEvent inputEvent = (InputEvent) this.QVd7WzeM;
                try {
                    vz0Var.ADIKda(inputEvent);
                    if (inputEvent instanceof MotionEvent) {
                        ((MotionEvent) inputEvent).recycle();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    if (inputEvent instanceof MotionEvent) {
                        ((MotionEvent) inputEvent).recycle();
                    }
                    throw th3;
                }
            case 25:
                whjgU();
                return;
            case 26:
                Ads_zlwsdO zlwsdo = (Ads_zlwsdO) this.AAWjF6fH;
                try {
                    ((Runnable) this.QVd7WzeM).run();
                    return;
                } catch (RuntimeException e9) {
                    ((x91) zlwsdo.ETXmI).ezDzCv6("error caused by ", e9);
                    return;
                }
            case 27:
                ((j71) this.AAWjF6fH).v1apS((DataModel_b41) this.QVd7WzeM);
                return;
            case 28:
                ezDzCv6();
                return;
            default:
                ms1 ms1Var2 = (ms1) this.AAWjF6fH;
                Context context3 = (Context) this.QVd7WzeM;
                SharedPreferences sharedPreferences = context3.getSharedPreferences("admob", 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                try {
                    qc qcVar = PoseTrack_tc.x54gS;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context3);
                        int i10 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
                        int i11 = defaultSharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                        if (i10 != 0) {
                            if (i10 == -1) {
                            }
                        }
                        if (i11 == 1 || i11 == -1) {
                            Ads_z = false;
                            synchronized (ms1Var2.f6rOkeW) {
                                try {
                                    ms1Var2.UgSSdblux = sharedPreferences;
                                    ms1Var2.HFMOOd6dn = edit;
                                    NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                                    ms1Var2.pCMOplmOO = ms1Var2.UgSSdblux.getBoolean("use_https", ms1Var2.pCMOplmOO);
                                    ms1Var2.O6GpiiET = ms1Var2.UgSSdblux.getBoolean("content_url_opted_out", ms1Var2.O6GpiiET);
                                    ms1Var2.ADIKda = ms1Var2.UgSSdblux.getString("content_url_hashes", ms1Var2.ADIKda);
                                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && !ms1Var2.UgSSdblux.getBoolean("gad_has_migrated_idless_default", false) && (editor = ms1Var2.HFMOOd6dn) != null) {
                                        editor.remove("gad_idless");
                                        ms1Var2.HFMOOd6dn.putBoolean("gad_has_migrated_idless_default", true);
                                        ms1Var2.HFMOOd6dn.apply();
                                    }
                                    ms1Var2.QVd7WzeM = ms1Var2.UgSSdblux.getBoolean("gad_idless", Ads_z);
                                    ms1Var2.v1apS = ms1Var2.UgSSdblux.getBoolean("content_vertical_opted_out", ms1Var2.v1apS);
                                    ms1Var2.AAWjF6fH = ms1Var2.UgSSdblux.getString("content_vertical_hashes", ms1Var2.AAWjF6fH);
                                    ms1Var2.qLct9R1Ik = ms1Var2.UgSSdblux.getInt("version_code", ms1Var2.qLct9R1Ik);
                                    if (((Boolean) ud.HFMOOd6dn.udFZ2CUi()).booleanValue() && g5Var.ezDzCv6.AAWjF6fH) {
                                        ms1Var2.LyrUgTu = new cq(0L, "");
                                    } else {
                                        ms1Var2.LyrUgTu = new cq(ms1Var2.UgSSdblux.getLong("app_settings_last_update_ms", ms1Var2.LyrUgTu.UgSSdblux), ms1Var2.UgSSdblux.getString("app_settings_json", ms1Var2.LyrUgTu.l844Z));
                                    }
                                    ms1Var2.wZgCypW = ms1Var2.UgSSdblux.getLong("app_last_background_time_ms", ms1Var2.wZgCypW);
                                    ms1Var2.VqSO4Lt = ms1Var2.UgSSdblux.getInt("request_in_session_count", ms1Var2.VqSO4Lt);
                                    ms1Var2.K9OlLG = ms1Var2.UgSSdblux.getLong("first_ad_req_time_ms", ms1Var2.K9OlLG);
                                    ms1Var2.rj2oTU = ms1Var2.UgSSdblux.getStringSet("never_pool_slots", ms1Var2.rj2oTU);
                                    ms1Var2.LjzdkTaiR = ms1Var2.UgSSdblux.getString("display_cutout", ms1Var2.LjzdkTaiR);
                                    ms1Var2.wG8XtF = ms1Var2.UgSSdblux.getInt("app_measurement_npa", ms1Var2.wG8XtF);
                                    ms1Var2.YjE2wtb2 = ms1Var2.UgSSdblux.getInt("sd_app_measure_npa", ms1Var2.YjE2wtb2);
                                    ms1Var2.wDcZsq = ms1Var2.UgSSdblux.getLong("sd_app_measure_npa_ts", ms1Var2.wDcZsq);
                                    ms1Var2.kYyJL6z = ms1Var2.UgSSdblux.getString("inspector_info", ms1Var2.kYyJL6z);
                                    ms1Var2.u7AVZt5 = ms1Var2.UgSSdblux.getBoolean("linked_device", ms1Var2.u7AVZt5);
                                    ms1Var2.nccOKIk2y = ms1Var2.UgSSdblux.getString("linked_ad_unit", ms1Var2.nccOKIk2y);
                                    ms1Var2.efpUr = ms1Var2.UgSSdblux.getString("inspector_ui_storage", ms1Var2.efpUr);
                                    ms1Var2.ETXmI = ms1Var2.UgSSdblux.getString("IABTCF_TCString", ms1Var2.ETXmI);
                                    ms1Var2.yzolvGg = ms1Var2.UgSSdblux.getInt("gad_has_consent_for_cookies", ms1Var2.yzolvGg);
                                    ms1Var2.JDp16 = ms1Var2.UgSSdblux.getBoolean("is_install_referrer_reported", ms1Var2.JDp16);
                                    ms1Var2.rDKpR1 = ms1Var2.UgSSdblux.getInt("total_inflight_ad_limit", ms1Var2.rDKpR1);
                                    ms1Var2.lfEweIeJ = ms1Var2.UgSSdblux.getInt("default_queue_capacity", ms1Var2.lfEweIeJ);
                                    try {
                                        ms1Var2.rGxYDgGQl = new JSONObject(ms1Var2.UgSSdblux.getString("native_advanced_settings", "{}"));
                                    } catch (JSONException unused6) {
                                        int i12 = s90.whjgU;
                                        s90.AAWjF6fH(5);
                                    }
                                    ms1Var2.AAWjF6fH();
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    Ads_z = true;
                    synchronized (ms1Var2.f6rOkeW) {
                    }
                } catch (Throwable th4) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread", th4);
                    s90.whjgU();
                    return;
                }
                break;
        }
    }

    public /* synthetic */ UI_ut(b02 b02Var, w42 w42Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = w42Var;
        this.QVd7WzeM = b02Var;
    }

    public /* synthetic */ UI_ut(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
