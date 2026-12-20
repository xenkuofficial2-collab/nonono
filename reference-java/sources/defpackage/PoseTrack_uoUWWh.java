package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.Ads_io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_uoUWWh {
    public static PKZt48 f6rOkeW;
    public static PKZt48 whjgU;

    public static f7o8vsdkC AAWjF6fH(float f, float f2, ixiNe ixine) {
        double degrees;
        float hRCPsn = Graphics_yhKfRoIU.hRCPsn(f);
        float f3 = ixine.f6rOkeW;
        float f4 = ixine.whjgU;
        float f5 = hRCPsn - ixine.ezDzCv6;
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f);
        p8Co9j l844Z = new p8Co9j(OOSfM96gc[0], OOSfM96gc[1], OOSfM96gc[2]).l844Z();
        float f6 = l844Z.whjgU;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((float) Math.toDegrees(Math.asin(EffectDef_p54LN8d.j8bBm6Bc(f6, -1.0f, 1.0f))), -89.0f, 89.0f);
        float UI_f7 = l844Z.f6rOkeW;
        float f8 = l844Z.ezDzCv6;
        if (((float) Math.sqrt((f8 * f8) + (UI_f7 * UI_f7))) > 1.0E-4f) {
            degrees = Math.toDegrees(Math.atan2(-UI_f7, -f8));
        } else {
            float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
            double d = f6 >= TimelineKeyframeEngine.ezDzCv6 ? 1.0d : -1.0d;
            degrees = Math.toDegrees(Math.atan2(OOSfM96gc2[0] * d, d * OOSfM96gc2[2]));
        }
        float Ads_f9 = (float) degrees;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f2, 0.05f * hRCPsn, hRCPsn * 20.0f);
        double radians = Math.toRadians(j8bBm6Bc);
        double radians2 = Math.toRadians(Ads_f9);
        return new f7o8vsdkC(f3 + (((float) (Math.sin(radians2) * (-Math.cos(radians)))) * j8bBm6Bc2), f4 + (((float) Math.sin(radians)) * j8bBm6Bc2), f5 + (((float) (Math.cos(radians2) * (-Math.cos(radians)))) * j8bBm6Bc2), Ads_f9, j8bBm6Bc, j8bBm6Bc2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    public static PoseTrack_I8Qnh9ik ADIKda(r6tv99dhV r6tv99dhv, wrznDVW wrzndvw, long j, Timeline_DK9QFO dk9qfo) {
        Map map;
        ?? r4;
        Djsh1Uwy djsh1Uwy;
        r6tv99dhv.getClass();
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        Map map2 = LQieKsISC.ADIKda;
        if (ib3ryy != null) {
            List list = Graphics_yhKfRoIU.rhcemTaC(r6tv99dhv, wrzndvw.f6rOkeW, ib3ryy, j, dk9qfo, null, null, null, null, 960).pCMOplmOO;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
                if (u6rhncywh.pCMOplmOO && ((djsh1Uwy = u6rhncywh.ezDzCv6) == Djsh1Uwy.MOVE || djsh1Uwy == Djsh1Uwy.STIFF)) {
                    arrayList.add(obj);
                }
            }
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj2;
                linkedHashMap.put(u6rhncywh2.f6rOkeW, new DataModel_yluye(Float.valueOf(u6rhncywh2.UgSSdblux), Float.valueOf(u6rhncywh2.HFMOOd6dn)));
            }
            map = linkedHashMap;
        } else {
            map = map2;
        }
        sV0X9q sv0x9q = wrzndvw.rj2oTU;
        if (sv0x9q != null) {
            int max = Math.max(0, (sv0x9q.ezDzCv6 + 1) * (sv0x9q.whjgU + 1) * 2);
            r4 = new ArrayList(max);
            int i2 = 0;
            while (i2 < max) {
                List list2 = sv0x9q.ADIKda;
                r4.add(Float.valueOf(((Number) ((i2 < 0 || i2 >= list2.size()) ? Float.valueOf(TimelineKeyframeEngine.ezDzCv6) : list2.get(i2))).floatValue()));
                i2++;
            }
        } else {
            r4 = iSrlW8ZYG.ADIKda;
        }
        List list3 = r4;
        float tGbU5au = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.POSITION_X, j, dk9qfo);
        float tGbU5au2 = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.POSITION_Y, j, dk9qfo);
        float tGbU5au3 = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.ROTATION, j, dk9qfo);
        float tGbU5au4 = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.SCALE_X, j, dk9qfo);
        float tGbU5au5 = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.SCALE_Y, j, dk9qfo);
        float tGbU5au6 = Timeline_t78RT.tGbU5au(r6tv99dhv, wrzndvw.f6rOkeW, PiPCnBQ.OPACITY, j, dk9qfo) * 100.0f;
        String str = wrzndvw.f6rOkeW;
        str.getClass();
        r6tv99dhV r6tv99dhv2 = r6tv99dhv;
        List<HyAptSK> QVd7WzeM = r6tv99dhv2.QVd7WzeM(str);
        if (!QVd7WzeM.isEmpty()) {
            map2 = new LinkedHashMap();
            for (HyAptSK hyAptSK : QVd7WzeM) {
                List list4 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
                if (whjgU2 != null && whjgU2.ul9uLJUM() && whjgU2.qLct9R1Ik != rNQUL1DZ.CONTROL) {
                    whjgU2.getClass();
                    for (uPO8W upo8w : whjgU2.ul9uLJUM) {
                        String str2 = hyAptSK.f6rOkeW;
                        String str3 = upo8w.f6rOkeW;
                        boolean Ads_z = upo8w.HFMOOd6dn != wecL2D87.SCALAR || upo8w.QVd7WzeM;
                        str2.getClass();
                        str3.getClass();
                        map2.put(Ads_z ? cJndfciT.VqSO4Lt(str2, "/", str3, "#") : v9PYFr2V.ETXmI(str2, "/", str3), Float.valueOf(Timeline_t78RT.rGxYDgGQl(r6tv99dhv2, str, hyAptSK.f6rOkeW, upo8w, j, dk9qfo)));
                        r6tv99dhv2 = r6tv99dhv;
                    }
                }
                r6tv99dhv2 = r6tv99dhv;
            }
        }
        return new PoseTrack_I8Qnh9ik(tGbU5au, tGbU5au2, tGbU5au3, tGbU5au4, tGbU5au5, tGbU5au6, map, list3, map2);
    }

    public static final Graphics_qSVVG ETXmI(PoseTrack_A9wpCYS a9wpCYS) {
        View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(view);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new Graphics_qSVVG(view);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (Graphics_qSVVG) NypfFTf;
    }

    public static final float HFMOOd6dn(long j, List list) {
        float f;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        float f3 = 0.0f;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            gjs4OwJ gjs4owj = (gjs4OwJ) obj;
            int i3 = (int) (j >> 32);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat(i3), gjs4owj.f6rOkeW, gjs4owj.ezDzCv6);
            int i4 = (int) (4294967295L & j);
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat(i4), gjs4owj.whjgU, gjs4owj.ul9uLJUM);
            float intBitsToFloat = ((Float.intBitsToFloat(i4) - j8bBm6Bc2) * (Float.intBitsToFloat(i4) - j8bBm6Bc2)) + ((Float.intBitsToFloat(i3) - j8bBm6Bc) * (Float.intBitsToFloat(i3) - j8bBm6Bc));
            if (intBitsToFloat < f2) {
                float f4 = i;
                if (gjs4owj.ezDzCv6 > gjs4owj.f6rOkeW) {
                    float intBitsToFloat2 = Float.intBitsToFloat(i3);
                    float f5 = gjs4owj.f6rOkeW;
                    f = EffectDef_p54LN8d.j8bBm6Bc((intBitsToFloat2 - f5) / (gjs4owj.ezDzCv6 - f5), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                } else {
                    f = 0.0f;
                }
                f3 = f4 + f;
                f2 = intBitsToFloat;
            }
            i = i2;
        }
        return f3;
    }

    public static final G47j96X K9OlLG(Rect rect) {
        return new G47j96X(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static String LjzdkTaiR(String str, Object... objArr) {
        int length;
        int indexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (indexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, indexOf);
            sb.append(u7AVZt5(objArr[i]));
            i2 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(u7AVZt5(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final Rect LyrUgTu(G47j96X g47j96X) {
        return new Rect((int) g47j96X.f6rOkeW, (int) g47j96X.whjgU, (int) g47j96X.ezDzCv6, (int) g47j96X.ul9uLJUM);
    }

    public static byte[] O6GpiiET(BigInteger bigInteger, int i) {
        if (bigInteger.signum() == -1) {
            Analytics_hLre3N.wZgCypW("integer must be nonnegative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i) {
            return byteArray;
        }
        int i2 = i + 1;
        if (length > i2) {
            Analytics_BvM6dqV.QVd7WzeM("integer too large");
            return null;
        }
        if (length != i2) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, 0, bArr, i - length, length);
            return bArr;
        }
        if (byteArray[0] == 0) {
            return Arrays.copyOfRange(byteArray, 1, length);
        }
        Analytics_BvM6dqV.QVd7WzeM("integer too large");
        return null;
    }

    public static final void QVd7WzeM(p2qBjXAnJ p2qbjxanj) {
        EffectDef_ts0.tGbU5au(p2qbjxanj).lfEweIeJ();
    }

    public static final GXIrryl0 UgSSdblux(long j, long j2, long j3, xIoW1C xiow1c, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        float floatValue = ((Number) bcoboemnl.getValue()).floatValue() * Math.min(Float.intBitsToFloat(i) / xiow1c.f6rOkeW, Float.intBitsToFloat(i2) / xiow1c.whjgU);
        float intBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), ((GXIrryl0) bcoboemnl2.getValue()).f6rOkeW), floatValue), ((yuVIJjIt) bcoboemnl3.getValue()).whjgU);
        if (vm8bbaTX == null) {
            return null;
        }
        long j4 = vm8bbaTX.f6rOkeW;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) * Float.intBitsToFloat((int) (j4 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L)) * Float.intBitsToFloat((int) (j4 & 4294967295L));
        return new GXIrryl0((Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L));
    }

    public static final G47j96X VqSO4Lt(RectF rectF) {
        return new G47j96X(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final GXIrryl0 ezDzCv6(long j, long j2, long j3, xIoW1C xiow1c, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        float floatValue = ((Number) bcoboemnl.getValue()).floatValue() * Math.min(Float.intBitsToFloat(i) / xiow1c.f6rOkeW, Float.intBitsToFloat(i2) / xiow1c.whjgU);
        yuVIJjIt yuvijjit = (yuVIJjIt) bcoboemnl2.getValue();
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), yuvijjit.f6rOkeW);
        if (vm8bbaTX == null) {
            return null;
        }
        long ADIKda = GXIrryl0.ADIKda(vm8bbaTX.f6rOkeW, floatValue);
        float intBitsToFloat3 = Float.intBitsToFloat(i) / 2.0f;
        float intBitsToFloat4 = Float.intBitsToFloat(i2) / 2.0f;
        return new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(ADIKda, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L)), ((GXIrryl0) bcoboemnl3.getValue()).f6rOkeW));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final JsI7OgD jsI7OgD, final yNf4kkN ynf4kkn, final yuVIJjIt yuvijjit, final long j, final xIoW1C xiow1c, final float f, final long j2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        final xxxBs8 xxxbs82;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        Object qTFpCLH;
        Object obj;
        int[] VlVBNV4cW;
        String str;
        int i2;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        int i5;
        int i6;
        QM13DLl5f qM13DLl5f;
        kYvkGUN kyvkgun;
        String str2;
        int ul9uLJUM;
        int i7;
        Object obj2;
        int Ads_i8;
        bcOBOeMNL bcoboemnl;
        Object kekcpb;
        int UI_i9;
        int i10;
        int i11;
        Object obj3;
        int i12;
        List list;
        boolean Ads_z;
        xxxBs8 xxxbs83;
        jsI7OgD.getClass();
        Object obj4 = jsI7OgD.f6rOkeW;
        YUcJTl yUcJTl = jsI7OgD.ezDzCv6;
        ynf4kkn.getClass();
        String str3 = ynf4kkn.f6rOkeW;
        yuvijjit.getClass();
        a9wpCYS.tGbU5au(339672892);
        int i13 = i | (a9wpCYS.HFMOOd6dn(jsI7OgD) ? 4 : 2) | (a9wpCYS.ADIKda(ynf4kkn) ? 32 : 16) | (a9wpCYS.ADIKda(yuvijjit) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 16384 : 8192) | (a9wpCYS.ul9uLJUM(f) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288) | 12582912;
        if (a9wpCYS.EdgpIq(i13 & 1, (4793491 & i13) != 4793490)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(context);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj5 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj5) {
                context.getClass();
                NypfFTf = new VflyhM(EffectDef_uz.LyrUgTu(context), EffectDef_lr.HFMOOd6dn, bf7HG.ADIKda);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            VflyhM vflyhM = (VflyhM) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, iSrlW8ZYG.ADIKda, null, null, null, null, null, null, null, 2088959));
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj5) {
                try {
                    qTFpCLH = Graphics_yhKfRoIU.rinpGNjq6(vflyhM, ynf4kkn, Timeline_an1.ezDzCv6(ynf4kkn.ezDzCv6), true, null, 16);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                NypfFTf2 = (QM13DLl5f) qTFpCLH;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            QM13DLl5f qM13DLl5f2 = (QM13DLl5f) NypfFTf2;
            final Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (qM13DLl5f2 == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    return;
                }
                final int i14 = 0;
                hZG6iE9 = new HZG6iE9(jsI7OgD, ynf4kkn, yuvijjit, j, xiow1c, f, j2, ag92vGOx1, i, i14) { // from class: z7RNMlT4
                    public final /* synthetic */ JsI7OgD AAWjF6fH;
                    public final /* synthetic */ int ADIKda;
                    public final /* synthetic */ yuVIJjIt ETXmI;
                    public final /* synthetic */ long K9OlLG;
                    public final /* synthetic */ xIoW1C LyrUgTu;
                    public final /* synthetic */ yNf4kkN QVd7WzeM;
                    public final /* synthetic */ xxxBs8 VqSO4Lt;
                    public final /* synthetic */ float wZgCypW;
                    public final /* synthetic */ long yzolvGg;

                    {
                        this.ADIKda = i14;
                    }

                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj6, Object obj7) {
                        int i15 = this.ADIKda;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (i15) {
                            case 0:
                                ((Integer) obj7).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb2);
                                break;
                            case 1:
                                ((Integer) obj7).getClass();
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb22);
                                break;
                            default:
                                ((Integer) obj7).getClass();
                                int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb23);
                                break;
                        }
                        return rHta768t;
                    }
                };
            } else {
                long j3 = qM13DLl5f2.ezDzCv6;
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(qM13DLl5f2);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf3 == obj5) {
                    int i15 = qM13DLl5f2.whjgU.UgSSdblux;
                    if (i15 <= 1) {
                        str = str3;
                        obj = null;
                        VlVBNV4cW = null;
                    } else {
                        String str4 = qM13DLl5f2.f6rOkeW.f6rOkeW.AAWjF6fH;
                        int i16 = 1;
                        ArrayList arrayList = null;
                        while (i16 < i15) {
                            int HFMOOd6dn4 = qM13DLl5f2.HFMOOd6dn(i16);
                            if (HFMOOd6dn4 <= 0 || HFMOOd6dn4 > str4.length()) {
                                i2 = i15;
                            } else {
                                i2 = i15;
                                if (str4.charAt(HFMOOd6dn4 - 1) != '\n') {
                                    ArrayList arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                                    arrayList2.add(Integer.valueOf(HFMOOd6dn4));
                                    arrayList = arrayList2;
                                }
                            }
                            i16++;
                            i15 = i2;
                        }
                        obj = null;
                        VlVBNV4cW = arrayList != null ? BVWVeKmIb.VlVBNV4cW(arrayList) : null;
                        str = str3;
                    }
                    NypfFTf3 = new bVWC7MU(str, VlVBNV4cW);
                    a9wpCYS.IlzY9q(NypfFTf3);
                } else {
                    str = str3;
                    obj = null;
                }
                bVWC7MU bvwc7mu = (bVWC7MU) NypfFTf3;
                boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(qM13DLl5f2) | a9wpCYS.l844Z(yUcJTl.ordinal());
                int i17 = i13 & 7168;
                boolean z2 = HFMOOd6dn5 | (i17 == 2048);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (z2 || NypfFTf4 == obj5) {
                    int ezDzCv6 = o6XZn.ezDzCv6(bvwc7mu, yUcJTl);
                    kYvkGUN kyvkgun2 = bvwc7mu.whjgU;
                    gjs4OwJ[] gjs4owjArr = new gjs4OwJ[ezDzCv6];
                    FvyDl fvyDl = ynf4kkn.HFMOOd6dn;
                    lxsqNz lxsqnz = ynf4kkn.O6GpiiET;
                    i3 = i13;
                    i4 = i17;
                    float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    float f5 = (int) (j3 >> 32);
                    fvyDl.getClass();
                    switch (mVQWyj.f6rOkeW[fvyDl.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            f2 = TimelineKeyframeEngine.ezDzCv6;
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                            float f6 = (int) (j3 & 4294967295L);
                            if (lxsqnz != null && ynf4kkn.K9OlLG == null) {
                                i7 = z8uvgnw0.f6rOkeW[lxsqnz.whjgU.ordinal()];
                                if (i7 != 1) {
                                    f4 = TimelineKeyframeEngine.ezDzCv6;
                                } else if (i7 != 2) {
                                    if (i7 != 3) {
                                        Analytics_hLre3N.ADIKda();
                                        break;
                                    } else {
                                        f4 = intBitsToFloat2 - f6;
                                    }
                                }
                                float UI_f7 = f4;
                                i5 = 0;
                                int i18 = 0;
                                while (i5 < str.length()) {
                                    char charAt = str.charAt(i5);
                                    int i19 = i18 + 1;
                                    if (kyvkgun2.ul9uLJUM(i18)) {
                                        str2 = str;
                                        if (charAt != '\n' && charAt != '\r' && (ul9uLJUM = o6XZn.ul9uLJUM(bvwc7mu, yUcJTl, i18)) >= 0 && ul9uLJUM < ezDzCv6) {
                                            try {
                                                G47j96X f6rOkeW2 = wycap.f6rOkeW(qM13DLl5f2, i18, ((int[]) kyvkgun2.ETXmI)[i18]);
                                                float f8 = f6rOkeW2.ul9uLJUM;
                                                qM13DLl5f = qM13DLl5f2;
                                                float Ads_f9 = f6rOkeW2.ezDzCv6;
                                                float f10 = f6rOkeW2.whjgU;
                                                float f11 = f6rOkeW2.f6rOkeW;
                                                gjs4OwJ gjs4owj = gjs4owjArr[ul9uLJUM];
                                                if (gjs4owj == null) {
                                                    kyvkgun = kyvkgun2;
                                                    gjs4owjArr[ul9uLJUM] = new gjs4OwJ(f2 + f11, UI_f7 + f10, f2 + Ads_f9, UI_f7 + f8);
                                                } else {
                                                    kyvkgun = kyvkgun2;
                                                    gjs4owj.f6rOkeW = Math.min(gjs4owj.f6rOkeW, f2 + f11);
                                                    gjs4owj.whjgU = Math.min(gjs4owj.whjgU, UI_f7 + f10);
                                                    gjs4owj.ezDzCv6 = Math.max(gjs4owj.ezDzCv6, f2 + Ads_f9);
                                                    gjs4owj.ul9uLJUM = Math.max(gjs4owj.ul9uLJUM, UI_f7 + f8);
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                        qM13DLl5f = qM13DLl5f2;
                                        kyvkgun = kyvkgun2;
                                    } else {
                                        qM13DLl5f = qM13DLl5f2;
                                        kyvkgun = kyvkgun2;
                                        str2 = str;
                                    }
                                    i5++;
                                    i18 = i19;
                                    qM13DLl5f2 = qM13DLl5f;
                                    kyvkgun2 = kyvkgun;
                                    str = str2;
                                }
                                ArrayList arrayList3 = new ArrayList(ezDzCv6);
                                for (i6 = 0; i6 < ezDzCv6; i6++) {
                                    gjs4OwJ gjs4owj2 = gjs4owjArr[i6];
                                    if (gjs4owj2 == null) {
                                        gjs4owj2 = new gjs4OwJ(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    }
                                    arrayList3.add(gjs4owj2);
                                }
                                a9wpCYS.IlzY9q(arrayList3);
                                obj2 = arrayList3;
                                break;
                            }
                            f4 = (intBitsToFloat2 - f6) / 2.0f;
                            float f72 = f4;
                            i5 = 0;
                            int i182 = 0;
                            while (i5 < str.length()) {
                            }
                            ArrayList arrayList32 = new ArrayList(ezDzCv6);
                            while (i6 < ezDzCv6) {
                            }
                            a9wpCYS.IlzY9q(arrayList32);
                            obj2 = arrayList32;
                            break;
                        case 4:
                        case 5:
                            f3 = intBitsToFloat - f5;
                            f2 = f3;
                            float intBitsToFloat22 = Float.intBitsToFloat((int) (j & 4294967295L));
                            float f62 = (int) (j3 & 4294967295L);
                            if (lxsqnz != null) {
                                i7 = z8uvgnw0.f6rOkeW[lxsqnz.whjgU.ordinal()];
                                if (i7 != 1) {
                                }
                                float f722 = f4;
                                i5 = 0;
                                int i1822 = 0;
                                while (i5 < str.length()) {
                                }
                                ArrayList arrayList322 = new ArrayList(ezDzCv6);
                                while (i6 < ezDzCv6) {
                                }
                                a9wpCYS.IlzY9q(arrayList322);
                                obj2 = arrayList322;
                                break;
                            }
                            f4 = (intBitsToFloat22 - f62) / 2.0f;
                            float f7222 = f4;
                            i5 = 0;
                            int i18222 = 0;
                            while (i5 < str.length()) {
                            }
                            ArrayList arrayList3222 = new ArrayList(ezDzCv6);
                            while (i6 < ezDzCv6) {
                            }
                            a9wpCYS.IlzY9q(arrayList3222);
                            obj2 = arrayList3222;
                            break;
                        case 6:
                            f3 = (intBitsToFloat - f5) / 2.0f;
                            f2 = f3;
                            float intBitsToFloat222 = Float.intBitsToFloat((int) (j & 4294967295L));
                            float f622 = (int) (j3 & 4294967295L);
                            if (lxsqnz != null) {
                            }
                            f4 = (intBitsToFloat222 - f622) / 2.0f;
                            float f72222 = f4;
                            i5 = 0;
                            int i182222 = 0;
                            while (i5 < str.length()) {
                            }
                            ArrayList arrayList32222 = new ArrayList(ezDzCv6);
                            while (i6 < ezDzCv6) {
                            }
                            a9wpCYS.IlzY9q(arrayList32222);
                            obj2 = arrayList32222;
                            break;
                        default:
                            Analytics_hLre3N.ADIKda();
                            break;
                    }
                    return;
                }
                i3 = i13;
                i4 = i17;
                obj2 = NypfFTf4;
                List list2 = (List) obj2;
                int size = list2.size();
                if (size == 0 || Float.intBitsToFloat((int) (j >> 32)) <= TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (j & 4294967295L)) <= TimelineKeyframeEngine.ezDzCv6) {
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        return;
                    }
                    final int i20 = 1;
                    hZG6iE9 = new HZG6iE9(jsI7OgD, ynf4kkn, yuvijjit, j, xiow1c, f, j2, ag92vGOx1, i, i20) { // from class: z7RNMlT4
                        public final /* synthetic */ JsI7OgD AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ yuVIJjIt ETXmI;
                        public final /* synthetic */ long K9OlLG;
                        public final /* synthetic */ xIoW1C LyrUgTu;
                        public final /* synthetic */ yNf4kkN QVd7WzeM;
                        public final /* synthetic */ xxxBs8 VqSO4Lt;
                        public final /* synthetic */ float wZgCypW;
                        public final /* synthetic */ long yzolvGg;

                        {
                            this.ADIKda = i20;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj6, Object obj7) {
                            int i152 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i152) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb2);
                                    break;
                                case 1:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb22);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj6, YjE2wtb23);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                } else {
                    int DataModel_i21 = i3 & 14;
                    bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(jsI7OgD, a9wpCYS);
                    final bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(yuvijjit, a9wpCYS);
                    final bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS);
                    final bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j2), a9wpCYS);
                    bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(list2, a9wpCYS);
                    float UgSSdblux = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
                    boolean HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(obj4);
                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn6 || NypfFTf5 == obj5) {
                        NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(obj);
                        a9wpCYS.IlzY9q(NypfFTf5);
                    }
                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf5;
                    FillElement fillElement = K1RHrz.ezDzCv6;
                    boolean z3 = DataModel_i21 == 4;
                    Object NypfFTf6 = a9wpCYS.NypfFTf();
                    if (z3 || NypfFTf6 == obj5) {
                        Ads_i8 = DataModel_i21;
                        NypfFTf6 = new SCODRa(10, jsI7OgD);
                        a9wpCYS.IlzY9q(NypfFTf6);
                    } else {
                        Ads_i8 = DataModel_i21;
                    }
                    xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(fillElement, false, (dLG4I) NypfFTf6);
                    int i22 = i3 & 57344;
                    int i23 = i4;
                    boolean HFMOOd6dn7 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | (i22 == 16384) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | (i23 == 2048) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.l844Z(size) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.ul9uLJUM(UgSSdblux);
                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn7 || NypfFTf7 == obj5) {
                        bcoboemnl = bcoboemnl2;
                        UI_i9 = Ads_i8;
                        a9wpCYS2 = a9wpCYS;
                        i10 = size;
                        i11 = i23;
                        obj3 = obj5;
                        i12 = i22;
                        list = list2;
                        Ads_z = true;
                        xxxbs83 = f6rOkeW3;
                        kekcpb = new PoseTrack_keKcpB(i10, UgSSdblux, nxY6Wnl, nxY6Wnl5, xiow1c, j, nxY6Wnl3, nxY6Wnl2, nxY6Wnl4, bcoboemnl);
                        nxY6Wnl3 = nxY6Wnl3;
                        nxY6Wnl2 = nxY6Wnl2;
                        nxY6Wnl4 = nxY6Wnl4;
                        a9wpCYS2.IlzY9q(kekcpb);
                    } else {
                        UI_i9 = Ads_i8;
                        bcoboemnl = bcoboemnl2;
                        i11 = i23;
                        obj3 = obj5;
                        i12 = i22;
                        kekcpb = NypfFTf7;
                        list = list2;
                        Ads_z = true;
                        a9wpCYS2 = a9wpCYS;
                        xxxbs83 = f6rOkeW3;
                        i10 = size;
                    }
                    xxxBs8 f6rOkeW4 = PoseTrack_xSvDYbMr.f6rOkeW(xxxbs83, obj4, (PointerInputEventHandler) kekcpb);
                    boolean ADIKda = a9wpCYS2.ADIKda(list) | (i12 == 16384 ? Ads_z : false) | a9wpCYS2.HFMOOd6dn(nxY6Wnl3) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | (i11 == 2048 ? Ads_z : false) | a9wpCYS2.HFMOOd6dn(nxY6Wnl4) | a9wpCYS2.HFMOOd6dn(bcoboemnl) | (UI_i9 != 4 ? false : Ads_z) | a9wpCYS2.l844Z(i10);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf8 == obj3) {
                        final int i24 = i10;
                        final bcOBOeMNL bcoboemnl3 = bcoboemnl;
                        final List list3 = list;
                        Object obj6 = new dLG4I() { // from class: RXJrHbAi
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj7) {
                                GH189hEdB gH189hEdB = (GH189hEdB) obj7;
                                gH189hEdB.getClass();
                                long l844Z = gH189hEdB.l844Z();
                                JsI7OgD jsI7OgD2 = JsI7OgD.this;
                                float ETXmI = jsI7OgD2.l844Z.ETXmI(jsI7OgD2.pCMOplmOO);
                                float f12 = jsI7OgD2.HFMOOd6dn;
                                float f13 = ETXmI + f12;
                                shc8cS shc8cs = jsI7OgD2.ul9uLJUM;
                                shc8cS shc8cs2 = shc8cS.PERCENTAGE;
                                int i25 = i24;
                                if (shc8cs == shc8cs2) {
                                    f13 = (f13 / 100.0f) * i25;
                                }
                                float f14 = f13;
                                List list4 = list3;
                                xIoW1C xiow1c2 = xiow1c;
                                long j4 = j;
                                bcOBOeMNL bcoboemnl4 = nxY6Wnl3;
                                bcOBOeMNL bcoboemnl5 = nxY6Wnl2;
                                bcOBOeMNL bcoboemnl6 = nxY6Wnl4;
                                bcOBOeMNL bcoboemnl7 = bcoboemnl3;
                                PoseTrack_uoUWWh.whjgU(list4, l844Z, gH189hEdB, xiow1c2, j4, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl7, f14, true);
                                float ETXmI2 = jsI7OgD2.UgSSdblux.ETXmI(r14) + f12;
                                if (shc8cs == shc8cs2) {
                                    ETXmI2 = (ETXmI2 / 100.0f) * i25;
                                }
                                PoseTrack_uoUWWh.whjgU(list4, l844Z, gH189hEdB, xiow1c2, j4, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl7, ETXmI2, false);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS2.IlzY9q(obj6);
                        NypfFTf8 = obj6;
                    }
                    EffectDef_wUzRf.f6rOkeW(f6rOkeW4, (dLG4I) NypfFTf8, a9wpCYS2, 0);
                    xxxbs82 = ag92vGOx1;
                }
            }
            v1apS.ul9uLJUM = hZG6iE9;
        }
        a9wpCYS2 = a9wpCYS;
        a9wpCYS2.VIhQS3();
        xxxbs82 = xxxbs8;
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i25 = 2;
            hZG6iE9 = new HZG6iE9(jsI7OgD, ynf4kkn, yuvijjit, j, xiow1c, f, j2, xxxbs82, i, i25) { // from class: z7RNMlT4
                public final /* synthetic */ JsI7OgD AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ yuVIJjIt ETXmI;
                public final /* synthetic */ long K9OlLG;
                public final /* synthetic */ xIoW1C LyrUgTu;
                public final /* synthetic */ yNf4kkN QVd7WzeM;
                public final /* synthetic */ xxxBs8 VqSO4Lt;
                public final /* synthetic */ float wZgCypW;
                public final /* synthetic */ long yzolvGg;

                {
                    this.ADIKda = i25;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj62, Object obj7) {
                    int i152 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i152) {
                        case 0:
                            ((Integer) obj7).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj62, YjE2wtb2);
                            break;
                        case 1:
                            ((Integer) obj7).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj62, YjE2wtb22);
                            break;
                        default:
                            ((Integer) obj7).getClass();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            PoseTrack_uoUWWh.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj62, YjE2wtb23);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static Pair kYyJL6z(RandomAccessFile randomAccessFile, int i) {
        int i2;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(((int) Math.min(i, (-22) + length)) + 22);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long capacity = length - allocate.capacity();
        randomAccessFile.seek(capacity);
        randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
        nccOKIk2y(allocate);
        int capacity2 = allocate.capacity();
        if (capacity2 >= 22) {
            int i3 = capacity2 - 22;
            int min = Math.min(i3, 65535);
            for (int i4 = 0; i4 < min; i4++) {
                i2 = i3 - i4;
                if (allocate.getInt(i2) == 101010256 && ((char) allocate.getShort(i2 + 20)) == i4) {
                    break;
                }
            }
        }
        i2 = -1;
        if (i2 == -1) {
            return null;
        }
        allocate.position(i2);
        ByteBuffer slice = allocate.slice();
        slice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(slice, Long.valueOf(capacity + i2));
    }

    public static void l844Z(int i, String str) {
        if (i >= 0) {
            return;
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.K9OlLG(str, " cannot be negative but was: ", i));
    }

    public static void nccOKIk2y(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        Analytics_hLre3N.wZgCypW("ByteBuffer byte order must be little endian");
    }

    public static final DataModel_yluye pCMOplmOO(float f, List list) {
        if (list.isEmpty()) {
            return null;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(f), 0, list.size() - 1);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f - Nz1TwXGk, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        gjs4OwJ gjs4owj = (gjs4OwJ) list.get(Nz1TwXGk);
        float f2 = gjs4owj.f6rOkeW;
        float whjgU2 = v9PYFr2V.whjgU(gjs4owj.ezDzCv6, f2, j8bBm6Bc, f2);
        float f3 = gjs4owj.whjgU;
        GXIrryl0 gXIrryl0 = new GXIrryl0((Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        float f4 = gjs4owj.ul9uLJUM;
        return new DataModel_yluye(gXIrryl0, new GXIrryl0((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(whjgU2) << 32)));
    }

    public static String qLct9R1Ik(String str, Object... objArr) {
        int length;
        int indexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (indexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, indexOf);
            sb.append(rGxYDgGQl(objArr[i]));
            i2 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(rGxYDgGQl(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String rGxYDgGQl(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String ETXmI = v9PYFr2V.ETXmI(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(ETXmI), (Throwable) e);
            return cJndfciT.qLct9R1Ik("<", ETXmI, " threw ", e.getClass().getName(), ">");
        }
    }

    public static byte[] rj2oTU(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        Analytics_hLre3N.wZgCypW("n must not be negative");
        return null;
    }

    public static String u7AVZt5(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String LyrUgTu = lwH0w.LyrUgTu(name, "@", hexString, new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(LyrUgTu), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(LyrUgTu.length() + 8 + name2.length() + 1);
            x81uH1X.O6GpiiET(sb, "<", LyrUgTu, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public static final long ul9uLJUM(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = FdqY23.ezDzCv6;
        return floatToRawIntBits;
    }

    public static Ads_KmKHK v1apS(Context context) {
        try {
            return Ads_KmKHK.ezDzCv6(context, Ads_KmKHK.whjgU);
        } catch (Exception e) {
            throw new e12(e);
        }
    }

    public static final RectF wZgCypW(G47j96X g47j96X) {
        return new RectF(g47j96X.f6rOkeW, g47j96X.whjgU, g47j96X.ezDzCv6, g47j96X.ul9uLJUM);
    }

    public static final void whjgU(List list, long j, GH189hEdB gH189hEdB, xIoW1C xiow1c, long j2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, float f, boolean Ads_z) {
        GXIrryl0 ezDzCv6;
        DataModel_yluye pCMOplmOO = pCMOplmOO(f, list);
        if (pCMOplmOO == null || (ezDzCv6 = ezDzCv6(j2, ((GXIrryl0) pCMOplmOO.ADIKda).f6rOkeW, j, xiow1c, bcoboemnl, bcoboemnl2, bcoboemnl3)) == null) {
            return;
        }
        long j3 = ezDzCv6.f6rOkeW;
        GXIrryl0 ezDzCv62 = ezDzCv6(j2, ((GXIrryl0) pCMOplmOO.AAWjF6fH).f6rOkeW, j, xiow1c, bcoboemnl, bcoboemnl2, bcoboemnl3);
        if (ezDzCv62 != null) {
            long j4 = ezDzCv62.f6rOkeW;
            long j5 = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.u7AVZt5;
            float JYycKj = gH189hEdB.JYycKj(EffectDef_kpF3wsvz.efpUr((Boolean) bcoboemnl4.getValue(), Boolean.valueOf(Ads_z)) ? 3.0f : 2.0f);
            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.ADIKda, j3, j4, gH189hEdB.JYycKj(2.0f) + JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            GH189hEdB.rGxYDgGQl(gH189hEdB, j5, j3, j4, JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j4, j3);
            float l844Z = GXIrryl0.l844Z(HFMOOd6dn);
            if (l844Z < 1.0f) {
                l844Z = 1.0f;
            }
            long ezDzCv63 = GXIrryl0.ezDzCv6(HFMOOd6dn, l844Z);
            int i = (int) (ezDzCv63 & 4294967295L);
            int i2 = (int) (ezDzCv63 >> 32);
            long ADIKda = GXIrryl0.ADIKda((Float.floatToRawIntBits(Float.intBitsToFloat(i2)) & 4294967295L) | (Float.floatToRawIntBits(-Float.intBitsToFloat(i)) << 32), Ads_z ? -1.0f : 1.0f);
            float JYycKj2 = gH189hEdB.JYycKj(9.0f);
            OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
            int i3 = (int) (j3 >> 32);
            int i4 = (int) (j3 & 4294967295L);
            f6rOkeW2.AAWjF6fH(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
            f6rOkeW2.ADIKda(v9PYFr2V.ezDzCv6(JYycKj2, Float.intBitsToFloat(i3), (int) (ADIKda >> 32)), (Float.intBitsToFloat((int) (ADIKda & 4294967295L)) * JYycKj2) + Float.intBitsToFloat(i4));
            f6rOkeW2.ADIKda(v9PYFr2V.ezDzCv6(JYycKj2, Float.intBitsToFloat(i3), i2), (Float.intBitsToFloat(i) * JYycKj2) + Float.intBitsToFloat(i4));
            f6rOkeW2.UgSSdblux();
            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j5, TimelineKeyframeEngine.ezDzCv6, null, 60);
        }
    }

    public static final Rect yzolvGg(ulLZ5hwB ullz5hwb) {
        return new Rect(ullz5hwb.f6rOkeW, ullz5hwb.whjgU, ullz5hwb.ezDzCv6, ullz5hwb.ul9uLJUM);
    }
}
