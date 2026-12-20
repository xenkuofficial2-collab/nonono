package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Handler;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Timeline_xc1 {
    public static int AAWjF6fH = 0;
    public static String ADIKda = "dev";
    public static PKZt48 ETXmI = null;
    public static PKZt48 K9OlLG = null;
    public static PKZt48 LyrUgTu = null;
    public static String QVd7WzeM = "";
    public static final QU1NFV ezDzCv6;
    public static final Graphics_gYOzq72AO l844Z;
    public static final Graphics_eUIIUBuip ul9uLJUM;
    public static PKZt48 wZgCypW;
    public static PKZt48 yzolvGg;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(7), false, 408935310);
    public static final TKHsI1 whjgU = new TKHsI1(8);
    public static final Graphics_gYOzq72AO UgSSdblux = new Graphics_gYOzq72AO(17);
    public static final MLInfer_p40 HFMOOd6dn = new MLInfer_p40(1);
    public static final pR1mssnZ pCMOplmOO = new pR1mssnZ(3);

    static {
        int i = 7;
        ezDzCv6 = new QU1NFV(i);
        ul9uLJUM = new Graphics_eUIIUBuip(i);
        l844Z = new Graphics_gYOzq72AO(i);
    }

    public static keVpa AAWjF6fH(keVpa kevpa) {
        kevpa.LyrUgTu();
        kevpa.QVd7WzeM = true;
        return kevpa.AAWjF6fH > 0 ? kevpa : keVpa.ETXmI;
    }

    public static Timeline_xsf5Ve8AE ADIKda(wrznDVW wrzndvw, String str) {
        List rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(wrzndvw.ul9uLJUM);
        Object obj = null;
        if (rGxYDgGQl == null) {
            return null;
        }
        Iterator it = rGxYDgGQl.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, str)) {
                obj = next;
                break;
            }
        }
        return (Timeline_xsf5Ve8AE) obj;
    }

    public static final List BeCsUfuE(int i, int i2, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            djDXJgNn djdxjgnn = (djDXJgNn) arrayList.get(i3);
            int index = djdxjgnn.getIndex();
            if (i <= index && index <= i2) {
                arrayList2.add(djdxjgnn);
            }
        }
        ZX2rm3VDs.CaRhJh1(arrayList2, whjgU);
        return arrayList2;
    }

    public static l7wYZH DeqBrqJkz(l7wYZH l7wyzh, VYOb3qYYf vYOb3qYYf, float f) {
        return l7wYZH.f6rOkeW(l7wyzh, null, null, null, null, null, false, H6OWkXZ5h.u7AVZt5(vYOb3qYYf.getId(), Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f, vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6())), l7wyzh.HFMOOd6dn), null, 191);
    }

    public static float[] ETXmI(float f, float f2) {
        if (f2 <= TimelineKeyframeEngine.ezDzCv6) {
            return new float[]{TimelineKeyframeEngine.ezDzCv6};
        }
        int floor = (((int) Math.floor((f / f2) + 1.0E-4f)) * 2) + 1;
        float[] fArr = new float[floor];
        for (int i = 0; i < floor; i++) {
            fArr[i] = (i - r4) * f2;
        }
        return fArr;
    }

    public static final void HFMOOd6dn(d5fsFvv1S d5fsfvv1s, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, 2.0f, 1, 1, 4.0f);
    }

    public static x2H0KUDb1 HyZdy(x2H0KUDb1 x2h0kudb1, w3fDSVV w3fdsvv) {
        x2h0kudb1.getClass();
        w3fdsvv.getClass();
        if (!w3fdsvv.f6rOkeW || !w3fdsvv.ul9uLJUM) {
            return x2h0kudb1;
        }
        return EffectDef_IbZHUkiv.EdgpIq(BVWVeKmIb.UwABhz(QVd7WzeM(x2h0kudb1, w3fdsvv.l844Z).f6rOkeW(), x2h0kudb1.f6rOkeW()));
    }

    public static String IexGxNR(gTp5B gtp5b, Rz1sug rz1sug) {
        String kYyJL6z;
        rz1sug.getClass();
        int ordinal = rz1sug.ordinal();
        if (ordinal == 0) {
            kYyJL6z = kYyJL6z(gtp5b);
        } else {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                Analytics_xd5R7wH.UgSSdblux("PDF Net_is drawn by the platform");
                return null;
            }
            String kYyJL6z2 = kYyJL6z(gtp5b);
            kYyJL6z2.getClass();
            StringBuilder sb = new StringBuilder();
            ArrayList efpUr = efpUr(kYyJL6z2);
            int size = efpUr.size();
            boolean Ads_z = false;
            int i = 0;
            while (i < size) {
                Object obj = efpUr.get(i);
                i++;
                wSFoeOw wsfoeow = (wSFoeOw) obj;
                if (Ads_z && !(wsfoeow instanceof KfXd1l)) {
                    sb.append('\n');
                }
                Ads_z = wsfoeow instanceof KfXd1l;
                if (wsfoeow instanceof T0n9RW) {
                    T0n9RW t0n9RW = (T0n9RW) wsfoeow;
                    String wDcZsq = wDcZsq(t0n9RW.whjgU);
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(wDcZsq);
                    sb.append('\n');
                    int i2 = t0n9RW.f6rOkeW;
                    if (i2 == 1) {
                        sb.append(T2AXuk0.nxY6Wnl(wDcZsq.length(), "="));
                        sb.append("\n\n");
                    } else if (i2 != 2) {
                        sb.append('\n');
                    } else {
                        sb.append(T2AXuk0.nxY6Wnl(wDcZsq.length(), "-"));
                        sb.append("\n\n");
                    }
                } else if (wsfoeow instanceof Cf3ADRwD3) {
                    sb.append(wDcZsq(((Cf3ADRwD3) wsfoeow).f6rOkeW));
                    sb.append("\n\n");
                } else if (Ads_z) {
                    sb.append("  - ");
                    sb.append(wDcZsq(((KfXd1l) wsfoeow).f6rOkeW));
                    sb.append('\n');
                } else if (wsfoeow instanceof B0TCGg) {
                    for (String str : FrFCZD.JYycKj(((B0TCGg) wsfoeow).f6rOkeW)) {
                        sb.append("    ");
                        sb.append(str);
                        sb.append('\n');
                    }
                    sb.append('\n');
                } else {
                    if (!(wsfoeow instanceof JNnRIy1w)) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    for (List list : ((JNnRIy1w) wsfoeow).whjgU) {
                        sb.append("  - ");
                        sb.append(wDcZsq((String) BVWVeKmIb.K54fJgGL(list)));
                        if (list.size() > 1) {
                            sb.append(": ");
                            sb.append(BVWVeKmIb.RB9Whqf(BVWVeKmIb.ICM9sxe(list, 1), " | ", null, null, new HGxwpu8(28), 30));
                        }
                        sb.append('\n');
                    }
                    sb.append('\n');
                }
            }
            String sb2 = sb.toString();
            Pattern compile = Pattern.compile("\n{3,}");
            compile.getClass();
            String replaceAll = compile.matcher(sb2).replaceAll("\n\n");
            replaceAll.getClass();
            kYyJL6z = FrFCZD.KGq6Kc274(replaceAll).toString();
        }
        return v9PYFr2V.AAWjF6fH(kYyJL6z, "\n");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList JDp16(Gs0LuPN gs0LuPN, Graphics_YAHK1u yAHK1u, int i, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, boolean Ads_z) {
        owCtUf owctuf;
        owCtUf owctuf2;
        HashMap hashMap;
        HashSet hashSet;
        ArrayList arrayList;
        int i2;
        String str;
        Object obj;
        Object obj2;
        long j;
        Object obj3;
        Object obj4;
        long j2;
        Integer num;
        Object obj5;
        int i3;
        int i4;
        ArrayList arrayList2;
        int nextInt;
        Graphics_YAHK1u yAHK1u2 = yAHK1u;
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        Gs0LuPN ul9uLJUM2 = gs0LuPN.l844Z("animations").ul9uLJUM(i);
        owCtUf l844Z2 = ul9uLJUM2.l844Z("samplers");
        owCtUf l844Z3 = ul9uLJUM2.l844Z("channels");
        owCtUf l844Z4 = gs0LuPN.l844Z("nodes");
        HashMap hashMap2 = new HashMap();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        long min = Math.min(33554432L, rqxaqq.HFMOOd6dn / 4);
        int size = l844Z3.f6rOkeW.size();
        long j3 = 0;
        int i5 = 0;
        while (i5 < size) {
            oeH2scV0n.f6rOkeW();
            Gs0LuPN ul9uLJUM3 = l844Z3.ul9uLJUM(i5);
            Gs0LuPN UgSSdblux2 = ul9uLJUM3.UgSSdblux("target");
            owCtUf owctuf3 = l844Z3;
            int i6 = i5;
            if (UgSSdblux2.f6rOkeW.containsKey("node")) {
                int efpUr = EffectDef_Vc02bE4.efpUr(UgSSdblux2, "node", null);
                if (efpUr < 0 || efpUr >= l844Z4.f6rOkeW.size()) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                String pCMOplmOO2 = UgSSdblux2.pCMOplmOO("path");
                i2 = size;
                if (!hashSet2.add(new DataModel_yluye(Integer.valueOf(efpUr), pCMOplmOO2))) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                if (!pCMOplmOO2.equals("weights") || Ads_z) {
                    hashSet = hashSet2;
                    long j4 = j3;
                    if (!oq9Xze3p.w1oFEcp8("translation", "rotation", "scale", "weights").contains(pCMOplmOO2)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (!pCMOplmOO2.equals("weights") && l844Z4.ul9uLJUM(efpUr).f6rOkeW.containsKey("matrix")) {
                        Analytics_hLre3N.wZgCypW("Animated node has a matrix");
                        return null;
                    }
                    Gs0LuPN ul9uLJUM4 = l844Z2.ul9uLJUM(EffectDef_Vc02bE4.efpUr(ul9uLJUM3, "sampler", null));
                    int efpUr2 = EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "input", null);
                    Integer valueOf = Integer.valueOf(efpUr2);
                    Object obj6 = hashMap2.get(valueOf);
                    owctuf = l844Z2;
                    ArrayList arrayList4 = arrayList3;
                    owCtUf owctuf4 = l844Z4;
                    if (obj6 == null) {
                        if (EffectDef_Vc02bE4.efpUr(yAHK1u2.VqSO4Lt(efpUr2), "componentType", null) != 5126) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        obj2 = "rotation";
                        long efpUr3 = (28 * EffectDef_Vc02bE4.efpUr(yAHK1u2.VqSO4Lt(efpUr2), "count", null)) + j4;
                        rQxAQQ.f6rOkeW(efpUr3, min, "animation CPU bytes");
                        obj = "weights";
                        ArrayList LjzdkTaiR = Graphics_YAHK1u.LjzdkTaiR(yAHK1u2, efpUr2, "SCALAR", 1, 24);
                        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(LjzdkTaiR, 10));
                        int size2 = LjzdkTaiR.size();
                        str = "SCALAR";
                        for (int i7 = 0; i7 < size2; i7++) {
                            arrayList5.add(Float.valueOf(((float[]) LjzdkTaiR.get(i7))[0]));
                        }
                        float[] yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList5);
                        if (yAWRFT8N[0] >= TimelineKeyframeEngine.ezDzCv6) {
                            Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(1, yAWRFT8N.length);
                            if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                                Iterator it = rinpGNjq6.iterator();
                                do {
                                    vga4y9f vga4y9fVar = (vga4y9f) it;
                                    if (vga4y9fVar.QVd7WzeM) {
                                        nextInt = vga4y9fVar.nextInt();
                                    }
                                } while (yAWRFT8N[nextInt] > yAWRFT8N[nextInt - 1]);
                            }
                            hashMap2.put(valueOf, yAWRFT8N);
                            j = efpUr3;
                            obj3 = yAWRFT8N;
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    str = "SCALAR";
                    obj = "weights";
                    obj2 = "rotation";
                    j = j4;
                    obj3 = obj6;
                    float[] fArr = (float[]) obj3;
                    String rj2oTU = ul9uLJUM4.rj2oTU("interpolation", "LINEAR");
                    if (!oq9Xze3p.w1oFEcp8("STEP", "LINEAR", "CUBICSPLINE").contains(rj2oTU)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    Object obj7 = obj2;
                    if (pCMOplmOO2.equals(obj7)) {
                        hashMap = hashMap2;
                        i4 = 4;
                        j2 = j;
                        obj4 = obj;
                        num = null;
                        owctuf2 = owctuf4;
                        obj5 = obj7;
                        i3 = 1;
                    } else {
                        obj4 = obj;
                        if (pCMOplmOO2.equals(obj4)) {
                            hashMap = hashMap2;
                            j2 = j;
                            obj5 = obj7;
                            owctuf2 = owctuf4;
                            i4 = gs0LuPN.l844Z("meshes").ul9uLJUM(EffectDef_Vc02bE4.efpUr(owctuf4.ul9uLJUM(efpUr), "mesh", null)).l844Z("primitives").ul9uLJUM(0).l844Z("targets").f6rOkeW.size();
                            i3 = 1;
                            if (1 > i4 || i4 >= 65) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            num = null;
                        } else {
                            hashMap = hashMap2;
                            j2 = j;
                            owctuf2 = owctuf4;
                            num = null;
                            obj5 = obj7;
                            i3 = 1;
                            i4 = 3;
                        }
                    }
                    int efpUr4 = EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "output", num);
                    if (EffectDef_Vc02bE4.efpUr(yAHK1u2.VqSO4Lt(efpUr4), "componentType", num) != 5126) {
                        ArrayList arrayList6 = num;
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return arrayList6;
                    }
                    Object obj8 = obj4;
                    long efpUr5 = ((((pCMOplmOO2.equals(obj4) ? i3 : i4) * 4) + 24) * EffectDef_Vc02bE4.efpUr(yAHK1u2.VqSO4Lt(efpUr4), "count", num)) + j2;
                    rQxAQQ.f6rOkeW(efpUr5, min, "animation CPU bytes");
                    ArrayList LjzdkTaiR2 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u2, efpUr4, pCMOplmOO2.equals(obj8) ? str : lwH0w.pCMOplmOO(i4, "VEC"), pCMOplmOO2.equals(obj8) ? 1 : i4, 24);
                    if (!pCMOplmOO2.equals(obj8)) {
                        arrayList2 = LjzdkTaiR2;
                    } else {
                        if (LjzdkTaiR2.size() % i4 != 0) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        int size3 = LjzdkTaiR2.size() / i4;
                        ArrayList arrayList7 = new ArrayList(size3);
                        for (int Ads_i8 = 0; Ads_i8 < size3; Ads_i8++) {
                            float[] fArr2 = new float[i4];
                            for (int UI_i9 = 0; UI_i9 < i4; UI_i9++) {
                                fArr2[UI_i9] = ((float[]) LjzdkTaiR2.get((Ads_i8 * i4) + UI_i9))[0];
                            }
                            arrayList7.add(fArr2);
                        }
                        arrayList2 = arrayList7;
                    }
                    if (arrayList2.size() != fArr.length * (rj2oTU.equals("CUBICSPLINE") ? 3 : 1)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    tjYvOs tjyvos = new tjYvOs(efpUr, pCMOplmOO2, fArr, arrayList2, rj2oTU);
                    DepthMeshTextureRenderer.udFZ2CUi(fArr, arrayList2, rj2oTU, fArr[0], pCMOplmOO2.equals(obj5));
                    arrayList = arrayList4;
                    arrayList.add(tjyvos);
                    j3 = efpUr5;
                    i5 = i6 + 1;
                    yAHK1u2 = yAHK1u;
                    arrayList3 = arrayList;
                    l844Z3 = owctuf3;
                    size = i2;
                    hashSet2 = hashSet;
                    l844Z2 = owctuf;
                    hashMap2 = hashMap;
                    l844Z4 = owctuf2;
                } else {
                    owctuf = l844Z2;
                    owctuf2 = l844Z4;
                    hashMap = hashMap2;
                    hashSet = hashSet2;
                    arrayList = arrayList3;
                }
            } else {
                owctuf = l844Z2;
                owctuf2 = l844Z4;
                hashMap = hashMap2;
                hashSet = hashSet2;
                arrayList = arrayList3;
                i2 = size;
            }
            i5 = i6 + 1;
            yAHK1u2 = yAHK1u;
            arrayList3 = arrayList;
            l844Z3 = owctuf3;
            size = i2;
            hashSet2 = hashSet;
            l844Z2 = owctuf;
            hashMap2 = hashMap;
            l844Z4 = owctuf2;
        }
        return arrayList3;
    }

    public static final PKZt48 K9OlLG() {
        PKZt48 pKZt48 = ETXmI;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.BlurOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(6.0f, 13.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 17.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 9.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(3.0f, 9.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 5.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(21.0f, 10.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 7.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 3.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(3.0f, 13.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 20.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 3.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 7.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 12.5f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 13.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 17.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 9.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 5.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(21.0f, 13.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 17.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 20.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 8.5f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 17.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 12.5f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 8.5f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ETXmI = whjgU2;
        return whjgU2;
    }

    public static List LjzdkTaiR(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    public static final uD7Bdup3 LyrUgTu(Xvwkk4D xvwkk4D) {
        LinkedHashMap linkedHashMap = xvwkk4D.f6rOkeW;
        bjqj4mf bjqj4mfVar = (bjqj4mf) linkedHashMap.get(ezDzCv6);
        Bundle bundle = null;
        if (bjqj4mfVar == null) {
            Analytics_hLre3N.wZgCypW("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        XrrhSesa xrrhSesa = (XrrhSesa) linkedHashMap.get(ul9uLJUM);
        if (xrrhSesa == null) {
            Analytics_hLre3N.wZgCypW("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(l844Z);
        String str = (String) linkedHashMap.get(g6.QVd7WzeM);
        if (str == null) {
            Analytics_hLre3N.wZgCypW("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        oQdCu LyrUgTu2 = bjqj4mfVar.UgSSdblux().LyrUgTu();
        sq8ba1kvs sq8ba1kvsVar = LyrUgTu2 instanceof sq8ba1kvs ? (sq8ba1kvs) LyrUgTu2 : null;
        if (sq8ba1kvsVar == null) {
            Analytics_xd5R7wH.UgSSdblux("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = rj2oTU(xrrhSesa).whjgU;
        uD7Bdup3 ud7bdup3 = (uD7Bdup3) linkedHashMap2.get(str);
        if (ud7bdup3 != null) {
            return ud7bdup3;
        }
        sq8ba1kvsVar.whjgU();
        Bundle bundle3 = sq8ba1kvsVar.ezDzCv6;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                sq8ba1kvsVar.ezDzCv6 = null;
            }
            bundle = bundle4;
        }
        uD7Bdup3 wZgCypW2 = Graphics_ucfY3hUbt.wZgCypW(bundle, bundle2);
        linkedHashMap2.put(str, wZgCypW2);
        return wZgCypW2;
    }

    public static ArrayList Nz1TwXGk(String str) {
        int i;
        int i2;
        int rinpGNjq6;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        boolean Ads_z = false;
        while (i3 < str.length()) {
            char charAt = str.charAt(i3);
            if (charAt == '`' && (rinpGNjq6 = FrFCZD.rinpGNjq6(str, '`', (i2 = i3 + 1), false, 4)) > i3) {
                if (sb.length() > 0) {
                    arrayList.add(new Wwof9(sb.toString(), Ads_z, false));
                }
                sb.setLength(0);
                arrayList.add(new Wwof9(str.substring(i2, rinpGNjq6), Ads_z, true));
                i3 = rinpGNjq6 + 1;
            } else if (charAt == '*' && (i = i3 + 1) < str.length() && str.charAt(i) == '*') {
                if (sb.length() > 0) {
                    arrayList.add(new Wwof9(sb.toString(), Ads_z, false));
                }
                sb.setLength(0);
                Ads_z = !Ads_z;
                i3 += 2;
            } else {
                sb.append(charAt);
                i3++;
            }
        }
        if (sb.length() > 0) {
            arrayList.add(new Wwof9(sb.toString(), Ads_z, false));
        }
        sb.setLength(0);
        return arrayList;
    }

    public static ArrayList O6GpiiET(HashSet hashSet, LinkedHashSet linkedHashSet, boolean Ads_z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = EffectDef_X5eGk7w.VqSO4Lt;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (hashSet.contains(((ObpsH) obj).f6rOkeW)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            arrayList.add(new vXvSt(((ObpsH) obj2).f6rOkeW));
        }
        ArrayList f6rOkeW2 = t1WXl4G.whjgU.f6rOkeW();
        ArrayList arrayList4 = new ArrayList();
        int size3 = f6rOkeW2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = f6rOkeW2.get(i4);
            i4++;
            if (linkedHashSet.contains(((ObpsH) obj3).f6rOkeW)) {
                arrayList4.add(obj3);
            }
        }
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj4 = arrayList4.get(i);
            i++;
            arrayList.add(new hk8TKCX(((ObpsH) obj4).f6rOkeW));
        }
        if (Ads_z) {
            arrayList.add(XDNimG.f6rOkeW);
        }
        if (z2) {
            arrayList.add(ET5adrz6.f6rOkeW);
        }
        return arrayList;
    }

    public static x2H0KUDb1 QVd7WzeM(x2H0KUDb1 x2h0kudb1, float f) {
        x2h0kudb1.getClass();
        H2ruV whjgU2 = x2h0kudb1.whjgU();
        H2ruV h2ruV = x2h0kudb1.whjgU;
        float f2 = h2ruV.f6rOkeW;
        H2ruV h2ruV2 = x2h0kudb1.f6rOkeW;
        float max = Math.max(f2 - h2ruV2.f6rOkeW, x2h0kudb1.ezDzCv6() * 0.1f) * 1.5f;
        float max2 = Math.max(h2ruV.ezDzCv6 - h2ruV2.ezDzCv6, x2h0kudb1.ezDzCv6() * 0.1f) * 1.5f;
        float f3 = h2ruV.whjgU + f;
        float f4 = whjgU2.f6rOkeW;
        float f5 = whjgU2.ezDzCv6;
        return new x2H0KUDb1(new H2ruV(f4 - max, f3, f5 - max2), new H2ruV(f4 + max, f3, f5 + max2));
    }

    public static final PKZt48 UgSSdblux(String str, dLG4I dlg4i) {
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        dlg4i.invoke(d5fsfvv1s);
        return d5fsfvv1s.whjgU();
    }

    public static final PKZt48 VqSO4Lt() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Contrast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 22.0f);
        HFMOOd6dn2.l844Z(5.52f, TimelineKeyframeEngine.ezDzCv6, 10.0f, -4.48f, 10.0f, -10.0f);
        HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
        HFMOOd6dn2.QVd7WzeM(2.0f, 6.48f, 2.0f, 12.0f);
        HFMOOd6dn2.QVd7WzeM(6.48f, 22.0f, 12.0f, 22.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 4.07f);
        HFMOOd6dn2.l844Z(3.94f, 0.49f, 7.0f, 3.85f, 7.0f, 7.93f);
        HFMOOd6dn2.ETXmI(-3.05f, 7.44f, -7.0f, 7.93f);
        HFMOOd6dn2.yzolvGg(4.07f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02ea, code lost:
    
        if (EffectDef_r20 == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0308, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0305, code lost:
    
        if (wZgCypW(r7, r52, r5) != false) goto L122;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LFg4D8FG YjE2wtb2(DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, LeA3oG leA3oG, YR5qZM yR5qZM, String str, long j, long j2) {
        Object obj;
        int i;
        boolean Ads_z;
        int i2;
        String str2;
        Object obj2;
        Object obj3;
        int i3;
        BR5hKZl9 bR5hKZl9;
        DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
        BiWD0 biWD02 = biWD0;
        ku1ncc8j2.getClass();
        leA3oG.getClass();
        yR5qZM.getClass();
        str.getClass();
        ListIterator listIterator = ku1ncc8j2.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                obj = null;
                break;
            }
            obj = l3yuamda6.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (wrzndvw == null) {
            return new LFg4D8FG(isrlw8zyg, 0, yR5qZM.f6rOkeW(), false);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = yR5qZM.l844Z;
        int size = arrayList2.size();
        int i4 = 0;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        while (i6 < size) {
            Object obj4 = arrayList2.get(i6);
            int i7 = i6 + 1;
            L3Aipom l3Aipom = (L3Aipom) obj4;
            ArrayList arrayList3 = l3Aipom.whjgU;
            String str3 = l3Aipom.f6rOkeW;
            iSrlW8ZYG isrlw8zyg2 = isrlw8zyg;
            ArrayList arrayList4 = arrayList2;
            int Ads_i8 = size;
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
            int size2 = arrayList3.size();
            for (int UI_i9 = 0; UI_i9 < size2; UI_i9++) {
                ArrayList arrayList6 = arrayList3;
                AXn6vn2N aXn6vn2N = (AXn6vn2N) arrayList3.get(UI_i9);
                arrayList5.add(AXn6vn2N.f6rOkeW(aXn6vn2N, EffectDef_yk.UhKhm3qDn(), j + aXn6vn2N.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2044));
                size2 = size2;
                arrayList3 = arrayList6;
            }
            ArrayList arrayList7 = new ArrayList();
            int size3 = arrayList5.size();
            int i10 = 0;
            while (i10 < size3) {
                int i11 = size3;
                Object obj5 = arrayList5.get(i10);
                int i12 = i10 + 1;
                ArrayList arrayList8 = arrayList5;
                int i13 = i4;
                if (((AXn6vn2N) obj5).AAWjF6fH <= j2) {
                    arrayList7.add(obj5);
                }
                size3 = i11;
                arrayList5 = arrayList8;
                i4 = i13;
                i10 = i12;
            }
            int i14 = i4;
            int size4 = (l3Aipom.whjgU.size() - arrayList7.size()) + i5;
            if (arrayList7.isEmpty()) {
                i = i7;
                i5 = size4;
            } else {
                HashSet hashSet = new HashSet();
                int size5 = arrayList7.size();
                for (int i15 = 0; i15 < size5; i15++) {
                    hashSet.add(Long.valueOf(((AXn6vn2N) arrayList7.get(i15)).AAWjF6fH));
                    size5 = size5;
                }
                DataModel_yluye DeqBrqJkz = DepthMeshTextureRenderer.DeqBrqJkz(str3);
                if (DeqBrqJkz != null) {
                    ixQaRVkBD ixqarvkbd = (ixQaRVkBD) DeqBrqJkz.ADIKda;
                    String str4 = (String) DeqBrqJkz.AAWjF6fH;
                    Timeline_xsf5Ve8AE ADIKda2 = ADIKda(wrzndvw, str4);
                    List UgSSdblux2 = ADIKda2 != null ? ADIKda2.UgSSdblux(ixqarvkbd) : null;
                    if (UgSSdblux2 == null) {
                        i5 = arrayList7.size() + size4;
                        i = i7;
                    } else {
                        if (UgSSdblux2.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator it = UgSSdblux2.iterator();
                            i3 = 0;
                            while (it.hasNext()) {
                                int i16 = size4;
                                int i17 = i7;
                                int i18 = i3;
                                if (hashSet.contains(Long.valueOf(((AXn6vn2N) it.next()).AAWjF6fH))) {
                                    i3 = i18 + 1;
                                    if (i3 < 0) {
                                        oq9Xze3p.VIhQS3();
                                        throw null;
                                    }
                                    i7 = i17;
                                    size4 = i16;
                                } else {
                                    i7 = i17;
                                    size4 = i16;
                                    i3 = i18;
                                }
                            }
                        }
                        int i19 = size4;
                        i = i7;
                        int i20 = i14 + i3;
                        ListIterator listIterator2 = ku1ncc8j2.listIterator();
                        int DataModel_i21 = 0;
                        while (true) {
                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                            if (!l3yuamda62.hasNext()) {
                                DataModel_i21 = -1;
                                break;
                            }
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str)) {
                                break;
                            }
                            DataModel_i21++;
                        }
                        wrznDVW wrzndvw2 = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j2, DataModel_i21);
                        if (wrzndvw2 == null || (bR5hKZl9 = wrzndvw2.ul9uLJUM) == null) {
                            i14 = i20;
                            Ads_z = z2;
                        } else {
                            List rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                            if (rGxYDgGQl == null) {
                                rGxYDgGQl = isrlw8zyg2;
                            }
                            i14 = i20;
                            Ads_z = z2;
                            ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(rGxYDgGQl, 10));
                            Iterator it2 = rGxYDgGQl.iterator();
                            while (it2.hasNext()) {
                                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) it2.next();
                                Iterator it3 = it2;
                                if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae.f6rOkeW, str4)) {
                                    xsf5ve8ae = xsf5ve8ae.AAWjF6fH(ixqarvkbd, nccOKIk2y(xsf5ve8ae.UgSSdblux(ixqarvkbd), arrayList7, hashSet));
                                }
                                arrayList9.add(xsf5ve8ae);
                                it2 = it3;
                            }
                            List rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                            if (rGxYDgGQl2 == null) {
                                rGxYDgGQl2 = isrlw8zyg2;
                            }
                            if (!arrayList9.equals(rGxYDgGQl2)) {
                                ku1ncc8j2.set(DataModel_i21, wrznDVW.whjgU((wrznDVW) ku1ncc8j2.get(DataModel_i21), null, null, null, EffectDef_kg2B870dM.udFZ2CUi(bR5hKZl9, arrayList9), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                            }
                        }
                        int size6 = arrayList7.size();
                        int i22 = 0;
                        while (i22 < size6) {
                            Object obj6 = arrayList7.get(i22);
                            i22++;
                            arrayList.add(new xb1SeqG(((AXn6vn2N) obj6).AAWjF6fH, str, str3));
                        }
                        i5 = i19;
                    }
                } else {
                    Ads_z = z2;
                    i = i7;
                    if (str3.startsWith("fx:")) {
                        List ul9uLJUM2 = leA3oG.ul9uLJUM(str);
                        if (str3.startsWith("fx:")) {
                            String IlzY9q = FrFCZD.IlzY9q(str3, "fx:");
                            str2 = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                        } else {
                            str2 = null;
                        }
                        Iterator it4 = ul9uLJUM2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it4.next();
                            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj2).f6rOkeW, str2)) {
                                break;
                            }
                        }
                        HyAptSK hyAptSK = (HyAptSK) obj2;
                        if (hyAptSK == null) {
                            String str5 = l3Aipom.ezDzCv6;
                            if (str5 != null) {
                                Iterator it5 = ul9uLJUM2.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = it5.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj3).whjgU, str5)) {
                                        break;
                                    }
                                }
                                hyAptSK = (HyAptSK) obj3;
                            } else {
                                hyAptSK = null;
                            }
                        }
                        String str6 = hyAptSK.f6rOkeW;
                        str3 = x81uH1X.yzolvGg(str6, "fx:", str6, ":", FrFCZD.qKXwb9(str3, ':', str3));
                        if (str3 == null) {
                            i5 = arrayList7.size() + size4;
                        } else {
                            List ADIKda3 = biWD02.ADIKda(str, str3);
                            if (ADIKda3.isEmpty()) {
                                i2 = 0;
                            } else {
                                Iterator it6 = ADIKda3.iterator();
                                i2 = 0;
                                while (it6.hasNext()) {
                                    if (hashSet.contains(Long.valueOf(((AXn6vn2N) it6.next()).AAWjF6fH)) && (i2 = i2 + 1) < 0) {
                                        oq9Xze3p.VIhQS3();
                                        throw null;
                                    }
                                }
                            }
                            i4 = i14 + i2;
                            biWD02.UgSSdblux(str, str3, nccOKIk2y(ADIKda3, arrayList7, hashSet));
                            z2 = str3.equals("time:remap") ? true : Ads_z;
                            int size7 = arrayList7.size();
                            int i23 = 0;
                            while (i23 < size7) {
                                Object obj7 = arrayList7.get(i23);
                                i23++;
                                arrayList.add(new xb1SeqG(((AXn6vn2N) obj7).AAWjF6fH, str, str3));
                            }
                            i5 = size4;
                        }
                    }
                    ku1ncc8j2 = ku1ncc8j;
                    biWD02 = biWD0;
                    isrlw8zyg = isrlw8zyg2;
                    arrayList2 = arrayList4;
                    size = Ads_i8;
                    i6 = i;
                }
                i4 = i14;
                z2 = Ads_z;
                ku1ncc8j2 = ku1ncc8j;
                biWD02 = biWD0;
                isrlw8zyg = isrlw8zyg2;
                arrayList2 = arrayList4;
                size = Ads_i8;
                i6 = i;
            }
            i4 = i14;
            ku1ncc8j2 = ku1ncc8j;
            biWD02 = biWD0;
            isrlw8zyg = isrlw8zyg2;
            arrayList2 = arrayList4;
            size = Ads_i8;
            i6 = i;
        }
        return new LFg4D8FG(arrayList, i4, i5, z2);
    }

    public static ArrayList efpUr(String str) {
        String str2;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        List JYycKj = FrFCZD.JYycKj(str);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < JYycKj.size()) {
            String obj = FrFCZD.KGq6Kc274((String) JYycKj.get(i)).toString();
            if (T2AXuk0.w1oFEcp8(obj, "```")) {
                wG8XtF(sb, arrayList);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    i++;
                    if (i >= JYycKj.size() || T2AXuk0.w1oFEcp8(FrFCZD.KGq6Kc274((String) JYycKj.get(i)).toString(), "```")) {
                        break;
                    }
                    arrayList2.add(JYycKj.get(i));
                }
                arrayList.add(new B0TCGg(BVWVeKmIb.RB9Whqf(arrayList2, "\n", null, null, null, 62)));
            } else if (obj.length() == 0) {
                wG8XtF(sb, arrayList);
            } else if (obj.startsWith("#")) {
                wG8XtF(sb, arrayList);
                int length = obj.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        str2 = obj;
                        break;
                    }
                    if (obj.charAt(i2) != '#') {
                        str2 = obj.substring(0, i2);
                        break;
                    }
                    i2++;
                }
                int length2 = str2.length();
                arrayList.add(new T0n9RW(EffectDef_p54LN8d.Nz1TwXGk(length2, 1, 3), FrFCZD.KGq6Kc274(FrFCZD.A05T2PMh(length2, obj)).toString()));
            } else if (obj.startsWith("- ")) {
                wG8XtF(sb, arrayList);
                arrayList.add(new KfXd1l(FrFCZD.KGq6Kc274(FrFCZD.IlzY9q(obj, "- ")).toString()));
            } else if (obj.startsWith("|")) {
                wG8XtF(sb, arrayList);
                ArrayList arrayList3 = new ArrayList();
                while (i < JYycKj.size() && T2AXuk0.w1oFEcp8(FrFCZD.KGq6Kc274((String) JYycKj.get(i)).toString(), "|")) {
                    String obj2 = FrFCZD.KGq6Kc274((String) JYycKj.get(i)).toString();
                    ArrayList arrayList4 = new ArrayList();
                    StringBuilder sb2 = new StringBuilder();
                    String ICM9sxe = FrFCZD.ICM9sxe(FrFCZD.IlzY9q(FrFCZD.KGq6Kc274(obj2).toString(), "|"), "|");
                    boolean Ads_z = false;
                    for (int i3 = 0; i3 < ICM9sxe.length(); i3++) {
                        char charAt = ICM9sxe.charAt(i3);
                        if (charAt == '`') {
                            Ads_z = !Ads_z;
                            sb2.append(charAt);
                        } else if (charAt != '|' || Ads_z) {
                            sb2.append(charAt);
                        } else {
                            arrayList4.add(FrFCZD.KGq6Kc274(sb2.toString()).toString());
                            sb2.setLength(0);
                        }
                    }
                    arrayList4.add(FrFCZD.KGq6Kc274(sb2.toString()).toString());
                    if (!arrayList4.isEmpty()) {
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            String str3 = (String) obj3;
                            if (str3.length() > 0) {
                                for (int i5 = 0; i5 < str3.length(); i5++) {
                                    char charAt2 = str3.charAt(i5);
                                    if (charAt2 == '-' || charAt2 == ':') {
                                    }
                                }
                            }
                            arrayList3.add(arrayList4);
                            break;
                        }
                    }
                    i++;
                }
                i--;
                if (!arrayList3.isEmpty()) {
                    arrayList.add(new JNnRIy1w((List) BVWVeKmIb.K54fJgGL(arrayList3), BVWVeKmIb.ICM9sxe(arrayList3, 1)));
                }
            } else {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(obj);
            }
            i++;
        }
        wG8XtF(sb, arrayList);
        return arrayList;
    }

    public static final void ezDzCv6(PKZt48 pKZt48, String str, boolean Ads_z, boolean z2, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j;
        float f;
        long j2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(347307964);
        int i2 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z2) ? 2048 : 1024;
        }
        int i3 = i2 | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            long j3 = z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.udFZ2CUi;
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.O6GpiiET(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 190.0f, TimelineKeyframeEngine.ezDzCv6, 2), 34.0f).l844Z(z2 ? MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1, false, null, null, oeH2scV0n, 15) : ag92vGOx1), kw71SC.whjgU(6.0f));
            if (Ads_z) {
                j = j3;
                f = 6.0f;
                j2 = ThemeColorManager.getParentMenuSelectedBgComposeColor();
            } else {
                j = j3;
                f = 6.0f;
                j2 = FLGa5.ETXmI;
            }
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.whjgU(kYyJL6z, j2, EffectDef_vg0.l844Z).l844Z(Ads_z ? EffectDef_rFNUJbAal.K9OlLG(ag92vGOx1, 1.5f, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(f)) : ag92vGOx1), 14.0f, 7.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j, a9wpCYS2, (i3 & 14) | 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 10.0f));
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), Ads_z ? ZSYDwg6.K9OlLG : ZSYDwg6.LyrUgTu, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i3 >> 3) & 14) | 3072, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new UP8VG(pKZt48, str, Ads_z, z2, oeH2scV0n, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e5, code lost:
    
        if (r10 == null) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final PoseTrack_gUo9vfan guo9vfan, final Rm7UYhg rm7UYhg, final PoseTrack_GLtgT5Hin gLtgT5Hin, final float f, final int i, final dLG4I dlg4i, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        int i3;
        Rm7UYhg rm7UYhg2;
        float f2;
        xxxBs8 xxxbs82;
        Object cHU9Wek;
        Object obj;
        EAtHAUGGw eAtHAUGGw;
        rm7UYhg.getClass();
        dlg4i.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(1099286420);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(guo9vfan) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            rm7UYhg2 = rm7UYhg;
            i3 |= a9wpCYS.HFMOOd6dn(rm7UYhg2) ? 32 : 16;
        } else {
            rm7UYhg2 = rm7UYhg;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(gLtgT5Hin) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            f2 = f;
            i3 |= a9wpCYS.ul9uLJUM(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        if ((i2 & 24576) == 0) {
            i3 |= a9wpCYS.l844Z(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i2) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 1048576 : 524288;
        } else {
            xxxbs82 = xxxbs8;
        }
        int i4 = i3;
        if (a9wpCYS.EdgpIq(i4 & 1, (599187 & i4) != 599186)) {
            Context applicationContext = ((Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU)).getApplicationContext();
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf == obj2) {
                Handler handler = uYD2LeApO.f6rOkeW;
                applicationContext.getClass();
                uYD2LeApO.f6rOkeW.removeCallbacks(uYD2LeApO.ezDzCv6);
                EAtHAUGGw eAtHAUGGw2 = uYD2LeApO.whjgU;
                if (eAtHAUGGw2 != null) {
                    if (!eAtHAUGGw2.isAlive()) {
                        eAtHAUGGw2 = null;
                    }
                }
                eAtHAUGGw2 = new EAtHAUGGw(applicationContext);
                eAtHAUGGw2.start();
                uYD2LeApO.whjgU = eAtHAUGGw2;
                NypfFTf = eAtHAUGGw2;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EAtHAUGGw eAtHAUGGw3 = (EAtHAUGGw) NypfFTf;
            int i5 = 458752 & i4;
            boolean ADIKda2 = (i5 == 131072) | a9wpCYS.ADIKda(eAtHAUGGw3);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            int i6 = 14;
            if (ADIKda2 || NypfFTf2 == obj2) {
                NypfFTf2 = new MediaCodec_HyCS97(dlg4i, i6, eAtHAUGGw3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(eAtHAUGGw3, (dLG4I) NypfFTf2, a9wpCYS);
            Integer valueOf = Integer.valueOf(i);
            boolean ADIKda3 = ((57344 & i4) == 16384) | a9wpCYS.ADIKda(eAtHAUGGw3);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf3 == obj2) {
                NypfFTf3 = new WorkMgr_EZX81a(i, eAtHAUGGw3, (Skjdi) null);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(eAtHAUGGw3, valueOf, (HZG6iE9) NypfFTf3, a9wpCYS);
            boolean ADIKda4 = (i5 == 131072) | a9wpCYS.ADIKda(eAtHAUGGw3) | a9wpCYS.ADIKda(guo9vfan) | ((i4 & Token.DOT) == 32) | a9wpCYS.ADIKda(gLtgT5Hin) | ((i4 & 7168) == 2048);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf4 == obj2) {
                obj = obj2;
                eAtHAUGGw = eAtHAUGGw3;
                cHU9Wek = new CHU9Wek(eAtHAUGGw, dlg4i, guo9vfan, rm7UYhg2, gLtgT5Hin, f2);
                a9wpCYS.IlzY9q(cHU9Wek);
            } else {
                cHU9Wek = NypfFTf4;
                eAtHAUGGw = eAtHAUGGw3;
                obj = obj2;
            }
            EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) cHU9Wek, a9wpCYS);
            boolean ADIKda5 = a9wpCYS.ADIKda(eAtHAUGGw);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf5 == obj) {
                NypfFTf5 = new Graphics_EvuP78JL3(14, eAtHAUGGw);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            androidx.compose.ui.viewinterop.MediaCodec_X5PRUel.f6rOkeW((dLG4I) NypfFTf5, xxxbs82, null, a9wpCYS, (i4 >> 15) & Token.DOT, 4);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: Y8XUsLj
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    Timeline_xc1.f6rOkeW(PoseTrack_gUo9vfan.this, rm7UYhg, gLtgT5Hin, f, i, dlg4i, xxxbs8, (PoseTrack_A9wpCYS) obj3, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static ArrayList j8bBm6Bc(Timeline_CIEeezFy cIEeezFy, Map map) {
        List list = cIEeezFy.f6rOkeW;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        Map map2 = cIEeezFy.yzolvGg;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap2.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            wrznDVW wrzndvw = (wrznDVW) obj2;
            int i = 0;
            while (wrzndvw != null) {
                int i2 = i + 1;
                if (i >= 64) {
                    break;
                }
                if (keySet.contains(wrzndvw.f6rOkeW)) {
                    break;
                }
                String str = wrzndvw.AAWjF6fH;
                wrzndvw = str != null ? (wrznDVW) linkedHashMap.get(str) : null;
                i = i2;
            }
            arrayList.add(obj2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            linkedHashSet.add(((wrznDVW) obj3).f6rOkeW);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(EffectDef_sZJ9jWcP.pCMOplmOO(list, map).f6rOkeW);
        if (!veVFw0SX.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : list) {
                if (((wrznDVW) obj4).AAWjF6fH != null) {
                    arrayList2.add(obj4);
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj5 = arrayList2.get(i4);
                i4++;
                String str2 = ((wrznDVW) obj5).AAWjF6fH;
                str2.getClass();
                Object obj6 = linkedHashMap3.get(str2);
                if (obj6 == null) {
                    obj6 = lwH0w.rj2oTU(str2, linkedHashMap3);
                }
                ((List) obj6).add(obj5);
            }
            ArrayList arrayList3 = new ArrayList(linkedHashSet);
            int i5 = 0;
            while (i5 < arrayList3.size()) {
                int i6 = i5 + 1;
                List list2 = (List) map.get(arrayList3.get(i5));
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                if (list2 == null) {
                    list2 = isrlw8zyg;
                }
                for (String str3 : EffectDef_sZJ9jWcP.v1apS(list2)) {
                    if (veVFw0SX.contains(str3)) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(str3);
                        wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get(str3);
                        if ((wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null) instanceof WqvhZ9) {
                            int i7 = 0;
                            while (i7 < arrayList4.size()) {
                                int Ads_i8 = i7 + 1;
                                List<wrznDVW> list3 = (List) linkedHashMap3.get(arrayList4.get(i7));
                                if (list3 == null) {
                                    list3 = isrlw8zyg;
                                }
                                for (wrznDVW wrzndvw3 : list3) {
                                    if (!keySet.contains(wrzndvw3.f6rOkeW)) {
                                        arrayList4.add(wrzndvw3.f6rOkeW);
                                    }
                                }
                                i7 = Ads_i8;
                            }
                        }
                        int size3 = arrayList4.size();
                        int UI_i9 = 0;
                        while (UI_i9 < size3) {
                            Object obj7 = arrayList4.get(UI_i9);
                            UI_i9++;
                            String str4 = (String) obj7;
                            if (linkedHashSet.add(str4)) {
                                arrayList3.add(str4);
                            }
                        }
                    }
                }
                i5 = i6;
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj8 : list) {
            if (linkedHashSet.contains(((wrznDVW) obj8).f6rOkeW)) {
                arrayList5.add(obj8);
            }
        }
        return arrayList5;
    }

    public static float jFnKp(l7wYZH l7wyzh, VYOb3qYYf vYOb3qYYf) {
        l7wyzh.getClass();
        vYOb3qYYf.getClass();
        Float f = (Float) l7wyzh.HFMOOd6dn.get(vYOb3qYYf.getId());
        return EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : vYOb3qYYf.f6rOkeW(), vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6());
    }

    public static String kYyJL6z(gTp5B gtp5b) {
        gtp5b.getClass();
        int ordinal = gtp5b.ordinal();
        if (ordinal == 0) {
            return Timeline_GSmZOnWM.f6rOkeW;
        }
        if (ordinal == 1) {
            return Timeline_Ck2PYQfw.f6rOkeW;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final void l844Z(oL8HshFc ol8hshfc, float f, float f2, float f3) {
        ol8hshfc.AAWjF6fH(f - f3, f2);
        ol8hshfc.whjgU(f3, f3, true, true, f3 * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.whjgU(f3, f3, true, true, (-f3) * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ezDzCv6();
    }

    public static Shader lfEweIeJ(p6aM5 p6am5, float f, float f2, dLG4I dlg4i) {
        p6am5.getClass();
        float f3 = p6am5.ADIKda;
        float f4 = p6am5.pCMOplmOO;
        int nRQYckxJL = Timeline_an1.nRQYckxJL(((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(p6am5.ezDzCv6)))).f6rOkeW);
        int nRQYckxJL2 = Timeline_an1.nRQYckxJL(((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(p6am5.ul9uLJUM)))).f6rOkeW);
        float f5 = f < 1.0f ? 1.0f : f;
        float f6 = f2 < 1.0f ? 1.0f : f2;
        int i = zwdFAH.f6rOkeW[p6am5.whjgU.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
            float hypot = ((float) Math.hypot(f5, f6)) / 2.0f;
            float max = (Math.max(f4, TimelineKeyframeEngine.ezDzCv6) * hypot) / 100.0f;
            float max2 = (Math.max(f3, TimelineKeyframeEngine.ezDzCv6) * hypot) / 100.0f;
            boolean Ads_z = max > max2;
            float max3 = Math.max(Math.max(max, max2), 0.01f);
            float[] fArr = {(f5 * p6am5.UgSSdblux) / 100.0f, (f6 * p6am5.HFMOOd6dn) / 100.0f, max3, EffectDef_p54LN8d.j8bBm6Bc(Math.min(max, max2) / max3, TimelineKeyframeEngine.ezDzCv6, 1.0f), Ads_z ? 1.0f : 0.0f};
            return new RadialGradient(fArr[0], fArr[1], fArr[2], !((fArr[4] > TimelineKeyframeEngine.ezDzCv6 ? 1 : (fArr[4] == TimelineKeyframeEngine.ezDzCv6 ? 0 : -1)) == 0) ? new int[]{nRQYckxJL2, nRQYckxJL} : new int[]{nRQYckxJL, nRQYckxJL2}, new float[]{fArr[3], 1.0f}, Shader.TileMode.CLAMP);
        }
        double radians = Math.toRadians(p6am5.l844Z);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float abs = Math.abs(f6 * sin) + Math.abs(f5 * cos);
        float UI_f7 = f5 / 2.0f;
        float f8 = f6 / 2.0f;
        float Ads_f9 = ((f4 / 100.0f) - 0.5f) * abs;
        float f10 = ((f3 / 100.0f) - 0.5f) * abs;
        if (Math.abs(f10 - Ads_f9) < 0.01f) {
            f10 = Ads_f9 + (f10 < Ads_f9 ? -0.01f : 0.01f);
        }
        float[] fArr2 = {(cos * Ads_f9) + UI_f7, (Ads_f9 * sin) + f8, (cos * f10) + UI_f7, (sin * f10) + f8};
        return new LinearGradient(fArr2[0], fArr2[1], fArr2[2], fArr2[3], nRQYckxJL, nRQYckxJL2, Shader.TileMode.CLAMP);
    }

    public static List nccOKIk2y(List list, ArrayList arrayList, HashSet hashSet) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!hashSet.contains(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH))) {
                arrayList2.add(obj);
            }
        }
        return BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(arrayList, arrayList2), new hmdnWs(15));
    }

    public static final WPeoRG pCMOplmOO(sBrs9isV1 sbrs9isv1, int i) {
        WPeoRG wPeoRG = ((WPeoRG) sbrs9isv1).ADIKda.LyrUgTu;
        if (wPeoRG == null || (wPeoRG.ETXmI & i) == 0) {
            return null;
        }
        while (wPeoRG != null) {
            int i2 = wPeoRG.QVd7WzeM;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return wPeoRG;
            }
            wPeoRG = wPeoRG.LyrUgTu;
        }
        return null;
    }

    public static Set qLct9R1Ik() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static List rDKpR1(List list, Map map) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AXn6vn2N aXn6vn2N = (AXn6vn2N) it.next();
            Long l = (Long) map.get(Long.valueOf(aXn6vn2N.AAWjF6fH));
            if (l != null) {
                aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N, null, l.longValue(), TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045);
            }
            arrayList.add(aXn6vn2N);
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet.add(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH));
        }
        if (hashSet.size() != arrayList.size()) {
            return null;
        }
        return BVWVeKmIb.pKfbhz1(arrayList, new hmdnWs(16));
    }

    public static long rGxYDgGQl(float f, float f2, float f3) {
        float f4 = f2 * f3;
        float f5 = (f / 60.0f) % 2.0f;
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        if (f5 != TimelineKeyframeEngine.ezDzCv6 && Math.signum(f5) != Math.signum(2.0f)) {
            f5 += 2.0f;
        }
        float abs = (1.0f - Math.abs(f5 - 1.0f)) * f4;
        float f6 = f3 - f4;
        DataModel_ghIqyIBc ghiqyibc = f < 60.0f ? new DataModel_ghIqyIBc(Float.valueOf(f4), Float.valueOf(abs), valueOf) : f < 120.0f ? new DataModel_ghIqyIBc(Float.valueOf(abs), Float.valueOf(f4), valueOf) : f < 180.0f ? new DataModel_ghIqyIBc(valueOf, Float.valueOf(f4), Float.valueOf(abs)) : f < 240.0f ? new DataModel_ghIqyIBc(valueOf, Float.valueOf(abs), Float.valueOf(f4)) : f < 300.0f ? new DataModel_ghIqyIBc(Float.valueOf(abs), valueOf, Float.valueOf(f4)) : new DataModel_ghIqyIBc(Float.valueOf(f4), valueOf, Float.valueOf(abs));
        return EffectDef_p54LN8d.Nz1TwXGk((int) ((((Number) ghiqyibc.QVd7WzeM).floatValue() + f6) * 255.0f), 0, 255) | (EffectDef_p54LN8d.Nz1TwXGk((int) ((((Number) ghiqyibc.ADIKda).floatValue() + f6) * 255.0f), 0, 255) << 16) | 4278190080L | (EffectDef_p54LN8d.Nz1TwXGk((int) ((((Number) ghiqyibc.AAWjF6fH).floatValue() + f6) * 255.0f), 0, 255) << 8);
    }

    public static final WvPry0eCj rj2oTU(XrrhSesa xrrhSesa) {
        g6 AAWjF6fH2 = PoseTrack_SidGeT8.AAWjF6fH(xrrhSesa, new wOJTLwT4(1), 4);
        return (WvPry0eCj) ((PoseTrack_BwRocq) AAWjF6fH2.AAWjF6fH).UgSSdblux(DHsPDwe.f6rOkeW(WvPry0eCj.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static float[] u7AVZt5(x2H0KUDb1 x2h0kudb1, float[] fArr, H2ruV h2ruV, w3fDSVV w3fdsvv) {
        x2h0kudb1.getClass();
        h2ruV.getClass();
        w3fdsvv.getClass();
        H2ruV UgSSdblux2 = h2ruV.UgSSdblux();
        float f = UgSSdblux2.ezDzCv6;
        float f2 = UgSSdblux2.f6rOkeW;
        float f3 = UgSSdblux2.whjgU;
        float abs = Math.abs(f3);
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        H2ruV UgSSdblux3 = (abs < 0.95f ? new H2ruV(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6) : new H2ruV(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6)).whjgU(UgSSdblux2).UgSSdblux();
        float f5 = UgSSdblux3.ezDzCv6;
        float f6 = UgSSdblux3.whjgU;
        float UI_f7 = UgSSdblux3.f6rOkeW;
        H2ruV UgSSdblux4 = UgSSdblux2.whjgU(UgSSdblux3).UgSSdblux();
        float f8 = UgSSdblux4.ezDzCv6;
        float Ads_f9 = UgSSdblux4.whjgU;
        float f10 = UgSSdblux4.f6rOkeW;
        ArrayList f6rOkeW2 = HyZdy(x2h0kudb1, w3fdsvv).f6rOkeW();
        char c = '\n';
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
        int size = f6rOkeW2.size();
        int i = 0;
        while (true) {
            float f11 = f4;
            if (i >= size) {
                float f12 = f10;
                float f13 = f8;
                char c2 = c;
                x2H0KUDb1 EdgpIq = EffectDef_IbZHUkiv.EdgpIq(arrayList);
                float max = Math.max(EdgpIq.ezDzCv6() * 0.02f, 0.001f);
                H2ruV h2ruV2 = EdgpIq.whjgU;
                float f14 = h2ruV2.f6rOkeW;
                H2ruV h2ruV3 = EdgpIq.f6rOkeW;
                float f15 = max * 2.0f;
                float f16 = 2.0f / ((f14 - h2ruV3.f6rOkeW) + f15);
                float f17 = 2.0f / ((h2ruV2.whjgU - h2ruV3.whjgU) + f15);
                float f18 = 2.0f / ((h2ruV2.ezDzCv6 - h2ruV3.ezDzCv6) + f15);
                H2ruV whjgU2 = EdgpIq.whjgU();
                float f19 = UI_f7 * f16;
                float f20 = (-f2) * f18;
                float f21 = f6 * f16;
                float f22 = (-f3) * f18;
                float f23 = f5 * f16;
                float f24 = (-f) * f18;
                float f25 = (-whjgU2.f6rOkeW) * f16;
                float f26 = (-whjgU2.whjgU) * f17;
                float f27 = (-whjgU2.ezDzCv6) * f18;
                float[] fArr2 = new float[16];
                fArr2[0] = f19;
                fArr2[1] = f12 * f17;
                fArr2[2] = f20;
                fArr2[3] = f11;
                fArr2[4] = f21;
                fArr2[5] = Ads_f9 * f17;
                fArr2[6] = f22;
                fArr2[7] = f11;
                fArr2[8] = f23;
                fArr2[9] = f13 * f17;
                fArr2[c2] = f24;
                fArr2[11] = f11;
                fArr2[12] = f25;
                fArr2[13] = f26;
                fArr2[14] = f27;
                fArr2[15] = 1.0f;
                return fArr2;
            }
            Object obj = f6rOkeW2.get(i);
            i++;
            char c3 = c;
            H2ruV h2ruV4 = (H2ruV) obj;
            h2ruV4.getClass();
            float[] fArr3 = new float[4];
            float f28 = f10;
            int i2 = 0;
            for (int i3 = 4; i2 < i3; i3 = i3) {
                int i4 = i2;
                fArr3[i4] = (h2ruV4.ezDzCv6 * fArr[i4 + 8]) + (fArr[i2 + 4] * h2ruV4.whjgU) + (fArr[i2] * h2ruV4.f6rOkeW) + fArr[i4 + 12];
                i2 = i4 + 1;
            }
            float f29 = fArr3[0];
            float f30 = fArr3[1];
            float f31 = fArr3[2];
            if (Math.abs(f29) > Float.MAX_VALUE || Math.abs(f30) > Float.MAX_VALUE || Math.abs(f31) > Float.MAX_VALUE) {
                break;
            }
            arrayList.add(new H2ruV((f5 * f31) + (f6 * f30) + (UI_f7 * f29), (f8 * f31) + (Ads_f9 * f30) + (f28 * f29), -((f31 * f) + (f30 * f3) + (f2 * f29))));
            c = c3;
            f4 = f11;
            f10 = f28;
            f8 = f8;
        }
        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
        return null;
    }

    public static final void ul9uLJUM(boolean Ads_z, OeH2scV0n oeH2scV0n, List list, String str, dLG4I dlg4i, String str2, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str3;
        int i3;
        String str4 = str;
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1383654840);
        int i4 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(str4) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 = i4 | 196608;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (a9wpCYS.HFMOOd6dn(str3) ? 131072 : Parser.ARGC_LIMIT);
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            String str5 = i5 != 0 ? null : str3;
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            i54hsDt QVd7WzeM2 = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            Boolean valueOf = Boolean.valueOf(Ads_z);
            int i6 = i3 & 14;
            boolean ADIKda2 = (i6 == 4) | a9wpCYS.ADIKda(list) | ((i3 & 7168) == 2048) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(QVd7WzeM2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                Object bonpep = new boNPep(Ads_z, list, rIs4oPKOG, QVd7WzeM2, str, null);
                str4 = str;
                a9wpCYS.IlzY9q(bonpep);
                NypfFTf = bonpep;
            }
            EffectDef_wMIEmhTEE.nxY6Wnl(valueOf, str4, list, (HZG6iE9) NypfFTf, a9wpCYS);
            String str6 = str5;
            bXf5na.f6rOkeW(Ads_z, oeH2scV0n, MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(-356227235, new PoseTrack_UUMcju(str6, clntcv2m, str4, oeH2scV0n, dlg4i, QVd7WzeM2, list), a9wpCYS), a9wpCYS, i6 | 432, 2040);
            str3 = str6;
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new mfQtOocA6(Ads_z, oeH2scV0n, list, str, dlg4i, str3, i, i2);
        }
    }

    public static final PKZt48 v1apS(rMiNPd rminpd) {
        rminpd.getClass();
        switch (mnDAV.f6rOkeW[rminpd.ordinal()]) {
            case 1:
                PKZt48 pKZt48 = K9OlLG;
                if (pKZt48 != null) {
                    return pKZt48;
                }
                d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = eYdkT.f6rOkeW;
                T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                oL8HshFc ol8hshfc = new oL8HshFc();
                ol8hshfc.AAWjF6fH(21.0f, 19.0f);
                ol8hshfc.yzolvGg(5.0f);
                ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                ol8hshfc.UgSSdblux(5.0f);
                ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
                ol8hshfc.LyrUgTu(14.0f);
                ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                ol8hshfc.HFMOOd6dn(14.0f);
                ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                ol8hshfc.ezDzCv6();
                ol8hshfc.AAWjF6fH(8.5f, 13.5f);
                ol8hshfc.ADIKda(2.5f, 3.01f);
                ol8hshfc.pCMOplmOO(14.5f, 12.0f);
                ol8hshfc.ADIKda(4.5f, 6.0f);
                ol8hshfc.UgSSdblux(5.0f);
                ol8hshfc.ADIKda(3.5f, -4.5f);
                ol8hshfc.ezDzCv6();
                d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                PKZt48 whjgU2 = d5fsfvv1s.whjgU();
                K9OlLG = whjgU2;
                return whjgU2;
            case 2:
                return EffectDef_t4HKSl2w.ADIKda();
            case 3:
                return EffectDef_r20.lfEweIeJ();
            case 4:
                return EffectDef_kg2B870dM.LyrUgTu();
            case 5:
                return EffectDef_rFNUJbAal.kYyJL6z();
            case 6:
                return EffectDef_bapWYK.ETXmI();
            case 7:
                PKZt48 pKZt482 = Timeline_vOY1MgJ.rGxYDgGQl;
                if (pKZt482 != null) {
                    return pKZt482;
                }
                d5fsFvv1S d5fsfvv1s2 = new d5fsFvv1S("Filled.CenterFocusWeak", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i2 = eYdkT.f6rOkeW;
                T6lqm57d t6lqm57d2 = new T6lqm57d(FLGa5.whjgU);
                oL8HshFc ol8hshfc2 = new oL8HshFc();
                ol8hshfc2.AAWjF6fH(5.0f, 15.0f);
                ol8hshfc2.pCMOplmOO(3.0f, 15.0f);
                ol8hshfc2.LyrUgTu(4.0f);
                ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                ol8hshfc2.HFMOOd6dn(4.0f);
                ol8hshfc2.LyrUgTu(-2.0f);
                ol8hshfc2.pCMOplmOO(5.0f, 19.0f);
                ol8hshfc2.LyrUgTu(-4.0f);
                ol8hshfc2.ezDzCv6();
                ol8hshfc2.AAWjF6fH(5.0f, 5.0f);
                ol8hshfc2.HFMOOd6dn(4.0f);
                ol8hshfc2.pCMOplmOO(9.0f, 3.0f);
                ol8hshfc2.pCMOplmOO(5.0f, 3.0f);
                ol8hshfc2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
                ol8hshfc2.LyrUgTu(4.0f);
                ol8hshfc2.HFMOOd6dn(2.0f);
                ol8hshfc2.pCMOplmOO(5.0f, 5.0f);
                ol8hshfc2.ezDzCv6();
                lwH0w.LjzdkTaiR(ol8hshfc2, 19.0f, 3.0f, -4.0f, 2.0f);
                ol8hshfc2.HFMOOd6dn(4.0f);
                ol8hshfc2.LyrUgTu(4.0f);
                ol8hshfc2.HFMOOd6dn(2.0f);
                ol8hshfc2.pCMOplmOO(21.0f, 5.0f);
                ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                ol8hshfc2.ezDzCv6();
                ol8hshfc2.AAWjF6fH(19.0f, 19.0f);
                ol8hshfc2.HFMOOd6dn(-4.0f);
                ol8hshfc2.LyrUgTu(2.0f);
                ol8hshfc2.HFMOOd6dn(4.0f);
                ol8hshfc2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                ol8hshfc2.LyrUgTu(-4.0f);
                ol8hshfc2.HFMOOd6dn(-2.0f);
                ol8hshfc2.LyrUgTu(4.0f);
                ol8hshfc2.ezDzCv6();
                ol8hshfc2.AAWjF6fH(12.0f, 8.0f);
                ol8hshfc2.l844Z(-2.21f, TimelineKeyframeEngine.ezDzCv6, -4.0f, 1.79f, -4.0f, 4.0f);
                ol8hshfc2.ETXmI(1.79f, 4.0f, 4.0f, 4.0f);
                ol8hshfc2.ETXmI(4.0f, -1.79f, 4.0f, -4.0f);
                ol8hshfc2.ETXmI(-1.79f, -4.0f, -4.0f, -4.0f);
                ol8hshfc2.ezDzCv6();
                ol8hshfc2.AAWjF6fH(12.0f, 14.0f);
                ol8hshfc2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, -0.9f, -2.0f, -2.0f);
                ol8hshfc2.ETXmI(0.9f, -2.0f, 2.0f, -2.0f);
                ol8hshfc2.ETXmI(2.0f, 0.9f, 2.0f, 2.0f);
                ol8hshfc2.ETXmI(-0.9f, 2.0f, -2.0f, 2.0f);
                ol8hshfc2.ezDzCv6();
                d5fsFvv1S.f6rOkeW(d5fsfvv1s2, ol8hshfc2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
                PKZt48 whjgU3 = d5fsfvv1s2.whjgU();
                Timeline_vOY1MgJ.rGxYDgGQl = whjgU3;
                return whjgU3;
            case 8:
                return EffectDef_t4HKSl2w.pCMOplmOO();
            case 9:
                return EffectDef_yk.DeqBrqJkz();
            case 10:
                return EffectDef_wMIEmhTEE.fOimT();
            case 11:
                return EffectDef_lpDEzQ097.efpUr();
            case 12:
                return EffectDef_wMIEmhTEE.vMWSEP5G();
            case 13:
                return jW6AA4Gg.f6rOkeW();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static String wDcZsq(String str) {
        str.getClass();
        return BVWVeKmIb.RB9Whqf(Nz1TwXGk(str), "", null, null, new HGxwpu8(29), 30);
    }

    public static final void wG8XtF(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            arrayList.add(new Cf3ADRwD3(sb.toString()));
        }
        sb.setLength(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0121 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean wZgCypW(String str, YR5qZM yR5qZM, wrznDVW wrzndvw) {
        String substring;
        int rinpGNjq6;
        yToyNaXI ytoynaxi;
        List list;
        yR5qZM.getClass();
        String str2 = yR5qZM.f6rOkeW;
        wrzndvw.getClass();
        String str3 = wrzndvw.f6rOkeW;
        rMiNPd rminpd = wrzndvw.ezDzCv6;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (ModelVideoImportPipeline.rinpGNjq6(str) != null) {
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            return (upkbnef == null || !EffectDef_kpF3wsvz.efpUr(str2, str3) || ModelVideoImportPipeline.nATouEU(upkbnef.f6rOkeW, str) == null) ? false : true;
        }
        String substring2 = (str.startsWith("pin:") && (rinpGNjq6 = FrFCZD.rinpGNjq6((substring = str.substring(4)), ':', 0, false, 6)) > 0) ? substring.substring(0, rinpGNjq6) : null;
        if (substring2 != null) {
            ib3rYY ib3ryy = wrzndvw.K9OlLG;
            if (ib3ryy != null && (list = ib3ryy.pCMOplmOO) != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((u6rhnCywH) it.next()).f6rOkeW.equals(substring2)) {
                    }
                }
            }
        }
        if (!EffectDef_kpF3wsvz.efpUr(str2, str3)) {
            boolean Ads_z = rminpd != rMiNPd.AUDIO;
            hdYbi.QVd7WzeM.getClass();
            List list2 = hdYbi.ETXmI;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((hdYbi) it2.next()).ADIKda.equals(str)) {
                        break;
                    }
                }
            }
            if (!aLKkE.f6rOkeW(str)) {
                ArrayList arrayList = BF09FfRF7.f6rOkeW;
                if (str.startsWith("shape:")) {
                    dqe5KkZ dqe5kkz = bR5hKZl9 instanceof dqe5KkZ ? (dqe5KkZ) bR5hKZl9 : null;
                    if (dqe5kkz == null || (ytoynaxi = dqe5kkz.f6rOkeW) == null || ytoynaxi != yR5qZM.ul9uLJUM) {
                    }
                } else if (str.equals("audio:volume")) {
                    if (rminpd == rMiNPd.VIDEO || rminpd == rMiNPd.AUDIO) {
                    }
                } else if (str.equals("camera:zoom")) {
                    if (rminpd == rMiNPd.CAMERA) {
                    }
                } else {
                    if (!S6reUTiS.f6rOkeW.contains(str)) {
                        if (str.startsWith("sceneLight:")) {
                            return bR5hKZl9 instanceof p1HJVeMJ1;
                        }
                        if (cyeEwc3.f6rOkeW(str) != null) {
                            WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
                            if ((wqvhZ9 != null ? wqvhZ9.l844Z : null) != null) {
                            }
                        }
                    }
                    if (rminpd == rMiNPd.CAMERA) {
                    }
                }
            }
            return Ads_z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final xxxBs8 xxxbs8, PoseTrack_PGGFC5a1 pGGFC5a1, final zFzmRRpJ zfzmrrpj, final boolean Ads_z, final dM6j60 dm6j60, final boolean z2, final UI_VipWXoCM vipWXoCM, Z0dd3U1Ur z0dd3U1Ur, satMbpofb satmbpofb, Rn7KVJ rn7KVJ, pTHZBN5D pthzbn5d, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        Z0dd3U1Ur z0dd3U1Ur2;
        final satMbpofb satmbpofb2;
        int i5;
        int i6;
        PoseTrack_PGGFC5a1 pGGFC5a12;
        final Rn7KVJ rn7KVJ2;
        final pTHZBN5D pthzbn5d2;
        d1j8kzvbl v1apS;
        int i7;
        pTHZBN5D pthzbn5d3;
        Rn7KVJ rn7KVJ3;
        int Ads_i8;
        satMbpofb satmbpofb3;
        int UI_i9;
        boolean z3;
        Object NypfFTf;
        Object obj;
        int i10;
        wsZe3 wsze3;
        boolean Ads_z4;
        Object NypfFTf2;
        nciSFQb ncisfqb;
        Object NypfFTf3;
        boolean l844Z2;
        Object NypfFTf4;
        nciSFQb ncisfqb2;
        Object obj2;
        int i11;
        wsZe3 wsze32;
        satMbpofb satmbpofb4;
        pTHZBN5D pthzbn5d4;
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(924924659);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(pGGFC5a1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(zfzmrrpj) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(Ads_z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(dm6j60) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(vipWXoCM) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i12 = i3 & 512;
        if (i12 != 0) {
            i4 |= 805306368;
            z0dd3U1Ur2 = z0dd3U1Ur;
        } else {
            z0dd3U1Ur2 = z0dd3U1Ur;
            if ((i & 805306368) == 0) {
                i4 |= a9wpCYS.HFMOOd6dn(z0dd3U1Ur2) ? 536870912 : 268435456;
            }
        }
        int i13 = i3 & 1024;
        if (i13 != 0) {
            i5 = i2 | 6;
            satmbpofb2 = satmbpofb;
        } else {
            satmbpofb2 = satmbpofb;
            if ((i2 & 6) == 0) {
                i5 = i2 | (a9wpCYS.HFMOOd6dn(satmbpofb2) ? 4 : 2);
            } else {
                i5 = i2;
            }
        }
        int i14 = i4;
        int i15 = i3 & 2048;
        if (i15 != 0) {
            i5 |= 48;
            i6 = i15;
        } else if ((i2 & 48) == 0) {
            i6 = i15;
            i5 |= a9wpCYS.HFMOOd6dn(rn7KVJ) ? 32 : 16;
        } else {
            i6 = i15;
        }
        int i16 = i5;
        int i17 = i3 & 4096;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i2 & 384) == 0) {
            i16 |= a9wpCYS.HFMOOd6dn(pthzbn5d) ? 256 : Token.CATCH;
            if ((i2 & 3072) == 0) {
                i16 |= a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024;
            }
            if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i16 & 1171) != 1170)) {
                pGGFC5a12 = pGGFC5a1;
                a9wpCYS.VIhQS3();
                rn7KVJ2 = rn7KVJ;
                pthzbn5d2 = pthzbn5d;
            } else {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                    i7 = i14 & (-234881025);
                    if (i12 != 0) {
                        z0dd3U1Ur2 = null;
                    }
                    if (i13 != 0) {
                        satmbpofb2 = null;
                    }
                    Rn7KVJ rn7KVJ4 = i6 != 0 ? null : rn7KVJ;
                    if (i17 != 0) {
                        rn7KVJ3 = rn7KVJ4;
                        Ads_i8 = i16;
                        satmbpofb3 = satmbpofb2;
                        pthzbn5d3 = null;
                        a9wpCYS.qLct9R1Ik();
                        int i18 = i7 >> 3;
                        UI_i9 = i18 & 14;
                        int i19 = ((Ads_i8 >> 6) & Token.DOT) | UI_i9;
                        bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
                        int i20 = i7;
                        int DataModel_i21 = Ads_i8;
                        z3 = (((i19 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i19 & 6) == 4;
                        NypfFTf = a9wpCYS.NypfFTf();
                        obj = FIgRr.f6rOkeW;
                        if (!z3 || NypfFTf == obj) {
                            elyh0W elyh0w = new elyh0W();
                            i10 = UI_i9;
                            elyh0w.f6rOkeW = new DataModel_rDGEZzxE(Integer.MAX_VALUE);
                            elyh0w.whjgU = new DataModel_rDGEZzxE(Integer.MAX_VALUE);
                            Timeline_t78RT t78rt = Timeline_t78RT.rj2oTU;
                            int i22 = 16;
                            NypfFTf = new J6GPqv(0, 2, de0C1i.class, EffectDef_lpDEzQ097.rGxYDgGQl(new GLRender_p0i3W26S(i22, EffectDef_lpDEzQ097.rGxYDgGQl(new UeIFbT8(nxY6Wnl, i22), t78rt), pGGFC5a1, elyh0w), t78rt), ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;");
                            a9wpCYS.IlzY9q(NypfFTf);
                        } else {
                            i10 = UI_i9;
                        }
                        wsze3 = (wsZe3) NypfFTf;
                        int i23 = i20 >> 9;
                        int i24 = i10 | (i23 & Token.DOT);
                        Ads_z4 = ((((i24 & Token.DOT) ^ 48) <= 32 && a9wpCYS.pCMOplmOO(Ads_z)) || (i24 & 48) == 32) | ((((i24 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i24 & 6) == 4);
                        NypfFTf2 = a9wpCYS.NypfFTf();
                        if (!Ads_z4 || NypfFTf2 == obj) {
                            NypfFTf2 = new Hcfzvh40(pGGFC5a1, Ads_z, 1);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        ncisfqb = (nciSFQb) NypfFTf2;
                        NypfFTf3 = a9wpCYS.NypfFTf();
                        if (NypfFTf3 == obj) {
                            NypfFTf3 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                            a9wpCYS.IlzY9q(NypfFTf3);
                        }
                        umLoksz umloksz = (umLoksz) NypfFTf3;
                        Rj2299 rj2299 = (Rj2299) a9wpCYS.QVd7WzeM(RyRPy.HFMOOd6dn);
                        Graphics_eUIIUBuip euiiubuip = ((Boolean) a9wpCYS.QVd7WzeM(RyRPy.v1apS)).booleanValue() ? null : wY8Af.f6rOkeW;
                        int i25 = DataModel_i21 << 18;
                        int i26 = (i20 & 65520) | (i23 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | ((DataModel_i21 << 27) & 1879048192);
                        l844Z2 = ((((i26 & Token.DOT) ^ 48) <= 32 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i26 & 48) == 32) | ((((i26 & 896) ^ 384) <= 256 && a9wpCYS.HFMOOd6dn(zfzmrrpj)) || (i26 & 384) == 256) | ((((i26 & 7168) ^ 3072) <= 2048 && a9wpCYS.pCMOplmOO(false)) || (i26 & 3072) == 2048) | ((((57344 & i26) ^ 24576) <= 16384 && a9wpCYS.pCMOplmOO(Ads_z)) || (i26 & 24576) == 16384) | a9wpCYS.l844Z(0) | ((((i26 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.HFMOOd6dn(z0dd3U1Ur2)) || (i26 & 1572864) == 1048576) | ((((i26 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(rn7KVJ3)) || (i26 & 12582912) == 8388608) | ((((i26 & 234881024) ^ 100663296) <= 67108864 && a9wpCYS.HFMOOd6dn(pthzbn5d3)) || (i26 & 100663296) == 67108864) | ((((i26 & 1879048192) ^ 805306368) <= 536870912 && a9wpCYS.HFMOOd6dn(satmbpofb3)) || (i26 & 805306368) == 536870912) | a9wpCYS.HFMOOd6dn(rj2299) | a9wpCYS.HFMOOd6dn(euiiubuip);
                        NypfFTf4 = a9wpCYS.NypfFTf();
                        if (!l844Z2 || NypfFTf4 == obj) {
                            ncisfqb2 = ncisfqb;
                            obj2 = obj;
                            i11 = 4;
                            Object c8amvj = new PoseTrack_c8aMVJ(pGGFC5a1, Ads_z, zfzmrrpj, wsze3, satmbpofb3, pthzbn5d3, umloksz, rj2299, euiiubuip, z0dd3U1Ur2, rn7KVJ3);
                            wsze32 = wsze3;
                            satmbpofb4 = satmbpofb3;
                            pthzbn5d4 = pthzbn5d3;
                            a9wpCYS.IlzY9q(c8amvj);
                            NypfFTf4 = c8amvj;
                        } else {
                            ncisfqb2 = ncisfqb;
                            wsze32 = wsze3;
                            pthzbn5d4 = pthzbn5d3;
                            obj2 = obj;
                            i11 = 4;
                            satmbpofb4 = satmbpofb3;
                        }
                        qqwvC3 qqwvc3 = (qqwvC3) NypfFTf4;
                        m2OfPOg7 m2ofpog7 = !Ads_z ? m2OfPOg7.ADIKda : m2OfPOg7.AAWjF6fH;
                        if (z2) {
                            a9wpCYS.rinpGNjq6(-2076657041);
                            a9wpCYS.VqSO4Lt(false);
                            xxxbs82 = Ag92vGOx1.f6rOkeW;
                        } else {
                            a9wpCYS.rinpGNjq6(-2077085864);
                            boolean l844Z3 = a9wpCYS.l844Z(0) | ((((i18 & 14) ^ 6) > i11 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i18 & 6) == i11);
                            Object NypfFTf5 = a9wpCYS.NypfFTf();
                            if (l844Z3 || NypfFTf5 == obj2) {
                                NypfFTf5 = new veLlS3(pGGFC5a1);
                                a9wpCYS.IlzY9q(NypfFTf5);
                            }
                            xxxbs82 = androidx.compose.foundation.lazy.layout.MediaCodec_X5PRUel.f6rOkeW((veLlS3) NypfFTf5, pGGFC5a1.wZgCypW, m2ofpog7);
                            a9wpCYS.VqSO4Lt(false);
                        }
                        pGGFC5a12 = pGGFC5a1;
                        EffectDef_r20.ul9uLJUM(wsze32, MediaCodec_X5PRUel.yzolvGg(androidx.compose.foundation.lazy.layout.MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(pGGFC5a1.ETXmI).l844Z(pGGFC5a1.yzolvGg), wsze32, ncisfqb2, m2ofpog7, z2).l844Z(xxxbs82).l844Z(pGGFC5a1.LyrUgTu.ADIKda), pGGFC5a1, m2ofpog7, z2, dm6j60, pGGFC5a1.HFMOOd6dn, false, vipWXoCM, null), pGGFC5a12.K9OlLG, qqwvc3, a9wpCYS, 0);
                        satmbpofb2 = satmbpofb4;
                        rn7KVJ2 = rn7KVJ3;
                        pthzbn5d2 = pthzbn5d4;
                    } else {
                        pthzbn5d3 = pthzbn5d;
                        rn7KVJ3 = rn7KVJ4;
                    }
                } else {
                    a9wpCYS.VIhQS3();
                    i7 = i14 & (-234881025);
                    rn7KVJ3 = rn7KVJ;
                    pthzbn5d3 = pthzbn5d;
                }
                Ads_i8 = i16;
                satmbpofb3 = satmbpofb2;
                a9wpCYS.qLct9R1Ik();
                int i182 = i7 >> 3;
                UI_i9 = i182 & 14;
                int i192 = ((Ads_i8 >> 6) & Token.DOT) | UI_i9;
                bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
                int i202 = i7;
                int i212 = Ads_i8;
                if (((i192 & 14) ^ 6) <= 4) {
                }
                NypfFTf = a9wpCYS.NypfFTf();
                obj = FIgRr.f6rOkeW;
                if (z3) {
                }
                elyh0W elyh0w2 = new elyh0W();
                i10 = UI_i9;
                elyh0w2.f6rOkeW = new DataModel_rDGEZzxE(Integer.MAX_VALUE);
                elyh0w2.whjgU = new DataModel_rDGEZzxE(Integer.MAX_VALUE);
                Timeline_t78RT t78rt2 = Timeline_t78RT.rj2oTU;
                int i222 = 16;
                NypfFTf = new J6GPqv(0, 2, de0C1i.class, EffectDef_lpDEzQ097.rGxYDgGQl(new GLRender_p0i3W26S(i222, EffectDef_lpDEzQ097.rGxYDgGQl(new UeIFbT8(nxY6Wnl2, i222), t78rt2), pGGFC5a1, elyh0w2), t78rt2), ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;");
                a9wpCYS.IlzY9q(NypfFTf);
                wsze3 = (wsZe3) NypfFTf;
                int i232 = i202 >> 9;
                int i242 = i10 | (i232 & Token.DOT);
                Ads_z4 = ((((i242 & Token.DOT) ^ 48) <= 32 && a9wpCYS.pCMOplmOO(Ads_z)) || (i242 & 48) == 32) | ((((i242 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i242 & 6) == 4);
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (!Ads_z4) {
                }
                NypfFTf2 = new Hcfzvh40(pGGFC5a1, Ads_z, 1);
                a9wpCYS.IlzY9q(NypfFTf2);
                ncisfqb = (nciSFQb) NypfFTf2;
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == obj) {
                }
                umLoksz umloksz2 = (umLoksz) NypfFTf3;
                Rj2299 rj22992 = (Rj2299) a9wpCYS.QVd7WzeM(RyRPy.HFMOOd6dn);
                Graphics_eUIIUBuip euiiubuip2 = ((Boolean) a9wpCYS.QVd7WzeM(RyRPy.v1apS)).booleanValue() ? null : wY8Af.f6rOkeW;
                int i252 = i212 << 18;
                int i262 = (i202 & 65520) | (i232 & 3670016) | (i252 & 29360128) | (i252 & 234881024) | ((i212 << 27) & 1879048192);
                l844Z2 = ((((i262 & Token.DOT) ^ 48) <= 32 && a9wpCYS.HFMOOd6dn(pGGFC5a1)) || (i262 & 48) == 32) | ((((i262 & 896) ^ 384) <= 256 && a9wpCYS.HFMOOd6dn(zfzmrrpj)) || (i262 & 384) == 256) | ((((i262 & 7168) ^ 3072) <= 2048 && a9wpCYS.pCMOplmOO(false)) || (i262 & 3072) == 2048) | ((((57344 & i262) ^ 24576) <= 16384 && a9wpCYS.pCMOplmOO(Ads_z)) || (i262 & 24576) == 16384) | a9wpCYS.l844Z(0) | ((((i262 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.HFMOOd6dn(z0dd3U1Ur2)) || (i262 & 1572864) == 1048576) | ((((i262 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(rn7KVJ3)) || (i262 & 12582912) == 8388608) | ((((i262 & 234881024) ^ 100663296) <= 67108864 && a9wpCYS.HFMOOd6dn(pthzbn5d3)) || (i262 & 100663296) == 67108864) | ((((i262 & 1879048192) ^ 805306368) <= 536870912 && a9wpCYS.HFMOOd6dn(satmbpofb3)) || (i262 & 805306368) == 536870912) | a9wpCYS.HFMOOd6dn(rj22992) | a9wpCYS.HFMOOd6dn(euiiubuip2);
                NypfFTf4 = a9wpCYS.NypfFTf();
                if (l844Z2) {
                }
                ncisfqb2 = ncisfqb;
                obj2 = obj;
                i11 = 4;
                Object c8amvj2 = new PoseTrack_c8aMVJ(pGGFC5a1, Ads_z, zfzmrrpj, wsze3, satmbpofb3, pthzbn5d3, umloksz2, rj22992, euiiubuip2, z0dd3U1Ur2, rn7KVJ3);
                wsze32 = wsze3;
                satmbpofb4 = satmbpofb3;
                pthzbn5d4 = pthzbn5d3;
                a9wpCYS.IlzY9q(c8amvj2);
                NypfFTf4 = c8amvj2;
                qqwvC3 qqwvc32 = (qqwvC3) NypfFTf4;
                if (!Ads_z) {
                }
                if (z2) {
                }
                pGGFC5a12 = pGGFC5a1;
                EffectDef_r20.ul9uLJUM(wsze32, MediaCodec_X5PRUel.yzolvGg(androidx.compose.foundation.lazy.layout.MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(pGGFC5a1.ETXmI).l844Z(pGGFC5a1.yzolvGg), wsze32, ncisfqb2, m2ofpog7, z2).l844Z(xxxbs82).l844Z(pGGFC5a1.LyrUgTu.ADIKda), pGGFC5a1, m2ofpog7, z2, dm6j60, pGGFC5a1.HFMOOd6dn, false, vipWXoCM, null), pGGFC5a12.K9OlLG, qqwvc32, a9wpCYS, 0);
                satmbpofb2 = satmbpofb4;
                rn7KVJ2 = rn7KVJ3;
                pthzbn5d2 = pthzbn5d4;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                final PoseTrack_PGGFC5a1 pGGFC5a13 = pGGFC5a12;
                final Z0dd3U1Ur z0dd3U1Ur3 = z0dd3U1Ur2;
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: EFaXXQ
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                        Timeline_xc1.whjgU(xxxBs8.this, pGGFC5a13, zfzmrrpj, Ads_z, dm6j60, z2, vipWXoCM, z0dd3U1Ur3, satmbpofb2, rn7KVJ2, pthzbn5d2, dlg4i, (PoseTrack_A9wpCYS) obj3, YjE2wtb2, YjE2wtb22, i3);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        if ((i2 & 3072) == 0) {
        }
        if (a9wpCYS.EdgpIq(i14 & 1, (i14 & 306783379) == 306783378 || (i16 & 1171) != 1170)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static keVpa yzolvGg() {
        return new keVpa(10);
    }
}
