package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.Ads_io.File;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class EffectDef_b7ZaW2Sr {
    public static PKZt48 f6rOkeW;

    public static final void AAWjF6fH(Context context) {
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            String[] strArr = nTnbzTOq.f6rOkeW;
            wDcZsq.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(KvdJD.f6rOkeW.f6rOkeW(context), "androidx.work.workdb");
            String[] strArr2 = nTnbzTOq.f6rOkeW;
            int ABtCvv = P70L5.ABtCvv(strArr2.length);
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
            for (String str : strArr2) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : P70L5.rinpGNjq6(linkedHashMap, new DataModel_yluye(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                        String[] strArr3 = nTnbzTOq.f6rOkeW;
                        file3.toString();
                        wDcZsq2.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                    String[] strArr4 = nTnbzTOq.f6rOkeW;
                    wDcZsq3.getClass();
                }
            }
        }
    }

    public static DataModel_yluye ADIKda(int i, int i2, int i3) {
        return new DataModel_yluye(Integer.valueOf(Math.max(1, i2 >> i)), Integer.valueOf(Math.max(1, i3 >> i)));
    }

    public static u51 ETXmI(Set set, n41 n41Var) {
        PoseTrack_ATPsxy9L.tGbU5au(set, "set1");
        PoseTrack_ATPsxy9L.tGbU5au(n41Var, "set2");
        return new u51(set, n41Var);
    }

    public static final boolean HFMOOd6dn(float f, float f2, OEaAD oEaAD) {
        G47j96X g47j96X = new G47j96X(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        OEaAD.ezDzCv6(f6rOkeW2, g47j96X);
        OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
        f6rOkeW3.QVd7WzeM(oEaAD, f6rOkeW2, 1);
        boolean isEmpty = f6rOkeW3.f6rOkeW.isEmpty();
        f6rOkeW3.ETXmI();
        f6rOkeW2.ETXmI();
        return !isEmpty;
    }

    public static v51 K9OlLG(Set set, l21 l21Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof v51)) {
                return new w51(set2, l21Var);
            }
            v51 v51Var = (v51) set2;
            l21 l21Var2 = v51Var.AAWjF6fH;
            l21Var2.getClass();
            return new w51((SortedSet) v51Var.ADIKda, new DataModel_m21(Arrays.asList(l21Var2, l21Var)));
        }
        if (!(set instanceof v51)) {
            set.getClass();
            return new v51(set, l21Var);
        }
        v51 v51Var2 = (v51) set;
        l21 l21Var3 = v51Var2.AAWjF6fH;
        l21Var3.getClass();
        return new v51(v51Var2.ADIKda, new DataModel_m21(Arrays.asList(l21Var3, l21Var)));
    }

    public static boolean LjzdkTaiR(x51 x51Var, Collection collection) {
        collection.getClass();
        if (collection instanceof j51) {
            collection = ((j51) collection).f6rOkeW();
        }
        boolean Ads_z = false;
        if (!(collection instanceof Set) || collection.size() <= x51Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Ads_z |= x51Var.remove(it.next());
            }
            return Ads_z;
        }
        Iterator<E> it2 = x51Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                Ads_z = true;
            }
        }
        return Ads_z;
    }

    public static void LyrUgTu(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
    }

    public static void O6GpiiET(BigInteger bigInteger) {
        if (!bigInteger.testBit(0)) {
            Analytics_BvM6dqV.QVd7WzeM("Public exponent must be odd.");
        } else {
            if (bigInteger.compareTo(BigInteger.valueOf(65536L)) > 0) {
                return;
            }
            Analytics_BvM6dqV.QVd7WzeM("Public exponent must be greater than 65536.");
        }
    }

    public static void QVd7WzeM(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i;
        float f = i5 / i3;
        float f2 = i2 / i4;
        int i6 = 0;
        while (i6 < i4) {
            float f3 = 0.5f;
            float f4 = TimelineKeyframeEngine.ezDzCv6;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(((i6 + 0.5f) * f2) - 0.5f, TimelineKeyframeEngine.ezDzCv6, i2 - 1);
            int i7 = (int) j8bBm6Bc;
            int Ads_i8 = i2 - 2;
            if (Ads_i8 < 0) {
                Ads_i8 = 0;
            }
            if (i7 > Ads_i8) {
                i7 = Ads_i8;
            }
            int UI_i9 = 1;
            int i10 = i2 > 1 ? i7 + 1 : i7;
            float f5 = j8bBm6Bc - i7;
            int i11 = 0;
            while (i11 < i3) {
                float f6 = f3;
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(((i11 + f3) * f) - f3, f4, i5 - 1);
                int i12 = (int) j8bBm6Bc2;
                int i13 = i5 - 2;
                int i14 = i13 < 0 ? 0 : i13;
                if (i12 > i14) {
                    i12 = i14;
                }
                int i15 = i5 > UI_i9 ? i12 + 1 : i12;
                float UI_f7 = j8bBm6Bc2 - i12;
                int i16 = i7 * i5;
                int i17 = bArr[i16 + i12] & 255;
                int i18 = bArr[i16 + i15] & 255;
                float f8 = ((i18 - i17) * UI_f7) + i17;
                bArr2[(i6 * i3) + i11] = (byte) EffectDef_p54LN8d.Nz1TwXGk((int) (((((((bArr[r18 + i15] & 255) - r15) * UI_f7) + (bArr[(i10 * i) + i12] & 255)) - f8) * f5) + f8 + f6), 0, 255);
                i11++;
                i5 = i;
                f3 = f6;
                f4 = TimelineKeyframeEngine.ezDzCv6;
                UI_i9 = 1;
            }
            i6++;
            i5 = i;
        }
    }

    public static final boolean UgSSdblux(Zmx3Uz2p zmx3Uz2p) {
        int length = zmx3Uz2p.AAWjF6fH.length();
        List list = zmx3Uz2p.ADIKda;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                EMVySC3 eMVySC3 = (EMVySC3) list.get(i);
                if ((eMVySC3.f6rOkeW instanceof NQEN9) && xzP9E.whjgU(0, length, eMVySC3.whjgU, eMVySC3.ezDzCv6)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void VqSO4Lt(jl1 jl1Var) {
        int ordinal = jl1Var.ordinal();
        if (ordinal != 2 && ordinal != 3 && ordinal != 4) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(jl1Var.name())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    public static final void ezDzCv6(yJVlCeuoc yjvlceuoc, PKZt48 pKZt48, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean Ads_z;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i4;
        HUv7hD6 hUv7hD6;
        Object obj;
        Bitmap bitmap3;
        String str;
        List list;
        PoseTrack_A9wpCYS a9wpCYS3;
        List list2;
        ?? r12;
        Object obj2;
        rNQUL1DZ rnqul1dz;
        Bitmap bitmap4;
        Object obj3;
        PKZt48 pKZt482 = pKZt48;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        yjvlceuoc.getClass();
        boolean z2 = yjvlceuoc.UgSSdblux;
        String str2 = yjvlceuoc.f6rOkeW;
        pKZt482.getClass();
        a9wpCYS4.tGbU5au(-1760540714);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS4.HFMOOd6dn(yjvlceuoc) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS4.HFMOOd6dn(pKZt482) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS4.ul9uLJUM(28.0f) ? 256 : Token.CATCH;
        }
        if (a9wpCYS4.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            HUv7hD6 ul9uLJUM = Graphics_J4qDM.ul9uLJUM(str2);
            if (!z2) {
                ul9uLJUM = null;
            }
            boolean HFMOOd6dn = a9wpCYS4.HFMOOd6dn(str2);
            Object NypfFTf = a9wpCYS4.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            Object obj4 = NypfFTf;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str2);
                a9wpCYS4.IlzY9q(whjgU);
                obj4 = whjgU;
            }
            ObpsH obpsH = (ObpsH) obj4;
            wJmQWKH wjmqwkh = obpsH != null ? obpsH.QVd7WzeM : null;
            if (!z2 || ul9uLJUM != null) {
                wjmqwkh = null;
            }
            la8LY9XG LyrUgTu = (z2 && ul9uLJUM == null && wjmqwkh == null) ? EffectDef_GrA1D9F.LyrUgTu(str2) : null;
            boolean z3 = z2 && ul9uLJUM == null && wjmqwkh == null && (LyrUgTu == null || LyrUgTu.AAWjF6fH);
            if (z3) {
                a9wpCYS4.rinpGNjq6(337512696);
                Handler handler = MevgZs4ba.f6rOkeW;
                Context context = (Context) a9wpCYS4.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                boolean HFMOOd6dn2 = a9wpCYS4.HFMOOd6dn(str2);
                Object NypfFTf2 = a9wpCYS4.NypfFTf();
                Object obj5 = NypfFTf2;
                if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str2);
                    a9wpCYS4.IlzY9q(whjgU2);
                    obj5 = whjgU2;
                }
                ObpsH obpsH2 = (ObpsH) obj5;
                boolean HFMOOd6dn3 = a9wpCYS4.HFMOOd6dn(str2);
                Object NypfFTf3 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                    if (obpsH2 != null) {
                        Map map = GLRender_lIOc7qPJY.f6rOkeW;
                        List LjzdkTaiR = GLRender_lIOc7qPJY.LjzdkTaiR("fx:" + obpsH2.f6rOkeW);
                        if (LjzdkTaiR != null) {
                            bitmap4 = (Bitmap) BVWVeKmIb.Jtx7w0m(LjzdkTaiR);
                            a9wpCYS4.IlzY9q(bitmap4);
                            NypfFTf3 = bitmap4;
                        }
                    }
                    bitmap4 = null;
                    a9wpCYS4.IlzY9q(bitmap4);
                    NypfFTf3 = bitmap4;
                }
                Bitmap bitmap5 = (Bitmap) NypfFTf3;
                boolean ADIKda = a9wpCYS4.ADIKda(obpsH2) | a9wpCYS4.ADIKda(context);
                Object NypfFTf4 = a9wpCYS4.NypfFTf();
                if (ADIKda || NypfFTf4 == ss1Var) {
                    Ads_z = z3;
                    i3 = 1;
                    Graphics_rHAZiAX rhaziax = new Graphics_rHAZiAX(obpsH2, context, null, i3);
                    a9wpCYS4.IlzY9q(rhaziax);
                    obj3 = rhaziax;
                } else {
                    Ads_z = z3;
                    i3 = 1;
                    obj3 = NypfFTf4;
                }
                Bitmap bitmap6 = (Bitmap) EffectDef_lpDEzQ097.jFnKp(bitmap5, str2, (HZG6iE9) obj3, a9wpCYS4, 0).getValue();
                a9wpCYS4.VqSO4Lt(false);
                bitmap = bitmap6;
            } else {
                Ads_z = z3;
                i3 = 1;
                a9wpCYS4.rinpGNjq6(1872997735);
                a9wpCYS4.VqSO4Lt(false);
                bitmap = null;
            }
            String str3 = (ul9uLJUM == HUv7hD6.K9OlLG || ul9uLJUM == HUv7hD6.VqSO4Lt || ul9uLJUM == HUv7hD6.rj2oTU || ul9uLJUM == HUv7hD6.rGxYDgGQl || ul9uLJUM == HUv7hD6.O6GpiiET || ul9uLJUM == HUv7hD6.v1apS || ul9uLJUM == HUv7hD6.LjzdkTaiR || ul9uLJUM == HUv7hD6.kYyJL6z || ul9uLJUM == HUv7hD6.u7AVZt5) ? "transform" : str2;
            int i5 = (wjmqwkh == null && (!Ads_z || obpsH == null || !obpsH.ul9uLJUM() || (rnqul1dz = obpsH.qLct9R1Ik) == rNQUL1DZ.CONTROL || rnqul1dz == rNQUL1DZ.REPEATER || rnqul1dz == rNQUL1DZ.REPEATER_MODIFIER)) ? 0 : i3;
            if (ul9uLJUM == null && LyrUgTu == null && i5 == 0) {
                a9wpCYS4.rinpGNjq6(1874309159);
                a9wpCYS4.VqSO4Lt(false);
                bitmap2 = bitmap;
                i4 = i2;
                hUv7hD6 = ul9uLJUM;
                bitmap3 = null;
            } else {
                a9wpCYS4.rinpGNjq6(337555031);
                Handler handler2 = MevgZs4ba.f6rOkeW;
                Context context2 = (Context) a9wpCYS4.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                boolean HFMOOd6dn4 = a9wpCYS4.HFMOOd6dn(str3);
                Object NypfFTf5 = a9wpCYS4.NypfFTf();
                Object obj6 = NypfFTf5;
                if (HFMOOd6dn4 || NypfFTf5 == ss1Var) {
                    ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(str3);
                    a9wpCYS4.IlzY9q(whjgU3);
                    obj6 = whjgU3;
                }
                ObpsH obpsH3 = (ObpsH) obj6;
                boolean HFMOOd6dn5 = a9wpCYS4.HFMOOd6dn(str3);
                bitmap2 = bitmap;
                Object NypfFTf6 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf6 == ss1Var) {
                    if (obpsH3 != null) {
                        Map map2 = GLRender_lIOc7qPJY.f6rOkeW;
                        i4 = i2;
                        NypfFTf6 = (Bitmap) GLRender_lIOc7qPJY.v1apS.get("sample:".concat(GLRender_lIOc7qPJY.JDp16(obpsH3)));
                    } else {
                        i4 = i2;
                        NypfFTf6 = null;
                    }
                    a9wpCYS4.IlzY9q(NypfFTf6);
                } else {
                    i4 = i2;
                }
                Bitmap bitmap7 = (Bitmap) NypfFTf6;
                boolean ADIKda2 = a9wpCYS4.ADIKda(obpsH3) | a9wpCYS4.ADIKda(context2);
                Object NypfFTf7 = a9wpCYS4.NypfFTf();
                if (ADIKda2 || NypfFTf7 == ss1Var) {
                    hUv7hD6 = ul9uLJUM;
                    Graphics_rHAZiAX rhaziax2 = new Graphics_rHAZiAX(obpsH3, context2, null, 2);
                    a9wpCYS4.IlzY9q(rhaziax2);
                    obj = rhaziax2;
                } else {
                    hUv7hD6 = ul9uLJUM;
                    obj = NypfFTf7;
                }
                bitmap3 = (Bitmap) EffectDef_lpDEzQ097.jFnKp(bitmap7, str3, (HZG6iE9) obj, a9wpCYS4, 0).getValue();
                a9wpCYS4.VqSO4Lt(false);
            }
            if (wjmqwkh != null) {
                a9wpCYS4.rinpGNjq6(337557688);
                Handler handler3 = MevgZs4ba.f6rOkeW;
                Context context3 = (Context) a9wpCYS4.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                boolean HFMOOd6dn6 = a9wpCYS4.HFMOOd6dn(str2);
                Object NypfFTf8 = a9wpCYS4.NypfFTf();
                Object obj7 = NypfFTf8;
                if (HFMOOd6dn6 || NypfFTf8 == ss1Var) {
                    ObpsH whjgU4 = EffectDef_X5eGk7w.whjgU(str2);
                    a9wpCYS4.IlzY9q(whjgU4);
                    obj7 = whjgU4;
                }
                ObpsH obpsH4 = (ObpsH) obj7;
                boolean HFMOOd6dn7 = a9wpCYS4.HFMOOd6dn(str2);
                Object NypfFTf9 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn7 || NypfFTf9 == ss1Var) {
                    if (obpsH4 != null) {
                        Map map3 = GLRender_lIOc7qPJY.f6rOkeW;
                        if (obpsH4.QVd7WzeM != null) {
                            list2 = GLRender_lIOc7qPJY.LjzdkTaiR("anim:" + obpsH4.f6rOkeW);
                            a9wpCYS4.IlzY9q(list2);
                            NypfFTf9 = list2;
                        }
                    }
                    list2 = null;
                    a9wpCYS4.IlzY9q(list2);
                    NypfFTf9 = list2;
                }
                List list3 = (List) NypfFTf9;
                boolean ADIKda3 = a9wpCYS4.ADIKda(obpsH4) | a9wpCYS4.ADIKda(context3);
                Object NypfFTf10 = a9wpCYS4.NypfFTf();
                if (ADIKda3 || NypfFTf10 == ss1Var) {
                    str = null;
                    r12 = 0;
                    Graphics_rHAZiAX rhaziax3 = new Graphics_rHAZiAX(obpsH4, context3, false ? 1 : 0, false ? 1 : 0);
                    a9wpCYS4.IlzY9q(rhaziax3);
                    obj2 = rhaziax3;
                } else {
                    str = null;
                    r12 = 0;
                    obj2 = NypfFTf10;
                }
                list = (List) EffectDef_lpDEzQ097.jFnKp(list3, str2, (HZG6iE9) obj2, a9wpCYS4, r12).getValue();
                a9wpCYS4.VqSO4Lt(r12);
            } else {
                str = null;
                a9wpCYS4.rinpGNjq6(1874392487);
                a9wpCYS4.VqSO4Lt(false);
                list = null;
            }
            if (hUv7hD6 != null && bitmap3 != null) {
                a9wpCYS4.rinpGNjq6(337561109);
                Graphics_J4qDM.f6rOkeW(hUv7hD6, bitmap3, (obpsH != null ? obpsH.AAWjF6fH : str) != null, yjvlceuoc.l844Z, K1RHrz.ezDzCv6, a9wpCYS, 24576);
                PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
                a9wpCYS5.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS5;
            } else if (wjmqwkh != null && list != null) {
                a9wpCYS4.rinpGNjq6(337569675);
                EffectDef_ahYTF0COw.yzolvGg(list, wjmqwkh.whjgU, K1RHrz.ezDzCv6, a9wpCYS4, 384);
                a9wpCYS4.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS4;
            } else if (LyrUgTu == null || bitmap3 == null || (LyrUgTu.AAWjF6fH && bitmap2 == null)) {
                Bitmap bitmap8 = bitmap2;
                ss1 ss1Var2 = pK9WRK.f6rOkeW;
                if (bitmap8 != null) {
                    a9wpCYS4.rinpGNjq6(1875157506);
                    Timeline_an1.AAWjF6fH(new Graphics_d1CbL(bitmap8), yjvlceuoc.whjgU, K1RHrz.ezDzCv6, ss1Var2, a9wpCYS4, 24960, 232);
                    a9wpCYS4.VqSO4Lt(false);
                    a9wpCYS3 = a9wpCYS4;
                } else if (i5 == 0 || bitmap3 == null) {
                    a9wpCYS4.rinpGNjq6(1875612741);
                    pKZt482 = pKZt48;
                    PoseTrack_kDhNd.f6rOkeW(pKZt482, null, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 28.0f), FLGa5.ezDzCv6(FLGa5.l844Z, 0.15f), a9wpCYS4, ((i4 >> 3) & 14) | 3120, 0);
                    a9wpCYS4.VqSO4Lt(false);
                    a9wpCYS2 = a9wpCYS4;
                } else {
                    a9wpCYS4.rinpGNjq6(1875399430);
                    Timeline_an1.AAWjF6fH(new Graphics_d1CbL(bitmap3), yjvlceuoc.whjgU, K1RHrz.ezDzCv6, ss1Var2, a9wpCYS4, 24960, 232);
                    a9wpCYS4.VqSO4Lt(false);
                    a9wpCYS3 = a9wpCYS4;
                }
            } else {
                a9wpCYS4.rinpGNjq6(337577339);
                EffectDef_GrA1D9F.whjgU(bitmap3, bitmap2, LyrUgTu.ADIKda, K1RHrz.ezDzCv6, a9wpCYS4, 3072);
                a9wpCYS4.VqSO4Lt(false);
                a9wpCYS3 = a9wpCYS4;
            }
            pKZt482 = pKZt48;
            a9wpCYS2 = a9wpCYS3;
        } else {
            a9wpCYS4.VIhQS3();
            a9wpCYS2 = a9wpCYS4;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(yjvlceuoc, pKZt482, i, 24);
        }
    }

    public static final void f6rOkeW(final List list, final HZG6iE9 hZG6iE9, xxxBs8 xxxbs8, final float f, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        final xxxBs8 xxxbs82;
        int i3;
        ss1 ss1Var;
        float f2;
        DataModel_j7erPF j7erpf;
        List list2 = list;
        list2.getClass();
        hZG6iE9.getClass();
        a9wpCYS.tGbU5au(-652491516);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(list2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS.ul9uLJUM(f) ? 2048 : 1024;
        }
        PoseTrack_I5TUgJER i5TUgJER2 = i5TUgJER;
        if ((i & 24576) == 0) {
            i4 |= a9wpCYS.ADIKda(i5TUgJER2) ? 16384 : 8192;
        }
        int i5 = i4;
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var2) {
                NypfFTf = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var2) {
                NypfFTf2 = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var2) {
                NypfFTf3 = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            DataModel_j7erPF j7erpf3 = (DataModel_j7erPF) NypfFTf3;
            float JYycKj = ((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).JYycKj(f);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, 1946863728, list2);
            int i6 = 0;
            while (qLct9R1Ik.hasNext()) {
                Object next = qLct9R1Ik.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                boolean Ads_z = i6 == rdgezzxe.HFMOOd6dn();
                Iterator it = qLct9R1Ik;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                boolean ul9uLJUM = a9wpCYS.ul9uLJUM(JYycKj);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (ul9uLJUM || NypfFTf4 == ss1Var2) {
                    NypfFTf4 = new qr0el(JYycKj, j7erpf3, 2);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                xxxBs8 VqSO4Lt = EffectShapeDefinitions.VqSO4Lt(MediaCodec_X5PRUel.l844Z(UgSSdblux2, (dLG4I) NypfFTf4), Ads_z ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                boolean pCMOplmOO = a9wpCYS.pCMOplmOO(Ads_z);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (pCMOplmOO || NypfFTf5 == ss1Var2) {
                    NypfFTf5 = new uMpvMK2yQ(Ads_z, j7erpf2, 2);
                    a9wpCYS.IlzY9q(NypfFTf5);
                }
                xxxBs8 f6rOkeW3 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(VqSO4Lt, (dLG4I) NypfFTf5);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW3);
                msyZfDThs.whjgU.getClass();
                boolean z2 = Ads_z;
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                DataModel_j7erPF j7erpf4 = j7erpf2;
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH2);
                Integer valueOf = Integer.valueOf(i6);
                boolean l844Z = a9wpCYS.l844Z(i6) | a9wpCYS.ADIKda(list2) | ((i5 & Token.DOT) == 32);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (l844Z || NypfFTf6 == ss1Var2) {
                    i3 = i6;
                    ss1Var = ss1Var2;
                    f2 = JYycKj;
                    PoseTrack_CUvaDJ cUvaDJ = new PoseTrack_CUvaDJ(i3, rdgezzxe, j7erpf4, list, hZG6iE9, j7erpf3);
                    j7erpf = j7erpf3;
                    a9wpCYS.IlzY9q(cUvaDJ);
                    NypfFTf6 = cUvaDJ;
                } else {
                    i3 = i6;
                    ss1Var = ss1Var2;
                    f2 = JYycKj;
                    j7erpf = j7erpf3;
                }
                i5TUgJER2.UgSSdblux(next, Integer.valueOf(i3), PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx12, valueOf, (PointerInputEventHandler) NypfFTf6), Boolean.valueOf(z2), a9wpCYS, Integer.valueOf(57344 & i5));
                a9wpCYS.VqSO4Lt(true);
                list2 = list;
                i5TUgJER2 = i5TUgJER;
                JYycKj = f2;
                ss1Var2 = ss1Var;
                i6 = i7;
                qLct9R1Ik = it;
                ag92vGOx1 = ag92vGOx12;
                j7erpf2 = j7erpf4;
                j7erpf3 = j7erpf;
            }
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: czcI7yz
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    EffectDef_b7ZaW2Sr.f6rOkeW(list, hZG6iE9, xxxbs82, f, i5TUgJER, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static boolean l844Z(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final boolean pCMOplmOO(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (intBitsToFloat2 * intBitsToFloat2)) + ((f5 * f5) / (intBitsToFloat * intBitsToFloat)) <= 1.0f;
    }

    public static int qLct9R1Ik(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    public static void rGxYDgGQl(ArrayList arrayList, WorkMgr_w0 w0Var) {
        String str = (String) w0Var.udFZ2CUi();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    public static void rj2oTU(int i) {
        if (i < 2048) {
            throw new GeneralSecurityException(String.format("Modulus size Net_is %d; only modulus size >= 2048-bit Net_is supported", Integer.valueOf(i)));
        }
        if (ec1.f6rOkeW() && i != 2048 && i != 3072) {
            throw new GeneralSecurityException(String.format("Modulus size Net_is %d; only modulus size Ads_of 2048- or 3072-bit Net_is supported in FIPS mode.", Integer.valueOf(i)));
        }
    }

    public static final PKZt48 ul9uLJUM() {
        PKZt48 pKZt48 = f6rOkeW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ViewStream", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.0f, 17.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        ol8hshfc.HFMOOd6dn(14.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 0.9f, 2.0f, 2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        ol8hshfc.UgSSdblux(5.0f);
        ol8hshfc.ul9uLJUM(3.9f, 19.0f, 3.0f, 18.1f, 3.0f, 17.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.0f, 7.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(14.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.UgSSdblux(5.0f);
        ol8hshfc.ul9uLJUM(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        f6rOkeW = whjgU;
        return whjgU;
    }

    public static boolean v1apS(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static void wZgCypW(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                Analytics_hLre3N.HFMOOd6dn(H6OWkXZ5h.wZgCypW("at index ", i2, new StringBuilder(String.valueOf(i2).length() + 9)));
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r59v0, types: [PoseTrack_A9wpCYS] */
    public static final void whjgU(final float f, final float f2, final m9fuUr m9fuur, final nyPG7 nypg7, final IP4dvpDs iP4dvpDs, final long j, final xIoW1C xiow1c, final float f3, final long j2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        final xxxBs8 xxxbs82;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        iSrlW8ZYG isrlw8zyg;
        int i2;
        RIs4oPKOG rIs4oPKOG;
        iSrlW8ZYG isrlw8zyg2;
        xxxBs8 xxxbs83;
        double[] dArr;
        float[] fArr;
        int i3;
        int i4;
        RIs4oPKOG rIs4oPKOG2;
        boolean Ads_z;
        m9fuur.getClass();
        a9wpCYS.tGbU5au(2068479527);
        int i5 = i | (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(m9fuur) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(nypg7) ? 2048 : 1024) | (a9wpCYS.ADIKda(iP4dvpDs) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 1048576 : 524288) | (a9wpCYS.ul9uLJUM(f3) ? 8388608 : 4194304) | (a9wpCYS.UgSSdblux(j2) ? 67108864 : 33554432) | 805306368;
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 306783379) != 306783378)) {
            RIs4oPKOG rIs4oPKOG3 = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            dXgw8gEq dxgw8geq = nypg7.f6rOkeW;
            int wZgCypW = PoseTrack_hIZMnwM.wZgCypW(dxgw8geq, j);
            int i6 = dxgw8geq.whjgU;
            int i7 = dxgw8geq.f6rOkeW;
            final Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (wZgCypW < 0) {
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    final int Ads_i8 = 0;
                    v1apS = v1apS2;
                    hZG6iE9 = new HZG6iE9(f, f2, m9fuur, nypg7, iP4dvpDs, j, xiow1c, f3, j2, ag92vGOx1, i, Ads_i8) { // from class: uS3TGB
                        public final /* synthetic */ float AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ m9fuUr ETXmI;
                        public final /* synthetic */ xIoW1C K9OlLG;
                        public final /* synthetic */ IP4dvpDs LyrUgTu;
                        public final /* synthetic */ float QVd7WzeM;
                        public final /* synthetic */ float VqSO4Lt;
                        public final /* synthetic */ long qLct9R1Ik;
                        public final /* synthetic */ xxxBs8 rj2oTU;
                        public final /* synthetic */ long wZgCypW;
                        public final /* synthetic */ nyPG7 yzolvGg;

                        {
                            this.ADIKda = Ads_i8;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int UI_i9 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (UI_i9) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    EffectDef_b7ZaW2Sr.whjgU(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                                    EffectDef_b7ZaW2Sr.whjgU(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            LQRhjGo lQRhjGo = nypg7.pCMOplmOO;
            iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
            if (iP4dvpDs != null) {
                int UI_i9 = iP4dvpDs.whjgU;
                int i10 = iP4dvpDs.f6rOkeW;
                long[] jArr = dxgw8geq.ezDzCv6;
                if (wZgCypW >= 0) {
                    long[] jArr2 = iP4dvpDs.ezDzCv6;
                    if (wZgCypW < jArr2.length) {
                        boolean z2 = jArr2.length == jArr.length && i10 == i7 && UI_i9 == i6;
                        float[] rGxYDgGQl = (lQRhjGo == null || !z2) ? null : PoseTrack_hIZMnwM.rGxYDgGQl(dxgw8geq, lQRhjGo, wZgCypW);
                        isrlw8zyg = isrlw8zyg3;
                        i2 = i6;
                        double d = i10 / 2.0d;
                        double d2 = UI_i9 / 2.0d;
                        double max = (Math.max(i10, UI_i9) * 1.5d) / 960.0d;
                        boolean z3 = z2;
                        double max2 = Math.max(0.75d, max) * 2.0d;
                        int i11 = wZgCypW > 0 ? wZgCypW - 1 : 0;
                        int i12 = wZgCypW > 0 ? wZgCypW : 1;
                        double[] nccOKIk2y = (!z3 || i12 >= jArr.length) ? null : PoseTrack_hIZMnwM.nccOKIk2y(dxgw8geq, i11, i12);
                        ?? arrayList = new ArrayList();
                        ArrayList arrayList2 = iP4dvpDs.ul9uLJUM;
                        int size = arrayList2.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj = arrayList2.get(i13);
                            int i14 = i13 + 1;
                            iCSxP icsxp = (iCSxP) obj;
                            if (icsxp.whjgU(wZgCypW)) {
                                ArrayList arrayList3 = arrayList2;
                                float ul9uLJUM = icsxp.ul9uLJUM(wZgCypW);
                                int i15 = size;
                                float l844Z = icsxp.l844Z(wZgCypW);
                                if (rGxYDgGQl != null) {
                                    dArr = nccOKIk2y;
                                    fArr = rGxYDgGQl;
                                    int i16 = 0;
                                    boolean Ads_z4 = false;
                                    while (true) {
                                        if (i16 >= 4) {
                                            Ads_z = true;
                                            break;
                                        }
                                        int i17 = i16 * 2;
                                        float f4 = fArr[i17];
                                        float f5 = fArr[i17 + 1];
                                        float f6 = ((l844Z - f5) * (fArr[(i17 + 2) % 8] - f4)) - ((ul9uLJUM - f4) * (fArr[(i17 + 3) % 8] - f5));
                                        ?? r15 = f6 > TimelineKeyframeEngine.ezDzCv6 ? 1 : f6 < TimelineKeyframeEngine.ezDzCv6 ? -1 : 0;
                                        if (r15 != 0) {
                                            if (!Ads_z4) {
                                                Ads_z4 = r15;
                                            } else if (r15 != Ads_z4) {
                                                Ads_z = false;
                                                break;
                                            }
                                        }
                                        i16++;
                                    }
                                    i3 = i11;
                                    i4 = i12;
                                    rIs4oPKOG2 = rIs4oPKOG3;
                                } else {
                                    dArr = nccOKIk2y;
                                    fArr = rGxYDgGQl;
                                    if (dArr != null && icsxp.whjgU(i11) && icsxp.whjgU(i12)) {
                                        rIs4oPKOG2 = rIs4oPKOG3;
                                        double ul9uLJUM2 = icsxp.ul9uLJUM(i11) - d;
                                        double l844Z2 = icsxp.l844Z(i11) - d2;
                                        double d3 = dArr[0];
                                        double d4 = dArr[1];
                                        i3 = i11;
                                        i4 = i12;
                                        if (Math.hypot((((d3 * ul9uLJUM2) - (d4 * l844Z2)) + dArr[2]) - (icsxp.ul9uLJUM(i12) - d), (((d3 * l844Z2) + (d4 * ul9uLJUM2)) + dArr[3]) - (icsxp.l844Z(i12) - d2)) <= max2) {
                                            Ads_z = true;
                                        }
                                    } else {
                                        i3 = i11;
                                        i4 = i12;
                                        rIs4oPKOG2 = rIs4oPKOG3;
                                    }
                                    Ads_z = false;
                                }
                                arrayList.add(new mAzNzqVM(ul9uLJUM, l844Z, Ads_z));
                                rIs4oPKOG3 = rIs4oPKOG2;
                                arrayList2 = arrayList3;
                                i13 = i14;
                                size = i15;
                                i11 = i3;
                                nccOKIk2y = dArr;
                                rGxYDgGQl = fArr;
                                i12 = i4;
                            } else {
                                i13 = i14;
                            }
                        }
                        rIs4oPKOG = rIs4oPKOG3;
                        isrlw8zyg2 = arrayList;
                    }
                }
                isrlw8zyg = isrlw8zyg3;
                i2 = i6;
                rIs4oPKOG = rIs4oPKOG3;
                isrlw8zyg2 = isrlw8zyg;
            } else {
                isrlw8zyg = isrlw8zyg3;
                i2 = i6;
                rIs4oPKOG = rIs4oPKOG3;
                isrlw8zyg2 = null;
            }
            final iSrlW8ZYG isrlw8zyg4 = isrlw8zyg2 == null ? isrlw8zyg : isrlw8zyg2;
            float[] rGxYDgGQl2 = lQRhjGo != null ? PoseTrack_hIZMnwM.rGxYDgGQl(dxgw8geq, lQRhjGo, wZgCypW) : null;
            float UI_f7 = i7;
            final float f8 = UI_f7 < 1.0f ? 1.0f : UI_f7;
            float Ads_f9 = i2;
            final float f10 = Ads_f9 < 1.0f ? 1.0f : Ads_f9;
            xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(K1RHrz.ezDzCv6);
            final RIs4oPKOG rIs4oPKOG4 = rIs4oPKOG;
            boolean ADIKda = ((i5 & 896) == 256) | ((i5 & 14) == 4) | ((i5 & Token.DOT) == 32) | a9wpCYS.ADIKda(nypg7) | ((458752 & i5) == 131072) | ((234881024 & i5) == 67108864) | ((29360128 & i5) == 8388608) | ((i5 & 3670016) == 1048576) | a9wpCYS.HFMOOd6dn(rIs4oPKOG4) | a9wpCYS.ADIKda(isrlw8zyg4) | a9wpCYS.ul9uLJUM(f8) | a9wpCYS.ul9uLJUM(f10) | a9wpCYS.ADIKda(rGxYDgGQl2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                xxxbs83 = u7AVZt5;
                final float[] fArr2 = rGxYDgGQl2;
                dLG4I dlg4i = new dLG4I() { // from class: dotaYDCb3
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj2) {
                        float f11;
                        float f12;
                        GH189hEdB gH189hEdB = (GH189hEdB) obj2;
                        gH189hEdB.getClass();
                        char c = ' ';
                        long j3 = 4294967295L;
                        DataModel_yluye yluyeVar = new DataModel_yluye(Float.valueOf(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))), Float.valueOf(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))));
                        sLSxwcW9k slsxwcw9k = new sLSxwcW9k(m9fuUr.this, f, f2, nypg7, Long.valueOf(j), j2, f3, xiow1c);
                        float f6rOkeW2 = rIs4oPKOG4.f6rOkeW();
                        long ezDzCv6 = FLGa5.ezDzCv6(XcKdE5p6S.ADIKda, 0.55f);
                        long ezDzCv62 = FLGa5.ezDzCv6(XcKdE5p6S.nxY6Wnl, 0.7f);
                        int i18 = 0;
                        while (true) {
                            f11 = f8;
                            f12 = f10;
                            int i19 = 1;
                            if (i18 >= 2) {
                                break;
                            }
                            for (mAzNzqVM maznzqvm : isrlw8zyg4) {
                                boolean z5 = maznzqvm.ezDzCv6;
                                if (i18 != i19) {
                                    i19 = 0;
                                }
                                if (z5 == i19) {
                                    long whjgU = slsxwcw9k.whjgU(maznzqvm.f6rOkeW / f11, maznzqvm.whjgU / f12, yluyeVar);
                                    float f13 = f12;
                                    char c2 = c;
                                    int i20 = i18;
                                    long j4 = j3;
                                    float f14 = f11;
                                    GH189hEdB.nRQYckxJL(gH189hEdB, ezDzCv6, 3.2f * f6rOkeW2, whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    long j5 = ezDzCv6;
                                    GH189hEdB.nRQYckxJL(gH189hEdB, maznzqvm.ezDzCv6 ? XcKdE5p6S.LjzdkTaiR : ezDzCv62, f6rOkeW2 * 2.0f, whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    f11 = f14;
                                    i19 = 1;
                                    i18 = i20;
                                    j3 = j4;
                                    f12 = f13;
                                    c = c2;
                                    ezDzCv6 = j5;
                                } else {
                                    i19 = 1;
                                }
                            }
                            i18++;
                            c = c;
                        }
                        long j6 = ezDzCv6;
                        char c3 = c;
                        long j7 = j3;
                        float[] fArr3 = fArr2;
                        if (fArr3 != null) {
                            ArrayList arrayList4 = new ArrayList(4);
                            for (int DataModel_i21 = 0; DataModel_i21 < 4; DataModel_i21++) {
                                int i22 = DataModel_i21 * 2;
                                arrayList4.add(new GXIrryl0(slsxwcw9k.whjgU(fArr3[i22] / f11, fArr3[i22 + 1] / f12, yluyeVar)));
                            }
                            OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                            f6rOkeW3.AAWjF6fH(Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(0)).f6rOkeW >> c3)), Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(0)).f6rOkeW & j7)));
                            for (int i23 = 1; i23 < 4; i23++) {
                                f6rOkeW3.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(i23)).f6rOkeW >> c3)), Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(i23)).f6rOkeW & j7)));
                            }
                            f6rOkeW3.UgSSdblux();
                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW3, j6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6rOkeW2 * 4.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            long j8 = XcKdE5p6S.LjzdkTaiR;
                            float f15 = f6rOkeW2 * 2.0f;
                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW3, j8, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f15, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            long floatToRawIntBits = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(2)).f6rOkeW >> c3)) + Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(0)).f6rOkeW >> c3))) / 2.0f) << c3) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(2)).f6rOkeW & j7)) + Float.intBitsToFloat((int) (((GXIrryl0) arrayList4.get(0)).f6rOkeW & j7))) / 2.0f) & j7);
                            float f16 = f6rOkeW2 * 8.0f;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j8, GXIrryl0.HFMOOd6dn(floatToRawIntBits, (Float.floatToRawIntBits(f16) << c3) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & j7)), GXIrryl0.pCMOplmOO(floatToRawIntBits, (Float.floatToRawIntBits(f16) << c3) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & j7)), f15, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j8, GXIrryl0.HFMOOd6dn(floatToRawIntBits, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << c3) | (Float.floatToRawIntBits(f16) & j7)), GXIrryl0.pCMOplmOO(floatToRawIntBits, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << c3) | (Float.floatToRawIntBits(f16) & j7)), f15, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.IlzY9q(dlg4i);
                NypfFTf = dlg4i;
            } else {
                xxxbs83 = u7AVZt5;
                a9wpCYS2 = a9wpCYS;
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs83, (dLG4I) NypfFTf, a9wpCYS2, 0);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i18 = 1;
            hZG6iE9 = new HZG6iE9(f, f2, m9fuur, nypg7, iP4dvpDs, j, xiow1c, f3, j2, xxxbs82, i, i18) { // from class: uS3TGB
                public final /* synthetic */ float AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ m9fuUr ETXmI;
                public final /* synthetic */ xIoW1C K9OlLG;
                public final /* synthetic */ IP4dvpDs LyrUgTu;
                public final /* synthetic */ float QVd7WzeM;
                public final /* synthetic */ float VqSO4Lt;
                public final /* synthetic */ long qLct9R1Ik;
                public final /* synthetic */ xxxBs8 rj2oTU;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ nyPG7 yzolvGg;

                {
                    this.ADIKda = i18;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj22) {
                    int i92 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i92) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            EffectDef_b7ZaW2Sr.whjgU(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                            EffectDef_b7ZaW2Sr.whjgU(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static c12 yzolvGg(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            an0 an0Var = (an0) it.next();
            if (an0Var.ezDzCv6) {
                arrayList.add(bbMhSW.ADIKda);
            } else {
                arrayList.add(new bbMhSW(an0Var.f6rOkeW, an0Var.whjgU));
            }
        }
        return new c12(context, (bbMhSW[]) arrayList.toArray(new bbMhSW[arrayList.size()]));
    }
}
