package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class as1 implements pTHZBN5D, satMbpofb, ZjqFA47PD, pb3dsSK, i21ic6U {
    public final /* synthetic */ int ADIKda;
    public static final as1 AAWjF6fH = new as1(0);
    public static final as1 QVd7WzeM = new as1(1);
    public static final as1 ETXmI = new as1(2);
    public static final as1 yzolvGg = new as1(3);
    public static final as1 LyrUgTu = new as1(4);
    public static final as1 wZgCypW = new as1(5);
    public static final as1 K9OlLG = new as1(6);
    public static final as1 VqSO4Lt = new as1(7);
    public static final as1 qLct9R1Ik = new as1(8);
    public static final as1 rj2oTU = new as1(9);

    public as1(v01 v01Var) {
        this.ADIKda = 24;
        new CopyOnWriteArrayList();
    }

    public static ArrayList AAWjF6fH(PiPCnBQ piPCnBQ) {
        piPCnBQ.getClass();
        return vgE25n5N.krCyMP(new BeBZNROm[]{pCMOplmOO(piPCnBQ), yzolvGg(piPCnBQ)});
    }

    public static y8Gazsl ADIKda(QU1NFV qu1nfv) {
        boolean Ads_z = false;
        return new y8Gazsl(System.currentTimeMillis() + 3600000, new yvIgG(8, 1), new cl5Ig7uSJ(true, Ads_z, Ads_z), 10.0d, 1.2d, 60);
    }

    public static BeBZNROm ETXmI(String str) {
        Object obj;
        str.getClass();
        OymPr oymPr = BeBZNROm.kYyJL6z;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (true) {
            if (!bkdhlj.hasNext()) {
                obj = null;
                break;
            }
            obj = bkdhlj.next();
            if (((BeBZNROm) obj).ADIKda.equals(str)) {
                break;
            }
        }
        return (BeBZNROm) obj;
    }

    public static final boolean HFMOOd6dn(H2ruV h2ruV, H2ruV h2ruV2, H2ruV h2ruV3) {
        return wZgCypW(h2ruV.f6rOkeW, h2ruV.whjgU, h2ruV.ezDzCv6, h2ruV2.f6rOkeW, h2ruV2.whjgU, h2ruV2.ezDzCv6, h2ruV3.f6rOkeW, h2ruV3.whjgU, h2ruV3.ezDzCv6);
    }

    public static JBZ1R K9OlLG(List list, float f, int i) {
        return new JBZ1R((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f) & 4294967295L), null, list);
    }

    public static JBZ1R LyrUgTu(List list) {
        return new JBZ1R((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), null, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ea, code lost:
    
        if (r1.contains(r2) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sw1 VqSO4Lt(Context context, nc0 nc0Var) {
        int i;
        Context applicationContext;
        String str;
        int i2;
        String str2;
        String str3 = nc0Var.f6rOkeW;
        Set set = nc0Var.ezDzCv6;
        List unmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        vyN3r6 vyn3r6 = gh0.ul9uLJUM().AAWjF6fH;
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        Set set2 = nc0Var.pCMOplmOO;
        String ezDzCv6 = pj0.ezDzCv6(context);
        boolean Ads_z = false;
        if (!set2.contains(ezDzCv6)) {
            vyn3r6.getClass();
            if (!new ArrayList(vyn3r6.f6rOkeW).contains(ezDzCv6)) {
                i = 0;
                Bundle bundle = nc0Var.ul9uLJUM.getBundle(AdMobAdapter.class.getName());
                String str4 = nc0Var.l844Z;
                applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    String packageName = applicationContext.getPackageName();
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    while (true) {
                        i2 = i + 1;
                        if (i2 >= stackTrace.length) {
                            str2 = null;
                            break;
                        }
                        StackTraceElement stackTraceElement = stackTrace[i];
                        String className = stackTraceElement.getClassName();
                        if (!"loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) || (!pj0.ezDzCv6.equalsIgnoreCase(className) && !pj0.ul9uLJUM.equalsIgnoreCase(className) && !pj0.l844Z.equalsIgnoreCase(className) && !pj0.UgSSdblux.equalsIgnoreCase(className) && !pj0.HFMOOd6dn.equalsIgnoreCase(className))) {
                            i = i2;
                        }
                    }
                    str2 = stackTrace[i2].getClassName();
                    if (packageName != null) {
                        StringTokenizer stringTokenizer = new StringTokenizer(packageName, ".");
                        StringBuilder sb = new StringBuilder();
                        if (stringTokenizer.hasMoreElements()) {
                            sb.append(stringTokenizer.nextToken());
                            for (int i3 = 2; i3 > 0 && stringTokenizer.hasMoreElements(); i3--) {
                                sb.append(".");
                                sb.append(stringTokenizer.nextToken());
                            }
                            packageName = sb.toString();
                        }
                        if (str2 != null) {
                        }
                    }
                    str2 = null;
                    str = str2;
                } else {
                    str = null;
                }
                boolean z2 = nc0Var.QVd7WzeM;
                vyN3r6 vyn3r62 = gh0.ul9uLJUM().AAWjF6fH;
                int i4 = nc0Var.HFMOOd6dn;
                vyn3r62.getClass();
                return new sw1(8, -1L, bundle, -1, unmodifiableList, Ads_z, Math.max(i4, -1), false, str4, null, null, str3, nc0Var.ul9uLJUM, nc0Var.ADIKda, Collections.unmodifiableList(new ArrayList(nc0Var.AAWjF6fH)), nc0Var.UgSSdblux, str, z2, null, -1, (String) Collections.max(Arrays.asList(null, ""), fLotV250.nccOKIk2y), new ArrayList(nc0Var.whjgU), nc0Var.ETXmI, null, v9PYFr2V.YjE2wtb2(1), nc0Var.yzolvGg, 0L, -1);
            }
        }
        i = 0;
        Ads_z = true;
        Bundle bundle2 = nc0Var.ul9uLJUM.getBundle(AdMobAdapter.class.getName());
        String str42 = nc0Var.l844Z;
        applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
        }
        boolean z22 = nc0Var.QVd7WzeM;
        vyN3r6 vyn3r622 = gh0.ul9uLJUM().AAWjF6fH;
        int i42 = nc0Var.HFMOOd6dn;
        vyn3r622.getClass();
        return new sw1(8, -1L, bundle2, -1, unmodifiableList, Ads_z, Math.max(i42, -1), false, str42, null, null, str3, nc0Var.ul9uLJUM, nc0Var.ADIKda, Collections.unmodifiableList(new ArrayList(nc0Var.AAWjF6fH)), nc0Var.UgSSdblux, str, z22, null, -1, (String) Collections.max(Arrays.asList(null, ""), fLotV250.nccOKIk2y), new ArrayList(nc0Var.whjgU), nc0Var.ETXmI, null, v9PYFr2V.YjE2wtb2(1), nc0Var.yzolvGg, 0L, -1);
    }

    public static final FloatBuffer l844Z(List list) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(list.size() * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            asFloatBuffer.put(((Number) it.next()).floatValue());
        }
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static BeBZNROm pCMOplmOO(PiPCnBQ piPCnBQ) {
        piPCnBQ.getClass();
        int i = Jsyhkgc.f6rOkeW[piPCnBQ.ordinal()];
        if (i == 1) {
            return BeBZNROm.rGxYDgGQl;
        }
        if (i == 2) {
            return BeBZNROm.O6GpiiET;
        }
        if (i != 3) {
            return null;
        }
        return BeBZNROm.v1apS;
    }

    public static boolean wZgCypW(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7, float f8, float Ads_f9) {
        float f10 = f4 - f;
        float f11 = f5 - f2;
        float f12 = f6 - f3;
        float f13 = UI_f7 - f;
        float f14 = f8 - f2;
        float f15 = Ads_f9 - f3;
        float f16 = (f11 * f15) - (f12 * f14);
        float f17 = (f12 * f13) - (f15 * f10);
        float f18 = (f10 * f14) - (f11 * f13);
        float sqrt = (float) Math.sqrt((f18 * f18) + (f17 * f17) + (f16 * f16));
        return Math.abs(sqrt) <= Float.MAX_VALUE && sqrt > 1.0E-9f;
    }

    public static BeBZNROm yzolvGg(PiPCnBQ piPCnBQ) {
        Object obj;
        piPCnBQ.getClass();
        OymPr oymPr = BeBZNROm.kYyJL6z;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (true) {
            if (!bkdhlj.hasNext()) {
                obj = null;
                break;
            }
            obj = bkdhlj.next();
            if (((BeBZNROm) obj).QVd7WzeM.contains(piPCnBQ)) {
                break;
            }
        }
        return (BeBZNROm) obj;
    }

    @Override // defpackage.satMbpofb
    public void QVd7WzeM(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, int[] iArr2) {
        EffectDef_kpF3wsvz.QsFrG(i, iArr, iArr2, false);
    }

    @Override // defpackage.pTHZBN5D
    public void UgSSdblux(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, bf7HG bf7hg, int[] iArr2) {
        if (bf7hg == bf7HG.ADIKda) {
            EffectDef_kpF3wsvz.QsFrG(i, iArr, iArr2, false);
        } else {
            EffectDef_kpF3wsvz.QsFrG(i, iArr, iArr2, true);
        }
    }

    public boolean equals(Object obj) {
        switch (this.ADIKda) {
            case 26:
                return obj == this || obj == null;
            default:
                return super.equals(obj);
        }
    }

    @Override // defpackage.pTHZBN5D, defpackage.satMbpofb
    public float ezDzCv6() {
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.ZjqFA47PD
    public byte[] f6rOkeW(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public int hashCode() {
        switch (this.ADIKda) {
            case 26:
                return 0;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 11:
                return "Arrangement#Center";
            case 26:
                return "null";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.pb3dsSK
    public long ul9uLJUM(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
            int i = DYAS1.f6rOkeW;
            return floatToRawIntBits;
        }
        float l844Z = EffectDef_uz.l844Z(j, j2);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(l844Z) << 32) | (Float.floatToRawIntBits(l844Z) & 4294967295L);
        int i2 = DYAS1.f6rOkeW;
        return floatToRawIntBits2;
    }

    @Override // defpackage.i21ic6U
    public y8Gazsl whjgU(QU1NFV qu1nfv, JSONObject jSONObject) {
        return ADIKda(qu1nfv);
    }

    public /* synthetic */ as1(int i) {
        this.ADIKda = i;
    }
}
