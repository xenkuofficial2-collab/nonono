package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class UI_hx implements h10, y10, q10, HgJy4y4c, o10, x30, k20 {
    public final Executor AAWjF6fH;
    public final Context ADIKda;
    public final ScheduledExecutorService ETXmI;
    public final pn0 K9OlLG;
    public final q00 LjzdkTaiR;
    public final zm0 LyrUgTu;
    public final UI_SfPYoFu O6GpiiET;
    public final Executor QVd7WzeM;
    public final UI_c6 VqSO4Lt;
    public final Set kYyJL6z;
    public final jd qLct9R1Ik;
    public final WeakReference rGxYDgGQl;
    public final WeakReference rj2oTU;
    public boolean u7AVZt5;
    public final h20 v1apS;
    public final qq0 wZgCypW;
    public final in0 yzolvGg;
    public final AtomicBoolean nccOKIk2y = new AtomicBoolean();
    public C9ZOf8Kr8 efpUr = null;

    public UI_hx(Context context, jq jqVar, Executor executor, ScheduledExecutorService scheduledExecutorService, in0 in0Var, zm0 zm0Var, qq0 qq0Var, pn0 pn0Var, View view, UI_zs zsVar, UI_c6 c6Var, jd jdVar, UI_SfPYoFu sfPYoFu, h20 h20Var, q00 q00Var, Set set) {
        this.ADIKda = context;
        this.AAWjF6fH = jqVar;
        this.QVd7WzeM = executor;
        this.ETXmI = scheduledExecutorService;
        this.yzolvGg = in0Var;
        this.LyrUgTu = zm0Var;
        this.wZgCypW = qq0Var;
        this.K9OlLG = pn0Var;
        this.VqSO4Lt = c6Var;
        this.rj2oTU = new WeakReference(view);
        this.rGxYDgGQl = new WeakReference(zsVar);
        this.qLct9R1Ik = jdVar;
        this.O6GpiiET = sfPYoFu;
        this.v1apS = h20Var;
        this.LjzdkTaiR = q00Var;
        this.kYyJL6z = set;
    }

    @Override // defpackage.x30
    public final void AAWjF6fH() {
        zm0 zm0Var = this.LyrUgTu;
        this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", zm0Var.fOimT, null, null), null);
    }

    @Override // defpackage.k20
    public final void ADIKda() {
        zm0 zm0Var = this.LyrUgTu;
        if (zm0Var.l844Z == 4) {
            this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", zm0Var.Kw4VCW3, null, null), null);
        }
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
    }

    public final List UgSSdblux() {
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yqUWcfZwO)).booleanValue();
        zm0 zm0Var = this.LyrUgTu;
        if (booleanValue) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            Context context = this.ADIKda;
            if (UI_d22.ul9uLJUM(context)) {
                Object systemService = context.getSystemService("display");
                Integer valueOf = systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null;
                if (valueOf != null) {
                    int min = Math.min(valueOf.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = zm0Var.ul9uLJUM.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(min)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return zm0Var.ul9uLJUM;
    }

    @Override // defpackage.h10
    public final void efpUr() {
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
        zm0 zm0Var = this.LyrUgTu;
        this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", zm0Var.ADIKda, null, null), null);
    }

    @Override // defpackage.y10
    public final synchronized void l844Z() {
        UI_SfPYoFu sfPYoFu;
        long j;
        try {
            if (this.u7AVZt5) {
                ArrayList arrayList = new ArrayList(UgSSdblux());
                zm0 zm0Var = this.LyrUgTu;
                arrayList.addAll(zm0Var.UgSSdblux);
                this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, true, null, null, arrayList, null, null), null);
            } else {
                pn0 pn0Var = this.K9OlLG;
                qq0 qq0Var = this.wZgCypW;
                in0 in0Var = this.yzolvGg;
                zm0 zm0Var2 = this.LyrUgTu;
                pn0Var.f6rOkeW(qq0Var.f6rOkeW(in0Var, zm0Var2, false, "", "", zm0Var2.yzolvGg, null, null), null);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IxeTUGf)).booleanValue() && (sfPYoFu = this.O6GpiiET) != null) {
                    List list = ((zm0) sfPYoFu.QVd7WzeM).yzolvGg;
                    String ul9uLJUM = ((ag0) sfPYoFu.ETXmI).ul9uLJUM();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(qq0.whjgU((String) it.next(), "@gw_adnetstatus@", ul9uLJUM));
                    }
                    ag0 ag0Var = (ag0) sfPYoFu.ETXmI;
                    synchronized (ag0Var) {
                        j = ag0Var.pCMOplmOO;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        arrayList3.add(qq0.whjgU((String) obj, "@gw_ttr@", Long.toString(j, 10)));
                    }
                    pn0Var.f6rOkeW(qq0Var.f6rOkeW((in0) sfPYoFu.AAWjF6fH, (zm0) sfPYoFu.QVd7WzeM, false, "", "", arrayList3, null, null), null);
                }
                pn0Var.f6rOkeW(qq0Var.f6rOkeW(in0Var, zm0Var2, false, "", "", zm0Var2.UgSSdblux, null, null), null);
            }
            this.u7AVZt5 = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
        jn0 jn0Var;
        zm0 zm0Var = this.LyrUgTu;
        List list = zm0Var.pCMOplmOO;
        qq0 qq0Var = this.wZgCypW;
        qq0Var.getClass();
        ArrayList arrayList = new ArrayList();
        qq0Var.pCMOplmOO.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = vnVar.ADIKda;
            String num = Integer.toString(vnVar.AAWjF6fH);
            boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.g190Ew0u)).booleanValue();
            DataModel_j21 j21Var = b21.ADIKda;
            if (booleanValue) {
                kn0 kn0Var = qq0Var.HFMOOd6dn;
                if (kn0Var != null && (jn0Var = kn0Var.f6rOkeW) != null) {
                    j21Var = new o21(jn0Var);
                }
            } else {
                jn0 jn0Var2 = qq0Var.UgSSdblux;
                if (jn0Var2 != null) {
                    j21Var = new o21(jn0Var2);
                }
            }
            String str4 = (String) j21Var.whjgU(xUr1Qlpx.LjzdkTaiR).f6rOkeW();
            String str5 = (String) j21Var.whjgU(xUr1Qlpx.v1apS).f6rOkeW();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Graphics_ucfY3hUbt.rDKpR1(qq0.whjgU(qq0.whjgU(qq0.whjgU(qq0.whjgU(qq0.whjgU(qq0.whjgU((String) it.next(), "@gw_rwd_userid@", Uri.encode(str4)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(currentTimeMillis)), "@gw_rwd_itm@", Uri.encode(str3)), "@gw_rwd_amt@", num), "@gw_sdkver@", qq0Var.whjgU), qq0Var.l844Z, zm0Var.A05T2PMh, zm0Var.rhcemTaC));
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
        this.K9OlLG.f6rOkeW(arrayList, null);
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        if (this.nccOKIk2y.compareAndSet(false, true)) {
            qc qcVar = PoseTrack_tc.q6aZsXqMf;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            int intValue = ((Integer) scVar.f6rOkeW(qcVar)).intValue();
            if (intValue > 0) {
                wZgCypW(intValue, ((Integer) scVar2.f6rOkeW(PoseTrack_tc.OB3W7R)).intValue());
            } else if (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.WSW6ryj)).booleanValue()) {
                rj2oTU();
            } else {
                this.QVd7WzeM.execute(new xw(this, 0));
            }
        }
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        if ((((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yAWRFT8N)).booleanValue() && ((bn0) this.yzolvGg.whjgU.AAWjF6fH).pCMOplmOO) || !((Boolean) zd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            zm0 zm0Var = this.LyrUgTu;
            this.K9OlLG.whjgU(true == h32.YjE2wtb2.pCMOplmOO.ADIKda(this.ADIKda) ? 2 : 1, this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", zm0Var.ezDzCv6, null, null));
        } else {
            jd jdVar = this.qLct9R1Ik;
            jdVar.getClass();
            r61 jFnKp = PoseTrack_fr1.jFnKp(v71.rj2oTU((v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(c81.AAWjF6fH), ((Long) zd.ezDzCv6.udFZ2CUi()).longValue(), TimeUnit.MILLISECONDS, jdVar.ezDzCv6)), Throwable.class, xUr1Qlpx.UgSSdblux, kq.pCMOplmOO);
            jFnKp.l844Z(new Ads_z71(jFnKp, 0, new gUgBW1mY(24, this)), this.AAWjF6fH);
        }
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
    }

    public final void rj2oTU() {
        int i;
        C9ZOf8Kr8 c9ZOf8Kr8;
        zm0 zm0Var = this.LyrUgTu;
        List list = zm0Var.ul9uLJUM;
        if (list == null || list.isEmpty()) {
            return;
        }
        qc qcVar = PoseTrack_tc.OnwhP;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && this.efpUr == null) {
            gq gqVar = h32.YjE2wtb2.pCMOplmOO.ezDzCv6;
            Set set = this.kYyJL6z;
            String str = ((mn0) this.yzolvGg.f6rOkeW.AAWjF6fH).HFMOOd6dn;
            fq fqVar = gqVar.ETXmI;
            synchronized (fqVar.HFMOOd6dn) {
                try {
                    int i2 = fqVar.yzolvGg;
                    fqVar.yzolvGg = i2 + 1;
                    if (set.isEmpty()) {
                        c9ZOf8Kr8 = new C9ZOf8Kr8(i2, -1, -1, false);
                    } else {
                        String join = String.join(",", new TreeSet(set));
                        HashMap hashMap = fqVar.LyrUgTu;
                        Integer num = (Integer) hashMap.get(join);
                        int intValue = num == null ? 0 : num.intValue();
                        hashMap.put(join, Integer.valueOf(intValue + 1));
                        if (str == null) {
                            c9ZOf8Kr8 = new C9ZOf8Kr8(i2, intValue, -1, false);
                        } else {
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(join).length());
                            sb.append(str);
                            sb.append("|");
                            sb.append(join);
                            String sb2 = sb.toString();
                            HashMap hashMap2 = fqVar.wZgCypW;
                            Integer num2 = (Integer) hashMap2.get(sb2);
                            int intValue2 = num2 == null ? 0 : num2.intValue();
                            hashMap2.put(sb2, Integer.valueOf(intValue2 + 1));
                            c9ZOf8Kr8 = new C9ZOf8Kr8(i2, intValue, intValue2, false);
                        }
                    }
                } finally {
                }
            }
            this.efpUr = c9ZOf8Kr8;
        }
        String ADIKda = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.MlWa5Jurj)).booleanValue() ? this.VqSO4Lt.whjgU.ADIKda(this.ADIKda, (View) this.rj2oTU.get(), null) : null;
        if ((((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.yAWRFT8N)).booleanValue() && ((bn0) this.yzolvGg.whjgU.AAWjF6fH).pCMOplmOO) || !((Boolean) zd.pCMOplmOO.udFZ2CUi()).booleanValue()) {
            this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, ADIKda, null, UgSSdblux(), this.LjzdkTaiR, this.efpUr), this.v1apS);
            return;
        }
        if (((Boolean) zd.HFMOOd6dn.udFZ2CUi()).booleanValue() && ((i = zm0Var.whjgU) == 1 || i == 2 || i == 5)) {
        }
        v71 v71Var = (v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(c81.AAWjF6fH), ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.jtb1B)).longValue(), TimeUnit.MILLISECONDS, this.ETXmI);
        v71Var.l844Z(new Ads_z71(v71Var, 0, new MediaCodec_khwFzL((Object) this, (Object) ADIKda, false, 20)), this.AAWjF6fH);
    }

    @Override // defpackage.o10
    public final void ul9uLJUM(Ads_q90 q90Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.E9Jdjt)).booleanValue()) {
            int i = q90Var.ADIKda;
            ArrayList arrayList = new ArrayList();
            zm0 zm0Var = this.LyrUgTu;
            for (String str : zm0Var.wZgCypW) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2);
                sb.append("2.");
                sb.append(i);
                arrayList.add(qq0.whjgU(str, "@gw_mpe@", sb.toString()));
            }
            this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", arrayList, null, null), null);
        }
    }

    public final void wZgCypW(int i, int i2) {
        View view;
        if (i <= 0 || !((view = (View) this.rj2oTU.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            rj2oTU();
        } else {
            this.ETXmI.schedule(new yw(this, i, i2, 0), i2, TimeUnit.MILLISECONDS);
        }
    }

    @Override // defpackage.h10
    public final void whjgU() {
        zm0 zm0Var = this.LyrUgTu;
        this.K9OlLG.f6rOkeW(this.wZgCypW.f6rOkeW(this.yzolvGg, zm0Var, false, "", "", zm0Var.HFMOOd6dn, null, null), null);
    }
}
