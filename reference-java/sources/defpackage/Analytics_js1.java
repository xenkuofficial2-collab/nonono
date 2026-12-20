package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class Analytics_js1 implements s12, sIsulD7, pTHZBN5D, satMbpofb, vjDYg7, LZfHUBot, uv2HvE, aeJj2uU, xN5HsWy5r, hZLQl867K, j3Y7HY {
    public final /* synthetic */ int ADIKda;
    public static final Analytics_js1 AAWjF6fH = new Analytics_js1(0);
    public static final Analytics_js1 QVd7WzeM = new Analytics_js1(1);
    public static final Analytics_js1 ETXmI = new Analytics_js1(2);
    public static final Analytics_js1 yzolvGg = new Analytics_js1(3);
    public static final Analytics_js1 LyrUgTu = new Analytics_js1(4);
    public static final Analytics_js1 wZgCypW = new Analytics_js1(5);
    public static final Analytics_js1 K9OlLG = new Analytics_js1(6);
    public static final Analytics_js1 VqSO4Lt = new Analytics_js1(7);
    public static final Analytics_js1 qLct9R1Ik = new Analytics_js1(8);
    public static final Analytics_js1 rj2oTU = new Analytics_js1(9);

    public /* synthetic */ Analytics_js1(int i) {
        this.ADIKda = i;
    }

    public static final ArrayList AAWjF6fH(long j, long j2, double d) {
        ArrayList EdgpIq = oq9Xze3p.EdgpIq(Long.valueOf(j));
        long ceil = (long) Math.ceil(j / d);
        while (true) {
            long rint = (long) Math.rint(ceil * d);
            if (rint >= j2) {
                break;
            }
            if (rint > j) {
                EdgpIq.add(Long.valueOf(rint));
            }
            ceil++;
        }
        if (j2 > j) {
            EdgpIq.add(Long.valueOf(j2));
        }
        return EdgpIq;
    }

    public static final boolean K9OlLG(float f, float f2, float f3, float f4) {
        return Math.abs((((f3 - f2) * f) + f2) - f4) <= 0.05f;
    }

    public static Model3D_eCfmV LyrUgTu(Timeline_CIEeezFy cIEeezFy, String str, long j, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo, RBMrQ rBMrQ, boolean Ads_z, int i) {
        z55NQeg z55nqeg;
        Timeline_CIEeezFy cIEeezFy2 = cIEeezFy;
        String str2 = str;
        RBMrQ rBMrQ2 = (i & 32) != 0 ? null : rBMrQ;
        int i2 = 0;
        boolean z2 = (i & 64) != 0 ? false : Ads_z;
        str2.getClass();
        hykpauvu.getClass();
        for (wrznDVW wrzndvw : cIEeezFy2.f6rOkeW) {
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, str2)) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                bR5hKZl9.getClass();
                PoseTrack_gUo9vfan guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                List list = g2n78u6N2.ul9uLJUM;
                List<byduVZTB> list2 = EffectDef_wUzRf.UhKhm3qDn(guo9vfan).whjgU;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (byduVZTB byduvztb : list2) {
                    String str3 = byduvztb.f6rOkeW;
                    List list3 = Model3D_mH4x0fxI.f6rOkeW;
                    String str4 = str2;
                    str2 = str4;
                    linkedHashMap.put(str3, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(hykpauvu, str4, byduvztb, j, dk9qfo)));
                }
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((byduVZTB) it.next()).f6rOkeW);
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Map map = (Map) cIEeezFy2.nccOKIk2y.get((String) obj);
                    if (map != null && (z55nqeg = (z55NQeg) map.get(str2)) != null && z55nqeg.ezDzCv6()) {
                        arrayList2.add(obj);
                    }
                }
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList2);
                u3kuG u3kug = u3kuG.ADIKda;
                return new Model3D_eCfmV(cIEeezFy2, str2, j, guo9vfan, linkedHashMap, veVFw0SX, LQieKsISC.ADIKda, u3kug, u3kug, u3kug, u3kug, rBMrQ2, j, z2, hykpauvu, dk9qfo, EffectDef_yk.UhKhm3qDn());
            }
            cIEeezFy2 = cIEeezFy;
            str2 = str;
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    public static final float yzolvGg(float f, float f2, float f3, float f4, float f5) {
        float f6 = 1.0f - f5;
        float UI_f7 = f6 * f6 * f6 * f;
        float f8 = 3.0f * f6;
        float Ads_f9 = (f6 * f8 * f5 * f2) + UI_f7;
        return (f5 * f5 * f5 * f4) + (f8 * f5 * f5 * f3) + Ads_f9;
    }

    @Override // defpackage.s12
    public a22 ADIKda(Class cls) {
        if (!q02.class.isAssignableFrom(cls)) {
            Analytics_hLre3N.wZgCypW("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (a22) q02.pCMOplmOO(cls.asSubclass(q02.class)).UgSSdblux(3);
        } catch (Exception e) {
            MLInfer_w0AmcI.yzolvGg("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // defpackage.s12
    public boolean ETXmI(Class cls) {
        return q02.class.isAssignableFrom(cls);
    }

    @Override // defpackage.hZLQl867K
    public StackTraceElement[] HFMOOd6dn(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // defpackage.satMbpofb
    public void QVd7WzeM(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, int[] iArr2) {
        EffectDef_kpF3wsvz.CaRhJh1(i, iArr, iArr2, false);
    }

    @Override // defpackage.pTHZBN5D
    public void UgSSdblux(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, bf7HG bf7hg, int[] iArr2) {
        if (bf7hg == bf7HG.ADIKda) {
            EffectDef_kpF3wsvz.CaRhJh1(i, iArr, iArr2, false);
        } else {
            EffectDef_kpF3wsvz.CaRhJh1(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.pTHZBN5D, defpackage.satMbpofb
    public float ezDzCv6() {
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.LZfHUBot
    public byte[] f6rOkeW(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 21:
                return new e8Y0wrb(Executors.newSingleThreadExecutor(), 0);
            default:
                return XtwijCz6z.f6rOkeW;
        }
    }

    @Override // defpackage.j3Y7HY
    public Object l844Z(PoseTrack_gUo9vfan guo9vfan, Skjdi skjdi) {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.j3Y7HY
    public VJErO4 pCMOplmOO(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return new VJErO4();
    }

    public String toString() {
        switch (this.ADIKda) {
            case 11:
                return "Arrangement#SpaceBetween";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.j3Y7HY
    public Object ul9uLJUM(PoseTrack_gUo9vfan guo9vfan, Float f, Skjdi skjdi) {
        return LQieKsISC.ADIKda;
    }

    public List wZgCypW(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (FUSQDn fUSQDn : componentRegistrar.getComponents()) {
            String str = fUSQDn.f6rOkeW;
            if (str != null) {
                fUSQDn = new FUSQDn(str, fUSQDn.whjgU, fUSQDn.ezDzCv6, fUSQDn.ul9uLJUM, fUSQDn.l844Z, new MLInfer_ZNhSUO(str, 0, fUSQDn), fUSQDn.HFMOOd6dn);
            }
            arrayList.add(fUSQDn);
        }
        return arrayList;
    }

    @Override // defpackage.vjDYg7
    public Object whjgU(wdpiQb wdpiqb) {
        return wdpiqb.f6rOkeW.f6rOkeW();
    }
}
