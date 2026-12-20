package defpackage;

import com.alluka.keyflawx.style.LayerStyleManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class EDdrGK7h implements DzgBfVgY {
    public final String CGCJaHsiIM;
    public final String GNJJJSAf;
    public final String VjuiSz15;

    public EDdrGK7h(String str, String str2) {
        this.VjuiSz15 = str;
        this.GNJJJSAf = str2;
        this.CGCJaHsiIM = "kf_style:".concat(str);
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return ZD4P9q.l844Z;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(null);
        if (wMfnL4Ss == null) {
            return 0;
        }
        if (j < 0) {
            j = -1;
        }
        QigpcTxW CGCJaHsiIM = LayerStyleManager.CGCJaHsiIM(wMfnL4Ss, LayerStyleManager.UycxZ1sk(j), true);
        String str = this.VjuiSz15;
        switch (str.hashCode()) {
            case -1563765824:
                if (str.equals("shadow_size")) {
                    return SpeIa36AK.DPcYq08IPM(CGCJaHsiIM.CGCJaHsiIM);
                }
                return 0;
            case -1248643713:
                if (str.equals("shadow_alpha")) {
                    return SpeIa36AK.DPcYq08IPM(CGCJaHsiIM.gF9zmS4);
                }
                return 0;
            case -1234698898:
                if (str.equals("shadow_pos_x")) {
                    return SpeIa36AK.DPcYq08IPM(CGCJaHsiIM.UHRdfFZU);
                }
                return 0;
            case -1234698897:
                if (str.equals("shadow_pos_y")) {
                    return SpeIa36AK.DPcYq08IPM(CGCJaHsiIM.GKq38MfC);
                }
                return 0;
            case 748806196:
                if (str.equals("border_size")) {
                    return SpeIa36AK.DPcYq08IPM(CGCJaHsiIM.be1UVu8);
                }
                return 0;
            default:
                return 0;
        }
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return "style_" + this.VjuiSz15;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(null);
        if (wMfnL4Ss == null) {
            return;
        }
        if (j < 0) {
            j = -1;
        }
        long UycxZ1sk = LayerStyleManager.UycxZ1sk(j);
        if (!"shadow_pos".equals(this.VjuiSz15)) {
            String str = this.VjuiSz15;
            if (wMfnL4Ss.length() == 0) {
                return;
            }
            zZMjorsI PQeTSVc = LayerStyleManager.PQeTSVc(wMfnL4Ss);
            synchronized (PQeTSVc) {
                try {
                    LinkedHashMap linkedHashMap = PQeTSVc.PQeTSVc;
                    Object obj = linkedHashMap.get(str);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(str, obj);
                    }
                    List list = (List) obj;
                    int c3kDDFvK3 = LayerStyleManager.c3kDDFvK3(list, UycxZ1sk);
                    if (c3kDDFvK3 >= 0) {
                        list.remove(c3kDDFvK3);
                        if (list.isEmpty()) {
                            PQeTSVc.PQeTSVc.remove(str);
                        }
                    } else {
                        if (LayerStyleManager.rebHBOT7M(str)) {
                            list.add(new V89bSX2BkV(LayerStyleManager.gF9zmS4(PQeTSVc, str, UycxZ1sk), UycxZ1sk));
                        } else {
                            list.add(new V89bSX2BkV(UycxZ1sk, LayerStyleManager.GKq38MfC(PQeTSVc, str, UycxZ1sk)));
                        }
                        Collections.sort(list, LayerStyleManager.c3kDDFvK3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            LayerStyleManager.iAaOLnv();
            return;
        }
        if (wMfnL4Ss.length() == 0) {
            return;
        }
        boolean Ads_z = LayerStyleManager.TmbWSdE(wMfnL4Ss, "shadow_pos_x", UycxZ1sk) || LayerStyleManager.TmbWSdE(wMfnL4Ss, "shadow_pos_y", UycxZ1sk);
        zZMjorsI PQeTSVc2 = LayerStyleManager.PQeTSVc(wMfnL4Ss);
        synchronized (PQeTSVc2) {
            try {
                if (Ads_z) {
                    LayerStyleManager.oS1pctgTVU(PQeTSVc2, "shadow_pos_x", UycxZ1sk);
                    LayerStyleManager.oS1pctgTVU(PQeTSVc2, "shadow_pos_y", UycxZ1sk);
                } else {
                    float GKq38MfC = LayerStyleManager.GKq38MfC(PQeTSVc2, "shadow_pos_x", UycxZ1sk);
                    LinkedHashMap linkedHashMap2 = PQeTSVc2.PQeTSVc;
                    Object obj2 = linkedHashMap2.get("shadow_pos_x");
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap2.put("shadow_pos_x", obj2);
                    }
                    LayerStyleManager.f7PKgqLlb0((List) obj2, UycxZ1sk, GKq38MfC);
                    float GKq38MfC2 = LayerStyleManager.GKq38MfC(PQeTSVc2, "shadow_pos_y", UycxZ1sk);
                    LinkedHashMap linkedHashMap3 = PQeTSVc2.PQeTSVc;
                    Object obj3 = linkedHashMap3.get("shadow_pos_y");
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap3.put("shadow_pos_y", obj3);
                    }
                    LayerStyleManager.f7PKgqLlb0((List) obj3, UycxZ1sk, GKq38MfC2);
                }
            } finally {
            }
        }
        LayerStyleManager.iAaOLnv();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(null);
        if (wMfnL4Ss == null) {
            return false;
        }
        if (j < 0) {
            j = -1;
        }
        long UycxZ1sk = LayerStyleManager.UycxZ1sk(j);
        return "shadow_pos".equals(this.VjuiSz15) ? LayerStyleManager.TmbWSdE(wMfnL4Ss, "shadow_pos_x", UycxZ1sk) || LayerStyleManager.TmbWSdE(wMfnL4Ss, "shadow_pos_y", UycxZ1sk) : LayerStyleManager.TmbWSdE(wMfnL4Ss, this.VjuiSz15, UycxZ1sk);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(null);
        if (wMfnL4Ss == null) {
            return false;
        }
        return "shadow_pos".equals(this.VjuiSz15) ? LayerStyleManager.be1UVu8(wMfnL4Ss, "shadow_pos_x") > 0 || LayerStyleManager.be1UVu8(wMfnL4Ss, "shadow_pos_y") > 0 : LayerStyleManager.be1UVu8(wMfnL4Ss, this.VjuiSz15) > 0;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(null);
        if (wMfnL4Ss == null) {
            return;
        }
        if (j < 0) {
            j = -1;
        }
        long UycxZ1sk = LayerStyleManager.UycxZ1sk(j);
        if ("shadow_color".equals(this.VjuiSz15) || "border_color".equals(this.VjuiSz15) || "shadow_pos".equals(this.VjuiSz15)) {
            return;
        }
        LayerStyleManager.rGbTXx59A(wMfnL4Ss, this.VjuiSz15, i, UycxZ1sk, false);
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return new Q9ixiMC(this);
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.CGCJaHsiIM;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.GNJJJSAf;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return ("shadow_pos_x".equals(this.VjuiSz15) || "shadow_pos_y".equals(this.VjuiSz15)) ? new yLL1s(-100, 100) : new yLL1s(0, 100);
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
