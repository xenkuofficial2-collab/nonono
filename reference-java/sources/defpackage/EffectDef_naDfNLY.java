package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_naDfNLY {
    public static final float f6rOkeW = 64.0f;
    public static PKZt48 whjgU;

    public static Parcelable AAWjF6fH(Parcel parcel, int i, Parcelable.Creator creator) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + JDp16);
        return parcelable;
    }

    public static byte[] ADIKda(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + JDp16);
        return createByteArray;
    }

    public static void BeCsUfuE(Parcel parcel, int i, int i2) {
        int JDp16 = JDp16(parcel, i);
        if (JDp16 == i2) {
            return;
        }
        String hexString = Integer.toHexString(JDp16);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(JDp16).length() + 4 + 1);
        cJndfciT.O6GpiiET(i2, JDp16, "Expected size ", " got ", sb);
        throw new FVZOGnye(lwH0w.LyrUgTu(" (0x", hexString, ")", sb), parcel);
    }

    public static boolean DeqBrqJkz(String str) {
        if (str == null || !str.startsWith("omid-native")) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (!"omid-native".equals(parse.getScheme())) {
                return false;
            }
            try {
                String queryParameter = parse.getQueryParameter("method");
                if (TextUtils.isEmpty(queryParameter)) {
                    parse.toString();
                    return true;
                }
                if (queryParameter.hashCode() != -1407254715 || !queryParameter.equals("attest")) {
                    return true;
                }
                HashMap hashMap = new HashMap();
                for (String str2 : parse.getQueryParameterNames()) {
                    hashMap.put(str2, parse.getQueryParameter(str2));
                }
                try {
                    EffectDef_QiFiuoIc.ETXmI(js0.AAWjF6fH.ADIKda.getApplicationContext(), (String) hashMap.get("mechanism"), new yc0(hashMap));
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            } catch (Exception unused2) {
                new StringBuilder(String.valueOf(parse.toString()).length() + 44);
                return true;
            }
        } catch (Exception unused3) {
            return false;
        }
    }

    public static String[] ETXmI(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + JDp16);
        return createStringArray;
    }

    public static Cetqj1k8j HFMOOd6dn(long j, long j2, long j3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j4 = FLGa5.yzolvGg;
        long j5 = (i & 4) != 0 ? j4 : j2;
        AuZolZg1 auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
        Cetqj1k8j cetqj1k8j = auZolZg1.QsFrG;
        if (cetqj1k8j == null) {
            Cetqj1k8j cetqj1k8j2 = new Cetqj1k8j(frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.f6rOkeW), frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.ezDzCv6), frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.whjgU), frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.l844Z), frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.UgSSdblux), frhJOs.ezDzCv6(auZolZg1, EffectDef_AzTh91e.ul9uLJUM));
            auZolZg1.QsFrG = cetqj1k8j2;
            cetqj1k8j = cetqj1k8j2;
        }
        long j6 = cetqj1k8j.UgSSdblux;
        long j7 = j != 16 ? j : cetqj1k8j.f6rOkeW;
        long j8 = j4 != 16 ? j4 : cetqj1k8j.whjgU;
        if (j5 == 16) {
            j5 = cetqj1k8j.ezDzCv6;
        }
        long j9 = j3 != 16 ? j3 : cetqj1k8j.ul9uLJUM;
        if (j4 == 16) {
            j4 = cetqj1k8j.l844Z;
        }
        return new Cetqj1k8j(j7, j8, j5, j9, j4, j6);
    }

    public static void IexGxNR(PXDHu pXDHu, Throwable th, String str) {
        bn.HFMOOd6dn((Context) Pb4JcqXq.VyNX2(pXDHu)).QVd7WzeM(th, str, ((Double) ne.UgSSdblux.udFZ2CUi()).floatValue());
    }

    public static int JDp16(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void K9OlLG(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new FVZOGnye(H6OWkXZ5h.wZgCypW("Overread allowed size end=", i, new StringBuilder(String.valueOf(i).length() + 26)), parcel);
        }
    }

    public static long LjzdkTaiR(wrznDVW wrzndvw) {
        DataModel_fWKegs fwkegs = new DataModel_fWKegs();
        fwkegs.ADIKda = -3750763034362895579L;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof bDB2c) {
            nccOKIk2y(fwkegs, "image");
            bDB2c bdb2c = (bDB2c) bR5hKZl9;
            u7AVZt5(fwkegs, bdb2c.ezDzCv6);
            u7AVZt5(fwkegs, bdb2c.ul9uLJUM);
        } else if (bR5hKZl9 instanceof FLGIkr) {
            nccOKIk2y(fwkegs, "video");
            FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
            u7AVZt5(fwkegs, fLGIkr.ezDzCv6);
            u7AVZt5(fwkegs, fLGIkr.ul9uLJUM);
        } else if (bR5hKZl9 instanceof osrqzj57) {
            nccOKIk2y(fwkegs, "solid");
            osrqzj57 osrqzj57Var = (osrqzj57) bR5hKZl9;
            kYyJL6z(fwkegs, osrqzj57Var.whjgU);
            kYyJL6z(fwkegs, osrqzj57Var.ezDzCv6);
        } else if (bR5hKZl9 instanceof dqe5KkZ) {
            nccOKIk2y(fwkegs, "shape");
            dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl9;
            nccOKIk2y(fwkegs, dqe5kkz.f6rOkeW.name());
            kYyJL6z(fwkegs, dqe5kkz.l844Z);
            kYyJL6z(fwkegs, dqe5kkz.UgSSdblux);
            kYyJL6z(fwkegs, dqe5kkz.ul9uLJUM);
            kYyJL6z(fwkegs, dqe5kkz.HFMOOd6dn);
            u7AVZt5(fwkegs, dqe5kkz.pCMOplmOO);
            kYyJL6z(fwkegs, dqe5kkz.ADIKda);
            kYyJL6z(fwkegs, dqe5kkz.AAWjF6fH);
            kYyJL6z(fwkegs, dqe5kkz.QVd7WzeM);
            for (Map.Entry entry : BVWVeKmIb.pKfbhz1(dqe5kkz.ETXmI.entrySet(), new sYPHYbc(5))) {
                String str = (String) entry.getKey();
                float floatValue = ((Number) entry.getValue()).floatValue();
                nccOKIk2y(fwkegs, str);
                kYyJL6z(fwkegs, floatValue);
            }
        } else if (bR5hKZl9 instanceof I3SCFW) {
            nccOKIk2y(fwkegs, "vector");
            I3SCFW i3scfw = (I3SCFW) bR5hKZl9;
            kYyJL6z(fwkegs, i3scfw.whjgU);
            kYyJL6z(fwkegs, i3scfw.ezDzCv6);
            nccOKIk2y(fwkegs, i3scfw.UgSSdblux.name());
            List<TIe1hOChq> list = i3scfw.f6rOkeW;
            u7AVZt5(fwkegs, list.size());
            for (TIe1hOChq tIe1hOChq : list) {
                boolean Ads_z = tIe1hOChq.whjgU;
                List<VlqFMIt> list2 = tIe1hOChq.f6rOkeW;
                u7AVZt5(fwkegs, Ads_z ? 1L : 0L);
                u7AVZt5(fwkegs, list2.size());
                for (VlqFMIt vlqFMIt : list2) {
                    kYyJL6z(fwkegs, vlqFMIt.f6rOkeW);
                    kYyJL6z(fwkegs, vlqFMIt.whjgU);
                    kYyJL6z(fwkegs, vlqFMIt.ezDzCv6);
                    kYyJL6z(fwkegs, vlqFMIt.ul9uLJUM);
                    kYyJL6z(fwkegs, vlqFMIt.l844Z);
                    kYyJL6z(fwkegs, vlqFMIt.UgSSdblux);
                }
            }
            for (Map.Entry entry2 : BVWVeKmIb.pKfbhz1(i3scfw.HFMOOd6dn.entrySet(), new sYPHYbc(6))) {
                String str2 = (String) entry2.getKey();
                float floatValue2 = ((Number) entry2.getValue()).floatValue();
                nccOKIk2y(fwkegs, str2);
                kYyJL6z(fwkegs, floatValue2);
            }
            u7AVZt5(fwkegs, (i3scfw.ul9uLJUM >>> 24) == 0 ? 0L : 1L);
            u7AVZt5(fwkegs, (i3scfw.l844Z >>> 24) == 0 ? 0L : 1L);
        } else if (bR5hKZl9 instanceof yNf4kkN) {
            nccOKIk2y(fwkegs, "text");
            yNf4kkN ynf4kkn = (yNf4kkN) bR5hKZl9;
            nccOKIk2y(fwkegs, ynf4kkn.f6rOkeW);
            kYyJL6z(fwkegs, ynf4kkn.whjgU);
            nccOKIk2y(fwkegs, ynf4kkn.UgSSdblux.name());
            nccOKIk2y(fwkegs, ynf4kkn.HFMOOd6dn.name());
            kYyJL6z(fwkegs, ynf4kkn.pCMOplmOO);
            kYyJL6z(fwkegs, ynf4kkn.ADIKda);
            nccOKIk2y(fwkegs, ynf4kkn.AAWjF6fH);
            kYyJL6z(fwkegs, ynf4kkn.QVd7WzeM);
            kYyJL6z(fwkegs, ynf4kkn.ETXmI);
            nccOKIk2y(fwkegs, ynf4kkn.yzolvGg.name());
            kYyJL6z(fwkegs, ynf4kkn.l844Z);
            u7AVZt5(fwkegs, (ynf4kkn.ul9uLJUM >>> 24) == 0 ? 0L : 1L);
            u7AVZt5(fwkegs, ynf4kkn.LyrUgTu.size());
            LRzXLP lRzXLP = ynf4kkn.K9OlLG;
            if (lRzXLP != null) {
                nccOKIk2y(fwkegs, lRzXLP.f6rOkeW);
            }
        } else {
            nccOKIk2y(fwkegs, wrzndvw.ezDzCv6.name());
        }
        long j = fwkegs.ADIKda;
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    public static Object[] LyrUgTu(Parcel parcel, int i, Parcelable.Creator creator) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + JDp16);
        return createTypedArray;
    }

    public static Date Nz1TwXGk(long j) {
        return new Date((j - 2082844800) * 1000);
    }

    public static final float O6GpiiET(long j) {
        return x81uH1X.efpUr((int) (j & 255), 0.114f, (((int) ((j >>> 8) & 255)) * 0.587f) + (((int) ((j >>> 16) & 255)) * 0.299f), 255.0f);
    }

    public static String QVd7WzeM(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + JDp16);
        return readString;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object UgSSdblux(i54hsDt i54hsdt, float f, OKFRHO okfrho, ZoQjxgQI zoQjxgQI) {
        tV0p1fMa tv0p1fma;
        int i;
        DataModel_aPtHE apthe;
        if (zoQjxgQI instanceof tV0p1fMa) {
            tv0p1fma = (tV0p1fMa) zoQjxgQI;
            int i2 = tv0p1fma.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tv0p1fma.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = tv0p1fma.AAWjF6fH;
                i = tv0p1fma.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                    HZG6iE9 ilsxRsuZu = new IlsxRsuZu(f, okfrho, apthe2, null);
                    tv0p1fma.ADIKda = apthe2;
                    tv0p1fma.QVd7WzeM = 1;
                    Object ul9uLJUM = i54hsdt.ul9uLJUM(ThEksu.ADIKda, ilsxRsuZu, tv0p1fma);
                    Object obj2 = cHVQD.ADIKda;
                    if (ul9uLJUM == obj2) {
                        return obj2;
                    }
                    apthe = apthe2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    apthe = tv0p1fma.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return new Float(apthe.ADIKda);
            }
        }
        tv0p1fma = new tV0p1fMa(zoQjxgQI);
        Object obj3 = tv0p1fma.AAWjF6fH;
        i = tv0p1fma.QVd7WzeM;
        if (i != 0) {
        }
        return new Float(apthe.ADIKda);
    }

    public static final long VqSO4Lt(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static int YjE2wtb2(Parcel parcel, int i) {
        BeCsUfuE(parcel, i, 4);
        return parcel.readInt();
    }

    public static boolean efpUr(Parcel parcel, int i) {
        BeCsUfuE(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static void ezDzCv6(byte Ads_b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!rj2oTU(b2)) {
            if ((((b2 + 112) + (Ads_b << 28)) >> 30) == 0 && !rj2oTU(b3) && !rj2oTU(b4)) {
                int i2 = ((Ads_b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw Fjel5.whjgU();
    }

    public static final void f6rOkeW(boolean Ads_z, fu4co fu4coVar, FfwSpBk ffwSpBk, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        Op8KtroR ul9uLJUM;
        a9wpCYS.tGbU5au(-1344558920);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.l844Z(fu4coVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(ffwSpBk) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            int i3 = i2 & 14;
            boolean HFMOOd6dn = (i3 == 4) | a9wpCYS.HFMOOd6dn(ffwSpBk);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new lxPYjShr(ffwSpBk, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            FHdArsFQ3 fHdArsFQ3 = (FHdArsFQ3) NypfFTf;
            boolean ADIKda = (i3 == 4) | a9wpCYS.ADIKda(ffwSpBk);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf2 == ss1Var) {
                NypfFTf2 = new wEnPLt0GW(ffwSpBk, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            XDTT9UA2s xDTT9UA2s = (XDTT9UA2s) NypfFTf2;
            boolean HFMOOd6dn2 = daAp3zg.HFMOOd6dn(ffwSpBk.yzolvGg().whjgU);
            int i4 = (int) (Ads_z ? ffwSpBk.yzolvGg().whjgU >> 32 : ffwSpBk.yzolvGg().whjgU & 4294967295L);
            JA4Hu jA4Hu = ffwSpBk.ul9uLJUM;
            float f = TimelineKeyframeEngine.ezDzCv6;
            if (jA4Hu != null && (ul9uLJUM = jA4Hu.ul9uLJUM()) != null) {
                QM13DLl5f qM13DLl5f = ul9uLJUM.f6rOkeW;
                if (i4 >= 0) {
                    z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
                    k7lr2I k7lr2i = qM13DLl5f.whjgU;
                    if (z3u0ir.f6rOkeW.AAWjF6fH.length() != 0) {
                        int min = Math.min(k7lr2i.ul9uLJUM(i4), Math.min(k7lr2i.whjgU - 1, k7lr2i.UgSSdblux - 1));
                        if (i4 <= k7lr2i.ezDzCv6(min, false)) {
                            k7lr2i.yzolvGg(min);
                            ArrayList arrayList = k7lr2i.pCMOplmOO;
                            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, min));
                            Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
                            int i5 = min - dhzptyi.ul9uLJUM;
                            R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
                            f = r6KShBp3.l844Z(i5) - r6KShBp3.HFMOOd6dn(i5);
                        }
                    }
                }
            }
            float f2 = f;
            boolean ADIKda2 = a9wpCYS.ADIKda(fHdArsFQ3);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new PoseTrack_ZCUPcB58w(11, fHdArsFQ3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_merbN6e.AAWjF6fH(xDTT9UA2s, Ads_z, fu4coVar, HFMOOd6dn2, 0L, f2, PoseTrack_xSvDYbMr.f6rOkeW(Ag92vGOx1.f6rOkeW, fHdArsFQ3, (PointerInputEventHandler) NypfFTf3), a9wpCYS, (i2 << 3) & 1008);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new m6YU1MpE(Ads_z, fu4coVar, ffwSpBk, i);
        }
    }

    public static int j8bBm6Bc(Parcel parcel) {
        int readInt = parcel.readInt();
        int JDp16 = JDp16(parcel, readInt);
        char c = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new FVZOGnye("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i = JDp16 + dataPosition;
        if (i >= dataPosition && i <= parcel.dataSize()) {
            return i;
        }
        throw new FVZOGnye(x81uH1X.pCMOplmOO(dataPosition, i, "Size read Net_is invalid start=", " end=", new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i).length())), parcel);
    }

    public static void jFnKp(dQNTq86T dqntq86t, Graphics_dVNAZ1rfE dvnaz1rfe) {
        for (int i = 0; i < dqntq86t.f6rOkeW(); i++) {
            long kYyJL6z = dqntq86t.kYyJL6z(i);
            ArrayList whjgU2 = dqntq86t.whjgU(kYyJL6z);
            if (!whjgU2.isEmpty()) {
                if (i == dqntq86t.f6rOkeW() - 1) {
                    Analytics_xd5R7wH.ADIKda();
                    return;
                } else {
                    long kYyJL6z2 = dqntq86t.kYyJL6z(i + 1) - dqntq86t.kYyJL6z(i);
                    if (kYyJL6z2 > 0) {
                        dvnaz1rfe.mo5wZgCypW(new jc66USgmO(kYyJL6z, kYyJL6z2, whjgU2));
                    }
                }
            }
        }
    }

    public static final void kYyJL6z(DataModel_fWKegs fwkegs, float f) {
        u7AVZt5(fwkegs, Float.floatToRawIntBits(f));
    }

    public static void l844Z(byte Ads_b, byte b2, byte b3, char[] cArr, int i) {
        if (rj2oTU(b2) || ((Ads_b == -32 && b2 < -96) || ((Ads_b == -19 && b2 >= -96) || rj2oTU(b3)))) {
            throw Fjel5.whjgU();
        }
        cArr[i] = (char) (((Ads_b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    public static void lfEweIeJ(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + JDp16(parcel, i));
    }

    public static final void nccOKIk2y(DataModel_fWKegs fwkegs, String str) {
        if (str == null) {
            u7AVZt5(fwkegs, -1L);
            return;
        }
        u7AVZt5(fwkegs, str.length());
        for (int i = 0; i < str.length(); i++) {
            u7AVZt5(fwkegs, str.charAt(i));
        }
    }

    public static Bundle pCMOplmOO(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + JDp16);
        return readBundle;
    }

    public static final PKZt48 qLct9R1Ik() {
        PKZt48 pKZt48 = whjgU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.0f, 9.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.ADIKda(5.0f, 5.0f);
        ol8hshfc.pCMOplmOO(12.0f, 4.0f);
        cJndfciT.kYyJL6z(ol8hshfc, 7.0f, 9.0f, 3.0f, 9.0f);
        ol8hshfc.AAWjF6fH(16.5f, 12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        ol8hshfc.LyrUgTu(8.05f);
        ol8hshfc.l844Z(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(14.0f, 3.23f);
        ol8hshfc.LyrUgTu(2.06f);
        ol8hshfc.l844Z(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        ol8hshfc.ETXmI(-2.11f, 5.85f, -5.0f, 6.71f);
        ol8hshfc.LyrUgTu(2.06f);
        ol8hshfc.l844Z(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        ol8hshfc.ETXmI(-2.99f, -7.86f, -7.0f, -8.77f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        whjgU = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object rDKpR1(i54hsDt i54hsdt, float f, ZoQjxgQI zoQjxgQI) {
        SosfsX2 sosfsX2;
        int i;
        DataModel_aPtHE apthe;
        if (zoQjxgQI instanceof SosfsX2) {
            sosfsX2 = (SosfsX2) zoQjxgQI;
            int i2 = sosfsX2.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sosfsX2.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = sosfsX2.AAWjF6fH;
                i = sosfsX2.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                    HZG6iE9 je7YKt = new Je7YKt(apthe2, f, null);
                    sosfsX2.ADIKda = apthe2;
                    sosfsX2.QVd7WzeM = 1;
                    Object ul9uLJUM = i54hsdt.ul9uLJUM(ThEksu.ADIKda, je7YKt, sosfsX2);
                    Object obj2 = cHVQD.ADIKda;
                    if (ul9uLJUM == obj2) {
                        return obj2;
                    }
                    apthe = apthe2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    apthe = sosfsX2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return new Float(apthe.ADIKda);
            }
        }
        sosfsX2 = new SosfsX2(zoQjxgQI);
        Object obj3 = sosfsX2.AAWjF6fH;
        i = sosfsX2.QVd7WzeM;
        if (i != 0) {
        }
        return new Float(apthe.ADIKda);
    }

    public static final boolean rGxYDgGQl(FfwSpBk ffwSpBk, boolean Ads_z) {
        HCC68jVF ezDzCv6;
        JA4Hu jA4Hu = ffwSpBk.ul9uLJUM;
        if (jA4Hu == null || (ezDzCv6 = jA4Hu.ezDzCv6()) == null) {
            return false;
        }
        G47j96X wDcZsq = PoseTrack_m6rBuRHqC.wDcZsq(ezDzCv6);
        long QVd7WzeM = ffwSpBk.QVd7WzeM(Ads_z);
        float f = wDcZsq.f6rOkeW;
        float f2 = wDcZsq.ezDzCv6;
        float intBitsToFloat = Float.intBitsToFloat((int) (QVd7WzeM >> 32));
        if (f > intBitsToFloat || intBitsToFloat > f2) {
            return false;
        }
        float f3 = wDcZsq.whjgU;
        float f4 = wDcZsq.ul9uLJUM;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (QVd7WzeM & 4294967295L));
        return f3 <= intBitsToFloat2 && intBitsToFloat2 <= f4;
    }

    public static boolean rj2oTU(byte Ads_b) {
        return Ads_b > -65;
    }

    public static final void u7AVZt5(DataModel_fWKegs fwkegs, long j) {
        fwkegs.ADIKda = (j ^ fwkegs.ADIKda) * 1099511628211L;
    }

    public static void ul9uLJUM(byte Ads_b, byte b2, char[] cArr, int i) {
        if (Ads_b < -62 || rj2oTU(b2)) {
            throw Fjel5.whjgU();
        }
        cArr[i] = (char) (((Ads_b & 31) << 6) | (b2 & 63));
    }

    public static final void v1apS(long j, long j2, LinkedHashSet linkedHashSet, int i, long j3) {
        if (j3 < 0 || j3 < j || j3 > j2 || linkedHashSet.size() >= i) {
            return;
        }
        linkedHashSet.add(Long.valueOf(j3));
    }

    public static long wDcZsq(Parcel parcel, int i) {
        BeCsUfuE(parcel, i, 8);
        return parcel.readLong();
    }

    public static IBinder wG8XtF(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + JDp16);
        return readStrongBinder;
    }

    public static final long wZgCypW(long j, long j2) {
        float O6GpiiET = O6GpiiET(j);
        float O6GpiiET2 = O6GpiiET(j2);
        long Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) ((Math.abs(O6GpiiET - O6GpiiET2) < 0.25f ? (O6GpiiET + O6GpiiET2) / 2.0f > 0.5f ? TimelineKeyframeEngine.ezDzCv6 : 1.0f : (O6GpiiET + O6GpiiET2) / 2.0f) * 255.0f), 0, 255);
        return Nz1TwXGk | (Nz1TwXGk << 16) | (Nz1TwXGk << 8);
    }

    public static void whjgU(PackageManager packageManager, ComponentName componentName) {
        ComponentInfo componentInfo;
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        if (componentEnabledSetting != 1) {
            if (componentEnabledSetting != 2) {
                String packageName = componentName.getPackageName();
                String className = componentName.getClassName();
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 516);
                    ComponentInfo[][] componentInfoArr = {packageInfo.activities, packageInfo.services, packageInfo.providers};
                    int i = 0;
                    loop0: while (true) {
                        if (i >= 3) {
                            componentInfo = null;
                            break;
                        }
                        ComponentInfo[] componentInfoArr2 = componentInfoArr[i];
                        if (componentInfoArr2 != null) {
                            int length = componentInfoArr2.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                componentInfo = componentInfoArr2[i2];
                                if (componentInfo.name.equals(className)) {
                                    break loop0;
                                }
                            }
                        }
                        i++;
                    }
                    if (componentInfo != null) {
                        if (componentInfo.isEnabled()) {
                            return;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        }
    }

    public static ArrayList yzolvGg(Parcel parcel, int i) {
        int JDp16 = JDp16(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (JDp16 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + JDp16);
        return createStringArrayList;
    }

    public abstract void HyZdy(j71 j71Var, Set set);

    public abstract int nxY6Wnl(j71 j71Var);
}
