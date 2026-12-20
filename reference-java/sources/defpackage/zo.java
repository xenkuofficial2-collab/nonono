package defpackage;

import android.content.Context;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public final class zo {
    public static final List ETXmI = Collections.synchronizedList(new ArrayList());
    public final bp HFMOOd6dn;
    public boolean UgSSdblux;
    public final ip1 f6rOkeW;
    public final Context l844Z;
    public final LinkedHashMap whjgU;
    public final ArrayList ezDzCv6 = new ArrayList();
    public final ArrayList ul9uLJUM = new ArrayList();
    public final Object pCMOplmOO = new Object();
    public final HashSet ADIKda = new HashSet();
    public boolean AAWjF6fH = false;
    public boolean QVd7WzeM = false;

    public zo(Context context, vQk05GH vqk05gh, bp bpVar, String str) {
        GLRender_Nah0nt.rGxYDgGQl(bpVar, "SafeBrowsing config Net_is not present.");
        this.l844Z = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.whjgU = new LinkedHashMap();
        this.HFMOOd6dn = bpVar;
        Iterator it = bpVar.yzolvGg.iterator();
        while (it.hasNext()) {
            this.ADIKda.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.ADIKda.remove("cookie".toLowerCase(Locale.ENGLISH));
        ip1 YjE2wtb2 = jq1.YjE2wtb2();
        YjE2wtb2.whjgU();
        ((jq1) YjE2wtb2.AAWjF6fH).DeqBrqJkz(9);
        if (str != null) {
            YjE2wtb2.whjgU();
            ((jq1) YjE2wtb2.AAWjF6fH).wDcZsq(str);
            YjE2wtb2.whjgU();
            ((jq1) YjE2wtb2.AAWjF6fH).JDp16(str);
        }
        kp1 nccOKIk2y = lp1.nccOKIk2y();
        String str2 = this.HFMOOd6dn.ADIKda;
        if (str2 != null) {
            nccOKIk2y.whjgU();
            ((lp1) nccOKIk2y.AAWjF6fH).efpUr(str2);
        }
        lp1 lp1Var = (lp1) nccOKIk2y.ezDzCv6();
        YjE2wtb2.whjgU();
        ((jq1) YjE2wtb2.AAWjF6fH).rDKpR1(lp1Var);
        dq1 nccOKIk2y2 = eq1.nccOKIk2y();
        boolean ul9uLJUM = F2hTx.f6rOkeW(this.l844Z).ul9uLJUM();
        nccOKIk2y2.whjgU();
        ((eq1) nccOKIk2y2.AAWjF6fH).YjE2wtb2(ul9uLJUM);
        String str3 = vqk05gh.ADIKda;
        if (str3 != null) {
            nccOKIk2y2.whjgU();
            ((eq1) nccOKIk2y2.AAWjF6fH).efpUr(str3);
        }
        eOtbc5OOe eotbc5ooe = eOtbc5OOe.whjgU;
        Context context2 = this.l844Z;
        eotbc5ooe.getClass();
        long f6rOkeW = eOtbc5OOe.f6rOkeW(context2);
        if (f6rOkeW > 0) {
            nccOKIk2y2.whjgU();
            ((eq1) nccOKIk2y2.AAWjF6fH).wG8XtF(f6rOkeW);
        }
        eq1 eq1Var = (eq1) nccOKIk2y2.ezDzCv6();
        YjE2wtb2.whjgU();
        ((jq1) YjE2wtb2.AAWjF6fH).BeCsUfuE(eq1Var);
        this.f6rOkeW = YjE2wtb2;
    }

    public final void f6rOkeW(String str) {
        synchronized (this.pCMOplmOO) {
            ip1 ip1Var = this.f6rOkeW;
            if (str == null) {
                ip1Var.whjgU();
                ((jq1) ip1Var.AAWjF6fH).Nz1TwXGk();
            } else {
                ip1Var.whjgU();
                ((jq1) ip1Var.AAWjF6fH).j8bBm6Bc(str);
            }
        }
    }

    public final void whjgU(int i, String str, Map map) {
        int u7AVZt5;
        synchronized (this.pCMOplmOO) {
            if (i == 3) {
                try {
                    this.QVd7WzeM = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedHashMap linkedHashMap = this.whjgU;
            if (linkedHashMap.containsKey(str)) {
                if (i == 3 && (u7AVZt5 = UI_s6jImW7A.u7AVZt5(3)) != 0) {
                    bq1 bq1Var = (bq1) linkedHashMap.get(str);
                    bq1Var.whjgU();
                    ((cq1) bq1Var.AAWjF6fH).lfEweIeJ(u7AVZt5);
                }
                return;
            }
            bq1 wG8XtF = cq1.wG8XtF();
            int u7AVZt52 = UI_s6jImW7A.u7AVZt5(i);
            if (u7AVZt52 != 0) {
                wG8XtF.whjgU();
                ((cq1) wG8XtF.AAWjF6fH).lfEweIeJ(u7AVZt52);
            }
            int size = linkedHashMap.size();
            wG8XtF.whjgU();
            ((cq1) wG8XtF.AAWjF6fH).YjE2wtb2(size);
            wG8XtF.whjgU();
            ((cq1) wG8XtF.AAWjF6fH).wDcZsq(str);
            rp1 nccOKIk2y = tp1.nccOKIk2y();
            if (!this.ADIKda.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.ADIKda.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        pp1 nccOKIk2y2 = qp1.nccOKIk2y();
                        nm1 nm1Var = str2.isEmpty() ? pm1.AAWjF6fH : new nm1(str2.getBytes(StandardCharsets.UTF_8));
                        nccOKIk2y2.whjgU();
                        ((qp1) nccOKIk2y2.AAWjF6fH).efpUr(nm1Var);
                        nm1 nm1Var2 = str3.isEmpty() ? pm1.AAWjF6fH : new nm1(str3.getBytes(StandardCharsets.UTF_8));
                        nccOKIk2y2.whjgU();
                        ((qp1) nccOKIk2y2.AAWjF6fH).wG8XtF(nm1Var2);
                        qp1 qp1Var = (qp1) nccOKIk2y2.ezDzCv6();
                        nccOKIk2y.whjgU();
                        ((tp1) nccOKIk2y.AAWjF6fH).efpUr(qp1Var);
                    }
                }
            }
            tp1 tp1Var = (tp1) nccOKIk2y.ezDzCv6();
            wG8XtF.whjgU();
            ((cq1) wG8XtF.AAWjF6fH).JDp16(tp1Var);
            linkedHashMap.put(str, wG8XtF);
        }
    }
}
