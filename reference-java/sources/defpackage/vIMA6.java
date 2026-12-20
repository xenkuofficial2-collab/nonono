package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class vIMA6 {
    public final boolean AAWjF6fH;
    public final long ADIKda;
    public final float ETXmI;
    public final String HFMOOd6dn;
    public final ArrayList K9OlLG;
    public final boolean LyrUgTu;
    public final xTCUf4aI O6GpiiET;
    public final Float QVd7WzeM;
    public final String UgSSdblux;
    public final int VqSO4Lt;
    public final JVpAf ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final String pCMOplmOO;
    public ct5DDcp qLct9R1Ik;
    public final xTCUf4aI rGxYDgGQl;
    public final xTCUf4aI rj2oTU;
    public final float ul9uLJUM;
    public final qkDvyY wZgCypW;
    public final float whjgU;
    public final float yzolvGg;

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        if (r2 <= r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vIMA6(List list, float f, float f2, JVpAf jVpAf, float f3, float f4, String str, String str2, String str3, long j, boolean Ads_z, Float f5, float f6, float UI_f7, boolean z2, qkDvyY qkdvyy) {
        list.getClass();
        jVpAf.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = jVpAf;
        this.ul9uLJUM = f3;
        this.l844Z = f4;
        this.UgSSdblux = str;
        this.HFMOOd6dn = str2;
        this.pCMOplmOO = str3;
        this.ADIKda = j;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = f5;
        this.ETXmI = f6;
        this.yzolvGg = UI_f7;
        this.LyrUgTu = z2;
        this.wZgCypW = qkdvyy;
        final int i = 0;
        this.rj2oTU = new xTCUf4aI(new OeH2scV0n(this) { // from class: az3NY
            public final /* synthetic */ vIMA6 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i2 = i;
                vIMA6 vima6 = this.AAWjF6fH;
                switch (i2) {
                    case 0:
                        ct5DDcp ct5ddcp = vima6.qLct9R1Ik;
                        return ct5ddcp == null ? new ct5DDcp(vima6.K9OlLG, vima6.ezDzCv6) : ct5ddcp;
                    case 1:
                        Float f8 = vima6.QVd7WzeM;
                        float Ads_f9 = vima6.l844Z;
                        if (f8 != null) {
                            Ads_f9 = ModelVideoImportPipeline.JYycKj(Ads_f9 * 10000.0f) / 10000.0f;
                        }
                        float f10 = Ads_f9;
                        boolean z3 = (vima6.LyrUgTu || f8 != null || vima6.AAWjF6fH) ? 1 : 0;
                        ArrayList arrayList = vima6.K9OlLG;
                        float f11 = vima6.f6rOkeW;
                        float f12 = vima6.whjgU;
                        JVpAf jVpAf2 = vima6.ezDzCv6;
                        float f13 = z3 != 0 ? (4.0f * f10) + 1.0f : vima6.ul9uLJUM;
                        String str4 = vima6.UgSSdblux;
                        qkDvyY qkdvyy2 = vima6.wZgCypW;
                        qkDvyY qkdvyy3 = null;
                        if (qkdvyy2 != null) {
                            qkDvyY qkdvyy4 = qkdvyy2.whjgU.equals("relief") ? qkdvyy2 : null;
                            if (qkdvyy4 != null) {
                                qkdvyy3 = qkDvyY.f6rOkeW(qkdvyy4, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, 55);
                            }
                        }
                        vIMA6 vima62 = new vIMA6(arrayList, f11, f12, jVpAf2, f13, f10, str4, null, null, 0L, false, z3, qkdvyy3, 16256);
                        vima62.qLct9R1Ik = vima6.ul9uLJUM();
                        return vima62;
                    default:
                        int hashCode = oq9Xze3p.w1oFEcp8(Float.valueOf(vima6.f6rOkeW), Float.valueOf(vima6.whjgU), vima6.ezDzCv6, Float.valueOf(vima6.ul9uLJUM), Float.valueOf(vima6.l844Z), vima6.UgSSdblux, vima6.HFMOOd6dn, vima6.pCMOplmOO, Long.valueOf(vima6.ADIKda), Boolean.valueOf(vima6.AAWjF6fH), vima6.QVd7WzeM, Float.valueOf(vima6.ETXmI), Float.valueOf(vima6.yzolvGg), Boolean.valueOf(vima6.LyrUgTu), vima6.wZgCypW).hashCode();
                        ArrayList arrayList2 = vima6.K9OlLG;
                        int size = arrayList2.size();
                        while (r2 < size) {
                            Object obj = arrayList2.get(r2);
                            r2++;
                            hashCode = (hashCode * 31) + Arrays.hashCode((float[]) obj);
                        }
                        return Integer.valueOf(hashCode);
                }
            }
        });
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (Math.abs(f3) > Float.MAX_VALUE || f3 < TimelineKeyframeEngine.ezDzCv6 || (f3 > 4000.0f && !z2 && f5 == null)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        float min = (Math.min(f, f2) * 0.06f) + ((f5 != null || z2) ? 1.0E-4f : 0.0f);
        if (Math.abs(f4) > Float.MAX_VALUE || TimelineKeyframeEngine.ezDzCv6 > f4 || f4 > min) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (!Model3D_kWqxv.whjgU.contains(str)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (f5 != null) {
            if (Math.abs(f5.floatValue()) <= Float.MAX_VALUE) {
                float min2 = Math.min(f, f2) * 0.06f;
                float floatValue = f5.floatValue();
                if (floatValue >= TimelineKeyframeEngine.ezDzCv6) {
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (str2.length() > 1024 || str3.length() > 256) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (list.isEmpty()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (list.size() > 16666) {
            Analytics_hLre3N.wZgCypW("shape_point_limit");
            throw null;
        }
        long j2 = 0;
        while (list.iterator().hasNext()) {
            j2 += ((float[]) r1.next()).length / 2;
        }
        if (j2 > 50000) {
            Analytics_hLre3N.wZgCypW("shape_point_limit");
            throw null;
        }
        final int i2 = 2;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                float[] fArr = (float[]) it.next();
                if (fArr.length >= 6 && fArr.length % 2 == 0) {
                    for (float f8 : fArr) {
                        if (Math.abs(f8) <= Float.MAX_VALUE) {
                        }
                    }
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
        }
        this.VqSO4Lt = (int) j2;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            float[] fArr2 = (float[]) it2.next();
            arrayList.add(Arrays.copyOf(fArr2, fArr2.length));
        }
        this.K9OlLG = arrayList;
        final int i3 = 1;
        this.rGxYDgGQl = new xTCUf4aI(new OeH2scV0n(this) { // from class: az3NY
            public final /* synthetic */ vIMA6 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i3;
                vIMA6 vima6 = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        ct5DDcp ct5ddcp = vima6.qLct9R1Ik;
                        return ct5ddcp == null ? new ct5DDcp(vima6.K9OlLG, vima6.ezDzCv6) : ct5ddcp;
                    case 1:
                        Float f82 = vima6.QVd7WzeM;
                        float Ads_f9 = vima6.l844Z;
                        if (f82 != null) {
                            Ads_f9 = ModelVideoImportPipeline.JYycKj(Ads_f9 * 10000.0f) / 10000.0f;
                        }
                        float f10 = Ads_f9;
                        boolean z3 = (vima6.LyrUgTu || f82 != null || vima6.AAWjF6fH) ? 1 : 0;
                        ArrayList arrayList2 = vima6.K9OlLG;
                        float f11 = vima6.f6rOkeW;
                        float f12 = vima6.whjgU;
                        JVpAf jVpAf2 = vima6.ezDzCv6;
                        float f13 = z3 != 0 ? (4.0f * f10) + 1.0f : vima6.ul9uLJUM;
                        String str4 = vima6.UgSSdblux;
                        qkDvyY qkdvyy2 = vima6.wZgCypW;
                        qkDvyY qkdvyy3 = null;
                        if (qkdvyy2 != null) {
                            qkDvyY qkdvyy4 = qkdvyy2.whjgU.equals("relief") ? qkdvyy2 : null;
                            if (qkdvyy4 != null) {
                                qkdvyy3 = qkDvyY.f6rOkeW(qkdvyy4, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, 55);
                            }
                        }
                        vIMA6 vima62 = new vIMA6(arrayList2, f11, f12, jVpAf2, f13, f10, str4, null, null, 0L, false, z3, qkdvyy3, 16256);
                        vima62.qLct9R1Ik = vima6.ul9uLJUM();
                        return vima62;
                    default:
                        int hashCode = oq9Xze3p.w1oFEcp8(Float.valueOf(vima6.f6rOkeW), Float.valueOf(vima6.whjgU), vima6.ezDzCv6, Float.valueOf(vima6.ul9uLJUM), Float.valueOf(vima6.l844Z), vima6.UgSSdblux, vima6.HFMOOd6dn, vima6.pCMOplmOO, Long.valueOf(vima6.ADIKda), Boolean.valueOf(vima6.AAWjF6fH), vima6.QVd7WzeM, Float.valueOf(vima6.ETXmI), Float.valueOf(vima6.yzolvGg), Boolean.valueOf(vima6.LyrUgTu), vima6.wZgCypW).hashCode();
                        ArrayList arrayList22 = vima6.K9OlLG;
                        int size = arrayList22.size();
                        while (r2 < size) {
                            Object obj = arrayList22.get(r2);
                            r2++;
                            hashCode = (hashCode * 31) + Arrays.hashCode((float[]) obj);
                        }
                        return Integer.valueOf(hashCode);
                }
            }
        });
        this.O6GpiiET = new xTCUf4aI(new OeH2scV0n(this) { // from class: az3NY
            public final /* synthetic */ vIMA6 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i2;
                vIMA6 vima6 = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        ct5DDcp ct5ddcp = vima6.qLct9R1Ik;
                        return ct5ddcp == null ? new ct5DDcp(vima6.K9OlLG, vima6.ezDzCv6) : ct5ddcp;
                    case 1:
                        Float f82 = vima6.QVd7WzeM;
                        float Ads_f9 = vima6.l844Z;
                        if (f82 != null) {
                            Ads_f9 = ModelVideoImportPipeline.JYycKj(Ads_f9 * 10000.0f) / 10000.0f;
                        }
                        float f10 = Ads_f9;
                        boolean z3 = (vima6.LyrUgTu || f82 != null || vima6.AAWjF6fH) ? 1 : 0;
                        ArrayList arrayList2 = vima6.K9OlLG;
                        float f11 = vima6.f6rOkeW;
                        float f12 = vima6.whjgU;
                        JVpAf jVpAf2 = vima6.ezDzCv6;
                        float f13 = z3 != 0 ? (4.0f * f10) + 1.0f : vima6.ul9uLJUM;
                        String str4 = vima6.UgSSdblux;
                        qkDvyY qkdvyy2 = vima6.wZgCypW;
                        qkDvyY qkdvyy3 = null;
                        if (qkdvyy2 != null) {
                            qkDvyY qkdvyy4 = qkdvyy2.whjgU.equals("relief") ? qkdvyy2 : null;
                            if (qkdvyy4 != null) {
                                qkdvyy3 = qkDvyY.f6rOkeW(qkdvyy4, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, 55);
                            }
                        }
                        vIMA6 vima62 = new vIMA6(arrayList2, f11, f12, jVpAf2, f13, f10, str4, null, null, 0L, false, z3, qkdvyy3, 16256);
                        vima62.qLct9R1Ik = vima6.ul9uLJUM();
                        return vima62;
                    default:
                        int hashCode = oq9Xze3p.w1oFEcp8(Float.valueOf(vima6.f6rOkeW), Float.valueOf(vima6.whjgU), vima6.ezDzCv6, Float.valueOf(vima6.ul9uLJUM), Float.valueOf(vima6.l844Z), vima6.UgSSdblux, vima6.HFMOOd6dn, vima6.pCMOplmOO, Long.valueOf(vima6.ADIKda), Boolean.valueOf(vima6.AAWjF6fH), vima6.QVd7WzeM, Float.valueOf(vima6.ETXmI), Float.valueOf(vima6.yzolvGg), Boolean.valueOf(vima6.LyrUgTu), vima6.wZgCypW).hashCode();
                        ArrayList arrayList22 = vima6.K9OlLG;
                        int size = arrayList22.size();
                        while (r2 < size) {
                            Object obj = arrayList22.get(r2);
                            r2++;
                            hashCode = (hashCode * 31) + Arrays.hashCode((float[]) obj);
                        }
                        return Integer.valueOf(hashCode);
                }
            }
        });
    }

    public static vIMA6 f6rOkeW(vIMA6 vima6, float f, float f2, String str, boolean Ads_z, Float f3, float f4, float f5, boolean z2, String str2, String str3, long j, qkDvyY qkdvyy, int i) {
        float f6 = (i & 1) != 0 ? vima6.ul9uLJUM : f;
        float UI_f7 = (i & 2) != 0 ? vima6.l844Z : f2;
        String str4 = (i & 4) != 0 ? vima6.UgSSdblux : str;
        boolean z3 = (i & 8) != 0 ? vima6.AAWjF6fH : Ads_z;
        Float f8 = (i & 16) != 0 ? vima6.QVd7WzeM : f3;
        float Ads_f9 = (i & 32) != 0 ? vima6.ETXmI : f4;
        float f10 = (i & 64) != 0 ? vima6.yzolvGg : f5;
        boolean Ads_z4 = (i & Token.CATCH) != 0 ? vima6.LyrUgTu : z2;
        String str5 = (i & 256) != 0 ? vima6.HFMOOd6dn : str2;
        String str6 = (i & 512) != 0 ? vima6.pCMOplmOO : str3;
        long j2 = (i & 1024) != 0 ? vima6.ADIKda : j;
        qkDvyY qkdvyy2 = (i & 2048) != 0 ? vima6.wZgCypW : qkdvyy;
        vima6.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        vIMA6 vima62 = new vIMA6(vima6.K9OlLG, vima6.f6rOkeW, vima6.whjgU, vima6.ezDzCv6, f6, UI_f7, str4, str5, str6, j2, z3, f8, Ads_f9, f10, Ads_z4, qkdvyy2);
        vima62.qLct9R1Ik = vima6.ul9uLJUM();
        return vima62;
    }

    public final boolean equals(Object obj) {
        int nextInt;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vIMA6)) {
            return false;
        }
        int floatToIntBits = Float.floatToIntBits(this.f6rOkeW);
        vIMA6 vima6 = (vIMA6) obj;
        ArrayList arrayList = vima6.K9OlLG;
        if (floatToIntBits != Float.floatToIntBits(vima6.f6rOkeW) || Float.floatToIntBits(this.whjgU) != Float.floatToIntBits(vima6.whjgU) || this.ezDzCv6 != vima6.ezDzCv6 || Float.floatToIntBits(this.ul9uLJUM) != Float.floatToIntBits(vima6.ul9uLJUM) || Float.floatToIntBits(this.l844Z) != Float.floatToIntBits(vima6.l844Z) || !EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, vima6.UgSSdblux) || !EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, vima6.HFMOOd6dn) || !EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, vima6.pCMOplmOO) || this.ADIKda != vima6.ADIKda || this.AAWjF6fH != vima6.AAWjF6fH || !EffectDef_kpF3wsvz.nccOKIk2y(this.QVd7WzeM, vima6.QVd7WzeM) || this.LyrUgTu != vima6.LyrUgTu || this.ETXmI != vima6.ETXmI || this.yzolvGg != vima6.yzolvGg || !EffectDef_kpF3wsvz.efpUr(this.wZgCypW, vima6.wZgCypW)) {
            return false;
        }
        ArrayList arrayList2 = this.K9OlLG;
        if (arrayList2.size() != arrayList.size()) {
            return false;
        }
        Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList2);
        if ((udFZ2CUi instanceof Collection) && ((Collection) udFZ2CUi).isEmpty()) {
            return true;
        }
        Iterator it = udFZ2CUi.iterator();
        do {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return true;
            }
            nextInt = vga4y9fVar.nextInt();
        } while (Arrays.equals((float[]) arrayList2.get(nextInt), (float[]) arrayList.get(nextInt)));
        return false;
    }

    public final vIMA6 ezDzCv6() {
        return (vIMA6) this.rGxYDgGQl.getValue();
    }

    public final int hashCode() {
        return ((Number) this.O6GpiiET.getValue()).intValue();
    }

    public final ct5DDcp ul9uLJUM() {
        return (ct5DDcp) this.rj2oTU.getValue();
    }

    public final ArrayList whjgU() {
        ArrayList arrayList = this.K9OlLG;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float[] fArr = (float[]) obj;
            arrayList2.add(Arrays.copyOf(fArr, fArr.length));
        }
        return arrayList2;
    }

    public /* synthetic */ vIMA6(List list, float f, float f2, JVpAf jVpAf, float f3, float f4, String str, String str2, String str3, long j, boolean Ads_z, boolean z2, qkDvyY qkdvyy, int i) {
        this(list, f, f2, jVpAf, (i & 16) != 0 ? 40.0f : f3, (i & 32) != 0 ? 0.0f : f4, (i & 64) != 0 ? "round" : str, (i & Token.CATCH) != 0 ? "" : str2, (i & 256) != 0 ? "" : str3, (i & 512) != 0 ? 0L : j, (i & 1024) != 0 ? false : Ads_z, null, 0.5f, 0.5f, (i & 16384) != 0 ? false : z2, (i & 32768) != 0 ? null : qkdvyy);
    }
}
