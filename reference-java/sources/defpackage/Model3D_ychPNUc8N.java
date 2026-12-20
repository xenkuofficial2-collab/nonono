package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_ychPNUc8N {
    public static final LinkedHashSet f6rOkeW = new LinkedHashSet();

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (r13 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        r11 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d7, code lost:
    
        if (r13 != 5) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eC5MrvfRh f6rOkeW(wrznDVW wrzndvw, hykPaUvU hykpauvu, long j, IOFdep iOFdep, List list) {
        int i;
        int i2;
        float f;
        String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
        String str = wrzndvw.f6rOkeW;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        bDB2c bdb2c = bR5hKZl9 instanceof bDB2c ? (bDB2c) bR5hKZl9 : null;
        if (bdb2c == null || (i = bdb2c.ezDzCv6) <= 0 || (i2 = bdb2c.ul9uLJUM) <= 0) {
            return null;
        }
        float f2 = i;
        float f3 = i2;
        vIMA6 vima6 = new vIMA6(list, f2, f3, JVpAf.AAWjF6fH, EffectDef_p54LN8d.j8bBm6Bc(Math.min(f2, f3) * 0.04f, 8.0f, 4000.0f), TimelineKeyframeEngine.ezDzCv6, "round", wrzndvw.whjgU, FrFCZD.DVehOvVpO(256, str), j, false, false, whjgU(iOFdep), 30720);
        Da39ps ezDzCv6 = PiPCnBQ.ezDzCv6();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ezDzCv6, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : ezDzCv6) {
            PiPCnBQ piPCnBQ = (PiPCnBQ) obj;
            Float HFMOOd6dn = hykpauvu.HFMOOd6dn(str, piPCnBQ);
            if (HFMOOd6dn != null) {
                f = HFMOOd6dn.floatValue();
            } else if (piPCnBQ == PiPCnBQ.SCALE_Y) {
                Float HFMOOd6dn2 = hykpauvu.HFMOOd6dn(str, PiPCnBQ.SCALE_X);
                if (HFMOOd6dn2 != null) {
                    f = HFMOOd6dn2.floatValue();
                } else {
                    int i3 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                    if (i3 != 1 && i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                            }
                            f = 0.5f;
                        }
                        f = 1.0f;
                    }
                    f = 100.0f;
                }
            } else {
                int i4 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                if (i4 != 1 && i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                        }
                        f = 0.5f;
                    }
                    f = 1.0f;
                }
                f = 100.0f;
            }
            linkedHashMap.put(obj, Float.valueOf(f));
        }
        String AAWjF6fH = v9PYFr2V.AAWjF6fH(wrzndvw.whjgU, " 3D");
        rMiNPd rminpd = rMiNPd.MODEL3D;
        String UhKhm3qDn2 = EffectDef_yk.UhKhm3qDn();
        tvAmOQAiJ tvamoqaij = iOFdep.f6rOkeW;
        PoseTrack_gUo9vfan VqSO4Lt = Timeline_an1.VqSO4Lt(vima6, iOFdep.ezDzCv6, UhKhm3qDn2);
        int ABtCvv2 = P70L5.ABtCvv(4);
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2);
        for (int i5 = 0; i5 < 4; i5++) {
            linkedHashMap2.put(x81uH1X.AAWjF6fH("baseColorFactor.", "rgba".charAt(i5)), Float.valueOf(1.0f));
        }
        List<kwxop> list2 = VqSO4Lt.ADIKda;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        for (kwxop kwxopVar : list2) {
            if (!EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, "side")) {
                kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.QsFrG(kwxopVar.ul9uLJUM, linkedHashMap2), P70L5.rinpGNjq6(kwxopVar.l844Z, new DataModel_yluye("baseColorTexture", tvamoqaij)), null, false, Token.ASSIGN_DIV);
            }
            arrayList.add(kwxopVar);
        }
        return new eC5MrvfRh(str, wrznDVW.whjgU(wrzndvw, UhKhm3qDn, AAWjF6fH, rminpd, new uPkbNEF(PoseTrack_gUo9vfan.f6rOkeW(VqSO4Lt, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList, P70L5.rinpGNjq6(VqSO4Lt.AAWjF6fH, new DataModel_yluye("shape-photo", tvamoqaij.f6rOkeW)), null, null, null, null, null, null, null, null, null, null, null, null, 134216959)), null, null, 0L, 0L, null, null, true, false, false, iSrlW8ZYG.ADIKda, null, null, null, null, false, null, 2078672), linkedHashMap);
    }

    public static qkDvyY whjgU(IOFdep iOFdep) {
        return new qkDvyY(iOFdep.f6rOkeW.f6rOkeW, iOFdep.whjgU.whjgU() ? "outline" : "card", 0.5f, 20.0f, 2.0f, false);
    }
}
