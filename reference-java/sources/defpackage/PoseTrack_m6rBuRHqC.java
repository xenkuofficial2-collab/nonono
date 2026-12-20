package defpackage;

import android.database.Cursor;
import android.media.AudioDescriptor;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Log;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_iPX7E8r;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_m6rBuRHqC {
    public static String AAWjF6fH(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String qLct9R1Ik;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                qLct9R1Ik = "null";
            } else {
                try {
                    qLct9R1Ik = obj.toString();
                } catch (Exception e) {
                    String ETXmI = v9PYFr2V.ETXmI(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(ETXmI), (Throwable) e);
                    qLct9R1Ik = cJndfciT.qLct9R1Ik("<", ETXmI, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = qLct9R1Ik;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (indexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(objArr[i]);
            i++;
            i3 = indexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final long ADIKda(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final float ETXmI(long j) {
        if (Float.intBitsToFloat((int) (j >> 32)) == TimelineKeyframeEngine.ezDzCv6 && Float.intBitsToFloat((int) (j & 4294967295L)) == TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (j & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final float HFMOOd6dn(ArrayList arrayList, float f, GLRender_OJUnVTXYQ oJUnVTXYQ) {
        p8Co9j HFMOOd6dn;
        ixiNe ixine = (ixiNe) oJUnVTXYQ.LyrUgTu;
        if (arrayList.isEmpty()) {
            HFMOOd6dn = null;
        } else {
            int size = arrayList.size();
            p8Co9j p8co9j = p8Co9j.ul9uLJUM;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p8co9j = p8co9j.UgSSdblux((p8Co9j) obj);
            }
            HFMOOd6dn = p8co9j.HFMOOd6dn(1.0f / arrayList.size());
        }
        if (HFMOOd6dn == null) {
            return (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
        }
        p8Co9j p8co9j2 = new p8Co9j(HFMOOd6dn.f6rOkeW - ixine.f6rOkeW, HFMOOd6dn.whjgU - ixine.whjgU, HFMOOd6dn.ezDzCv6 - (((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) - ixine.ezDzCv6));
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f);
        float f2 = OOSfM96gc[0];
        float f3 = (p8co9j2.ezDzCv6 * OOSfM96gc[2]) + (p8co9j2.whjgU * OOSfM96gc[1]) + (p8co9j2.f6rOkeW * f2);
        float hRCPsn = Graphics_yhKfRoIU.hRCPsn(f) * 0.1f;
        return f3 < hRCPsn ? hRCPsn : f3;
    }

    public static void IexGxNR() {
        Log.isLoggable("InstallReferrerClient", 5);
    }

    public static h41 JDp16(List list) {
        int standard;
        byte[] descriptor;
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            d41 d41Var = h41.AAWjF6fH;
            return l51.yzolvGg;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(yniGfN6.whjgU).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor UgSSdblux = drwz0HZ.UgSSdblux(it.next());
            standard = UgSSdblux.getStandard();
            if (standard == 1) {
                descriptor = UgSSdblux.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    cJndfciT.u7AVZt5("Invalid SAD length: ", length, new StringBuilder(String.valueOf(length).length() + 20));
                } else {
                    byte Ads_b = descriptor[0];
                    int i = (Ads_b & 7) + 1;
                    if (((Ads_b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(to0.l844Z(i)));
                    }
                }
            }
        }
        return h41.O6GpiiET(treeSet);
    }

    public static final long K9OlLG(X2nRp x2nRp) {
        long LyrUgTu = LyrUgTu(x2nRp, true);
        if (GXIrryl0.ul9uLJUM(LyrUgTu, 9205357640488583168L)) {
            return 0L;
        }
        return GXIrryl0.HFMOOd6dn(LyrUgTu, LyrUgTu(x2nRp, false));
    }

    public static final String LjzdkTaiR(float f, fGWhN fgwhn) {
        float LjzdkTaiR = f * PoseTrack_HQZUzW.LjzdkTaiR(r3);
        return PoseTrack_HQZUzW.rj2oTU(Math.abs(LjzdkTaiR) <= Float.MAX_VALUE ? ModelVideoImportPipeline.JYycKj(LjzdkTaiR) : 0, PoseTrack_HQZUzW.wG8XtF(fgwhn));
    }

    public static final long LyrUgTu(X2nRp x2nRp, boolean Ads_z) {
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        long j = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            NwW454 nwW454 = (NwW454) list.get(i2);
            if (nwW454.ul9uLJUM && nwW454.pCMOplmOO) {
                j = GXIrryl0.pCMOplmOO(j, Ads_z ? nwW454.ezDzCv6 : nwW454.HFMOOd6dn);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return GXIrryl0.ezDzCv6(j, i);
    }

    public static boolean Nz1TwXGk(String str) {
        return str == null || str.isEmpty();
    }

    public static final DataModel_yluye O6GpiiET(float f, float f2, fGWhN fgwhn, fGWhN fgwhn2, float f3, float f4, float f5) {
        float f6 = 2.0f * f5;
        float UI_f7 = f3 - f6;
        float f8 = TimelineKeyframeEngine.ezDzCv6;
        if (UI_f7 < TimelineKeyframeEngine.ezDzCv6) {
            UI_f7 = 0.0f;
        }
        float Ads_f9 = f4 - f6;
        if (Ads_f9 >= TimelineKeyframeEngine.ezDzCv6) {
            f8 = Ads_f9;
        }
        return new DataModel_yluye(Float.valueOf((rGxYDgGQl(f, fgwhn.ezDzCv6, fgwhn.ul9uLJUM) * UI_f7) + f5), Float.valueOf(((1.0f - rGxYDgGQl(f2, fgwhn2.ezDzCv6, fgwhn2.ul9uLJUM)) * f8) + f5));
    }

    public static final float QVd7WzeM(p8Co9j p8co9j, R2Q1MD r2q1md) {
        p8co9j.getClass();
        int ordinal = r2q1md.ordinal();
        if (ordinal == 0) {
            return p8co9j.f6rOkeW;
        }
        if (ordinal == 1) {
            return p8co9j.whjgU;
        }
        if (ordinal == 2) {
            return p8co9j.ezDzCv6;
        }
        Analytics_hLre3N.ADIKda();
        return TimelineKeyframeEngine.ezDzCv6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0a59  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0a8d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0bab  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0c45  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0c93  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0cc4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0cc9  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0c95  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0b4c A[LOOP:4: B:194:0x0b48->B:196:0x0b4c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0b8c A[LOOP:3: B:193:0x0b3e->B:200:0x0b8c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0b97 A[EDGE_INSN: B:201:0x0b97->B:202:0x0b97 BREAK  A[LOOP:3: B:193:0x0b3e->B:200:0x0b8c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0711  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(final aM3NVof am3nvof, final GLRender_OJUnVTXYQ oJUnVTXYQ, final xIoW1C xiow1c, final float f, final long j, final boolean Ads_z, final String str, final dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        ArrayList arrayList;
        clnTCv2M clntcv2m;
        float f2;
        ixiNe ixine;
        float f3;
        ArrayList arrayList2;
        b8EGQqp b8egqqp;
        f7o8vsdkC f7o8vsdkc;
        p8Co9j p8co9j;
        bcOBOeMNL bcoboemnl;
        ixiNe ixine2;
        float f4;
        float f5;
        f7o8vsdkC f7o8vsdkc2;
        Object obj;
        RIs4oPKOG rIs4oPKOG;
        ss1 ss1Var;
        ArrayList arrayList3;
        p8Co9j p8co9j2;
        ArrayList arrayList4;
        final float f6;
        float UI_f7;
        int i2;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS3;
        dkcVCxAD dkcvcxad;
        ss1 ss1Var2;
        ArrayList arrayList5;
        wrznDVW wrzndvw;
        float f8;
        ss1 ss1Var3;
        final float Ads_f9;
        final b8EGQqp b8egqqp2;
        Object obj2;
        Object NypfFTf;
        WqvhZ9 wqvhZ9;
        bcOBOeMNL nxY6Wnl;
        bcOBOeMNL nxY6Wnl2;
        boolean ADIKda;
        Object NypfFTf2;
        bcOBOeMNL nxY6Wnl3;
        boolean ul9uLJUM;
        Object NypfFTf3;
        bcOBOeMNL nxY6Wnl4;
        bcOBOeMNL nxY6Wnl5;
        bcOBOeMNL nxY6Wnl6;
        float min;
        boolean HFMOOd6dn;
        float f10;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        float f11;
        int i3;
        int i4;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        Object obj3;
        Object NypfFTf4;
        boolean HFMOOd6dn2;
        Object NypfFTf5;
        int hashCode;
        boolean ADIKda2;
        Object NypfFTf6;
        aM3NVof am3nvof2;
        float f12;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS4;
        xKk1A xkk1a;
        k2Ltq k2ltq;
        m9fuUr m9fuur;
        float f13;
        float f14;
        m9fuUr m9fuur2;
        wrznDVW wrzndvw2;
        KWun3 kWun3;
        G47j96X g47j96X;
        G47j96X g47j96X2;
        xSKqn xskqn;
        float f15;
        List list;
        wrznDVW wrzndvw3;
        List list2;
        long j2;
        List list3;
        uxoGxbTU uxogxbtu;
        List list4;
        List list5;
        List list6;
        List list7;
        List list8;
        ArrayList arrayList6;
        uxoGxbTU uxogxbtu2;
        float f16;
        wrznDVW wrzndvw4;
        p8Co9j p8co9j3;
        F0PKhkg f0PKhkg;
        List list9;
        p8Co9j p8co9j4;
        p8Co9j p8co9j5;
        Iterator it;
        float f17;
        ArrayList arrayList7;
        int i5;
        p8Co9j p8co9j6;
        xxxBs8 xxxbs82 = xxxbs8;
        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
        float f18 = am3nvof.l844Z;
        uxoGxbTU uxogxbtu3 = am3nvof.ezDzCv6;
        wrznDVW wrzndvw5 = (wrznDVW) oJUnVTXYQ.ADIKda;
        ixiNe ixine3 = (ixiNe) oJUnVTXYQ.yzolvGg;
        Map map = (Map) oJUnVTXYQ.QVd7WzeM;
        ArrayList arrayList8 = (ArrayList) oJUnVTXYQ.AAWjF6fH;
        ixiNe ixine4 = (ixiNe) oJUnVTXYQ.LyrUgTu;
        ArrayList arrayList9 = (ArrayList) oJUnVTXYQ.ETXmI;
        dlg4i.getClass();
        a9wpCYS5.tGbU5au(499952065);
        int i6 = (i & 6) == 0 ? i | (a9wpCYS5.HFMOOd6dn(am3nvof) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i6 |= a9wpCYS5.ADIKda(oJUnVTXYQ) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= a9wpCYS5.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i6 |= a9wpCYS5.ul9uLJUM(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= a9wpCYS5.UgSSdblux(j) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i6 |= a9wpCYS5.pCMOplmOO(Ads_z) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i6 |= a9wpCYS5.HFMOOd6dn(str) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i6 |= a9wpCYS5.ADIKda(dlg4i) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i6 |= a9wpCYS5.HFMOOd6dn(xxxbs82) ? 67108864 : 33554432;
        }
        int i7 = i6;
        if (a9wpCYS5.EdgpIq(i7 & 1, (i7 & 38347923) != 38347922)) {
            RIs4oPKOG rIs4oPKOG2 = (RIs4oPKOG) a9wpCYS5.QVd7WzeM(RyRPy.pCMOplmOO);
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS5.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float f19 = xiow1c.f6rOkeW;
            float f20 = xiow1c.whjgU;
            Object NypfFTf7 = a9wpCYS5.NypfFTf();
            ss1 ss1Var4 = FIgRr.f6rOkeW;
            if (NypfFTf7 == ss1Var4) {
                arrayList = arrayList9;
                clntcv2m = clntcv2m2;
                NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(new YycEtMW9G(0L));
                a9wpCYS5.IlzY9q(NypfFTf7);
            } else {
                arrayList = arrayList9;
                clntcv2m = clntcv2m2;
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf7;
            if (((int) (((YycEtMW9G) bcoboemnl8.getValue()).f6rOkeW >> 32)) <= 0 || ((int) (((YycEtMW9G) bcoboemnl8.getValue()).f6rOkeW & 4294967295L)) <= 0) {
                f2 = f20;
                ixine = ixine3;
                f3 = f19;
                arrayList2 = arrayList;
                b8egqqp = null;
            } else {
                ixine = ixine3;
                f3 = f19;
                f2 = f20;
                arrayList2 = arrayList;
                b8egqqp = new b8EGQqp(ixine3, f19, f20, (int) (((YycEtMW9G) bcoboemnl8.getValue()).f6rOkeW >> 32), (int) (((YycEtMW9G) bcoboemnl8.getValue()).f6rOkeW & 4294967295L), f, j);
            }
            f7o8vsdkC f7o8vsdkc3 = am3nvof.whjgU;
            if (f7o8vsdkc3 != null) {
                bcoboemnl = bcoboemnl8;
                ixine2 = ixine;
                f4 = f3;
                f7o8vsdkc = f7o8vsdkc3;
                p8co9j = f7o8vsdkc3.ezDzCv6();
            } else {
                f7o8vsdkc = f7o8vsdkc3;
                bcoboemnl = bcoboemnl8;
                ixine2 = ixine;
                f4 = f3;
                p8co9j = new p8Co9j(ixine4.f6rOkeW, ixine4.whjgU, ((f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) - ixine4.ezDzCv6);
            }
            ArrayList arrayList10 = new ArrayList();
            int size = arrayList8.size();
            int Ads_i8 = 0;
            while (Ads_i8 < size) {
                Object obj4 = arrayList8.get(Ads_i8);
                Ads_i8++;
                if (((Boolean) dlg4i.invoke(obj4)).booleanValue()) {
                    arrayList10.add(obj4);
                }
            }
            ArrayList arrayList11 = new ArrayList();
            int size2 = arrayList10.size();
            int UI_i9 = 0;
            while (UI_i9 < size2) {
                Object obj5 = arrayList10.get(UI_i9);
                int i10 = UI_i9 + 1;
                int i11 = size2;
                wrznDVW wrzndvw6 = (wrznDVW) obj5;
                m9fuUr m9fuur3 = (m9fuUr) map.get(wrzndvw6.f6rOkeW);
                if (m9fuur3 != null) {
                    k2Ltq f6rOkeW = wrzndvw6.f6rOkeW();
                    i5 = i10;
                    arrayList7 = arrayList10;
                    p8co9j6 = new p8Co9j((f6rOkeW.whjgU() * m9fuur3.HFMOOd6dn) + m9fuur3.f6rOkeW, (f6rOkeW.f6rOkeW() * m9fuur3.pCMOplmOO) + m9fuur3.whjgU, -m9fuur3.ADIKda);
                } else {
                    arrayList7 = arrayList10;
                    i5 = i10;
                    p8co9j6 = null;
                }
                if (p8co9j6 != null) {
                    arrayList11.add(p8co9j6);
                }
                size2 = i11;
                UI_i9 = i5;
                arrayList10 = arrayList7;
            }
            ArrayList arrayList12 = arrayList10;
            j0UbB3 j0ubb3 = am3nvof.ul9uLJUM;
            if (j0ubb3 == null) {
                a9wpCYS5.rinpGNjq6(-872918629);
                a9wpCYS5.VqSO4Lt(false);
                f5 = 3.0f;
            } else {
                a9wpCYS5.rinpGNjq6(-872918628);
                int ordinal = j0ubb3.ordinal();
                if (ordinal == 0) {
                    float tan = (f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
                    ArrayList arrayList13 = new ArrayList();
                    int size3 = arrayList11.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj6 = arrayList11.get(i12);
                        i12++;
                        float f21 = tan;
                        p8Co9j p8co9j7 = (p8Co9j) obj6;
                        int i13 = size3;
                        if (Math.abs(p8co9j7.f6rOkeW) <= Float.MAX_VALUE && Math.abs(p8co9j7.whjgU) <= Float.MAX_VALUE && Math.abs(p8co9j7.ezDzCv6) <= Float.MAX_VALUE) {
                            arrayList13.add(obj6);
                        }
                        tan = f21;
                        size3 = i13;
                    }
                    float f22 = tan;
                    f5 = 3.0f;
                    if (arrayList13.isEmpty()) {
                        f7o8vsdkc2 = new f7o8vsdkC(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -30.0f, 18.0f, f22 * 1.6f);
                    } else {
                        int size4 = arrayList13.size();
                        double d = 0.0d;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        for (int i14 = 0; i14 < size4; i14++) {
                            int i15 = size4;
                            p8Co9j p8co9j8 = (p8Co9j) arrayList13.get(i14);
                            d += p8co9j8.f6rOkeW;
                            d2 += p8co9j8.whjgU;
                            d3 += p8co9j8.ezDzCv6;
                            arrayList13 = arrayList13;
                            size4 = i15;
                        }
                        ArrayList arrayList14 = arrayList13;
                        double size5 = arrayList14.size();
                        float f23 = (float) (d / size5);
                        float f24 = (float) (d2 / size5);
                        float f25 = (float) (d3 / size5);
                        Iterator it2 = arrayList14.iterator();
                        if (!it2.hasNext()) {
                            Analytics_hLre3N.yzolvGg();
                            return;
                        }
                        p8Co9j p8co9j9 = (p8Co9j) it2.next();
                        p8co9j9.getClass();
                        float ezDzCv6 = new p8Co9j(p8co9j9.f6rOkeW - f23, p8co9j9.whjgU - f24, p8co9j9.ezDzCv6 - f25).ezDzCv6();
                        while (it2.hasNext()) {
                            p8Co9j p8co9j10 = (p8Co9j) it2.next();
                            p8co9j10.getClass();
                            float f26 = f24;
                            ezDzCv6 = Math.max(ezDzCv6, new p8Co9j(p8co9j10.f6rOkeW - f23, p8co9j10.whjgU - f26, p8co9j10.ezDzCv6 - f25).ezDzCv6());
                            f24 = f26;
                        }
                        float f27 = f24;
                        float max = Math.max(1.2f * f22, ezDzCv6 * 3.0f);
                        float f28 = 20.0f * f22;
                        f7o8vsdkc2 = new f7o8vsdkC(f23, f27, f25, -30.0f, 18.0f, max > f28 ? f28 : max);
                    }
                } else if (ordinal != 1) {
                    Analytics_hLre3N.ADIKda();
                    return;
                } else {
                    f7o8vsdkc2 = PoseTrack_uoUWWh.AAWjF6fH(f2, HFMOOd6dn(arrayList11, f2, oJUnVTXYQ), ixine4);
                    f5 = 3.0f;
                }
                boolean HFMOOd6dn3 = ((i7 & 14) == 4) | a9wpCYS5.HFMOOd6dn(f7o8vsdkc2);
                Object NypfFTf8 = a9wpCYS5.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf8 == ss1Var4) {
                    NypfFTf8 = new NjTMcn(am3nvof, 13, f7o8vsdkc2);
                    a9wpCYS5.IlzY9q(NypfFTf8);
                }
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf8, a9wpCYS5);
                a9wpCYS5.VqSO4Lt(false);
            }
            int size6 = arrayList8.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size6) {
                    obj = null;
                    break;
                }
                obj = arrayList8.get(i16);
                i16++;
                int i17 = size6;
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                } else {
                    size6 = i17;
                }
            }
            wrznDVW wrzndvw7 = (wrznDVW) obj;
            if (Ads_z || b8egqqp == null || wrzndvw7 == null) {
                rIs4oPKOG = rIs4oPKOG2;
                ss1Var = ss1Var4;
                arrayList3 = arrayList11;
                p8co9j2 = p8co9j;
                arrayList4 = arrayList2;
                f6 = f4;
                UI_f7 = 8.0f;
                i2 = 3;
                z2 = false;
                a9wpCYS3 = a9wpCYS;
                dkcvcxad = null;
            } else {
                String str2 = wrzndvw7.f6rOkeW;
                m9fuUr m9fuur4 = (m9fuUr) map.get(str2);
                if (m9fuur4 == null) {
                    rIs4oPKOG = rIs4oPKOG2;
                    ss1Var = ss1Var4;
                    arrayList3 = arrayList11;
                    p8co9j2 = p8co9j;
                    arrayList4 = arrayList2;
                    f6 = f4;
                    dkcvcxad = null;
                    UI_f7 = 8.0f;
                } else {
                    UI_f7 = 8.0f;
                    m9fuUr m9fuur5 = (m9fuUr) am3nvof.HFMOOd6dn.invoke(str2);
                    if (m9fuur5 == null) {
                        rIs4oPKOG = rIs4oPKOG2;
                        ss1Var = ss1Var4;
                        arrayList3 = arrayList11;
                        p8co9j2 = p8co9j;
                        arrayList4 = arrayList2;
                        f6 = f4;
                        dkcvcxad = null;
                    } else {
                        k2Ltq f6rOkeW2 = wrzndvw7.f6rOkeW();
                        arrayList3 = arrayList11;
                        p8Co9j p8co9j11 = new p8Co9j((f6rOkeW2.whjgU() * m9fuur4.HFMOOd6dn) + m9fuur4.f6rOkeW, (f6rOkeW2.f6rOkeW() * m9fuur4.pCMOplmOO) + m9fuur4.whjgU, -m9fuur4.ADIKda);
                        gxyqcTMAJ gxyqctmaj = (gxyqcTMAJ) am3nvof.pCMOplmOO.invoke(str2);
                        k2Ltq f6rOkeW3 = wrzndvw7.f6rOkeW();
                        if (gxyqctmaj != null) {
                            k2ltq = f6rOkeW3;
                            m9fuur = gxyqctmaj.ezDzCv6(m9fuur5, f6rOkeW3.whjgU(), f6rOkeW3.f6rOkeW(), null);
                        } else {
                            k2ltq = f6rOkeW3;
                            m9fuur = m9fuur5;
                        }
                        float whjgU = k2ltq.whjgU();
                        float f6rOkeW4 = k2ltq.f6rOkeW();
                        m9fuUr m9fuur6 = m9fuur;
                        int size7 = arrayList2.size();
                        ss1Var = ss1Var4;
                        m9fuUr m9fuur7 = m9fuur6;
                        for (int i18 = 0; i18 < size7; i18++) {
                            int i19 = size7;
                            ArrayList arrayList15 = arrayList2;
                            m9fuur7 = ((gxyqcTMAJ) arrayList15.get(i18)).ezDzCv6(m9fuur7, whjgU, f6rOkeW4, null);
                            arrayList2 = arrayList15;
                            size7 = i19;
                        }
                        ArrayList arrayList16 = arrayList2;
                        k2Ltq f6rOkeW5 = wrzndvw7.f6rOkeW();
                        float whjgU2 = (f6rOkeW5.whjgU() * m9fuur7.HFMOOd6dn) + m9fuur7.f6rOkeW;
                        float f6rOkeW6 = (f6rOkeW5.f6rOkeW() * m9fuur7.pCMOplmOO) + m9fuur7.whjgU;
                        float f29 = -m9fuur7.ADIKda;
                        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(m9fuUr.f6rOkeW(m9fuur5, m9fuur5.f6rOkeW + 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2046), m9fuUr.f6rOkeW(m9fuur5, TimelineKeyframeEngine.ezDzCv6, m9fuur5.whjgU + 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2045), m9fuUr.f6rOkeW(m9fuur5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, m9fuur5.ADIKda + 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1791));
                        ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                        Iterator it3 = w1oFEcp8.iterator();
                        while (it3.hasNext()) {
                            m9fuUr m9fuur8 = (m9fuUr) it3.next();
                            if (gxyqctmaj != null) {
                                it = it3;
                                f17 = whjgU2;
                                m9fuur8 = gxyqctmaj.ezDzCv6(m9fuur8, k2ltq.whjgU(), k2ltq.f6rOkeW(), null);
                            } else {
                                it = it3;
                                f17 = whjgU2;
                            }
                            float whjgU3 = k2ltq.whjgU();
                            float f6rOkeW7 = k2ltq.f6rOkeW();
                            m9fuur8.getClass();
                            int size8 = arrayList16.size();
                            gxyqcTMAJ gxyqctmaj2 = gxyqctmaj;
                            int i20 = 0;
                            while (i20 < size8) {
                                m9fuur8 = ((gxyqcTMAJ) arrayList16.get(i20)).ezDzCv6(m9fuur8, whjgU3, f6rOkeW7, null);
                                i20++;
                                arrayList16 = arrayList16;
                            }
                            k2Ltq f6rOkeW8 = wrzndvw7.f6rOkeW();
                            arrayList17.add(new p8Co9j(((f6rOkeW8.whjgU() * m9fuur8.HFMOOd6dn) + m9fuur8.f6rOkeW) - f17, ((f6rOkeW8.f6rOkeW() * m9fuur8.pCMOplmOO) + m9fuur8.whjgU) - f6rOkeW6, (-m9fuur8.ADIKda) - f29).HFMOOd6dn(0.125f));
                            it3 = it;
                            whjgU2 = f17;
                            gxyqctmaj = gxyqctmaj2;
                            arrayList16 = arrayList16;
                        }
                        arrayList4 = arrayList16;
                        float f30 = m9fuur5.QVd7WzeM;
                        float f31 = m9fuur5.l844Z;
                        p8Co9j p8co9j12 = (p8Co9j) BVWVeKmIb.rhcemTaC(arrayList17, 0);
                        p8Co9j p8co9j13 = p8Co9j.ul9uLJUM;
                        if (p8co9j12 == null) {
                            p8co9j12 = p8co9j13;
                        }
                        p8Co9j p8co9j14 = (p8Co9j) BVWVeKmIb.rhcemTaC(arrayList17, 1);
                        if (p8co9j14 == null) {
                            p8co9j14 = p8co9j13;
                        }
                        p8Co9j p8co9j15 = p8co9j12;
                        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new p8Co9j(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), new p8Co9j(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6), new p8Co9j(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                        if (p8co9j15.ezDzCv6() < 1.0E-9f) {
                            f13 = 1.0E-6f;
                        } else {
                            p8Co9j l844Z = p8co9j15.l844Z();
                            f13 = 1.0E-6f;
                            p8Co9j ul9uLJUM2 = p8co9j14.ul9uLJUM(l844Z.HFMOOd6dn(l844Z.whjgU(p8co9j14)));
                            if (ul9uLJUM2.ezDzCv6() >= Math.max(p8co9j14.ezDzCv6(), 1.0E-9f) * 1.0E-6f && p8co9j14.ezDzCv6() >= 1.0E-9f) {
                                p8Co9j l844Z2 = ul9uLJUM2.l844Z();
                                w1oFEcp82 = oq9Xze3p.w1oFEcp8(l844Z, l844Z2, l844Z.f6rOkeW(l844Z2));
                            }
                        }
                        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(PoseTrack_WFQv2VwP.K9OlLG(w1oFEcp82, Graphics_yhKfRoIU.OOSfM96gc(TimelineKeyframeEngine.ezDzCv6, f30, f31, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6)), PoseTrack_WFQv2VwP.K9OlLG(w1oFEcp82, Graphics_yhKfRoIU.OOSfM96gc(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f31, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6)), w1oFEcp82.get(2));
                        uxoGxbTU uxogxbtu4 = uxoGxbTU.ADIKda;
                        uxoGxbTU uxogxbtu5 = uxogxbtu3;
                        float JYycKj = rIs4oPKOG2.JYycKj(uxogxbtu5 == uxogxbtu4 ? 72.0f : 60.0f);
                        uxogxbtu5.getClass();
                        GXIrryl0 whjgU4 = b8egqqp.whjgU(p8co9j11);
                        if (whjgU4 != null) {
                            long j3 = whjgU4.f6rOkeW;
                            rIs4oPKOG = rIs4oPKOG2;
                            m9fuur2 = m9fuur5;
                            GXIrryl0 LyrUgTu = PoseTrack_WFQv2VwP.LyrUgTu(b8egqqp, p8co9j11, j3, new p8Co9j(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6));
                            f14 = f2;
                            if (LyrUgTu != null) {
                                long j4 = LyrUgTu.f6rOkeW;
                                GXIrryl0 LyrUgTu2 = PoseTrack_WFQv2VwP.LyrUgTu(b8egqqp, p8co9j11, j3, new p8Co9j(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6));
                                if (LyrUgTu2 != null) {
                                    long j5 = LyrUgTu2.f6rOkeW;
                                    GXIrryl0 LyrUgTu3 = PoseTrack_WFQv2VwP.LyrUgTu(b8egqqp, p8co9j11, j3, new p8Co9j(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                    if (LyrUgTu3 != null) {
                                        xskqn = new xSKqn(j4, j5, LyrUgTu3.f6rOkeW);
                                        if (xskqn != null) {
                                            float f32 = xskqn.ul9uLJUM;
                                            OymPr oymPr = R2Q1MD.yzolvGg;
                                            List list10 = iSrlW8ZYG.ADIKda;
                                            if (uxogxbtu5 != uxogxbtu4) {
                                                f15 = f32;
                                                List list11 = list10;
                                                list = list11;
                                                list3 = list11;
                                            } else {
                                                f15 = f32;
                                                ArrayList arrayList18 = new ArrayList(vughN.nRQYckxJL(oymPr, 10));
                                                BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                                                while (bkdhlj.hasNext()) {
                                                    R2Q1MD r2q1md = (R2Q1MD) bkdhlj.next();
                                                    p8Co9j p8co9j16 = (p8Co9j) BVWVeKmIb.rhcemTaC(arrayList17, r2q1md.ordinal());
                                                    if (p8co9j16 == null) {
                                                        p8co9j16 = p8co9j13;
                                                    }
                                                    float ezDzCv62 = p8co9j16.ezDzCv6();
                                                    ArrayList arrayList19 = arrayList17;
                                                    long f6rOkeW9 = ezDzCv62 > 1.0E-12f ? xskqn.f6rOkeW(p8co9j16.HFMOOd6dn(1.0f / ezDzCv62)) : 0L;
                                                    float l844Z3 = GXIrryl0.l844Z(f6rOkeW9);
                                                    boolean Ads_z4 = ezDzCv62 > 1.0E-12f && f15 > TimelineKeyframeEngine.ezDzCv6 && l844Z3 >= 0.15f * f15;
                                                    if (l844Z3 > 1.0E-9f) {
                                                        wrzndvw3 = wrzndvw7;
                                                        list2 = list10;
                                                        j2 = GXIrryl0.ezDzCv6(f6rOkeW9, l844Z3);
                                                    } else {
                                                        wrzndvw3 = wrzndvw7;
                                                        list2 = list10;
                                                        j2 = 0;
                                                    }
                                                    long j6 = j3;
                                                    arrayList18.add(new YLMpteBV(r2q1md, j6, GXIrryl0.pCMOplmOO(j3, GXIrryl0.ADIKda(j2, JYycKj)), Ads_z4));
                                                    wrzndvw7 = wrzndvw3;
                                                    list10 = list2;
                                                    j3 = j6;
                                                    arrayList17 = arrayList19;
                                                }
                                                list = list10;
                                                list3 = arrayList18;
                                            }
                                            ArrayList arrayList20 = arrayList17;
                                            long j7 = j3;
                                            wrznDVW wrzndvw8 = wrzndvw7;
                                            float f33 = JYycKj;
                                            if (uxogxbtu5 != uxoGxbTU.AAWjF6fH) {
                                                uxogxbtu = uxogxbtu5;
                                                list4 = list;
                                                list5 = w1oFEcp83;
                                                list6 = list3;
                                                wrzndvw2 = wrzndvw8;
                                                p8co9j2 = p8co9j;
                                                z2 = false;
                                            } else {
                                                ArrayList arrayList21 = new ArrayList(vughN.nRQYckxJL(oymPr, 10));
                                                BKDHLJ bkdhlj2 = new BKDHLJ(oymPr);
                                                List list12 = list3;
                                                ArrayList arrayList22 = arrayList21;
                                                while (bkdhlj2.hasNext()) {
                                                    R2Q1MD r2q1md2 = (R2Q1MD) bkdhlj2.next();
                                                    p8Co9j p8co9j17 = (p8Co9j) BVWVeKmIb.rhcemTaC(w1oFEcp83, r2q1md2.ordinal());
                                                    if (p8co9j17 == null) {
                                                        p8co9j17 = p8co9j13;
                                                    }
                                                    p8Co9j l844Z4 = p8co9j17.l844Z();
                                                    float f34 = l844Z4.ezDzCv6;
                                                    float f35 = l844Z4.whjgU;
                                                    float f36 = l844Z4.f6rOkeW;
                                                    if (l844Z4.ezDzCv6() < f13 || f15 <= TimelineKeyframeEngine.ezDzCv6) {
                                                        list7 = w1oFEcp83;
                                                        list8 = list12;
                                                        arrayList6 = arrayList22;
                                                        uxogxbtu2 = uxogxbtu5;
                                                        f16 = f33;
                                                        wrzndvw4 = wrzndvw8;
                                                        p8co9j3 = p8co9j;
                                                        list9 = list;
                                                        f0PKhkg = new F0PKhkg(r2q1md2, list9, list9);
                                                    } else {
                                                        if (Math.abs(f36) > Math.abs(f35) || Math.abs(f36) > Math.abs(f34)) {
                                                            list7 = w1oFEcp83;
                                                            p8co9j4 = Math.abs(f35) <= Math.abs(f34) ? new p8Co9j(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6) : new p8Co9j(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                        } else {
                                                            p8co9j4 = new p8Co9j(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                            list7 = w1oFEcp83;
                                                        }
                                                        p8Co9j l844Z5 = l844Z4.f6rOkeW(p8co9j4).l844Z();
                                                        p8Co9j f6rOkeW10 = l844Z4.f6rOkeW(l844Z5);
                                                        float f37 = f33 / f15;
                                                        p8Co9j ul9uLJUM3 = p8co9j.ul9uLJUM(p8co9j11);
                                                        list8 = list12;
                                                        ArrayList arrayList23 = new ArrayList(48);
                                                        uxogxbtu2 = uxogxbtu5;
                                                        ArrayList arrayList24 = new ArrayList(48);
                                                        f16 = f33;
                                                        int DataModel_i21 = 0;
                                                        ArrayList arrayList25 = arrayList22;
                                                        for (int i22 = 48; DataModel_i21 < i22; i22 = 48) {
                                                            ArrayList arrayList26 = arrayList25;
                                                            double d4 = (DataModel_i21 * 6.283185307179586d) / 48.0d;
                                                            wrznDVW wrzndvw9 = wrzndvw8;
                                                            p8Co9j p8co9j18 = p8co9j;
                                                            p8Co9j UgSSdblux = l844Z5.HFMOOd6dn(((float) Math.cos(d4)) * f37).UgSSdblux(f6rOkeW10.HFMOOd6dn(((float) Math.sin(d4)) * f37));
                                                            GXIrryl0 whjgU5 = b8egqqp.whjgU(p8co9j11.UgSSdblux(UgSSdblux));
                                                            if (whjgU5 != null) {
                                                                p8co9j5 = l844Z5;
                                                                arrayList23.add(new GXIrryl0(whjgU5.f6rOkeW));
                                                                arrayList24.add(Boolean.valueOf(UgSSdblux.whjgU(ul9uLJUM3) >= TimelineKeyframeEngine.ezDzCv6));
                                                            } else {
                                                                p8co9j5 = l844Z5;
                                                            }
                                                            DataModel_i21++;
                                                            p8co9j = p8co9j18;
                                                            l844Z5 = p8co9j5;
                                                            arrayList25 = arrayList26;
                                                            wrzndvw8 = wrzndvw9;
                                                        }
                                                        arrayList6 = arrayList25;
                                                        wrzndvw4 = wrzndvw8;
                                                        p8co9j3 = p8co9j;
                                                        f0PKhkg = new F0PKhkg(r2q1md2, arrayList23, arrayList24);
                                                        list9 = list;
                                                    }
                                                    ArrayList arrayList27 = arrayList6;
                                                    arrayList27.add(f0PKhkg);
                                                    list = list9;
                                                    p8co9j = p8co9j3;
                                                    arrayList22 = arrayList27;
                                                    w1oFEcp83 = list7;
                                                    list12 = list8;
                                                    uxogxbtu5 = uxogxbtu2;
                                                    f33 = f16;
                                                    wrzndvw8 = wrzndvw4;
                                                }
                                                uxogxbtu = uxogxbtu5;
                                                list4 = arrayList22;
                                                list5 = w1oFEcp83;
                                                list6 = list12;
                                                wrzndvw2 = wrzndvw8;
                                                z2 = false;
                                                p8co9j2 = p8co9j;
                                            }
                                            kWun3 = new KWun3(uxogxbtu, j7, p8co9j11, arrayList20, list5, list6, list4);
                                            if (kWun3 != null) {
                                                a9wpCYS3 = a9wpCYS;
                                                f6 = f4;
                                                f2 = f14;
                                                dkcvcxad = null;
                                                i2 = 3;
                                            } else {
                                                wrznDVW wrzndvw10 = wrzndvw2;
                                                BR5hKZl9 bR5hKZl9 = wrzndvw10.ul9uLJUM;
                                                uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                                                if (upkbnef != null) {
                                                    f6 = f4;
                                                    f2 = f14;
                                                    float[] ETXmI = EffectDef_AzTh91e.ETXmI(upkbnef.f6rOkeW, m9fuur4, f6, f2, ixine2);
                                                    if (ETXmI != null) {
                                                        i2 = 3;
                                                        g47j96X2 = PoseTrack_RG1xsfDXV.f6rOkeW(b8egqqp.f6rOkeW(ETXmI[0], ETXmI[1]), b8egqqp.f6rOkeW(ETXmI[2], ETXmI[3]));
                                                    } else {
                                                        i2 = 3;
                                                        g47j96X2 = null;
                                                    }
                                                    g47j96X = g47j96X2;
                                                } else {
                                                    f6 = f4;
                                                    f2 = f14;
                                                    i2 = 3;
                                                    g47j96X = null;
                                                }
                                                dkcVCxAD dkcvcxad2 = new dkcVCxAD(wrzndvw10.f6rOkeW, kWun3, m9fuur2, g47j96X, wrzndvw10.UgSSdblux);
                                                a9wpCYS3 = a9wpCYS;
                                                dkcvcxad = dkcvcxad2;
                                            }
                                        }
                                    }
                                }
                            }
                            xskqn = null;
                            if (xskqn != null) {
                            }
                        } else {
                            rIs4oPKOG = rIs4oPKOG2;
                            f14 = f2;
                            m9fuur2 = m9fuur5;
                        }
                        wrzndvw2 = wrzndvw7;
                        p8co9j2 = p8co9j;
                        z2 = false;
                        kWun3 = null;
                        if (kWun3 != null) {
                        }
                    }
                }
                i2 = 3;
                z2 = false;
                a9wpCYS3 = a9wpCYS5;
            }
            final ArrayList arrayList28 = arrayList12;
            final p8Co9j p8co9j19 = p8co9j2;
            final RIs4oPKOG rIs4oPKOG3 = rIs4oPKOG;
            boolean ADIKda3 = a9wpCYS3.ADIKda(b8egqqp) | a9wpCYS3.ADIKda(arrayList28) | a9wpCYS3.ADIKda(oJUnVTXYQ) | a9wpCYS3.HFMOOd6dn(p8co9j19) | a9wpCYS3.ul9uLJUM(f6) | a9wpCYS3.ul9uLJUM(f2) | a9wpCYS3.HFMOOd6dn(rIs4oPKOG3);
            Object NypfFTf9 = a9wpCYS3.NypfFTf();
            if (ADIKda3) {
                ss1Var2 = ss1Var;
            } else {
                ss1Var2 = ss1Var;
                if (NypfFTf9 != ss1Var2) {
                    ss1Var3 = ss1Var2;
                    obj2 = NypfFTf9;
                    b8egqqp2 = b8egqqp;
                    Ads_f9 = f2;
                    f8 = f18;
                    wrzndvw = wrzndvw5;
                    arrayList5 = arrayList4;
                    dLG4I dlg4i2 = (dLG4I) obj2;
                    NypfFTf = a9wpCYS3.NypfFTf();
                    if (NypfFTf != ss1Var3) {
                        wqvhZ9 = null;
                        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                        a9wpCYS3.IlzY9q(NypfFTf);
                    } else {
                        wqvhZ9 = null;
                    }
                    bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf;
                    int i23 = i7 & 14;
                    bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(am3nvof, a9wpCYS3);
                    bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(dkcvcxad, a9wpCYS3);
                    dkcVCxAD dkcvcxad3 = dkcvcxad;
                    bcOBOeMNL nxY6Wnl9 = EffectDef_lpDEzQ097.nxY6Wnl(b8egqqp2, a9wpCYS3);
                    nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(p8co9j19, a9wpCYS3);
                    nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS3);
                    ArrayList arrayList29 = arrayList28;
                    ArrayList arrayList30 = arrayList3;
                    ADIKda = (i23 != 4) | a9wpCYS3.ADIKda(oJUnVTXYQ) | a9wpCYS3.ul9uLJUM(Ads_f9) | a9wpCYS3.ADIKda(arrayList30);
                    b8EGQqp b8egqqp3 = b8egqqp2;
                    NypfFTf2 = a9wpCYS3.NypfFTf();
                    if (!ADIKda || NypfFTf2 == ss1Var3) {
                        NypfFTf2 = new cjwOZIAZ(am3nvof, oJUnVTXYQ, Ads_f9, arrayList30);
                        a9wpCYS3.IlzY9q(NypfFTf2);
                    }
                    nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl((igZqu) NypfFTf2, a9wpCYS3);
                    ul9uLJUM = (i23 != 4) | a9wpCYS3.ul9uLJUM(Ads_f9) | a9wpCYS3.ADIKda(oJUnVTXYQ);
                    NypfFTf3 = a9wpCYS3.NypfFTf();
                    if (!ul9uLJUM || NypfFTf3 == ss1Var3) {
                        NypfFTf3 = new zVYjBYW5(am3nvof, Ads_f9, oJUnVTXYQ);
                        a9wpCYS3.IlzY9q(NypfFTf3);
                    }
                    nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl((igZqu) NypfFTf3, a9wpCYS3);
                    nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(wrzndvw.f6rOkeW, a9wpCYS3);
                    nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(Ads_f9), a9wpCYS3);
                    BR5hKZl9 bR5hKZl92 = wrzndvw.ul9uLJUM;
                    WqvhZ9 wqvhZ92 = !(bR5hKZl92 instanceof WqvhZ9) ? (WqvhZ9) bR5hKZl92 : wqvhZ9;
                    S3jQSesO s3jQSesO = wqvhZ92 == null ? wqvhZ92.l844Z : wqvhZ9;
                    min = Math.min((s3jQSesO != 0 || (xkk1a = s3jQSesO.whjgU) == null) ? Ads_f9 : xkk1a.ezDzCv6, Ads_f9);
                    HFMOOd6dn = a9wpCYS3.HFMOOd6dn(arrayList5) | a9wpCYS3.ul9uLJUM(f8) | a9wpCYS3.ul9uLJUM(min);
                    Object NypfFTf10 = a9wpCYS3.NypfFTf();
                    if (!HFMOOd6dn || NypfFTf10 == ss1Var3) {
                        f10 = 12.0f;
                        p8Co9j kYyJL6z = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        bcoboemnl2 = nxY6Wnl5;
                        bcoboemnl3 = nxY6Wnl2;
                        bcoboemnl4 = nxY6Wnl4;
                        p8Co9j HFMOOd6dn4 = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, 100.0f, TimelineKeyframeEngine.ezDzCv6).ul9uLJUM(kYyJL6z).HFMOOd6dn(0.01f);
                        p8Co9j HFMOOd6dn5 = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, TimelineKeyframeEngine.ezDzCv6, 100.0f).ul9uLJUM(kYyJL6z).HFMOOd6dn(0.01f);
                        f11 = (2.0f * min) / 12.0f;
                        ArrayList arrayList31 = new ArrayList(312);
                        i3 = 0;
                        while (true) {
                            float f38 = -min;
                            float f39 = (i3 * f11) + f38;
                            float f40 = min;
                            i4 = 0;
                            while (i4 < 12) {
                                float f41 = (i4 * f11) + f38;
                                int i24 = i4;
                                float f42 = f41 + f11;
                                arrayList31.add(new DataModel_yluye(PoseTrack_ATPsxy9L.LjzdkTaiR(kYyJL6z, HFMOOd6dn4, HFMOOd6dn5, f39, f41), PoseTrack_ATPsxy9L.LjzdkTaiR(kYyJL6z, HFMOOd6dn4, HFMOOd6dn5, f39, f42)));
                                arrayList31.add(new DataModel_yluye(PoseTrack_ATPsxy9L.LjzdkTaiR(kYyJL6z, HFMOOd6dn4, HFMOOd6dn5, f41, f39), PoseTrack_ATPsxy9L.LjzdkTaiR(kYyJL6z, HFMOOd6dn4, HFMOOd6dn5, f42, f39)));
                                i4 = i24 + 1;
                                nxY6Wnl = nxY6Wnl;
                                nxY6Wnl3 = nxY6Wnl3;
                                nxY6Wnl6 = nxY6Wnl6;
                            }
                            bcoboemnl5 = nxY6Wnl3;
                            bcoboemnl6 = nxY6Wnl;
                            bcoboemnl7 = nxY6Wnl6;
                            if (i3 != 12) {
                                break;
                            }
                            i3++;
                            min = f40;
                            nxY6Wnl = bcoboemnl6;
                            nxY6Wnl3 = bcoboemnl5;
                            nxY6Wnl6 = bcoboemnl7;
                        }
                        a9wpCYS3.IlzY9q(arrayList31);
                        obj3 = arrayList31;
                    } else {
                        bcoboemnl3 = nxY6Wnl2;
                        bcoboemnl5 = nxY6Wnl3;
                        bcoboemnl4 = nxY6Wnl4;
                        bcoboemnl2 = nxY6Wnl5;
                        bcoboemnl6 = nxY6Wnl;
                        bcoboemnl7 = nxY6Wnl6;
                        f10 = 12.0f;
                        obj3 = NypfFTf10;
                    }
                    List list13 = (List) obj3;
                    FillElement fillElement = K1RHrz.ezDzCv6;
                    xxxbs82 = xxxbs8;
                    xxxBs8 l844Z6 = xxxbs82.l844Z(fillElement);
                    NypfFTf4 = a9wpCYS3.NypfFTf();
                    if (NypfFTf4 == ss1Var3) {
                        NypfFTf4 = new LuV0X(bcoboemnl, 21);
                        a9wpCYS3.IlzY9q(NypfFTf4);
                    }
                    xxxBs8 l844Z7 = MediaCodec_X5PRUel.l844Z(l844Z6, (dLG4I) NypfFTf4);
                    bcOBOeMNL bcoboemnl10 = bcoboemnl6;
                    bcOBOeMNL bcoboemnl11 = bcoboemnl5;
                    bcOBOeMNL bcoboemnl12 = bcoboemnl7;
                    bcOBOeMNL bcoboemnl13 = bcoboemnl4;
                    bcOBOeMNL bcoboemnl14 = bcoboemnl3;
                    bcOBOeMNL bcoboemnl15 = bcoboemnl2;
                    HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(nxY6Wnl7) | a9wpCYS3.HFMOOd6dn(nxY6Wnl8) | a9wpCYS3.HFMOOd6dn(nxY6Wnl9) | a9wpCYS3.HFMOOd6dn(bcoboemnl10) | a9wpCYS3.HFMOOd6dn(bcoboemnl11) | a9wpCYS3.HFMOOd6dn(bcoboemnl12) | a9wpCYS3.HFMOOd6dn(bcoboemnl13) | a9wpCYS3.HFMOOd6dn(bcoboemnl14) | a9wpCYS3.HFMOOd6dn(bcoboemnl15);
                    NypfFTf5 = a9wpCYS3.NypfFTf();
                    if (!HFMOOd6dn2 || NypfFTf5 == ss1Var3) {
                        NypfFTf5 = new PoseTrack_bUYIO(nxY6Wnl7, nxY6Wnl8, nxY6Wnl9, bcoboemnl10, bcoboemnl9, bcoboemnl11, bcoboemnl12, bcoboemnl13, bcoboemnl14, bcoboemnl15);
                        a9wpCYS3.IlzY9q(NypfFTf5);
                    }
                    xxxBs8 f6rOkeW11 = PoseTrack_xSvDYbMr.f6rOkeW(l844Z7, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf5);
                    dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
                    BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW11);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.tbvUv();
                    } else {
                        a9wpCYS3.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
                    ADIKda2 = a9wpCYS3.ADIKda(b8egqqp3) | a9wpCYS3.ADIKda(list13) | a9wpCYS3.ADIKda(arrayList29) | a9wpCYS3.ADIKda(oJUnVTXYQ) | ((i7 & 3670016) != 1048576) | a9wpCYS3.ADIKda(dkcvcxad3);
                    NypfFTf6 = a9wpCYS3.NypfFTf();
                    if (!ADIKda2 || NypfFTf6 == ss1Var3) {
                        am3nvof2 = am3nvof;
                        f12 = f10;
                        NypfFTf6 = new ddm1RwU(b8egqqp3, list13, arrayList29, oJUnVTXYQ, str, dkcvcxad3, bcoboemnl9);
                        a9wpCYS3.IlzY9q(NypfFTf6);
                    } else {
                        am3nvof2 = am3nvof;
                        f12 = f10;
                    }
                    EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf6, a9wpCYS3, 6);
                    String zvVt8V1ny = f7o8vsdkc != null ? clntcv2m.zvVt8V1ny() : clntcv2m.rAxpC();
                    long j8 = XcKdE5p6S.LjzdkTaiR;
                    long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(11);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    float f43 = UI_f7;
                    xxxBs8 LyrUgTu4 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(bJ6if9D7.f6rOkeW(ag92vGOx1, djrprtrj), f43);
                    long j9 = XcKdE5p6S.QVd7WzeM;
                    xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(LyrUgTu4, FLGa5.ezDzCv6(j9, 0.75f), kw71SC.whjgU(6.0f)), f43, f5);
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
                    int i25 = i2;
                    PoseTrack_SOH0xex.whjgU(zvVt8V1ny, wZgCypW, j8, kYyJL6z2, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 1597824, 0, 262056);
                    PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                    if (am3nvof2.UgSSdblux) {
                        z3 = false;
                        a9wpCYS7.rinpGNjq6(992073255);
                        a9wpCYS4 = a9wpCYS7;
                    } else {
                        a9wpCYS7.rinpGNjq6(1013770217);
                        PoseTrack_SOH0xex.whjgU(clntcv2m.AoawjDXQW(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.qLct9R1Ik), 16.0f, 10.0f), FLGa5.ezDzCv6(j9, 0.85f), kw71SC.whjgU(f12)), f12, 6.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, new SZcY8lIx(i25), EffectDef_swMCD5Wa.kYyJL6z(14), 0, false, 0, 0, null, null, a9wpCYS7, 24960, 48, 259048);
                        a9wpCYS4 = a9wpCYS7;
                        z3 = false;
                    }
                    a9wpCYS4.VqSO4Lt(z3);
                    a9wpCYS4.VqSO4Lt(true);
                    a9wpCYS2 = a9wpCYS4;
                }
            }
            ss1Var3 = ss1Var2;
            b8egqqp2 = b8egqqp;
            Ads_f9 = f2;
            f8 = f18;
            wrzndvw = wrzndvw5;
            arrayList5 = arrayList4;
            obj2 = new dLG4I() { // from class: L3r8vVHV
                /* JADX WARN: Removed duplicated region for block: B:45:0x01c5  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x01da  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x01f2  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0207 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:67:0x01dd  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x01c7  */
                @Override // defpackage.dLG4I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj7) {
                    mGjVUjad mgjvujad;
                    mGjVUjad mgjvujad2;
                    ArrayList arrayList32;
                    int i26;
                    GXIrryl0 gXIrryl0;
                    mGjVUjad mgjvujad3;
                    mGjVUjad mgjvujad4;
                    GXIrryl0 gXIrryl02 = (GXIrryl0) obj7;
                    b8EGQqp b8egqqp4 = b8EGQqp.this;
                    if (b8egqqp4 == null) {
                        return null;
                    }
                    ArrayList arrayList33 = new ArrayList();
                    ArrayList arrayList34 = arrayList28;
                    int size9 = arrayList34.size();
                    int i27 = 0;
                    while (i27 < size9) {
                        Object obj8 = arrayList34.get(i27);
                        i27++;
                        wrznDVW wrzndvw11 = (wrznDVW) obj8;
                        GLRender_OJUnVTXYQ oJUnVTXYQ2 = oJUnVTXYQ;
                        m9fuUr m9fuur9 = (m9fuUr) ((Map) oJUnVTXYQ2.QVd7WzeM).get(wrzndvw11.f6rOkeW);
                        if (m9fuur9 == null) {
                            arrayList32 = arrayList34;
                            i26 = size9;
                            mgjvujad4 = null;
                        } else {
                            k2Ltq f6rOkeW12 = wrzndvw11.f6rOkeW();
                            float whjgU6 = (f6rOkeW12.whjgU() * m9fuur9.HFMOOd6dn) + m9fuur9.f6rOkeW;
                            float f6rOkeW13 = (f6rOkeW12.f6rOkeW() * m9fuur9.pCMOplmOO) + m9fuur9.whjgU;
                            float f44 = -m9fuur9.ADIKda;
                            p8Co9j p8co9j20 = p8co9j19;
                            arrayList32 = arrayList34;
                            float ezDzCv63 = new p8Co9j(whjgU6 - p8co9j20.f6rOkeW, f6rOkeW13 - p8co9j20.whjgU, f44 - p8co9j20.ezDzCv6).ezDzCv6();
                            GXIrryl0 ul9uLJUM5 = b8egqqp4.f6rOkeW.ul9uLJUM(whjgU6, f6rOkeW13, f44);
                            if (ul9uLJUM5 != null) {
                                long j10 = ul9uLJUM5.f6rOkeW;
                                i26 = size9;
                                gXIrryl0 = new GXIrryl0(GXIrryl0.pCMOplmOO(b8egqqp4.ezDzCv6, GXIrryl0.ADIKda(j10, b8egqqp4.whjgU)));
                            } else {
                                i26 = size9;
                                gXIrryl0 = null;
                            }
                            BR5hKZl9 bR5hKZl93 = wrzndvw11.ul9uLJUM;
                            uPkbNEF upkbnef2 = bR5hKZl93 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl93 : null;
                            if (upkbnef2 != null) {
                                float[] ETXmI2 = EffectDef_AzTh91e.ETXmI(upkbnef2.f6rOkeW, m9fuur9, f6, Ads_f9, (ixiNe) oJUnVTXYQ2.yzolvGg);
                                if (ETXmI2 != null) {
                                    long f6rOkeW14 = b8egqqp4.f6rOkeW(ETXmI2[0], ETXmI2[1]);
                                    long f6rOkeW15 = b8egqqp4.f6rOkeW(ETXmI2[2], ETXmI2[3]);
                                    mgjvujad3 = new mGjVUjad(wrzndvw11.f6rOkeW, Float.intBitsToFloat((int) (f6rOkeW14 >> 32)), Float.intBitsToFloat((int) (f6rOkeW14 & 4294967295L)), Float.intBitsToFloat((int) (f6rOkeW15 >> 32)), Float.intBitsToFloat((int) (f6rOkeW15 & 4294967295L)), gXIrryl0 != null ? gXIrryl0.f6rOkeW : PoseTrack_RG1xsfDXV.f6rOkeW(f6rOkeW14, f6rOkeW15).whjgU(), ezDzCv63, false);
                                    mgjvujad4 = mgjvujad3;
                                }
                                mgjvujad4 = null;
                            } else {
                                if (gXIrryl0 != null) {
                                    long j11 = gXIrryl0.f6rOkeW;
                                    int i28 = (int) (j11 >> 32);
                                    int i29 = (int) (j11 & 4294967295L);
                                    mgjvujad3 = new mGjVUjad(wrzndvw11.f6rOkeW, Float.intBitsToFloat(i28), Float.intBitsToFloat(i29), Float.intBitsToFloat(i28), Float.intBitsToFloat(i29), j11, ezDzCv63, true);
                                    mgjvujad4 = mgjvujad3;
                                }
                                mgjvujad4 = null;
                            }
                        }
                        if (mgjvujad4 != null) {
                            arrayList33.add(mgjvujad4);
                        }
                        size9 = i26;
                        arrayList34 = arrayList32;
                    }
                    long j12 = gXIrryl02.f6rOkeW;
                    float JYycKj2 = rIs4oPKOG3.JYycKj(28.0f);
                    int size10 = arrayList33.size();
                    mGjVUjad mgjvujad5 = null;
                    int i30 = 0;
                    float f45 = TimelineKeyframeEngine.ezDzCv6;
                    while (i30 < size10) {
                        Object obj9 = arrayList33.get(i30);
                        i30++;
                        mGjVUjad mgjvujad6 = (mGjVUjad) obj9;
                        float f46 = mgjvujad6.HFMOOd6dn;
                        boolean z5 = mgjvujad6.pCMOplmOO;
                        float f47 = mgjvujad6.l844Z;
                        float f48 = mgjvujad6.ezDzCv6;
                        float f49 = mgjvujad6.ul9uLJUM;
                        float f50 = mgjvujad6.whjgU;
                        if (Float.isNaN(f46)) {
                            mgjvujad = mgjvujad5;
                        } else if (z5) {
                            mgjvujad2 = mgjvujad5;
                            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j12, mgjvujad6.UgSSdblux)) > JYycKj2) {
                                mgjvujad = mgjvujad2;
                            }
                            float abs = !z5 ? TimelineKeyframeEngine.ezDzCv6 : Math.abs(f47 - f48) * Math.abs(f49 - f50);
                            mgjvujad = mgjvujad2;
                            float max2 = Math.max(1.0f, Math.max(Math.abs(f46), Math.abs(mgjvujad2 == null ? mgjvujad.HFMOOd6dn : TimelineKeyframeEngine.ezDzCv6))) * 1.0E-4f;
                            if (mgjvujad == null) {
                                float f51 = mgjvujad.HFMOOd6dn;
                                if (f46 >= f51 - max2) {
                                    if (Math.abs(f46 - f51) <= max2 && abs < f45) {
                                    }
                                }
                            }
                            f45 = abs;
                            mgjvujad5 = mgjvujad6;
                        } else {
                            mgjvujad2 = mgjvujad5;
                            int i31 = (int) (j12 >> 32);
                            if (Float.intBitsToFloat(i31) >= Math.min(f50, f49) && Float.intBitsToFloat(i31) <= Math.max(f50, f49)) {
                                int i32 = (int) (j12 & 4294967295L);
                                if (Float.intBitsToFloat(i32) >= Math.min(f48, f47)) {
                                    if (Float.intBitsToFloat(i32) > Math.max(f48, f47)) {
                                    }
                                    if (!z5) {
                                    }
                                    mgjvujad = mgjvujad2;
                                    float max22 = Math.max(1.0f, Math.max(Math.abs(f46), Math.abs(mgjvujad2 == null ? mgjvujad.HFMOOd6dn : TimelineKeyframeEngine.ezDzCv6))) * 1.0E-4f;
                                    if (mgjvujad == null) {
                                    }
                                    f45 = abs;
                                    mgjvujad5 = mgjvujad6;
                                }
                            }
                            mgjvujad = mgjvujad2;
                        }
                        mgjvujad5 = mgjvujad;
                    }
                    mGjVUjad mgjvujad7 = mgjvujad5;
                    if (mgjvujad7 != null) {
                        return mgjvujad7.f6rOkeW;
                    }
                    return null;
                }
            };
            arrayList28 = arrayList28;
            a9wpCYS3.IlzY9q(obj2);
            dLG4I dlg4i22 = (dLG4I) obj2;
            NypfFTf = a9wpCYS3.NypfFTf();
            if (NypfFTf != ss1Var3) {
            }
            bcOBOeMNL bcoboemnl92 = (bcOBOeMNL) NypfFTf;
            int i232 = i7 & 14;
            bcOBOeMNL nxY6Wnl72 = EffectDef_lpDEzQ097.nxY6Wnl(am3nvof, a9wpCYS3);
            bcOBOeMNL nxY6Wnl82 = EffectDef_lpDEzQ097.nxY6Wnl(dkcvcxad, a9wpCYS3);
            dkcVCxAD dkcvcxad32 = dkcvcxad;
            bcOBOeMNL nxY6Wnl92 = EffectDef_lpDEzQ097.nxY6Wnl(b8egqqp2, a9wpCYS3);
            nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(p8co9j19, a9wpCYS3);
            nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i22, a9wpCYS3);
            ArrayList arrayList292 = arrayList28;
            ArrayList arrayList302 = arrayList3;
            ADIKda = (i232 != 4) | a9wpCYS3.ADIKda(oJUnVTXYQ) | a9wpCYS3.ul9uLJUM(Ads_f9) | a9wpCYS3.ADIKda(arrayList302);
            b8EGQqp b8egqqp32 = b8egqqp2;
            NypfFTf2 = a9wpCYS3.NypfFTf();
            if (!ADIKda) {
            }
            NypfFTf2 = new cjwOZIAZ(am3nvof, oJUnVTXYQ, Ads_f9, arrayList302);
            a9wpCYS3.IlzY9q(NypfFTf2);
            nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl((igZqu) NypfFTf2, a9wpCYS3);
            ul9uLJUM = (i232 != 4) | a9wpCYS3.ul9uLJUM(Ads_f9) | a9wpCYS3.ADIKda(oJUnVTXYQ);
            NypfFTf3 = a9wpCYS3.NypfFTf();
            if (!ul9uLJUM) {
            }
            NypfFTf3 = new zVYjBYW5(am3nvof, Ads_f9, oJUnVTXYQ);
            a9wpCYS3.IlzY9q(NypfFTf3);
            nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl((igZqu) NypfFTf3, a9wpCYS3);
            nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(wrzndvw.f6rOkeW, a9wpCYS3);
            nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(Ads_f9), a9wpCYS3);
            BR5hKZl9 bR5hKZl922 = wrzndvw.ul9uLJUM;
            if (!(bR5hKZl922 instanceof WqvhZ9)) {
            }
            if (wqvhZ92 == null) {
            }
            min = Math.min((s3jQSesO != 0 || (xkk1a = s3jQSesO.whjgU) == null) ? Ads_f9 : xkk1a.ezDzCv6, Ads_f9);
            HFMOOd6dn = a9wpCYS3.HFMOOd6dn(arrayList5) | a9wpCYS3.ul9uLJUM(f8) | a9wpCYS3.ul9uLJUM(min);
            Object NypfFTf102 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn) {
            }
            f10 = 12.0f;
            p8Co9j kYyJL6z3 = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            bcoboemnl2 = nxY6Wnl5;
            bcoboemnl3 = nxY6Wnl2;
            bcoboemnl4 = nxY6Wnl4;
            p8Co9j HFMOOd6dn42 = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, 100.0f, TimelineKeyframeEngine.ezDzCv6).ul9uLJUM(kYyJL6z3).HFMOOd6dn(0.01f);
            p8Co9j HFMOOd6dn52 = PoseTrack_ATPsxy9L.kYyJL6z(f8, arrayList5, TimelineKeyframeEngine.ezDzCv6, 100.0f).ul9uLJUM(kYyJL6z3).HFMOOd6dn(0.01f);
            f11 = (2.0f * min) / 12.0f;
            ArrayList arrayList312 = new ArrayList(312);
            i3 = 0;
            while (true) {
                float f382 = -min;
                float f392 = (i3 * f11) + f382;
                float f402 = min;
                i4 = 0;
                while (i4 < 12) {
                }
                bcoboemnl5 = nxY6Wnl3;
                bcoboemnl6 = nxY6Wnl;
                bcoboemnl7 = nxY6Wnl6;
                if (i3 != 12) {
                }
                i3++;
                min = f402;
                nxY6Wnl = bcoboemnl6;
                nxY6Wnl3 = bcoboemnl5;
                nxY6Wnl6 = bcoboemnl7;
            }
            a9wpCYS3.IlzY9q(arrayList312);
            obj3 = arrayList312;
            List list132 = (List) obj3;
            FillElement fillElement2 = K1RHrz.ezDzCv6;
            xxxbs82 = xxxbs8;
            xxxBs8 l844Z62 = xxxbs82.l844Z(fillElement2);
            NypfFTf4 = a9wpCYS3.NypfFTf();
            if (NypfFTf4 == ss1Var3) {
            }
            xxxBs8 l844Z72 = MediaCodec_X5PRUel.l844Z(l844Z62, (dLG4I) NypfFTf4);
            bcOBOeMNL bcoboemnl102 = bcoboemnl6;
            bcOBOeMNL bcoboemnl112 = bcoboemnl5;
            bcOBOeMNL bcoboemnl122 = bcoboemnl7;
            bcOBOeMNL bcoboemnl132 = bcoboemnl4;
            bcOBOeMNL bcoboemnl142 = bcoboemnl3;
            bcOBOeMNL bcoboemnl152 = bcoboemnl2;
            HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(nxY6Wnl72) | a9wpCYS3.HFMOOd6dn(nxY6Wnl82) | a9wpCYS3.HFMOOd6dn(nxY6Wnl92) | a9wpCYS3.HFMOOd6dn(bcoboemnl102) | a9wpCYS3.HFMOOd6dn(bcoboemnl112) | a9wpCYS3.HFMOOd6dn(bcoboemnl122) | a9wpCYS3.HFMOOd6dn(bcoboemnl132) | a9wpCYS3.HFMOOd6dn(bcoboemnl142) | a9wpCYS3.HFMOOd6dn(bcoboemnl152);
            NypfFTf5 = a9wpCYS3.NypfFTf();
            if (!HFMOOd6dn2) {
            }
            NypfFTf5 = new PoseTrack_bUYIO(nxY6Wnl72, nxY6Wnl82, nxY6Wnl92, bcoboemnl102, bcoboemnl92, bcoboemnl112, bcoboemnl122, bcoboemnl132, bcoboemnl142, bcoboemnl152);
            a9wpCYS3.IlzY9q(NypfFTf5);
            xxxBs8 f6rOkeW112 = PoseTrack_xSvDYbMr.f6rOkeW(l844Z72, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf5);
            dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM42 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
            hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW112);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM42);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS3.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
            ADIKda2 = a9wpCYS3.ADIKda(b8egqqp32) | a9wpCYS3.ADIKda(list132) | a9wpCYS3.ADIKda(arrayList292) | a9wpCYS3.ADIKda(oJUnVTXYQ) | ((i7 & 3670016) != 1048576) | a9wpCYS3.ADIKda(dkcvcxad32);
            NypfFTf6 = a9wpCYS3.NypfFTf();
            if (ADIKda2) {
            }
            am3nvof2 = am3nvof;
            f12 = f10;
            NypfFTf6 = new ddm1RwU(b8egqqp32, list132, arrayList292, oJUnVTXYQ, str, dkcvcxad32, bcoboemnl92);
            a9wpCYS3.IlzY9q(NypfFTf6);
            EffectDef_wUzRf.f6rOkeW(fillElement2, (dLG4I) NypfFTf6, a9wpCYS3, 6);
            if (f7o8vsdkc != null) {
            }
            long j82 = XcKdE5p6S.LjzdkTaiR;
            long kYyJL6z22 = EffectDef_swMCD5Wa.kYyJL6z(11);
            ZSYDwg6 zSYDwg62 = ZSYDwg6.K9OlLG;
            BJ6if9D7 bJ6if9D72 = BJ6if9D7.f6rOkeW;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            float f432 = UI_f7;
            xxxBs8 LyrUgTu42 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(bJ6if9D72.f6rOkeW(ag92vGOx12, djrprtrj2), f432);
            long j92 = XcKdE5p6S.QVd7WzeM;
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(LyrUgTu42, FLGa5.ezDzCv6(j92, 0.75f), kw71SC.whjgU(6.0f)), f432, f5);
            PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS3;
            int i252 = i2;
            PoseTrack_SOH0xex.whjgU(zvVt8V1ny, wZgCypW2, j82, kYyJL6z22, null, zSYDwg62, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS62, 1597824, 0, 262056);
            PoseTrack_A9wpCYS a9wpCYS72 = a9wpCYS62;
            if (am3nvof2.UgSSdblux) {
            }
            a9wpCYS4.VqSO4Lt(z3);
            a9wpCYS4.VqSO4Lt(true);
            a9wpCYS2 = a9wpCYS4;
        } else {
            a9wpCYS5.VIhQS3();
            a9wpCYS2 = a9wpCYS5;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final xxxBs8 xxxbs83 = xxxbs82;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: V3TkHEn
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    PoseTrack_m6rBuRHqC.UgSSdblux(aM3NVof.this, oJUnVTXYQ, xiow1c, f, j, Ads_z, str, dlg4i, xxxbs83, (PoseTrack_A9wpCYS) obj7, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final float VqSO4Lt(X2nRp x2nRp) {
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= size) {
                break;
            }
            NwW454 nwW454 = (NwW454) list.get(i);
            if (!nwW454.pCMOplmOO || !nwW454.ul9uLJUM) {
                i3 = 0;
            }
            i2 += i3;
            i++;
        }
        if (i2 >= 2) {
            long LyrUgTu = LyrUgTu(x2nRp, true);
            long LyrUgTu2 = LyrUgTu(x2nRp, false);
            int size2 = list.size();
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i4 = 0; i4 < size2; i4++) {
                NwW454 nwW4542 = (NwW454) list.get(i4);
                if (nwW4542.ul9uLJUM && nwW4542.pCMOplmOO) {
                    long j = nwW4542.ezDzCv6;
                    long HFMOOd6dn = GXIrryl0.HFMOOd6dn(nwW4542.HFMOOd6dn, LyrUgTu2);
                    long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j, LyrUgTu);
                    float ETXmI = ETXmI(HFMOOd6dn2) - ETXmI(HFMOOd6dn);
                    float l844Z = GXIrryl0.l844Z(GXIrryl0.pCMOplmOO(HFMOOd6dn2, HFMOOd6dn)) / 2.0f;
                    if (ETXmI > 180.0f) {
                        ETXmI -= 360.0f;
                    } else if (ETXmI < -180.0f) {
                        ETXmI += 360.0f;
                    }
                    f2 += ETXmI * l844Z;
                    f += l844Z;
                }
            }
            if (f != TimelineKeyframeEngine.ezDzCv6) {
                return f2 / f;
            }
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static final int YjE2wtb2(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static final ArrayList efpUr(eCD0vO1o ecd0vo1o, String str) {
        ecd0vo1o.getClass();
        str.getClass();
        HashSet hashSet = new HashSet();
        for (Zk6Q0Gjpq zk6Q0Gjpq : ecd0vo1o.whjgU) {
            String str2 = zk6Q0Gjpq.whjgU;
            String str3 = zk6Q0Gjpq.ezDzCv6;
            if (EffectDef_kpF3wsvz.efpUr(str2, str)) {
                hashSet.add(str3);
            }
            if (EffectDef_kpF3wsvz.efpUr(str3, str)) {
                hashSet.add(zk6Q0Gjpq.whjgU);
            }
        }
        List list = ecd0vo1o.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            fGWhN fgwhn = (fGWhN) obj;
            if (!EffectDef_kpF3wsvz.efpUr(fgwhn.f6rOkeW, str) && !hashSet.contains(fgwhn.f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void ezDzCv6(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        d1j8kzvbl v1apS;
        rZUCQ rzucq;
        Skjdi skjdi;
        Object obj;
        WcEWMG wcEWMG2 = wcEWMG;
        GkvO8DQb gkvO8DQb2 = gkvO8DQb;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        int i2 = i;
        gkvO8DQb2.getClass();
        a9wpCYS2.tGbU5au(1282506785);
        int i3 = 2;
        int i4 = (a9wpCYS2.HFMOOd6dn(wcEWMG2) ? 4 : 2) | i2 | (a9wpCYS2.ADIKda(gkvO8DQb2) ? 32 : 16);
        int i5 = 18;
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            bBuM7W7Q bbum7w7q = (bBuM7W7Q) gkvO8DQb2.QVd7WzeM.getValue();
            if (bbum7w7q == null) {
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                    return;
                } else {
                    rzucq = new rZUCQ(wcEWMG2, gkvO8DQb2, i2, 7);
                }
            } else {
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                boolean HFMOOd6dn = ((i4 & 14) == 4) | a9wpCYS2.HFMOOd6dn(gkvO8DQb2);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (HFMOOd6dn || NypfFTf == ss1Var) {
                    NypfFTf = new AdiWBdA(wcEWMG2, gkvO8DQb2);
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
                ListIterator listIterator = wcEWMG2.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    skjdi = null;
                    if (!l3yuamda6.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, bbum7w7q.f6rOkeW)) {
                            break;
                        }
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj;
                eCD0vO1o ecd0vo1o = wrzndvw != null ? wrzndvw.VqSO4Lt : null;
                fGWhN ezDzCv6 = ecd0vo1o != null ? ecd0vo1o.ezDzCv6(bbum7w7q.whjgU) : null;
                if (wrzndvw == null || ecd0vo1o == null || ezDzCv6 == null) {
                    a9wpCYS2.rinpGNjq6(-869030620);
                    boolean ADIKda = a9wpCYS2.ADIKda(gkvO8DQb) | a9wpCYS2.HFMOOd6dn(bbum7w7q);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new EoC7Goa(gkvO8DQb, bbum7w7q, skjdi, 1);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf2, bbum7w7q);
                    a9wpCYS2.VqSO4Lt(false);
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        return;
                    } else {
                        rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 8);
                    }
                } else {
                    a9wpCYS2.rinpGNjq6(-883903583);
                    a9wpCYS2.VqSO4Lt(false);
                    boolean ADIKda2 = a9wpCYS2.ADIKda(gkvO8DQb2);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (ADIKda2 || NypfFTf3 == ss1Var) {
                        NypfFTf3 = new fwjMbrFke(gkvO8DQb2, 3);
                        a9wpCYS2.IlzY9q(NypfFTf3);
                    }
                    OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf3;
                    EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(1180821609, new CxhWm2f8(oeH2scV0n, clntcv2m, i5, Ads_b), a9wpCYS2), null, null, EffectDef_ahYTF0COw.ABtCvv(-1383522963, new anaFe(clntcv2m, ezDzCv6, i3), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(-2024609106, new PoseTrack_znJznJ(efpUr(ecd0vo1o, ezDzCv6.f6rOkeW), clntcv2m, ezDzCv6, oeH2scV0n, wcEWMG2, adiWBdA, gkvO8DQb2, wrzndvw), a9wpCYS2), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102432816, 0, 16028);
                    a9wpCYS2 = a9wpCYS;
                    wcEWMG2 = wcEWMG;
                    gkvO8DQb2 = gkvO8DQb;
                    i2 = i;
                }
            }
            v1apS.ul9uLJUM = rzucq;
        }
        a9wpCYS2.VIhQS3();
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            rzucq = new rZUCQ(wcEWMG2, gkvO8DQb2, i2, 9);
            v1apS.ul9uLJUM = rzucq;
        }
    }

    public static final void f6rOkeW(String str, String str2, String str3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(1120281061);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str3) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            uTZMx f6rOkeW = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str + "  " + str2, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 24960, 241578);
            PoseTrack_SOH0xex.whjgU(str3, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i2 >> 6) & 14) | 1597824, 24576, 245674);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new envckJ(str, str2, str3, i, 4);
        }
    }

    public static boolean j8bBm6Bc(int i) {
        return i + (-1) != 0 ? !ec1.f6rOkeW() || ec1.whjgU().booleanValue() : !ec1.f6rOkeW();
    }

    public static final DataModel_yluye kYyJL6z(float f, float f2, fGWhN fgwhn, fGWhN fgwhn2, float f3, float f4, float f5, float f6) {
        float UI_f7 = 2.0f * f5;
        float f8 = f3 - UI_f7;
        float Ads_f9 = f4 - UI_f7;
        float f10 = f8 > TimelineKeyframeEngine.ezDzCv6 ? (f - f5) / f8 : 0.5f;
        float f11 = Ads_f9 > TimelineKeyframeEngine.ezDzCv6 ? 1.0f - ((f2 - f5) / Ads_f9) : 0.5f;
        DataModel_yluye O6GpiiET = O6GpiiET(fgwhn.l844Z, fgwhn2.l844Z, fgwhn, fgwhn2, f3, f4, f5);
        return new DataModel_yluye(Float.valueOf((f6 <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f - ((Number) O6GpiiET.ADIKda).floatValue()) > f6) ? v1apS(f10, fgwhn) : fgwhn.l844Z), Float.valueOf((f6 <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f2 - ((Number) O6GpiiET.AAWjF6fH).floatValue()) > f6) ? v1apS(f11, fgwhn2) : fgwhn2.l844Z));
    }

    public static final void l844Z(final WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, final wrznDVW wrzndvw, final ArrayList arrayList, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        WcEWMG wcEWMG2;
        GkvO8DQb gkvO8DQb2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        final List list;
        fGWhN fgwhn;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(384388059);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(arrayList) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            if (arrayList.isEmpty()) {
                list = iSrlW8ZYG.ADIKda;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                    wrznDVW wrzndvw2 = (wrznDVW) yluyeVar.ADIKda;
                    fGWhN fgwhn2 = (fGWhN) yluyeVar.AAWjF6fH;
                    String str = wrzndvw2.f6rOkeW;
                    if (linkedHashMap.get(str) == null) {
                        linkedHashMap.put(str, wrzndvw2);
                    }
                    String str2 = wrzndvw2.f6rOkeW;
                    Object obj2 = hashMap.get(str2);
                    if (obj2 == null) {
                        obj2 = new HashMap();
                        hashMap.put(str2, obj2);
                    }
                    ((Map) obj2).put(fgwhn2.f6rOkeW, fgwhn2);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str3 = (String) entry.getKey();
                    wrznDVW wrzndvw3 = (wrznDVW) entry.getValue();
                    eCD0vO1o ecd0vo1o = wrzndvw3.VqSO4Lt;
                    List<Zk6Q0Gjpq> list2 = ecd0vo1o != null ? ecd0vo1o.whjgU : null;
                    if (list2 == null || list2.isEmpty()) {
                        i2 = i2;
                    } else {
                        HashMap hashMap2 = (HashMap) hashMap.get(str3);
                        if (hashMap2 != null) {
                            HashSet hashSet = new HashSet();
                            for (Zk6Q0Gjpq zk6Q0Gjpq : list2) {
                                fGWhN fgwhn3 = (fGWhN) hashMap2.get(zk6Q0Gjpq.whjgU);
                                if (fgwhn3 != null && (fgwhn = (fGWhN) hashMap2.get(zk6Q0Gjpq.ezDzCv6)) != null) {
                                    int i4 = i2;
                                    if (!EffectDef_kpF3wsvz.efpUr(fgwhn3.f6rOkeW, fgwhn.f6rOkeW) && hashSet.add(zk6Q0Gjpq.f6rOkeW)) {
                                        arrayList2.add(new g6fCUgsZt(wrzndvw3, zk6Q0Gjpq, fgwhn3, fgwhn));
                                    }
                                    i2 = i4;
                                }
                            }
                        }
                    }
                }
                list = arrayList2;
            }
            int i5 = i2;
            if (list.isEmpty()) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i6 = 1;
                    hZG6iE9 = new HZG6iE9(wcEWMG, gkvO8DQb, wrzndvw, arrayList, i, i6) { // from class: G3Qju9m
                        public final /* synthetic */ WcEWMG AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ wrznDVW ETXmI;
                        public final /* synthetic */ GkvO8DQb QVd7WzeM;
                        public final /* synthetic */ ArrayList yzolvGg;

                        {
                            this.ADIKda = i6;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj3, Object obj4) {
                            int i7 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i7) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    PoseTrack_m6rBuRHqC.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    PoseTrack_m6rBuRHqC.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            wcEWMG2 = wcEWMG;
            gkvO8DQb2 = gkvO8DQb;
            boolean HFMOOd6dn = ((i5 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new AdiWBdA(wcEWMG2, gkvO8DQb2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            final boolean Ads_z = gkvO8DQb2.f6rOkeW() != null;
            final long HFMOOd6dn2 = wcEWMG2.UgSSdblux.HFMOOd6dn();
            AudioDecodeAAC_Merged.f6rOkeW(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), null, EffectDef_ahYTF0COw.ABtCvv(1743526853, new GDlMcAC() { // from class: IrFdsJ
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj3;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ipx7e8r.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    byte Ads_b = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        float f = ((zoc2E) Timeline_vOY1MgJ.BeCsUfuE(new zoc2E(150.0f), new zoc2E(ipx7e8r.ezDzCv6() * 0.6f))).ADIKda;
                        xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, 7);
                        uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH, aeKBw8qF.ul9uLJUM, 998586904, list);
                        while (qLct9R1Ik2.hasNext()) {
                            g6fCUgsZt g6fcugszt = (g6fCUgsZt) qLct9R1Ik2.next();
                            a9wpCYS2.QsFrG(493714177, a9wpCYS2.Nz1TwXGk(g6fcugszt.f6rOkeW.f6rOkeW, g6fcugszt.whjgU.f6rOkeW));
                            PoseTrack_m6rBuRHqC.ul9uLJUM(adiWBdA, g6fcugszt, !EffectDef_kpF3wsvz.efpUr(g6fcugszt.f6rOkeW.f6rOkeW, wrzndvw.f6rOkeW), HFMOOd6dn2, !Ads_z, f, a9wpCYS2, 0);
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 3078, 6);
        } else {
            wcEWMG2 = wcEWMG;
            gkvO8DQb2 = gkvO8DQb;
            a9wpCYS.VIhQS3();
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final int i7 = 0;
            final WcEWMG wcEWMG3 = wcEWMG2;
            final GkvO8DQb gkvO8DQb3 = gkvO8DQb2;
            hZG6iE9 = new HZG6iE9(wcEWMG3, gkvO8DQb3, wrzndvw, arrayList, i, i7) { // from class: G3Qju9m
                public final /* synthetic */ WcEWMG AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ wrznDVW ETXmI;
                public final /* synthetic */ GkvO8DQb QVd7WzeM;
                public final /* synthetic */ ArrayList yzolvGg;

                {
                    this.ADIKda = i7;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    int i72 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i72) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            PoseTrack_m6rBuRHqC.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            PoseTrack_m6rBuRHqC.l844Z(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static void lfEweIeJ(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final BHy6AwzFX nccOKIk2y(bY81JwVKU by81jwvku, String str, boolean Ads_z) {
        Cursor QVd7WzeM = by81jwvku.QVd7WzeM(new ka1(H6OWkXZ5h.VqSO4Lt("PRAGMA index_xinfo(`", str, "`)"), 2));
        try {
            int columnIndex = QVd7WzeM.getColumnIndex("seqno");
            int columnIndex2 = QVd7WzeM.getColumnIndex("cid");
            int columnIndex3 = QVd7WzeM.getColumnIndex("name");
            int columnIndex4 = QVd7WzeM.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (QVd7WzeM.moveToNext()) {
                    if (QVd7WzeM.getInt(columnIndex2) >= 0) {
                        int i = QVd7WzeM.getInt(columnIndex);
                        String string = QVd7WzeM.getString(columnIndex3);
                        String str2 = QVd7WzeM.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i);
                        string.getClass();
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection values = treeMap.values();
                values.getClass();
                List ChGta = BVWVeKmIb.ChGta(values);
                Collection values2 = treeMap2.values();
                values2.getClass();
                BHy6AwzFX bHy6AwzFX = new BHy6AwzFX(str, Ads_z, ChGta, BVWVeKmIb.ChGta(values2));
                QVd7WzeM.close();
                return bHy6AwzFX;
            }
            QVd7WzeM.close();
            return null;
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x026a, code lost:
    
        if (UI_r6 == r5) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02a4, code lost:
    
        if (r5 == r4) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(final UI_un0 un0Var, Object obj, dLG4I dlg4i, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        boolean Ads_z;
        Object obj2;
        Object obj3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        un0Var.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(711884571);
        int i3 = i | (a9wpCYS2.ADIKda(un0Var) ? 4 : 2) | (a9wpCYS2.ADIKda(obj) ? 32 : 16) | (a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS2.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS2.UgSSdblux(j2) ? 16384 : 8192);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            wrznDVW wrzndvw = (wrznDVW) un0Var.AAWjF6fH;
            List list = wrzndvw.wZgCypW;
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
            LRzXLP lRzXLP = ynf4kkn != null ? ynf4kkn.K9OlLG : null;
            uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            LRzXLP lRzXLP2 = lRzXLP;
            PoseTrack_SOH0xex.whjgU(clntcv2m.wb4yn3(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            String ijnPjP = clntcv2m.ijnPjP();
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else {
                    if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) it.next()).f6rOkeW, lRzXLP2 != null ? lRzXLP2.f6rOkeW : null)) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            int i5 = i4 + 1;
            List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(clntcv2m.mvyHz1wj());
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((l7wYZH) it2.next()).whjgU);
            }
            ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList, LjzdkTaiR);
            boolean ADIKda = a9wpCYS.ADIKda(un0Var) | a9wpCYS.ADIKda(list);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (ADIKda || NypfFTf == obj4) {
                NypfFTf = new Graphics_HFC7p(un0Var, 24, list);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_uQ1bq0.ezDzCv6(ijnPjP, i5, UwABhz, (dLG4I) NypfFTf, false, false, false, null, false, false, null, null, a9wpCYS, 0, 0, 4080);
            a9wpCYS2 = a9wpCYS;
            if (list.isEmpty()) {
                a9wpCYS2.rinpGNjq6(-1903174236);
                i2 = 1125781457;
                PoseTrack_SOH0xex.whjgU(clntcv2m.OJBakbOE(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                Ads_z = false;
            } else {
                i2 = 1125781457;
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(1125781457);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            if (lRzXLP2 != null && !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) it3.next()).f6rOkeW, lRzXLP2.f6rOkeW)) {
                        a9wpCYS2.rinpGNjq6(1131307734);
                        String wPRFmy = clntcv2m.wPRFmy();
                        boolean z2 = lRzXLP2.whjgU;
                        boolean ADIKda2 = a9wpCYS2.ADIKda(un0Var);
                        Object NypfFTf2 = a9wpCYS2.NypfFTf();
                        if (ADIKda2) {
                            obj2 = obj4;
                        } else {
                            obj2 = obj4;
                        }
                        final int i6 = Ads_z ? 1 : 0;
                        NypfFTf2 = new dLG4I() { // from class: kct5xI2l
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj5) {
                                int i7 = i6;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                UI_un0 un0Var2 = un0Var;
                                boolean booleanValue = ((Boolean) obj5).booleanValue();
                                switch (i7) {
                                    case 0:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(21, booleanValue), 7));
                                        break;
                                    case 1:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(20, booleanValue), 7));
                                        break;
                                    default:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(22, booleanValue), 7));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf2);
                        Object obj5 = obj2;
                        PoseTrack_uQ1bq0.l844Z(wPRFmy, z2, (dLG4I) NypfFTf2, false, false, false, null, false, false, null, null, a9wpCYS2, 0, 2040);
                        String cVbEQKrjg = clntcv2m.cVbEQKrjg();
                        boolean z3 = lRzXLP2.ezDzCv6;
                        boolean ADIKda3 = a9wpCYS2.ADIKda(un0Var);
                        Object NypfFTf3 = a9wpCYS2.NypfFTf();
                        if (ADIKda3) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj5;
                        }
                        final int i7 = 1;
                        NypfFTf3 = new dLG4I() { // from class: kct5xI2l
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj52) {
                                int i72 = i7;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                UI_un0 un0Var2 = un0Var;
                                boolean booleanValue = ((Boolean) obj52).booleanValue();
                                switch (i72) {
                                    case 0:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(21, booleanValue), 7));
                                        break;
                                    case 1:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(20, booleanValue), 7));
                                        break;
                                    default:
                                        ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(22, booleanValue), 7));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf3);
                        Object obj6 = obj3;
                        PoseTrack_uQ1bq0.l844Z(cVbEQKrjg, z3, (dLG4I) NypfFTf3, false, false, false, null, false, false, null, null, a9wpCYS2, 0, 2040);
                        String ClBsewQ = clntcv2m.ClBsewQ();
                        boolean Ads_z4 = lRzXLP2.ul9uLJUM;
                        boolean ADIKda4 = a9wpCYS2.ADIKda(un0Var);
                        Object NypfFTf4 = a9wpCYS2.NypfFTf();
                        if (ADIKda4 || NypfFTf4 == obj6) {
                            final int Ads_i8 = 2;
                            NypfFTf4 = new dLG4I() { // from class: kct5xI2l
                                @Override // defpackage.dLG4I
                                public final Object invoke(Object obj52) {
                                    int i72 = Ads_i8;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    UI_un0 un0Var2 = un0Var;
                                    boolean booleanValue = ((Boolean) obj52).booleanValue();
                                    switch (i72) {
                                        case 0:
                                            ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(21, booleanValue), 7));
                                            break;
                                        case 1:
                                            ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(20, booleanValue), 7));
                                            break;
                                        default:
                                            ((dLG4I) un0Var2.ETXmI).invoke(new kk20T(new tWZdrgNAJ(22, booleanValue), 7));
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS2.IlzY9q(NypfFTf4);
                        }
                        PoseTrack_uQ1bq0.l844Z(ClBsewQ, Ads_z4, (dLG4I) NypfFTf4, false, false, false, null, false, false, null, null, a9wpCYS2, 0, 2040);
                        EffectDef_rFNUJbAal.ul9uLJUM((List) un0Var.QVd7WzeM, obj, dlg4i, j, j2, null, 0, null, a9wpCYS, i3 & 65520, 224);
                        a9wpCYS2 = a9wpCYS;
                        Ads_z = false;
                        a9wpCYS2.VqSO4Lt(Ads_z);
                        a9wpCYS2.VqSO4Lt(true);
                    }
                }
            }
            a9wpCYS2.rinpGNjq6(i2);
            a9wpCYS2.VqSO4Lt(Ads_z);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new prEQb(un0Var, obj, dlg4i, j, j2, i);
        }
    }

    public static final float qLct9R1Ik(X2nRp x2nRp) {
        float wZgCypW = wZgCypW(x2nRp, true);
        float wZgCypW2 = wZgCypW(x2nRp, false);
        if (wZgCypW == TimelineKeyframeEngine.ezDzCv6 || wZgCypW2 == TimelineKeyframeEngine.ezDzCv6) {
            return 1.0f;
        }
        return wZgCypW / wZgCypW2;
    }

    public static void rDKpR1() {
        Log.isLoggable("InstallReferrerClient", 2);
    }

    public static final float rGxYDgGQl(float f, float f2, float f3) {
        float min = Math.min(f2, f3);
        float max = Math.max(f2, f3) - min;
        if (max <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
            return 0.5f;
        }
        return EffectDef_p54LN8d.j8bBm6Bc((f - min) / max, TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }

    public static boolean rj2oTU(String str) {
        Rlrjx rlrjx = so0X0XY.f6rOkeW;
        Set<mTRd7Pzs5> unmodifiableSet = Collections.unmodifiableSet(mTRd7Pzs5.ezDzCv6);
        HashSet hashSet = new HashSet();
        for (mTRd7Pzs5 mtrd7pzs5 : unmodifiableSet) {
            if (mtrd7pzs5.f6rOkeW.equals(str)) {
                hashSet.add(mtrd7pzs5);
            }
        }
        if (hashSet.isEmpty()) {
            MLInfer_w0AmcI.QVd7WzeM("Unknown feature ".concat(str));
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            mTRd7Pzs5 mtrd7pzs52 = (mTRd7Pzs5) it.next();
            if (mtrd7pzs52.f6rOkeW() || mtrd7pzs52.whjgU()) {
                return true;
            }
        }
        return false;
    }

    public static final List u7AVZt5(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            string.getClass();
            String string2 = cursor.getString(columnIndex4);
            string2.getClass();
            yzolvGg.add(new GbrZj2n(string, i, string2, i2));
        }
        return BVWVeKmIb.kpJ6UDC(Timeline_xc1.AAWjF6fH(yzolvGg));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f6, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r2.NypfFTf(), java.lang.Integer.valueOf(r3)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(final AdiWBdA adiWBdA, g6fCUgsZt g6fcugszt, final boolean Ads_z, final long j, final boolean z2, final float f, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        fGWhN fgwhn;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        KJ6awnFR5 kJ6awnFR5;
        clnTCv2M clntcv2m;
        String str;
        Ag92vGOx1 ag92vGOx1;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2;
        fGWhN fgwhn2;
        g6fCUgsZt g6fcugszt2 = g6fcugszt;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(1568686004);
        int i2 = i | (a9wpCYS3.ADIKda(adiWBdA) ? 4 : 2) | (a9wpCYS3.ADIKda(g6fcugszt2) ? 32 : 16) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS3.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS3.pCMOplmOO(z2) ? 16384 : 8192) | (a9wpCYS3.ul9uLJUM(f) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS3.EdgpIq(i2 & 1, (i2 & 74899) != 74898)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            wrznDVW wrzndvw = g6fcugszt2.f6rOkeW;
            fGWhN fgwhn3 = g6fcugszt2.ul9uLJUM;
            String str2 = fgwhn3.whjgU;
            fGWhN fgwhn4 = g6fcugszt2.ezDzCv6;
            String str3 = fgwhn4.whjgU;
            float UgSSdblux = adiWBdA.UgSSdblux(wrzndvw, fgwhn4, j);
            float UgSSdblux2 = adiWBdA.UgSSdblux(wrzndvw, fgwhn3, j);
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux3);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8) {
                fgwhn = fgwhn4;
            } else {
                fgwhn = fgwhn4;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi4);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH);
            fGWhN fgwhn5 = fgwhn;
            g6fcugszt2 = g6fcugszt;
            whjgU(adiWBdA, g6fcugszt2, UgSSdblux, UgSSdblux2, z2, f, clntcv2m2.nxY6Wnl(str3, str2), a9wpCYS3, i2 & 516222);
            xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f, true), f), TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 0);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, qLct9R1Ik);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg2);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH2);
            if (Ads_z) {
                a9wpCYS3.rinpGNjq6(641359775);
                str = str2;
                b4nhmkOZi = b4nhmkOZi2;
                clntcv2m = clntcv2m2;
                kJ6awnFR5 = kJ6awnFR52;
                ag92vGOx1 = ag92vGOx12;
                fgwhn2 = fgwhn3;
                PoseTrack_SOH0xex.whjgU(clntcv2m2.YGS7NA(pE6DD.ul9uLJUM(wrzndvw)), null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(9), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS3, 1597824, 24960, 241578);
                a9wpCYS2 = a9wpCYS3;
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 2.0f));
                z3 = false;
            } else {
                b4nhmkOZi = b4nhmkOZi2;
                kJ6awnFR5 = kJ6awnFR52;
                clntcv2m = clntcv2m2;
                str = str2;
                ag92vGOx1 = ag92vGOx12;
                z3 = false;
                a9wpCYS2 = a9wpCYS3;
                fgwhn2 = fgwhn3;
                a9wpCYS2.rinpGNjq6(635064884);
            }
            a9wpCYS2.VqSO4Lt(z3);
            f6rOkeW("↔", str3, LjzdkTaiR(UgSSdblux, fgwhn5), a9wpCYS2, 6);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            f6rOkeW("↕", str, LjzdkTaiR(UgSSdblux2, fgwhn2), a9wpCYS2, 6);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, new LayoutWeightElement(1.0f, true));
            xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.rj2oTU, false);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux4);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
            PKZt48 wDcZsq = EffectDef_vg0.wDcZsq();
            String oJkJtN = clntcv2m.oJkJtN();
            long j2 = XcKdE5p6S.nxY6Wnl;
            boolean ADIKda = a9wpCYS2.ADIKda(adiWBdA) | a9wpCYS2.ADIKda(g6fcugszt2);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new NjTMcn(adiWBdA, 10, g6fcugszt2);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
            EffectDef_p54LN8d.ezDzCv6(wDcZsq, oJkJtN, z2, j2, 32.0f, (OeH2scV0n) NypfFTf, a9wpCYS4, ((i2 >> 6) & 896) | 27648, 0);
            a9wpCYS3 = a9wpCYS4;
            x81uH1X.qLct9R1Ik(a9wpCYS3, true, true, true);
        } else {
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS3.v1apS();
        if (v1apS != null) {
            final g6fCUgsZt g6fcugszt3 = g6fcugszt2;
            v1apS.ul9uLJUM = new HZG6iE9(g6fcugszt3, Ads_z, j, z2, f, i) { // from class: EP9FB0tK
                public final /* synthetic */ g6fCUgsZt AAWjF6fH;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ float LyrUgTu;
                public final /* synthetic */ boolean QVd7WzeM;
                public final /* synthetic */ boolean yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    PoseTrack_m6rBuRHqC.ul9uLJUM(AdiWBdA.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final float v1apS(float f, fGWhN fgwhn) {
        float f2 = fgwhn.ezDzCv6;
        float f3 = fgwhn.ul9uLJUM;
        float min = Math.min(f2, f3);
        float max = Math.max(f2, f3);
        if (Math.abs(v9PYFr2V.whjgU(max, min, Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f) : 0.5f, min)) > Float.MAX_VALUE) {
            return fgwhn.l844Z;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(ModelVideoImportPipeline.JYycKj(r5 * UI_r6) / PoseTrack_HQZUzW.LjzdkTaiR(PoseTrack_HQZUzW.wG8XtF(fgwhn)), min, max);
    }

    public static final G47j96X wDcZsq(HCC68jVF hCC68jVF) {
        G47j96X qLct9R1Ik = Timeline_lEaEuxc.qLct9R1Ik(hCC68jVF);
        long YjE2wtb2 = hCC68jVF.YjE2wtb2(qLct9R1Ik.ul9uLJUM());
        float f = qLct9R1Ik.ezDzCv6;
        float f2 = qLct9R1Ik.ul9uLJUM;
        return PoseTrack_RG1xsfDXV.f6rOkeW(YjE2wtb2, hCC68jVF.YjE2wtb2((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)));
    }

    public static final void wG8XtF(ArrayList arrayList, String str, float f) {
        int JYycKj;
        String str2;
        if (Math.abs(f) > Float.MAX_VALUE || (JYycKj = ModelVideoImportPipeline.JYycKj(f)) == 0) {
            return;
        }
        if (JYycKj > 0) {
            str2 = lwH0w.pCMOplmOO(JYycKj, "+");
        } else if (JYycKj < 0) {
            str2 = "−" + (-JYycKj);
        } else {
            str2 = "0";
        }
        arrayList.add(str + " " + str2);
    }

    public static final float wZgCypW(X2nRp x2nRp, boolean Ads_z) {
        long LyrUgTu = LyrUgTu(x2nRp, Ads_z);
        boolean ul9uLJUM = GXIrryl0.ul9uLJUM(LyrUgTu, 9205357640488583168L);
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (ul9uLJUM) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            NwW454 nwW454 = (NwW454) list.get(i2);
            if (nwW454.ul9uLJUM && nwW454.pCMOplmOO) {
                i++;
                f = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(Ads_z ? nwW454.ezDzCv6 : nwW454.HFMOOd6dn, LyrUgTu)) + f;
            }
        }
        return f / i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
    
        if (r7 == UI_r6) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(AdiWBdA adiWBdA, final g6fCUgsZt g6fcugszt, final float f, final float f2, boolean Ads_z, float f3, String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        ss1 ss1Var;
        long j;
        ss1 ss1Var2;
        ss1 ss1Var3;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        final bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        a9wpCYS.tGbU5au(-1164782660);
        int i2 = i | (a9wpCYS.ADIKda(adiWBdA) ? 4 : 2) | (a9wpCYS.ADIKda(g6fcugszt) ? 32 : 16) | (a9wpCYS.ul9uLJUM(f) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f2) ? 2048 : 1024) | (a9wpCYS.pCMOplmOO(Ads_z) ? 16384 : 8192) | (a9wpCYS.ul9uLJUM(f3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            K77fg k77fg = (K77fg) a9wpCYS.QVd7WzeM(RyRPy.ETXmI);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(adiWBdA, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(g6fcugszt, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f2), a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(Ads_z), a9wpCYS);
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(k77fg, a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var4 = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var4) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf;
            final long j2 = XcKdE5p6S.rGxYDgGQl;
            final long j3 = XcKdE5p6S.vnhhF08tq;
            final long j4 = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf;
            final long j5 = XcKdE5p6S.nccOKIk2y;
            tjvwl whjgU = kw71SC.whjgU(10.0f);
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, f3), whjgU);
            if (((Boolean) bcoboemnl6.getValue()).booleanValue()) {
                ss1Var = ss1Var4;
                j = Timeline_an1.HyZdy(0.06f, XcKdE5p6S.wZgCypW, XcKdE5p6S.LjzdkTaiR);
            } else {
                ss1Var = ss1Var4;
                j = XcKdE5p6S.wZgCypW;
            }
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, EffectDef_vg0.l844Z), 1.0f, j2, whjgU);
            boolean z2 = (3670016 & i2) == 1048576;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2) {
                ss1Var2 = ss1Var;
            } else {
                ss1Var2 = ss1Var;
            }
            NypfFTf2 = new dJXlO9avQ(str, 2);
            a9wpCYS.IlzY9q(NypfFTf2);
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(K9OlLG, false, (dLG4I) NypfFTf2);
            boolean ADIKda = a9wpCYS.ADIKda(g6fcugszt) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | a9wpCYS.UgSSdblux(j4);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf3 == ss1Var2) {
                a9wpCYS2 = a9wpCYS;
                ss1Var3 = ss1Var2;
                bcoboemnl = nxY6Wnl5;
                bcoboemnl2 = nxY6Wnl3;
                bcoboemnl3 = nxY6Wnl4;
                bcoboemnl4 = bcoboemnl6;
                bcoboemnl5 = nxY6Wnl6;
                dLG4I dlg4i = new dLG4I() { // from class: Dcx1th1IE
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        g6fCUgsZt g6fcugszt2 = g6fcugszt;
                        fGWhN fgwhn = g6fcugszt2.ul9uLJUM;
                        fGWhN fgwhn2 = g6fcugszt2.ezDzCv6;
                        GH189hEdB gH189hEdB = (GH189hEdB) obj;
                        gH189hEdB.getClass();
                        float JYycKj = gH189hEdB.JYycKj(12.0f);
                        float f4 = JYycKj * 2.0f;
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - f4;
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - f4;
                        float JYycKj2 = gH189hEdB.JYycKj(1.0f);
                        int i3 = 0;
                        while (i3 < 5) {
                            float f5 = i3;
                            float f6 = ((f5 * intBitsToFloat2) / 4.0f) + JYycKj;
                            long floatToRawIntBits = Float.floatToRawIntBits(((intBitsToFloat * f5) / 4.0f) + JYycKj);
                            int i4 = i3;
                            long j6 = j2;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j6, (Float.floatToRawIntBits(r9) << 32) | (Float.floatToRawIntBits(JYycKj) & 4294967295L), (Float.floatToRawIntBits(JYycKj + intBitsToFloat2) & 4294967295L) | (floatToRawIntBits << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j6, (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(JYycKj + intBitsToFloat) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            i3 = i4 + 1;
                        }
                        DataModel_yluye O6GpiiET = PoseTrack_m6rBuRHqC.O6GpiiET(fgwhn2.l844Z, fgwhn.l844Z, fgwhn2, fgwhn, Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)), JYycKj);
                        float floatValue = ((Number) O6GpiiET.ADIKda).floatValue();
                        float floatValue2 = ((Number) O6GpiiET.AAWjF6fH).floatValue();
                        long j7 = j3;
                        long ezDzCv6 = FLGa5.ezDzCv6(j7, 0.55f);
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L) | (Float.floatToRawIntBits(floatValue) << 32);
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                        GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv6, floatToRawIntBits2, (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(floatValue) << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(j7, 0.55f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.nRQYckxJL(gH189hEdB, j7, gH189hEdB.JYycKj(3.0f), (Float.floatToRawIntBits(floatValue) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        DataModel_yluye O6GpiiET2 = PoseTrack_m6rBuRHqC.O6GpiiET(f, f2, fgwhn2, fgwhn, Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)), JYycKj);
                        float floatValue3 = ((Number) O6GpiiET2.ADIKda).floatValue();
                        float floatValue4 = ((Number) O6GpiiET2.AAWjF6fH).floatValue();
                        long floatToRawIntBits3 = (Float.floatToRawIntBits(floatValue3) << 32) | (Float.floatToRawIntBits(floatValue4) & 4294967295L);
                        long j8 = j4;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(j8, 0.4f), (Float.floatToRawIntBits(floatValue) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L), floatToRawIntBits3, gH189hEdB.JYycKj(2.0f), 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                            GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(j8, 0.18f), gH189hEdB.JYycKj(18.0f), floatToRawIntBits3, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        }
                        GH189hEdB.nRQYckxJL(gH189hEdB, j8, gH189hEdB.JYycKj(8.0f), floatToRawIntBits3, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        GH189hEdB.nRQYckxJL(gH189hEdB, j5, gH189hEdB.JYycKj(2.5f), floatToRawIntBits3, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS2.IlzY9q(dlg4i);
                NypfFTf3 = dlg4i;
            } else {
                a9wpCYS2 = a9wpCYS;
                ss1Var3 = ss1Var2;
                bcoboemnl = nxY6Wnl5;
                bcoboemnl2 = nxY6Wnl3;
                bcoboemnl3 = nxY6Wnl4;
                bcoboemnl4 = bcoboemnl6;
                bcoboemnl5 = nxY6Wnl6;
            }
            xxxBs8 f6rOkeW2 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(f6rOkeW, (dLG4I) NypfFTf3);
            bcOBOeMNL bcoboemnl7 = bcoboemnl2;
            bcOBOeMNL bcoboemnl8 = bcoboemnl3;
            bcOBOeMNL bcoboemnl9 = bcoboemnl5;
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.HFMOOd6dn(bcoboemnl7) | a9wpCYS2.HFMOOd6dn(bcoboemnl8) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn || NypfFTf4 == ss1Var3) {
                NypfFTf4 = new PoseTrack_OXLWpvpDx(bcoboemnl, nxY6Wnl2, bcoboemnl7, bcoboemnl8, bcoboemnl4, bcoboemnl9, nxY6Wnl);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW2, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf4), a9wpCYS2, 0);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new mZn8fE2RP(adiWBdA, g6fcugszt, f, f2, Ads_z, f3, str, i);
        }
    }

    public static final long yzolvGg(R2Q1MD r2q1md) {
        int ordinal = r2q1md.ordinal();
        if (ordinal == 0) {
            return XcKdE5p6S.efpUr;
        }
        if (ordinal == 1) {
            return XcKdE5p6S.LjzdkTaiR;
        }
        if (ordinal == 2) {
            return XcKdE5p6S.rDKpR1;
        }
        Analytics_hLre3N.ADIKda();
        return 0L;
    }
}
