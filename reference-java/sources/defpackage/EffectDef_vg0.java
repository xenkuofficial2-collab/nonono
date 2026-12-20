package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.media.ExifInterface;
import android.opengl.GLES20;
import android.os.Build;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.lazy.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.Closeable;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_vg0 {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static PKZt48 ETXmI;
    public static PKZt48 QVd7WzeM;
    public static PKZt48 yzolvGg;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(1), false, -432717674);
    public static final PoseTrack_I5TUgJER whjgU = new PoseTrack_I5TUgJER(new EffectDef_XjXER(2), false, -737251851);
    public static final PoseTrack_I5TUgJER ezDzCv6 = new PoseTrack_I5TUgJER(new EffectDef_XjXER(3), false, 145607518);
    public static final QE5a2Fq ul9uLJUM = new QE5a2Fq(0, false);
    public static final tkGRjv l844Z = new tkGRjv(2);
    public static final wdpiQb UgSSdblux = new wdpiQb(new dkKfU6DeM(4));
    public static final a9 HFMOOd6dn = new a9(19);
    public static final ak0 pCMOplmOO = new ak0(10);

    public static String A05T2PMh(String str) {
        str.getClass();
        if (!str.startsWith("posectl:") || !T2AXuk0.BeCsUfuE(str, ":value", false)) {
            return null;
        }
        String ICM9sxe = FrFCZD.ICM9sxe(FrFCZD.IlzY9q(str, "posectl:"), ":value");
        if (IlzY9q(ICM9sxe)) {
            return ICM9sxe;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x02b8, code lost:
    
        if (r54.l844Z(1) != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0344, code lost:
    
        if (r54.l844Z(0) == false) goto L239;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x035b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x039d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AAWjF6fH(final xxxBs8 xxxbs8, final LZbDahwo4 lZbDahwo4, final zFzmRRpJ zfzmrrpj, final PoseTrack_o48gYtA o48gyta, final boolean Ads_z, final UI_VipWXoCM vipWXoCM, final Timeline_t78RT t78rt, myIlNXjX8 myilnxjx8, final dLG4I dlg4i, final Rn7KVJ rn7KVJ, final Timeline_t78RT t78rt2, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        int i4;
        LZbDahwo4 lZbDahwo42;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        boolean HFMOOd6dn2;
        Object pnqobxcm;
        int i5;
        int i6;
        boolean z5;
        boolean z6;
        LZbDahwo4 lZbDahwo43;
        wsZe3 wsze3;
        boolean pCMOplmOO2;
        boolean z7;
        boolean HFMOOd6dn3;
        xxxBs8 xxxbs82;
        myIlNXjX8 myilnxjx82 = myilnxjx8;
        Object obj = DepthMeshTextureRenderer.kYyJL6z;
        a9wpCYS.tGbU5au(-572816025);
        if ((i & 6) == 0) {
            i3 = i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(lZbDahwo4) ? 32 : 16;
        }
        int i7 = i & 384;
        int Ads_i8 = Token.CATCH;
        if (i7 == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(zfzmrrpj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.l844Z(1) ? 16384 : 8192;
        }
        int UI_i9 = i & 196608;
        int i10 = Parser.ARGC_LIMIT;
        if (UI_i9 == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(o48gyta) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(vipWXoCM) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS.l844Z(0) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS.HFMOOd6dn(t78rt) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(myilnxjx82) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (a9wpCYS.ADIKda(dlg4i)) {
                Ads_i8 = 256;
            }
            i4 |= Ads_i8;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(obj) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(rn7KVJ) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (a9wpCYS.HFMOOd6dn(t78rt2)) {
                i10 = 131072;
            }
            i4 |= i10;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
        }
        int i11 = i4;
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (599187 & i11) == 599186) ? false : true)) {
            int i12 = i3 & Token.DOT;
            boolean z8 = i12 == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            Object obj3 = NypfFTf;
            if (z8 || NypfFTf == obj2) {
                final int i13 = 0;
                Object obj4 = new OeH2scV0n() { // from class: EnekcTQU
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int LyrUgTu;
                        int i14 = i13;
                        LZbDahwo4 lZbDahwo44 = lZbDahwo4;
                        switch (i14) {
                            case 0:
                                LyrUgTu = lZbDahwo44.LyrUgTu();
                                break;
                            default:
                                LyrUgTu = lZbDahwo44.LyrUgTu();
                                break;
                        }
                        return Integer.valueOf(LyrUgTu);
                    }
                };
                a9wpCYS.IlzY9q(obj4);
                obj3 = obj4;
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) obj3;
            int i14 = i3 >> 3;
            int i15 = i14 & 14;
            int i16 = i11 >> 15;
            int i17 = i15 | (i16 & Token.DOT) | (i11 & 896);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(i5TUgJER, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            boolean HFMOOd6dn4 = ((((i17 & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(lZbDahwo4)) || (i17 & 6) == 4) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(oeH2scV0n);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf2 == obj2) {
                Timeline_t78RT t78rt3 = Timeline_t78RT.rj2oTU;
                NypfFTf2 = new J6GPqv(0, 1, de0C1i.class, EffectDef_lpDEzQ097.rGxYDgGQl(new Billing_d7QC5z58(EffectDef_lpDEzQ097.rGxYDgGQl(new Xp2aC(oeH2scV0n, nxY6Wnl, nxY6Wnl2), t78rt3), 9, lZbDahwo4), t78rt3), ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;");
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            wsZe3 wsze32 = (wsZe3) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj5 = NypfFTf3;
            if (NypfFTf3 == obj2) {
                Object bZnQgG = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(bZnQgG);
                obj5 = bZnQgG;
            }
            umLoksz umloksz = (umLoksz) obj5;
            boolean z9 = i12 == 32;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            Object obj6 = NypfFTf4;
            if (z9 || NypfFTf4 == obj2) {
                final int i18 = 1;
                Object obj7 = new OeH2scV0n() { // from class: EnekcTQU
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int LyrUgTu;
                        int i142 = i18;
                        LZbDahwo4 lZbDahwo44 = lZbDahwo4;
                        switch (i142) {
                            case 0:
                                LyrUgTu = lZbDahwo44.LyrUgTu();
                                break;
                            default:
                                LyrUgTu = lZbDahwo44.LyrUgTu();
                                break;
                        }
                        return Integer.valueOf(LyrUgTu);
                    }
                };
                a9wpCYS.IlzY9q(obj7);
                obj6 = obj7;
            }
            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj6;
            int i19 = i3 >> 9;
            int i20 = (i3 & 65520) | (i19 & 458752) | (i19 & 3670016) | ((i11 << 21) & 29360128);
            int DataModel_i21 = i11 << 15;
            int i22 = i20 | (DataModel_i21 & 234881024) | (DataModel_i21 & 1879048192);
            boolean z10 = ((((i22 & 896) ^ 384) > 256 && a9wpCYS.HFMOOd6dn(zfzmrrpj)) || (i22 & 384) == 256) | ((((i22 & Token.DOT) ^ 48) > 32 && a9wpCYS.HFMOOd6dn(lZbDahwo4)) || (i22 & 48) == 32) | ((((i22 & 7168) ^ 3072) > 2048 && a9wpCYS.pCMOplmOO(false)) || (i22 & 3072) == 2048);
            if (((57344 & i22) ^ 24576) <= 16384) {
            }
            if ((i22 & 24576) != 16384) {
                z2 = false;
                boolean HFMOOd6dn5 = z10 | z2 | ((((i22 & 234881024) ^ 100663296) <= 67108864 && a9wpCYS.HFMOOd6dn(obj)) || (i22 & 100663296) == 67108864) | ((((i22 & 1879048192) ^ 805306368) <= 536870912 && a9wpCYS.HFMOOd6dn(rn7KVJ)) || (i22 & 805306368) == 536870912) | ((((i22 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6)) || (i22 & 1572864) == 1048576) | ((((i22 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(t78rt)) || (i22 & 12582912) == 8388608) | ((((i16 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(t78rt2)) || (i16 & 6) == 4) | a9wpCYS.HFMOOd6dn(oeH2scV0n2);
                if (((i22 & 458752) ^ 196608) <= 131072) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if ((i22 & 196608) != 131072) {
                    Ads_z4 = z3;
                    HFMOOd6dn2 = HFMOOd6dn5 | Ads_z4 | a9wpCYS.HFMOOd6dn(umloksz);
                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn2 || NypfFTf5 == obj2) {
                        i5 = 4;
                        i6 = i12;
                        z5 = true;
                        z6 = z3;
                        lZbDahwo43 = lZbDahwo4;
                        pnqobxcm = new PoseTrack_pnQOBxCm(lZbDahwo43, zfzmrrpj, t78rt, wsze32, oeH2scV0n2, rn7KVJ, t78rt2, umloksz);
                        wsze3 = wsze32;
                        a9wpCYS.IlzY9q(pnqobxcm);
                    } else {
                        z6 = z3;
                        i5 = 4;
                        pnqobxcm = NypfFTf5;
                        wsze3 = wsze32;
                        z5 = true;
                        lZbDahwo43 = lZbDahwo4;
                        i6 = i12;
                    }
                    qqwvC3 qqwvc3 = (qqwvC3) pnqobxcm;
                    pCMOplmOO2 = a9wpCYS.pCMOplmOO(z6) | ((((i15 ^ 6) > i5 || !a9wpCYS.HFMOOd6dn(lZbDahwo43)) && (i14 & 6) != i5) ? z6 ? 1 : 0 : z5);
                    Object NypfFTf6 = a9wpCYS.NypfFTf();
                    Object obj8 = NypfFTf6;
                    if (!pCMOplmOO2 || NypfFTf6 == obj2) {
                        Object hcfzvh40 = new Hcfzvh40(lZbDahwo43, z6, z6 ? 1 : 0);
                        a9wpCYS.IlzY9q(hcfzvh40);
                        obj8 = hcfzvh40;
                    }
                    nciSFQb ncisfqb = (nciSFQb) obj8;
                    z7 = ((i3 & 458752) == 131072 ? z5 : z6 ? 1 : 0) | (i6 == 32 ? z5 : z6 ? 1 : 0);
                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                    Object obj9 = NypfFTf7;
                    if (!z7 || NypfFTf7 == obj2) {
                        Object nh5nk = new NH5NK(o48gyta, lZbDahwo43);
                        a9wpCYS.IlzY9q(nh5nk);
                        obj9 = nh5nk;
                    }
                    NH5NK nh5nk2 = (NH5NK) obj9;
                    Pis48 pis48 = (Pis48) a9wpCYS.QVd7WzeM(HyRUnH.f6rOkeW);
                    HFMOOd6dn3 = (i6 == 32 ? z5 : z6 ? 1 : 0) | a9wpCYS.HFMOOd6dn(pis48);
                    Object NypfFTf8 = a9wpCYS.NypfFTf();
                    Object obj10 = NypfFTf8;
                    if (!HFMOOd6dn3 || NypfFTf8 == obj2) {
                        Object wkBz5 = new WkBz5(lZbDahwo43, pis48);
                        a9wpCYS.IlzY9q(wkBz5);
                        obj10 = wkBz5;
                    }
                    WkBz5 wkBz52 = (WkBz5) obj10;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    m2OfPOg7 m2ofpog7 = m2OfPOg7.AAWjF6fH;
                    if (Ads_z) {
                        a9wpCYS.rinpGNjq6(-853761213);
                        int i23 = i15 | ((i3 >> 21) & Token.DOT);
                        boolean z11 = ((((i23 & 14) ^ 6) <= i5 || !a9wpCYS.HFMOOd6dn(lZbDahwo43)) && (i23 & 6) != i5) ? false : z5;
                        if ((((i23 & Token.DOT) ^ 48) <= 32 || !a9wpCYS.l844Z(0)) && (i23 & 48) != 32) {
                            z5 = false;
                        }
                        boolean z12 = z11 | z5;
                        Object NypfFTf9 = a9wpCYS.NypfFTf();
                        Object obj11 = NypfFTf9;
                        if (z12 || NypfFTf9 == obj2) {
                            Object dr1hx5qf = new dr1Hx5QF(lZbDahwo43);
                            a9wpCYS.IlzY9q(dr1hx5qf);
                            obj11 = dr1hx5qf;
                        }
                        xxxbs82 = MediaCodec_X5PRUel.f6rOkeW((dr1Hx5QF) obj11, lZbDahwo43.v1apS, m2ofpog7);
                        z6 = false;
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(-853331429);
                        a9wpCYS.VqSO4Lt(z6);
                        xxxbs82 = ag92vGOx1;
                    }
                    xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(lZbDahwo43.u7AVZt5).l844Z(lZbDahwo43.LjzdkTaiR), wsze3, ncisfqb, m2ofpog7, Ads_z);
                    xxxBs8 l844Z2 = Ads_z ? whjgU2.l844Z(PoseTrack_JJERC.f6rOkeW(ag92vGOx1, z6, new UI_FQuNk(z6, lZbDahwo43, umloksz, 2))) : whjgU2.l844Z(ag92vGOx1);
                    lZbDahwo42 = lZbDahwo43;
                    myilnxjx82 = myilnxjx8;
                    EffectDef_r20.ul9uLJUM(wsze3, androidx.compose.ui.input.nestedscroll.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.yzolvGg(l844Z2.l844Z(xxxbs82), lZbDahwo43, m2ofpog7, Ads_z, nh5nk2, lZbDahwo43.qLct9R1Ik, false, vipWXoCM, wkBz52).l844Z(PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, lZbDahwo42, new PoseTrack_ZCUPcB58w(5, lZbDahwo42))), myilnxjx82, null), lZbDahwo42.O6GpiiET, qqwvc3, a9wpCYS, 0);
                }
                Ads_z4 = true;
                HFMOOd6dn2 = HFMOOd6dn5 | Ads_z4 | a9wpCYS.HFMOOd6dn(umloksz);
                Object NypfFTf52 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2) {
                }
                i5 = 4;
                i6 = i12;
                z5 = true;
                z6 = z3;
                lZbDahwo43 = lZbDahwo4;
                pnqobxcm = new PoseTrack_pnQOBxCm(lZbDahwo43, zfzmrrpj, t78rt, wsze32, oeH2scV0n2, rn7KVJ, t78rt2, umloksz);
                wsze3 = wsze32;
                a9wpCYS.IlzY9q(pnqobxcm);
                qqwvC3 qqwvc32 = (qqwvC3) pnqobxcm;
                pCMOplmOO2 = a9wpCYS.pCMOplmOO(z6) | ((((i15 ^ 6) > i5 || !a9wpCYS.HFMOOd6dn(lZbDahwo43)) && (i14 & 6) != i5) ? z6 ? 1 : 0 : z5);
                Object NypfFTf62 = a9wpCYS.NypfFTf();
                Object obj82 = NypfFTf62;
                if (!pCMOplmOO2) {
                }
                Object hcfzvh402 = new Hcfzvh40(lZbDahwo43, z6, z6 ? 1 : 0);
                a9wpCYS.IlzY9q(hcfzvh402);
                obj82 = hcfzvh402;
                nciSFQb ncisfqb2 = (nciSFQb) obj82;
                if (i6 == 32) {
                }
                z7 = ((i3 & 458752) == 131072 ? z5 : z6 ? 1 : 0) | (i6 == 32 ? z5 : z6 ? 1 : 0);
                Object NypfFTf72 = a9wpCYS.NypfFTf();
                Object obj92 = NypfFTf72;
                if (!z7) {
                }
                Object nh5nk3 = new NH5NK(o48gyta, lZbDahwo43);
                a9wpCYS.IlzY9q(nh5nk3);
                obj92 = nh5nk3;
                NH5NK nh5nk22 = (NH5NK) obj92;
                Pis48 pis482 = (Pis48) a9wpCYS.QVd7WzeM(HyRUnH.f6rOkeW);
                HFMOOd6dn3 = (i6 == 32 ? z5 : z6 ? 1 : 0) | a9wpCYS.HFMOOd6dn(pis482);
                Object NypfFTf82 = a9wpCYS.NypfFTf();
                Object obj102 = NypfFTf82;
                if (!HFMOOd6dn3) {
                }
                Object wkBz53 = new WkBz5(lZbDahwo43, pis482);
                a9wpCYS.IlzY9q(wkBz53);
                obj102 = wkBz53;
                WkBz5 wkBz522 = (WkBz5) obj102;
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                m2OfPOg7 m2ofpog72 = m2OfPOg7.AAWjF6fH;
                if (Ads_z) {
                }
                xxxBs8 whjgU22 = MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(lZbDahwo43.u7AVZt5).l844Z(lZbDahwo43.LjzdkTaiR), wsze3, ncisfqb2, m2ofpog72, Ads_z);
                if (Ads_z) {
                }
                lZbDahwo42 = lZbDahwo43;
                myilnxjx82 = myilnxjx8;
                EffectDef_r20.ul9uLJUM(wsze3, androidx.compose.ui.input.nestedscroll.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.yzolvGg(l844Z2.l844Z(xxxbs82), lZbDahwo43, m2ofpog72, Ads_z, nh5nk22, lZbDahwo43.qLct9R1Ik, false, vipWXoCM, wkBz522).l844Z(PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx12, lZbDahwo42, new PoseTrack_ZCUPcB58w(5, lZbDahwo42))), myilnxjx82, null), lZbDahwo42.O6GpiiET, qqwvc32, a9wpCYS, 0);
            }
            z2 = true;
            boolean HFMOOd6dn52 = z10 | z2 | ((((i22 & 234881024) ^ 100663296) <= 67108864 && a9wpCYS.HFMOOd6dn(obj)) || (i22 & 100663296) == 67108864) | ((((i22 & 1879048192) ^ 805306368) <= 536870912 && a9wpCYS.HFMOOd6dn(rn7KVJ)) || (i22 & 805306368) == 536870912) | ((((i22 & 3670016) ^ 1572864) <= 1048576 && a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6)) || (i22 & 1572864) == 1048576) | ((((i22 & 29360128) ^ 12582912) <= 8388608 && a9wpCYS.HFMOOd6dn(t78rt)) || (i22 & 12582912) == 8388608) | ((((i16 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(t78rt2)) || (i16 & 6) == 4) | a9wpCYS.HFMOOd6dn(oeH2scV0n2);
            if (((i22 & 458752) ^ 196608) <= 131072) {
            }
            if ((i22 & 196608) != 131072) {
            }
            Ads_z4 = true;
            HFMOOd6dn2 = HFMOOd6dn52 | Ads_z4 | a9wpCYS.HFMOOd6dn(umloksz);
            Object NypfFTf522 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2) {
            }
            i5 = 4;
            i6 = i12;
            z5 = true;
            z6 = z3;
            lZbDahwo43 = lZbDahwo4;
            pnqobxcm = new PoseTrack_pnQOBxCm(lZbDahwo43, zfzmrrpj, t78rt, wsze32, oeH2scV0n2, rn7KVJ, t78rt2, umloksz);
            wsze3 = wsze32;
            a9wpCYS.IlzY9q(pnqobxcm);
            qqwvC3 qqwvc322 = (qqwvC3) pnqobxcm;
            pCMOplmOO2 = a9wpCYS.pCMOplmOO(z6) | ((((i15 ^ 6) > i5 || !a9wpCYS.HFMOOd6dn(lZbDahwo43)) && (i14 & 6) != i5) ? z6 ? 1 : 0 : z5);
            Object NypfFTf622 = a9wpCYS.NypfFTf();
            Object obj822 = NypfFTf622;
            if (!pCMOplmOO2) {
            }
            Object hcfzvh4022 = new Hcfzvh40(lZbDahwo43, z6, z6 ? 1 : 0);
            a9wpCYS.IlzY9q(hcfzvh4022);
            obj822 = hcfzvh4022;
            nciSFQb ncisfqb22 = (nciSFQb) obj822;
            if (i6 == 32) {
            }
            z7 = ((i3 & 458752) == 131072 ? z5 : z6 ? 1 : 0) | (i6 == 32 ? z5 : z6 ? 1 : 0);
            Object NypfFTf722 = a9wpCYS.NypfFTf();
            Object obj922 = NypfFTf722;
            if (!z7) {
            }
            Object nh5nk32 = new NH5NK(o48gyta, lZbDahwo43);
            a9wpCYS.IlzY9q(nh5nk32);
            obj922 = nh5nk32;
            NH5NK nh5nk222 = (NH5NK) obj922;
            Pis48 pis4822 = (Pis48) a9wpCYS.QVd7WzeM(HyRUnH.f6rOkeW);
            HFMOOd6dn3 = (i6 == 32 ? z5 : z6 ? 1 : 0) | a9wpCYS.HFMOOd6dn(pis4822);
            Object NypfFTf822 = a9wpCYS.NypfFTf();
            Object obj1022 = NypfFTf822;
            if (!HFMOOd6dn3) {
            }
            Object wkBz532 = new WkBz5(lZbDahwo43, pis4822);
            a9wpCYS.IlzY9q(wkBz532);
            obj1022 = wkBz532;
            WkBz5 wkBz5222 = (WkBz5) obj1022;
            Ag92vGOx1 ag92vGOx122 = Ag92vGOx1.f6rOkeW;
            m2OfPOg7 m2ofpog722 = m2OfPOg7.AAWjF6fH;
            if (Ads_z) {
            }
            xxxBs8 whjgU222 = MediaCodec_X5PRUel.whjgU(xxxbs8.l844Z(lZbDahwo43.u7AVZt5).l844Z(lZbDahwo43.LjzdkTaiR), wsze3, ncisfqb22, m2ofpog722, Ads_z);
            if (Ads_z) {
            }
            lZbDahwo42 = lZbDahwo43;
            myilnxjx82 = myilnxjx8;
            EffectDef_r20.ul9uLJUM(wsze3, androidx.compose.ui.input.nestedscroll.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.yzolvGg(l844Z2.l844Z(xxxbs82), lZbDahwo43, m2ofpog722, Ads_z, nh5nk222, lZbDahwo43.qLct9R1Ik, false, vipWXoCM, wkBz5222).l844Z(PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx122, lZbDahwo42, new PoseTrack_ZCUPcB58w(5, lZbDahwo42))), myilnxjx82, null), lZbDahwo42.O6GpiiET, qqwvc322, a9wpCYS, 0);
        } else {
            lZbDahwo42 = lZbDahwo4;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final LZbDahwo4 lZbDahwo44 = lZbDahwo42;
            final myIlNXjX8 myilnxjx83 = myilnxjx82;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: jRBgzmg
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj12, Object obj13) {
                    ((Integer) obj13).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    EffectDef_vg0.AAWjF6fH(xxxBs8.this, lZbDahwo44, zfzmrrpj, o48gyta, Ads_z, vipWXoCM, t78rt, myilnxjx83, dlg4i, rn7KVJ, t78rt2, i5TUgJER, (PoseTrack_A9wpCYS) obj12, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static DataModel_yluye ABtCvv(String str) {
        Object obj;
        str.getClass();
        if (str.startsWith("mask:")) {
            String IlzY9q = FrFCZD.IlzY9q(str, "mask:");
            String NrZbcH = FrFCZD.NrZbcH(IlzY9q, ':', "");
            mBbMGb mbbmgb = VYOb3qYYf.Companion;
            String qKXwb9 = FrFCZD.qKXwb9(IlzY9q, ':', IlzY9q);
            mbbmgb.getClass();
            Iterator<E> it = VYOb3qYYf.whjgU().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((VYOb3qYYf) obj).getId(), qKXwb9)) {
                    break;
                }
            }
            VYOb3qYYf vYOb3qYYf = (VYOb3qYYf) obj;
            if (vYOb3qYYf != null && NrZbcH.length() != 0) {
                return new DataModel_yluye(NrZbcH, vYOb3qYYf);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(final String str, final boolean Ads_z, final boolean z2, final boolean z3, boolean Ads_z4, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final OeH2scV0n oeH2scV0n5, OeH2scV0n oeH2scV0n6, xxxBs8 xxxbs8, xxxBs8 xxxbs82, final boolean z5, boolean z6, String str2, OeH2scV0n oeH2scV0n7, String str3, String str4, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        boolean z7;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        OeH2scV0n oeH2scV0n8;
        final xxxBs8 xxxbs83;
        final xxxBs8 xxxbs84;
        final boolean z8;
        final String str5;
        final OeH2scV0n oeH2scV0n9;
        final String str6;
        final String str7;
        final boolean z9;
        d1j8kzvbl v1apS;
        Rn7KVJ rn7KVJ;
        pn7NluK0v pn7nluk0v;
        boolean z10;
        float f;
        boolean z11;
        Ag92vGOx1 ag92vGOx1;
        String str8;
        String str9;
        String str10;
        OeH2scV0n oeH2scV0n10;
        String str11;
        int i16;
        int i17;
        boolean z12;
        clnTCv2M clntcv2m;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
        str.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        a9wpCYS2.tGbU5au(330397163);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        int i18 = i & 384;
        int i19 = Token.CATCH;
        if (i18 == 0) {
            i4 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS2.pCMOplmOO(z3) ? 2048 : 1024;
        }
        int i20 = i3 & 16;
        if (i20 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            z7 = Ads_z4;
            i4 |= a9wpCYS2.pCMOplmOO(z7) ? 16384 : 8192;
            if ((i & 196608) == 0) {
                i4 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 131072 : 65536;
            }
            if ((i & 1572864) != 0) {
                i5 = i20;
                i4 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 1048576 : 524288;
            } else {
                i5 = i20;
            }
            if ((i & 12582912) == 0) {
                i4 |= a9wpCYS2.ADIKda(oeH2scV0n3) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i4 |= a9wpCYS2.ADIKda(oeH2scV0n4) ? 67108864 : 33554432;
            }
            if ((i & 805306368) == 0) {
                i4 |= a9wpCYS2.ADIKda(oeH2scV0n5) ? 536870912 : 268435456;
            }
            i6 = i4;
            if ((i2 & 6) != 0) {
                i7 = (a9wpCYS2.ADIKda(oeH2scV0n6) ? 4 : 2) | i2;
            } else {
                i7 = i2;
            }
            int DataModel_i21 = i7 | 48;
            Ads_i8 = i3 & 4096;
            if (Ads_i8 == 0) {
                DataModel_i21 = i7 | 432;
            } else if ((i2 & 384) == 0) {
                if (a9wpCYS2.HFMOOd6dn(xxxbs82)) {
                    i19 = 256;
                }
                DataModel_i21 |= i19;
                if ((i2 & 3072) == 0) {
                    DataModel_i21 |= a9wpCYS2.pCMOplmOO(z5) ? 2048 : 1024;
                }
                int i22 = DataModel_i21;
                UI_i9 = i3 & 16384;
                if (UI_i9 != 0) {
                    i10 = i22 | 24576;
                } else {
                    i10 = i22;
                    if ((i2 & 24576) == 0) {
                        i10 |= a9wpCYS2.pCMOplmOO(z6) ? 16384 : 8192;
                        i11 = i3 & 32768;
                        if (i11 == 0) {
                            i10 |= 196608;
                        } else if ((i2 & 196608) == 0) {
                            i10 |= a9wpCYS2.HFMOOd6dn(str2) ? 131072 : 65536;
                        }
                        i12 = i3 & Parser.ARGC_LIMIT;
                        if (i12 == 0) {
                            i10 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            i10 |= a9wpCYS2.ADIKda(oeH2scV0n7) ? 1048576 : 524288;
                        }
                        i13 = i3 & 131072;
                        if (i13 == 0) {
                            i10 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            i10 |= a9wpCYS2.HFMOOd6dn(str3) ? 8388608 : 4194304;
                        }
                        i14 = i3 & 262144;
                        if (i14 == 0) {
                            i10 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            i10 |= a9wpCYS2.HFMOOd6dn(str4) ? 67108864 : 33554432;
                        }
                        i15 = i10;
                        if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i15 & 38347923) != 38347922)) {
                            oeH2scV0n8 = oeH2scV0n6;
                            a9wpCYS2.VIhQS3();
                            xxxbs83 = xxxbs8;
                            xxxbs84 = xxxbs82;
                            z8 = z6;
                            str5 = str2;
                            oeH2scV0n9 = oeH2scV0n7;
                            str6 = str3;
                            str7 = str4;
                            z9 = z7;
                        } else {
                            boolean z13 = i5 != 0 ? false : z7;
                            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                            xxxBs8 xxxbs85 = Ads_i8 != 0 ? ag92vGOx12 : xxxbs82;
                            boolean z14 = UI_i9 != 0 ? false : z6;
                            String str12 = i11 != 0 ? null : str2;
                            OeH2scV0n oeH2scV0n11 = i12 != 0 ? null : oeH2scV0n7;
                            String str13 = i13 != 0 ? null : str3;
                            String str14 = i14 != 0 ? null : str4;
                            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                            tjvwl whjgU2 = kw71SC.whjgU(8.0f);
                            boolean z15 = z13;
                            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(UgSSdblux2, XcKdE5p6S.ul9uLJUM);
                            Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.O6GpiiET;
                            pn7NluK0v pn7nluk0v2 = EffectDef_kpF3wsvz.f6rOkeW;
                            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v2, rn7KVJ2, a9wpCYS2, 48);
                            String str15 = str13;
                            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO2);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                            if (z5) {
                                a9wpCYS2.rinpGNjq6(30596467);
                                xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx12, 14.0f), 1.0f);
                                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                                rn7KVJ = rn7KVJ2;
                                pn7nluk0v = pn7nluk0v2;
                                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ezDzCv62);
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                    a9wpCYS2.ETXmI(kJ6awnFR5);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                                f = 1.0f;
                                z11 = false;
                                wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx12, 2.0f), 0.7f), XcKdE5p6S.v1apS, kw71SC.whjgU(1.0f)), a9wpCYS2, 0);
                                z10 = true;
                                a9wpCYS2.VqSO4Lt(true);
                            } else {
                                rn7KVJ = rn7KVJ2;
                                pn7nluk0v = pn7nluk0v2;
                                z10 = true;
                                f = 1.0f;
                                z11 = false;
                                a9wpCYS2.rinpGNjq6(26812731);
                            }
                            a9wpCYS2.VqSO4Lt(z11);
                            PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                            xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(jBDvxFC.ezDzCv6(ag92vGOx12, f, z10), f), whjgU2), z15 ? XcKdE5p6S.VqSO4Lt : XcKdE5p6S.K9OlLG, whjgU2);
                            boolean z16 = (i6 & 458752) == 131072;
                            Object NypfFTf = a9wpCYS2.NypfFTf();
                            ss1 ss1Var = FIgRr.f6rOkeW;
                            int i23 = 14;
                            if (z16 || NypfFTf == ss1Var) {
                                NypfFTf = new TdWgjhvIa(i23, oeH2scV0n);
                                a9wpCYS2.IlzY9q(NypfFTf);
                            }
                            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, null, (OeH2scV0n) NypfFTf, 15), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg4);
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
                            xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(xxxbs85, TimelineKeyframeEngine.ezDzCv6, 12.0f, 10.0f, 12.0f, 1);
                            xxxBs8 xxxbs86 = xxxbs85;
                            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM3);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg5);
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH4);
                            PoseTrack_kDhNd.f6rOkeW(EffectDef_q6Jrxn.v1apS(), "Reorder", K1RHrz.wZgCypW(ag92vGOx12, 16.0f), z15 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS2, 432, 0);
                            a9wpCYS2.VqSO4Lt(true);
                            xxxBs8 ezDzCv63 = jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true);
                            uTZMx f6rOkeW4 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                            int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ezDzCv63);
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW4);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg6);
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH5);
                            wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                            int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx12);
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW5);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg7);
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH6);
                            PoseTrack_SOH0xex.whjgU(str, jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, false), z14 ? XcKdE5p6S.udFZ2CUi : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS2, (i6 & 14) | 1597440, 24960, 241576);
                            if (str14 != null) {
                                a9wpCYS2.rinpGNjq6(-1268755523);
                                ag92vGOx1 = ag92vGOx12;
                                String str16 = str14;
                                PoseTrack_SOH0xex.whjgU(str16, androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx12, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), XcKdE5p6S.qLct9R1Ik, kw71SC.whjgU(4.0f)), 4.0f, 1.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(8), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS2, ((i15 >> 24) & 14) | 1597824, 24576, 245672);
                                str8 = str16;
                            } else {
                                ag92vGOx1 = ag92vGOx12;
                                str8 = str14;
                                a9wpCYS2.rinpGNjq6(-1274779815);
                            }
                            a9wpCYS2.VqSO4Lt(false);
                            a9wpCYS2.VqSO4Lt(true);
                            if (str12 != null) {
                                a9wpCYS2.rinpGNjq6(256747724);
                                String str17 = str12;
                                PoseTrack_SOH0xex.whjgU(str17, null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS2, ((i15 >> 15) & 14) | 24960, 24960, 241642);
                                str9 = str17;
                            } else {
                                str9 = str12;
                                a9wpCYS2.rinpGNjq6(250077237);
                            }
                            a9wpCYS2.VqSO4Lt(false);
                            a9wpCYS2.VqSO4Lt(true);
                            if (oeH2scV0n11 != null) {
                                a9wpCYS2.rinpGNjq6(938624556);
                                str10 = str15;
                                OeH2scV0n oeH2scV0n12 = oeH2scV0n11;
                                EffectDef_ts0.ADIKda(oeH2scV0n12, K1RHrz.wZgCypW(ag92vGOx1, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-2101469110, new PoseTrack_skLZXB(str10, 6), a9wpCYS2), a9wpCYS2, ((i15 >> 18) & 14) | 1572912, 60);
                                oeH2scV0n10 = oeH2scV0n12;
                            } else {
                                str10 = str15;
                                oeH2scV0n10 = oeH2scV0n11;
                                a9wpCYS2.rinpGNjq6(931604575);
                            }
                            a9wpCYS2.VqSO4Lt(false);
                            EffectDef_ts0.ADIKda(oeH2scV0n2, K1RHrz.wZgCypW(ag92vGOx1, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1773899205, new PoseTrack_McCPh7(4, Ads_z), a9wpCYS2), a9wpCYS2, ((i6 >> 18) & 14) | 1572912, 60);
                            if (z3 || z2) {
                                a9wpCYS2.rinpGNjq6(939727350);
                                str11 = str10;
                                i16 = 1572912;
                                i17 = 4;
                                z12 = false;
                                clntcv2m = clntcv2m2;
                                EffectDef_ts0.ADIKda(oeH2scV0n, K1RHrz.wZgCypW(ag92vGOx1, 28.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(318989107, new PoseTrack_W8CJC(z3, clntcv2m2, 5), a9wpCYS2), a9wpCYS2, ((i6 >> 15) & 14) | 1572912, 60);
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                a9wpCYS2.rinpGNjq6(940236215);
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 28.0f));
                                a9wpCYS2.VqSO4Lt(false);
                                clntcv2m = clntcv2m2;
                                str11 = str10;
                                z12 = false;
                                i16 = 1572912;
                                i17 = 4;
                            }
                            int i24 = i6 >> 21;
                            EffectDef_ts0.ADIKda(oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx1, 28.0f), false, null, null, EffectDef_t4.whjgU, a9wpCYS2, (i24 & 14) | i16, 60);
                            String FDUUqOx = clntcv2m.FDUUqOx();
                            String I9Pif = oeH2scV0n5 != null ? clntcv2m.I9Pif() : null;
                            boolean z17 = (i6 & 1879048192) == 536870912 ? true : z12;
                            Object NypfFTf2 = a9wpCYS2.NypfFTf();
                            if (z17 || NypfFTf2 == ss1Var) {
                                NypfFTf2 = new TdWgjhvIa(15, oeH2scV0n5);
                                a9wpCYS2.IlzY9q(NypfFTf2);
                            }
                            OeH2scV0n oeH2scV0n13 = (OeH2scV0n) NypfFTf2;
                            String cfYo74I = oeH2scV0n6 != null ? clntcv2m.cfYo74I() : null;
                            boolean z18 = (i15 & 14) == i17 ? true : z12;
                            Object NypfFTf3 = a9wpCYS2.NypfFTf();
                            if (z18 || NypfFTf3 == ss1Var) {
                                oeH2scV0n8 = oeH2scV0n6;
                                NypfFTf3 = new TdWgjhvIa(16, oeH2scV0n8);
                                a9wpCYS2.IlzY9q(NypfFTf3);
                            } else {
                                oeH2scV0n8 = oeH2scV0n6;
                            }
                            PoseTrack_AMB0wZuB.f6rOkeW(FDUUqOx, oeH2scV0n4, null, I9Pif, oeH2scV0n13, cfYo74I, (OeH2scV0n) NypfFTf3, a9wpCYS2, i24 & Token.DOT);
                            a9wpCYS2 = a9wpCYS2;
                            a9wpCYS2.VqSO4Lt(true);
                            a9wpCYS2.VqSO4Lt(true);
                            xxxbs84 = xxxbs86;
                            z9 = z15;
                            str7 = str8;
                            xxxbs83 = ag92vGOx1;
                            str6 = str11;
                            oeH2scV0n9 = oeH2scV0n10;
                            z8 = z14;
                            str5 = str9;
                        }
                        v1apS = a9wpCYS2.v1apS();
                        if (v1apS == null) {
                            final OeH2scV0n oeH2scV0n14 = oeH2scV0n8;
                            v1apS.ul9uLJUM = new HZG6iE9() { // from class: oFD0cr
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                                    EffectDef_vg0.ADIKda(str, Ads_z, z2, z3, z9, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n14, xxxbs83, xxxbs84, z5, z8, str5, oeH2scV0n9, str6, str7, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i3);
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            return;
                        }
                        return;
                    }
                }
                i11 = i3 & 32768;
                if (i11 == 0) {
                }
                i12 = i3 & Parser.ARGC_LIMIT;
                if (i12 == 0) {
                }
                i13 = i3 & 131072;
                if (i13 == 0) {
                }
                i14 = i3 & 262144;
                if (i14 == 0) {
                }
                i15 = i10;
                if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i15 & 38347923) != 38347922)) {
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                }
            }
            if ((i2 & 3072) == 0) {
            }
            int i222 = DataModel_i21;
            UI_i9 = i3 & 16384;
            if (UI_i9 != 0) {
            }
            i11 = i3 & 32768;
            if (i11 == 0) {
            }
            i12 = i3 & Parser.ARGC_LIMIT;
            if (i12 == 0) {
            }
            i13 = i3 & 131072;
            if (i13 == 0) {
            }
            i14 = i3 & 262144;
            if (i14 == 0) {
            }
            i15 = i10;
            if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i15 & 38347923) != 38347922)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
            }
        }
        z7 = Ads_z4;
        if ((i & 196608) == 0) {
        }
        if ((i & 1572864) != 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i6 = i4;
        if ((i2 & 6) != 0) {
        }
        int i212 = i7 | 48;
        Ads_i8 = i3 & 4096;
        if (Ads_i8 == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        int i2222 = i212;
        UI_i9 = i3 & 16384;
        if (UI_i9 != 0) {
        }
        i11 = i3 & 32768;
        if (i11 == 0) {
        }
        i12 = i3 & Parser.ARGC_LIMIT;
        if (i12 == 0) {
        }
        i13 = i3 & 131072;
        if (i13 == 0) {
        }
        i14 = i3 & 262144;
        if (i14 == 0) {
        }
        i15 = i10;
        if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 306783379) == 306783378 || (i15 & 38347923) != 38347922)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static gNbUC BeCsUfuE(MXY7djyM mXY7djyM, long j, int i) {
        if ((i & 4) != 0) {
            j = 0;
        }
        return new gNbUC(mXY7djyM, I6jEBWk.ADIKda, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v0, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r7v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [DataModel_yluye] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MediaCodec_khwFzL CaRhJh1(DataModel_ku1nCC8J ku1ncc8j, PoseTrack_A9wpCYS a9wpCYS) {
        ?? r7;
        DataModel_yluye yluyeVar;
        PoseTrack_gUo9vfan guo9vfan;
        PoseTrack_gUo9vfan guo9vfan2;
        ku1ncc8j.getClass();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = ku1ncc8j.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            r7 = 0;
            r7 = 0;
            r7 = 0;
            if (!l3yuamda6.hasNext()) {
                break;
            }
            wrznDVW wrzndvw = (wrznDVW) l3yuamda6.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            if (upkbnef != null && (guo9vfan2 = upkbnef.f6rOkeW) != null) {
                if (guo9vfan2.rGxYDgGQl.isEmpty()) {
                    guo9vfan2 = null;
                }
                if (guo9vfan2 != null) {
                    r7 = new DataModel_yluye(wrzndvw.f6rOkeW, guo9vfan2);
                }
            }
            if (r7 != 0) {
                arrayList.add(r7);
            }
        }
        Map M2b6zB = P70L5.M2b6zB(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(M2b6zB.size()));
        for (Map.Entry entry : M2b6zB.entrySet()) {
            Object key = entry.getKey();
            PoseTrack_gUo9vfan guo9vfan3 = (PoseTrack_gUo9vfan) entry.getValue();
            linkedHashMap.put(key, new DataModel_ghIqyIBc(guo9vfan3.f6rOkeW, guo9vfan3.whjgU, guo9vfan3.O6GpiiET));
        }
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        boolean ADIKda2 = a9wpCYS.ADIKda(M2b6zB) | a9wpCYS.ADIKda(vyuNBw);
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        Object obj = NypfFTf;
        if (ADIKda2 || NypfFTf == ss1Var) {
            S0zrp61M s0zrp61M = new S0zrp61M(M2b6zB, vyuNBw, r7, 7);
            a9wpCYS.IlzY9q(s0zrp61M);
            obj = s0zrp61M;
        }
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        Map map = (Map) EffectDef_lpDEzQ097.HyZdy(lQieKsISC, linkedHashMap, vyuNBw, (HZG6iE9) obj, a9wpCYS, 6).getValue();
        ArrayList arrayList2 = new ArrayList();
        ListIterator listIterator2 = ku1ncc8j.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
            if (!l3yuamda62.hasNext()) {
                break;
            }
            wrznDVW wrzndvw2 = (wrznDVW) l3yuamda62.next();
            BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
            uPkbNEF upkbnef2 = bR5hKZl92 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl92 : null;
            if (upkbnef2 != null && (guo9vfan = upkbnef2.f6rOkeW) != null) {
                if (guo9vfan.LjzdkTaiR.isEmpty()) {
                    guo9vfan = null;
                }
                if (guo9vfan != null) {
                    yluyeVar = new DataModel_yluye(wrzndvw2.f6rOkeW, guo9vfan);
                    if (yluyeVar == null) {
                        arrayList2.add(yluyeVar);
                    }
                }
            }
            yluyeVar = null;
            if (yluyeVar == null) {
            }
        }
        Map M2b6zB2 = P70L5.M2b6zB(arrayList2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(M2b6zB2.size()));
        for (Map.Entry entry2 : M2b6zB2.entrySet()) {
            Object key2 = entry2.getKey();
            PoseTrack_gUo9vfan guo9vfan4 = (PoseTrack_gUo9vfan) entry2.getValue();
            linkedHashMap2.put(key2, new DataModel_yluye(guo9vfan4.f6rOkeW, guo9vfan4.whjgU));
        }
        j3Y7HY j3y7hy = EffectDef_kg2B870dM.ezDzCv6;
        boolean ADIKda3 = a9wpCYS.ADIKda(M2b6zB2) | a9wpCYS.ADIKda(j3y7hy);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        Object obj2 = NypfFTf2;
        if (ADIKda3 || NypfFTf2 == ss1Var) {
            S0zrp61M s0zrp61M2 = new S0zrp61M(M2b6zB2, j3y7hy, r7, 4);
            a9wpCYS.IlzY9q(s0zrp61M2);
            obj2 = s0zrp61M2;
        }
        return new MediaCodec_khwFzL(map, (Map) EffectDef_lpDEzQ097.HyZdy(lQieKsISC, linkedHashMap2, j3y7hy, (HZG6iE9) obj2, a9wpCYS, 6).getValue());
    }

    public static final H2ruV DeqBrqJkz(m9fuUr m9fuur, float f, float f2, float f3) {
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, f, f2, f3);
        return new H2ruV(OOSfM96gc[0], OOSfM96gc[1], OOSfM96gc[2]);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(String str, boolean Ads_z, xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str2;
        int i3;
        xxxBs8 xxxbs82;
        PoseTrack_A9wpCYS a9wpCYS2;
        d1j8kzvbl v1apS;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-988848641);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (a9wpCYS.HFMOOd6dn(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
            if ((i & 3072) == 0) {
                i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VIhQS3();
            } else {
                xxxBs8 xxxbs83 = i4 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(xxxbs83, 34.0f), Ads_z ? XcKdE5p6S.j8bBm6Bc : XcKdE5p6S.K9OlLG, kw71SC.whjgU(6.0f)), false, null, null, oeH2scV0n, 15), 14.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                PoseTrack_SOH0xex.whjgU(str2, null, Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597440, 0, 262058);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                xxxbs82 = xxxbs83;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new QhjG8(str, Ads_z, xxxbs82, oeH2scV0n, i, i2, 0);
                return;
            }
            return;
        }
        xxxbs82 = xxxbs8;
        if ((i & 3072) == 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static DataModel_yluye EdgpIq(int i, int i2, QE5a2Fq qE5a2Fq) {
        int i3 = qE5a2Fq.f6rOkeW;
        return (i3 == 90 || i3 == 270) ? new DataModel_yluye(Integer.valueOf(i2), Integer.valueOf(i)) : new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final String HFMOOd6dn(Set set, OSGXH0Fd6 oSGXH0Fd6) {
        boolean contains = set.contains(oSGXH0Fd6.whjgU);
        String str = oSGXH0Fd6.whjgU;
        if (!contains) {
            return str;
        }
        String str2 = oSGXH0Fd6.UgSSdblux;
        if (FrFCZD.M2b6zB(str2)) {
            str2 = oSGXH0Fd6.l844Z;
        }
        return str + " · " + ((Object) str2);
    }

    public static float[] HyZdy(m9fuUr m9fuur, float f, float f2) {
        m9fuur.getClass();
        H2ruV ICM9sxe = ICM9sxe(new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), m9fuur, f, f2);
        H2ruV DeqBrqJkz = DeqBrqJkz(m9fuur, m9fuur.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        H2ruV DeqBrqJkz2 = DeqBrqJkz(m9fuur, TimelineKeyframeEngine.ezDzCv6, m9fuur.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6);
        H2ruV DeqBrqJkz3 = DeqBrqJkz(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (float) Math.sqrt(Math.abs(r14 * r2)));
        return new float[]{DeqBrqJkz.f6rOkeW, DeqBrqJkz.whjgU, DeqBrqJkz.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, DeqBrqJkz2.f6rOkeW, DeqBrqJkz2.whjgU, DeqBrqJkz2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, DeqBrqJkz3.f6rOkeW, DeqBrqJkz3.whjgU, DeqBrqJkz3.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6, 1.0f};
    }

    public static H2ruV ICM9sxe(H2ruV h2ruV, m9fuUr m9fuur, float f, float f2) {
        h2ruV.getClass();
        m9fuur.getClass();
        float f3 = m9fuur.HFMOOd6dn * f;
        float f4 = m9fuur.pCMOplmOO * f2;
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, (h2ruV.f6rOkeW - f3) * m9fuur.ezDzCv6, (h2ruV.whjgU - f4) * m9fuur.ul9uLJUM, ((float) Math.sqrt(Math.abs(r4 * UI_r6))) * h2ruV.ezDzCv6);
        return new H2ruV(m9fuur.f6rOkeW + f3 + OOSfM96gc[0], m9fuur.whjgU + f4 + OOSfM96gc[1], (-m9fuur.ADIKda) + OOSfM96gc[2]);
    }

    public static Havw2 IexGxNR(oc864eBag oc864ebag, float f) {
        oc864ebag.getClass();
        if (Math.abs(f) > Float.MAX_VALUE || f <= TimelineKeyframeEngine.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        x2H0KUDb1 ABtCvv = EffectDef_IbZHUkiv.ABtCvv(oc864ebag.f6rOkeW);
        H2ruV h2ruV = ABtCvv.f6rOkeW;
        float f2 = h2ruV.whjgU;
        float f3 = h2ruV.f6rOkeW;
        H2ruV h2ruV2 = ABtCvv.whjgU;
        float f4 = h2ruV2.whjgU;
        float f5 = h2ruV2.f6rOkeW;
        if (ABtCvv.ezDzCv6() <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(ABtCvv.ezDzCv6()) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float ezDzCv62 = (0.5f * f) / ABtCvv.ezDzCv6();
        float f6 = (f5 - f3) * ezDzCv62;
        float UI_f7 = (f4 - f2) * ezDzCv62;
        H2ruV whjgU2 = ABtCvv.whjgU();
        float f8 = whjgU2.ezDzCv6;
        float Ads_f9 = whjgU2.whjgU;
        float f10 = whjgU2.f6rOkeW;
        float f11 = f6 / 2.0f;
        float f12 = UI_f7 / 2.0f;
        return new Havw2(new x2H0KUDb1(new H2ruV(((f3 - f10) * ezDzCv62) + f11, ((-(f4 - Ads_f9)) * ezDzCv62) + f12, (h2ruV.ezDzCv6 - f8) * ezDzCv62), new H2ruV(v9PYFr2V.whjgU(f5, f10, ezDzCv62, f11), ((-(f2 - Ads_f9)) * ezDzCv62) + f12, (h2ruV2.ezDzCv6 - f8) * ezDzCv62)), whjgU2, f6, UI_f7, ezDzCv62);
    }

    public static boolean IlzY9q(String str) {
        int i;
        str.getClass();
        int length = str.length();
        if (1 <= length && length < 17) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static final CEVfw JDp16(URTwCe9Pt uRTwCe9Pt) {
        qXZ6b O6GpiiET = uRTwCe9Pt.O6GpiiET(DepthMeshTextureRenderer.nccOKIk2y);
        CEVfw cEVfw = O6GpiiET instanceof CEVfw ? (CEVfw) O6GpiiET : null;
        return cEVfw == null ? BRacUfxp.f6rOkeW : cEVfw;
    }

    public static vMk1WY JYycKj(int i, int i2, f3Wps f3wps) {
        if ((i2 & 4) != 0) {
            f3wps = LYqOGN.f6rOkeW;
        }
        return new vMk1WY(i, 0, f3wps);
    }

    public static final void Je7HgT(FloatBuffer floatBuffer, float f) {
        floatBuffer.getClass();
        floatBuffer.put(f);
    }

    public static DataModel_ghIqyIBc K9OlLG(PoseTrack_YF7Lw yF7Lw, float f) {
        Double valueOf = Double.valueOf(1.0d);
        if (Math.abs(f) <= Float.MAX_VALUE) {
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, yF7Lw.ezDzCv6, yF7Lw.ul9uLJUM);
            float f2 = TimelineKeyframeEngine.ezDzCv6;
            if (j8bBm6Bc != TimelineKeyframeEngine.ezDzCv6) {
                List list = yF7Lw.UgSSdblux;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) obj;
                    if (j8bBm6Bc > TimelineKeyframeEngine.ezDzCv6) {
                        if (xt3f2.f6rOkeW > TimelineKeyframeEngine.ezDzCv6) {
                            arrayList.add(obj);
                        }
                    } else if (xt3f2.f6rOkeW < TimelineKeyframeEngine.ezDzCv6) {
                        arrayList.add(obj);
                    }
                }
                List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList, new hmdnWs(28));
                if (!pKfbhz1.isEmpty()) {
                    float abs = Math.abs(j8bBm6Bc);
                    Iterator it = pKfbhz1.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (Math.abs(((PoseTrack_Xt3f2) it.next()).f6rOkeW) >= abs) {
                            break;
                        }
                        i++;
                    }
                    if (i < 0) {
                        return new DataModel_ghIqyIBc(null, BVWVeKmIb.Kw4VCW3(pKfbhz1), valueOf);
                    }
                    PoseTrack_Xt3f2 xt3f22 = (PoseTrack_Xt3f2) pKfbhz1.get(i);
                    if (Math.abs(xt3f22.f6rOkeW) == abs) {
                        return new DataModel_ghIqyIBc(null, xt3f22, valueOf);
                    }
                    PoseTrack_Xt3f2 xt3f23 = (PoseTrack_Xt3f2) BVWVeKmIb.rhcemTaC(pKfbhz1, i - 1);
                    if (xt3f23 != null) {
                        f2 = Math.abs(xt3f23.f6rOkeW);
                    }
                    return new DataModel_ghIqyIBc(xt3f23, xt3f22, Double.valueOf((abs - f2) / (Math.abs(xt3f22.f6rOkeW) - f2)));
                }
            }
        }
        return null;
    }

    public static final void LjzdkTaiR(ByteBuffer byteBuffer, byte[] bArr, int i) {
        byteBuffer.position(0);
        byteBuffer.put(bArr, 0, i);
        byteBuffer.position(0);
    }

    public static final void LyrUgTu(boolean Ads_z, OSGXH0Fd6 oSGXH0Fd6, dLG4I dlg4i, Model3D_eCfmV ecfmv, float f) {
        if (!Ads_z) {
            f -= oSGXH0Fd6.HFMOOd6dn;
        }
        dlg4i.invoke(ecfmv.IexGxNR(oSGXH0Fd6.f6rOkeW, Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, -2.0f, 2.0f) : TimelineKeyframeEngine.ezDzCv6));
    }

    public static final void M2b6zB(FloatBuffer floatBuffer, int i, float f) {
        floatBuffer.getClass();
        floatBuffer.put(i, f);
    }

    public static final ShortBuffer NypfFTf(int i) {
        ShortBuffer asShortBuffer = ByteBuffer.allocateDirect(i * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        asShortBuffer.getClass();
        return asShortBuffer;
    }

    public static wrznDVW Nz1TwXGk(wrznDVW wrzndvw, long j) {
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        return (ib3ryy == null || j == 0 || (wrzndvw.ul9uLJUM instanceof FLGIkr)) ? wrzndvw : wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, ib3ryy.UgSSdblux - j, 0L, null, null, 479), null, null, null, false, null, 2064383);
    }

    public static final void O6GpiiET(int[] iArr, ArrayList arrayList, ObpsH obpsH, LinkedHashMap linkedHashMap, float f) {
        int i;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int size = arrayList.size();
        int i4 = i2;
        int i5 = i3;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            int intValue = ((Number) obj).intValue();
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i5, 0);
            GLES20.glUseProgram(intValue);
            for (int i7 = 0; i7 < 4; i7++) {
                GLES20.glActiveTexture(33984 + i7);
                GLES20.glBindTexture(3553, i4);
            }
            krCyMP(intValue, 0, "uTexture");
            krCyMP(intValue, 1, "uInput");
            krCyMP(intValue, 2, "uOriginal");
            krCyMP(intValue, 3, "uPrev");
            int glGetUniformLocation = GLES20.glGetUniformLocation(intValue, "uTexelSize");
            Integer valueOf = Integer.valueOf(glGetUniformLocation);
            if (glGetUniformLocation < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                GLES20.glUniform2f(valueOf.intValue(), 9.259259E-4f, 5.2083336E-4f);
            }
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(intValue, "uSrcTexelSize");
            Integer valueOf2 = Integer.valueOf(glGetUniformLocation2);
            if (glGetUniformLocation2 < 0) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                GLES20.glUniform2f(valueOf2.intValue(), 9.259259E-4f, 5.2083336E-4f);
            }
            RJNeFuOXC(f, intValue, "uTime");
            RJNeFuOXC(5.0f, intValue, "uLayerDuration");
            RJNeFuOXC(1.0f, intValue, "uPyramidScale");
            RJNeFuOXC(1.0f, intValue, "uHeadroom");
            int glGetUniformLocation3 = GLES20.glGetUniformLocation(intValue, "uLayerRect");
            Integer valueOf3 = glGetUniformLocation3 >= 0 ? Integer.valueOf(glGetUniformLocation3) : null;
            if (valueOf3 != null) {
                GLES20.glUniform4f(valueOf3.intValue(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f);
            }
            for (uPO8W upo8w : obpsH.ul9uLJUM) {
                String str = upo8w.K9OlLG;
                Float f2 = (Float) linkedHashMap.get(upo8w.f6rOkeW);
                RJNeFuOXC(f2 != null ? f2.floatValue() : upo8w.ezDzCv6, intValue, str);
            }
            int glGetAttribLocation = GLES20.glGetAttribLocation(intValue, "aPos");
            int glGetAttribLocation2 = GLES20.glGetAttribLocation(intValue, "aTex");
            FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
            floatBuffer.position(0);
            FloatBuffer floatBuffer2 = GLRender_yePm35I.whjgU;
            floatBuffer2.position(0);
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) floatBuffer);
            if (glGetAttribLocation2 >= 0) {
                GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
                i = glGetAttribLocation2;
                GLES20.glVertexAttribPointer(i, 2, 5126, false, 0, (Buffer) floatBuffer2);
            } else {
                i = glGetAttribLocation2;
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(glGetAttribLocation);
            if (i >= 0) {
                GLES20.glDisableVertexAttribArray(i);
            }
            int Ads_i8 = i4;
            i4 = i5;
            i5 = Ads_i8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object OR3ZV9Ue(int i, Object obj, VbBTmg vbBTmg, ZSYDwg6 zSYDwg6, int i2) {
        Object[] objArr;
        Object[] objArr2;
        Typeface create;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean Ads_z = false;
        int i3 = 0;
        Ads_z = false;
        if ((i & 1) != 0 && !EffectDef_kpF3wsvz.efpUr(vbBTmg.whjgU, zSYDwg6)) {
            ZSYDwg6 zSYDwg62 = ZSYDwg6.ETXmI;
            if (zSYDwg6.compareTo(zSYDwg62) >= 0 && EffectDef_kpF3wsvz.rDKpR1(vbBTmg.whjgU.ADIKda, zSYDwg62.ADIKda) < 0) {
                objArr = true;
                if ((i & 2) != 0) {
                    vbBTmg.getClass();
                    if (i2 != 0) {
                        objArr2 = true;
                        if (objArr2 == true && objArr != true) {
                            return obj;
                        }
                        if (Build.VERSION.SDK_INT >= 28) {
                            int i4 = objArr != false ? zSYDwg6.ADIKda : vbBTmg.whjgU.ADIKda;
                            if (objArr2 != true) {
                                vbBTmg.getClass();
                            } else if (i2 == 1) {
                                Ads_z = true;
                            }
                            create = Typeface.create((Typeface) obj, i4, Ads_z);
                            return create;
                        }
                        Object[] objArr3 = objArr2 == true && i2 == 1;
                        if (objArr3 == true && objArr == true) {
                            i3 = 3;
                        } else if (objArr == true) {
                            i3 = 1;
                        } else if (objArr3 != false) {
                            i3 = 2;
                        }
                        return Typeface.create((Typeface) obj, i3);
                    }
                }
                objArr2 = false;
                if (objArr2 == true) {
                }
                if (Build.VERSION.SDK_INT >= 28) {
                }
            }
        }
        objArr = false;
        if ((i & 2) != 0) {
        }
        objArr2 = false;
        if (objArr2 == true) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
        }
    }

    public static final void QVd7WzeM(final xxxBs8 xxxbs8, final float f, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        a9wpCYS.tGbU5au(-577412773);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(f) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                xxxbs8 = Ag92vGOx1.f6rOkeW;
            }
            if (i5 != 0) {
                f = 14.0f;
            }
            xxxBs8 wZgCypW = K1RHrz.wZgCypW(xxxbs8, f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 pKZt48 = (PKZt48) jW6AA4Gg.AAWjF6fH.getValue();
            long j = XcKdE5p6S.ADIKda;
            BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, bJ6if9D7.whjgU(), j, a9wpCYS, 3120, 0);
            PoseTrack_kDhNd.f6rOkeW((PKZt48) jW6AA4Gg.ADIKda.getValue(), ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).t1JJUv4nR(), bJ6if9D7.whjgU(), XcKdE5p6S.JDp16, a9wpCYS, 3072, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: yfpDrv
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    EffectDef_vg0.QVd7WzeM(xxxBs8.this, f, (PoseTrack_A9wpCYS) obj, YjE2wtb2, i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static QE5a2Fq QsFrG(String str) {
        Object qTFpCLH;
        str.getClass();
        try {
            qTFpCLH = wG8XtF(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = ul9uLJUM;
        }
        return (QE5a2Fq) qTFpCLH;
    }

    public static void RJNeFuOXC(float f, int i, String str) {
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        Integer valueOf = Integer.valueOf(glGetUniformLocation);
        if (glGetUniformLocation < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            GLES20.glUniform1f(valueOf.intValue(), f);
        }
    }

    public static final boolean UgSSdblux(Model3D_eCfmV ecfmv, R7ZJN r7zjn, OSGXH0Fd6 oSGXH0Fd6) {
        return ecfmv.ul9uLJUM.LjzdkTaiR.containsKey(oSGXH0Fd6.f6rOkeW) || l844Z(r7zjn, oSGXH0Fd6) || oSGXH0Fd6.HFMOOd6dn != TimelineKeyframeEngine.ezDzCv6;
    }

    public static String UhKhm3qDn(List list, dLG4I dlg4i) {
        list.getClass();
        int size = list.size() + 1;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((u6rhnCywH) it.next()).whjgU);
        }
        while (BVWVeKmIb.veVFw0SX(arrayList).contains(dlg4i.invoke(Integer.valueOf(size)))) {
            size++;
        }
        return (String) dlg4i.invoke(Integer.valueOf(size));
    }

    public static final int VIhQS3(Bitmap bitmap) {
        bitmap.getClass();
        return bitmap.getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VqSO4Lt(ZoQjxgQI zoQjxgQI) {
        HrrWZS1T6 hrrWZS1T6;
        int i;
        if (zoQjxgQI instanceof HrrWZS1T6) {
            hrrWZS1T6 = (HrrWZS1T6) zoQjxgQI;
            int i2 = hrrWZS1T6.AAWjF6fH;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hrrWZS1T6.AAWjF6fH = i2 - Integer.MIN_VALUE;
                Object obj = hrrWZS1T6.ADIKda;
                i = hrrWZS1T6.AAWjF6fH;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hrrWZS1T6.AAWjF6fH = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(hrrWZS1T6));
                    fphcpxco.rj2oTU();
                    if (fphcpxco.VqSO4Lt() == cHVQD.ADIKda) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Analytics_xd5R7wH.AAWjF6fH();
            }
        }
        hrrWZS1T6 = new HrrWZS1T6(zoQjxgQI);
        Object obj2 = hrrWZS1T6.ADIKda;
        i = hrrWZS1T6.AAWjF6fH;
        if (i != 0) {
        }
        Analytics_xd5R7wH.AAWjF6fH();
    }

    public static Iidoln7 WfEYtijf() {
        return new Iidoln7(0);
    }

    public static final zSwqAfXe YjE2wtb2(f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        if (f84bunfVar instanceof VNaCvmTkS) {
            return YjE2wtb2(((VNaCvmTkS) f84bunfVar).f6rOkeW);
        }
        return null;
    }

    public static final xxxBs8 bZnQgG(xxxBs8 xxxbs8, q5Ppg q5ppg) {
        return EffectDef_wMIEmhTEE.JYycKj(xxxbs8, new PoseTrack_ADRHX(11, q5ppg));
    }

    public static DataModel_yluye efpUr(String str) {
        str.getClass();
        DataModel_yluye nRQYckxJL = nRQYckxJL(str);
        if (nRQYckxJL == null) {
            return null;
        }
        return EdgpIq(((Number) nRQYckxJL.ADIKda).intValue(), ((Number) nRQYckxJL.AAWjF6fH).intValue(), QsFrG(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0162, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r12.NypfFTf(), java.lang.Integer.valueOf(r5)) == false) goto L76;
     */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(Model3D_eCfmV ecfmv, OSGXH0Fd6 oSGXH0Fd6, String str, boolean Ads_z, Float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        float f2;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        Object obj;
        int i2;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        PoseTrack_B4nhmkOZi b4nhmkOZi4;
        clnTCv2M clntcv2m;
        boolean z2;
        int i3;
        Ag92vGOx1 ag92vGOx1;
        Map map;
        float f3;
        String str2;
        ?? UI_r6;
        boolean z3;
        Ag92vGOx1 ag92vGOx12;
        int i4;
        String str3;
        String str4;
        boolean Ads_z4;
        clnTCv2M clntcv2m2;
        int i5;
        Object obj2;
        long j;
        Object obj3;
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object obj4;
        Object obj5;
        Model3D_eCfmV ecfmv2 = ecfmv;
        OSGXH0Fd6 oSGXH0Fd62 = oSGXH0Fd6;
        dLG4I dlg4i2 = dlg4i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        String str5 = oSGXH0Fd62.f6rOkeW;
        a9wpCYS2.tGbU5au(-42510341);
        int i7 = (a9wpCYS2.ADIKda(ecfmv2) ? 4 : 2) | i | (a9wpCYS2.ADIKda(oSGXH0Fd62) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i7 |= a9wpCYS2.HFMOOd6dn(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i7 |= a9wpCYS2.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT;
        }
        int Ads_i8 = i7;
        if (a9wpCYS2.EdgpIq(Ads_i8 & 1, (74899 & Ads_i8) != 74898)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String efpUr = EffectDef_gFtJR2g0.efpUr(str5);
            Map map2 = ecfmv2.l844Z;
            PoseTrack_gUo9vfan guo9vfan = ecfmv2.ul9uLJUM;
            Float f4 = (Float) map2.get(efpUr);
            float floatValue = f4 != null ? f4.floatValue() : TimelineKeyframeEngine.ezDzCv6;
            Map map3 = guo9vfan.LjzdkTaiR;
            Map map4 = guo9vfan.LjzdkTaiR;
            boolean z9 = !map3.containsKey(str5) && map4.size() >= 4096;
            boolean z10 = ecfmv2.DeqBrqJkz(efpUr) && !z9;
            if (!Ads_z) {
                floatValue = EffectDef_gFtJR2g0.JDp16(oSGXH0Fd62.HFMOOd6dn + floatValue);
            }
            float f5 = Ads_z ? -1.0f : TimelineKeyframeEngine.ezDzCv6;
            if (f5 > floatValue) {
                f5 = floatValue;
            }
            boolean z11 = z10;
            float f6 = 1.0f < floatValue ? floatValue : 1.0f;
            PZx69Wt pZx69Wt = new PZx69Wt(f5, f6);
            float UI_f7 = f6;
            int UI_i9 = Ads_i8 >> 6;
            Timeline_L4D3H2.lfEweIeJ(str, null, a9wpCYS2, UI_i9 & 14, 2);
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            float f8 = floatValue;
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                f2 = f5;
            } else {
                f2 = f5;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi7);
            PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi7);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH2);
            float Ads_f9 = f2;
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m3.DSfFkaXGD() : clntcv2m3.SABPPoFFi(), new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            int i10 = Ads_i8 & 7168;
            int i11 = 458752 & Ads_i8;
            boolean ADIKda2 = (i10 == 2048) | a9wpCYS.ADIKda(oSGXH0Fd62) | (i11 == 131072) | a9wpCYS.ADIKda(ecfmv2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj6 = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj6) {
                b4nhmkOZi = b4nhmkOZi6;
                b4nhmkOZi2 = b4nhmkOZi7;
                obj = str5;
                i2 = Ads_i8;
                b4nhmkOZi3 = b4nhmkOZi5;
                b4nhmkOZi4 = b4nhmkOZi8;
                clntcv2m = clntcv2m3;
                z2 = z11;
                i3 = UI_i9;
                ag92vGOx1 = ag92vGOx13;
                map = map4;
                f3 = f8;
                str2 = efpUr;
                UI_r6 = 0;
                z3 = true;
                Object qvbm3 = new qvbM3(Ads_z, oSGXH0Fd62, dlg4i, ecfmv2, 0);
                a9wpCYS.IlzY9q(qvbm3);
                NypfFTf = qvbm3;
            } else {
                b4nhmkOZi = b4nhmkOZi6;
                b4nhmkOZi2 = b4nhmkOZi7;
                obj = str5;
                i2 = Ads_i8;
                b4nhmkOZi4 = b4nhmkOZi8;
                clntcv2m = clntcv2m3;
                z2 = z11;
                i3 = UI_i9;
                ag92vGOx1 = ag92vGOx13;
                map = map4;
                f3 = f8;
                str2 = efpUr;
                UI_r6 = 0;
                z3 = true;
                b4nhmkOZi3 = b4nhmkOZi5;
            }
            whjgU(f3, z2, (dLG4I) ((igZqu) NypfFTf), a9wpCYS, UI_r6);
            Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
            xxxBs8 wZgCypW = K1RHrz.wZgCypW(ag92vGOx14, 44.0f);
            String str6 = str2;
            boolean ADIKda3 = a9wpCYS.ADIKda(ecfmv2) | (i11 == 131072 ? z3 : UI_r6) | a9wpCYS.ADIKda(oSGXH0Fd62) | a9wpCYS.HFMOOd6dn(str6);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf2 == obj6) {
                ag92vGOx12 = ag92vGOx14;
                i4 = 131072;
                NypfFTf2 = new UI_l9NrQ9(dlg4i, ecfmv2, oSGXH0Fd62, str6, 4);
                str3 = str6;
                ecfmv2 = ecfmv2;
                oSGXH0Fd62 = oSGXH0Fd62;
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                ag92vGOx12 = ag92vGOx14;
                str3 = str6;
                i4 = 131072;
            }
            boolean z12 = z2;
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(wZgCypW, z12, null, null, (OeH2scV0n) NypfFTf2, 14);
            boolean ADIKda4 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf3 == obj6) {
                NypfFTf3 = new ROs9uS2J(8, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 f6rOkeW4 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, UI_r6, (dLG4I) NypfFTf3);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, UI_r6);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW4);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
            int i12 = i4;
            clnTCv2M clntcv2m4 = clntcv2m;
            boolean z13 = z3;
            Timeline_an1.QVd7WzeM(16.0f, ecfmv2.A05T2PMh(str3), 0L, !ecfmv2.DVehOvVpO(str3).isEmpty() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx12, 22.0f), a9wpCYS, 196614, 20);
            a9wpCYS.VqSO4Lt(z13);
            a9wpCYS.VqSO4Lt(z13);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f3, Ads_f9, UI_f7);
            boolean ADIKda5 = a9wpCYS.ADIKda(oSGXH0Fd62) | (i10 == 2048 ? z13 : false) | (i11 == i12 ? z13 : false) | a9wpCYS.ADIKda(ecfmv2);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf4 == obj6) {
                str4 = str3;
                Ads_z4 = z13;
                dlg4i2 = dlg4i;
                Object qvbm32 = new qvbM3(Ads_z, oSGXH0Fd62, dlg4i2, ecfmv2, 1);
                a9wpCYS.IlzY9q(qvbm32);
                NypfFTf4 = qvbm32;
            } else {
                str4 = str3;
                Ads_z4 = z13;
                dlg4i2 = dlg4i;
            }
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j2 = XcKdE5p6S.LjzdkTaiR;
            long j3 = XcKdE5p6S.O6GpiiET;
            long j4 = XcKdE5p6S.nxY6Wnl;
            String str7 = str4;
            PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) ((igZqu) NypfFTf4), null, z12, pZx69Wt, 0, null, PoseTrack_Ecl51LNZV.l844Z(j2, j2, 0L, j3, 0L, j4, j3, XcKdE5p6S.wZgCypW, a9wpCYS, 660), null, a9wpCYS, 0, 356);
            a9wpCYS.VqSO4Lt(Ads_z4);
            if (Ads_z) {
                a9wpCYS.rinpGNjq6(592084535);
                int i13 = (i2 & 14) | (i3 & 896);
                Object obj7 = EffectDef_kg2B870dM.ezDzCv6;
                PoseTrack_gUo9vfan ICM9sxe = ecfmv2.ICM9sxe();
                Object obj8 = obj;
                Object[] objArr = {ICM9sxe.LjzdkTaiR.get(obj8), f, ICM9sxe.qLct9R1Ik, obj7};
                boolean ADIKda6 = ((((i13 & 896) ^ 384) > 256 && a9wpCYS.HFMOOd6dn(f)) || (i13 & 384) == 256) | a9wpCYS.ADIKda(obj7) | a9wpCYS.ADIKda(ICM9sxe) | a9wpCYS.HFMOOd6dn(obj8);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda6 || NypfFTf5 == obj6) {
                    obj4 = obj8;
                    obj5 = obj6;
                    Object ruzapgb = new UI_ruZAPGb(obj7, ICM9sxe, f, obj4, (Skjdi) null, 4);
                    a9wpCYS.IlzY9q(ruzapgb);
                    NypfFTf5 = ruzapgb;
                } else {
                    obj5 = obj6;
                    obj4 = obj8;
                }
                Float f10 = (Float) EffectDef_lpDEzQ097.DeqBrqJkz(null, objArr, (HZG6iE9) NypfFTf5, a9wpCYS).getValue();
                String fEbMuq = clntcv2m4.fEbMuq();
                String concat = f10 != null ? " · ".concat(clntcv2m4.BmrIJMWdv(nxY6Wnl(f10.floatValue()))) : "";
                obj3 = obj4;
                obj2 = obj5;
                clntcv2m2 = clntcv2m4;
                i6 = 576997703;
                i5 = i11;
                PoseTrack_SOH0xex.whjgU(v9PYFr2V.AAWjF6fH(fEbMuq, concat), null, j4, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                j = j4;
                a9wpCYS2 = a9wpCYS;
                z5 = false;
            } else {
                a9wpCYS2 = a9wpCYS;
                clntcv2m2 = clntcv2m4;
                i5 = i11;
                obj2 = obj6;
                j = j4;
                obj3 = obj;
                i6 = 576997703;
                z5 = false;
                a9wpCYS2.rinpGNjq6(576997703);
            }
            a9wpCYS2.VqSO4Lt(z5);
            if (ecfmv2.DeqBrqJkz(str7)) {
                z6 = false;
                a9wpCYS2.rinpGNjq6(i6);
            } else {
                a9wpCYS2.rinpGNjq6(2097319183);
                PoseTrack_SOH0xex.whjgU(clntcv2m2.wcOHhm(), null, j2, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                z6 = false;
            }
            a9wpCYS2.VqSO4Lt(z6);
            if (z9) {
                a9wpCYS2.rinpGNjq6(2097322350);
                PoseTrack_SOH0xex.whjgU(clntcv2m2.wQq6P(), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                z7 = false;
            } else {
                z7 = false;
                a9wpCYS2.rinpGNjq6(i6);
            }
            a9wpCYS2.VqSO4Lt(z7);
            if (map.containsKey(obj3)) {
                a9wpCYS2.rinpGNjq6(2097326639);
                String V1Nyfy8 = clntcv2m2.V1Nyfy8();
                boolean ADIKda7 = a9wpCYS2.ADIKda(ecfmv2) | (i5 == 131072) | a9wpCYS2.ADIKda(oSGXH0Fd62);
                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                if (ADIKda7 || NypfFTf6 == obj2) {
                    NypfFTf6 = new GLRender_Liogb(14, dlg4i2, ecfmv2, oSGXH0Fd62);
                    a9wpCYS2.IlzY9q(NypfFTf6);
                }
                Timeline_L4D3H2.f6rOkeW(V1Nyfy8, (OeH2scV0n) NypfFTf6, false, null, false, a9wpCYS2, 0, 28);
                z8 = false;
            } else {
                z8 = false;
                a9wpCYS2.rinpGNjq6(i6);
            }
            a9wpCYS2.VqSO4Lt(z8);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new mfQtOocA6(ecfmv2, oSGXH0Fd62, str, Ads_z, f, dlg4i2, i, 2);
        }
    }

    public static final void f6rOkeW(final PoseTrack_jmuqr jmuqrVar, final WGVkoH wGVkoH, final U1246QOy6 u1246QOy6, final float f, final boolean Ads_z, final float f2, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final dLG4I dlg4i2, final boolean z2, final int i, dLG4I dlg4i3, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final boolean z3, final OeH2scV0n oeH2scV0n5, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        int i3;
        d1j8kzvbl d1j8kzvblVar;
        HZG6iE9 hZG6iE9;
        clnTCv2M clntcv2m;
        dLG4I dlg4i4;
        int i4;
        Rn7KVJ rn7KVJ;
        PoseTrack_A9wpCYS a9wpCYS2;
        Ag92vGOx1 ag92vGOx1;
        boolean Ads_z4;
        ss1 ss1Var;
        float f3;
        int i5;
        boolean z5;
        final dLG4I dlg4i5 = dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
        jmuqrVar.getClass();
        wGVkoH.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        dlg4i2.getClass();
        a9wpCYS3.tGbU5au(-936980773);
        if ((i2 & 48) == 0) {
            i3 = (a9wpCYS3.HFMOOd6dn(wGVkoH) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        int i6 = i2 & 384;
        int i7 = Token.CATCH;
        if (i6 == 0) {
            i3 |= a9wpCYS3.ADIKda(u1246QOy6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS3.ul9uLJUM(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= a9wpCYS3.pCMOplmOO(Ads_z) ? 16384 : 8192;
        }
        int Ads_i8 = 196608 & i2;
        int UI_i9 = Parser.ARGC_LIMIT;
        if (Ads_i8 == 0) {
            i3 |= a9wpCYS3.ul9uLJUM(f2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= a9wpCYS3.ADIKda(dlg4i) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= a9wpCYS3.ADIKda(oeH2scV0n) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= a9wpCYS3.ADIKda(oeH2scV0n2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= a9wpCYS3.ADIKda(dlg4i2) ? 536870912 : 268435456;
        }
        int i10 = i3;
        int i11 = (a9wpCYS3.pCMOplmOO(z2) ? 4 : 2) | (a9wpCYS3.l844Z(i) ? 32 : 16);
        if (a9wpCYS3.ADIKda(dlg4i5)) {
            i7 = 256;
        }
        int i12 = i11 | i7 | (a9wpCYS3.ADIKda(oeH2scV0n3) ? 2048 : 1024) | (a9wpCYS3.ADIKda(oeH2scV0n4) ? 16384 : 8192);
        if (a9wpCYS3.pCMOplmOO(z3)) {
            UI_i9 = 131072;
        }
        int i13 = i12 | UI_i9 | (a9wpCYS3.ADIKda(oeH2scV0n5) ? 1048576 : 524288);
        byte Ads_b = 0;
        if (a9wpCYS3.EdgpIq(i10 & 1, ((i10 & 306783377) == 306783376 && (599187 & i13) == 599186) ? false : true)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean z6 = wGVkoH instanceof Qr78hTiLm;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (z6) {
                a9wpCYS3.rinpGNjq6(-600840864);
                Qr78hTiLm qr78hTiLm = (Qr78hTiLm) wGVkoH;
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (qr78hTiLm.whjgU * 100.0f), 0, 100);
                String UkA3C7b = qr78hTiLm.f6rOkeW == TVsYRbm.ADIKda ? clntcv2m2.UkA3C7b(Nz1TwXGk) : clntcv2m2.Whm4qt(Nz1TwXGk);
                DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                PoseTrack_SOH0xex.whjgU(UkA3C7b, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                long j = XcKdE5p6S.LjzdkTaiR;
                long j2 = XcKdE5p6S.O6GpiiET;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                boolean z7 = (i10 & Token.DOT) == 32;
                Object NypfFTf = a9wpCYS3.NypfFTf();
                if (z7 || NypfFTf == ss1Var2) {
                    NypfFTf = new i8rzDs6jP(wGVkoH, Ads_b);
                    a9wpCYS3.IlzY9q(NypfFTf);
                }
                PoseTrack_pRyIHDHp.ezDzCv6((OeH2scV0n) NypfFTf, UgSSdblux2, j, j2, 0, TimelineKeyframeEngine.ezDzCv6, null, a9wpCYS3, 3504, Token.DOT);
                ETXmI(clntcv2m2.fj6lJKQ(), false, null, oeH2scV0n2, a9wpCYS, ((i10 >> 15) & 7168) | 48, 4);
                a9wpCYS3 = a9wpCYS;
                a9wpCYS3.VqSO4Lt(false);
            } else if (wGVkoH instanceof oBVjY) {
                a9wpCYS3.rinpGNjq6(-600116239);
                String str = ((oBVjY) wGVkoH).f6rOkeW;
                DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.efpUr, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                ETXmI(clntcv2m2.GyIhdqP(), true, null, oeH2scV0n, a9wpCYS, ((i10 >> 12) & 7168) | 48, 4);
                a9wpCYS3 = a9wpCYS;
                a9wpCYS3.VqSO4Lt(false);
            } else {
                if (!wGVkoH.equals(QN0A0bX.f6rOkeW)) {
                    throw lwH0w.UgSSdblux(1504641630, a9wpCYS3, false);
                }
                a9wpCYS3.rinpGNjq6(1504672996);
                if (u1246QOy6 == null) {
                    a9wpCYS3.rinpGNjq6(-599885847);
                    String ttCBT = clntcv2m2.ttCBT();
                    DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                    PoseTrack_SOH0xex.whjgU(ttCBT, null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                    ETXmI(clntcv2m2.Y2tFac8KB(), true, null, oeH2scV0n, a9wpCYS, ((i10 >> 12) & 7168) | 48, 4);
                    a9wpCYS3 = a9wpCYS;
                    a9wpCYS3.VqSO4Lt(false);
                    z5 = false;
                } else {
                    a9wpCYS3.rinpGNjq6(-599570763);
                    String ETXmI2 = v9PYFr2V.ETXmI(clntcv2m2.ruTIIP(u1246QOy6.ezDzCv6.size(), AudioDecodeAAC_Merged.LjzdkTaiR("%.2f", Float.valueOf(u1246QOy6.ul9uLJUM))), u1246QOy6.UgSSdblux ? clntcv2m2.Pm93M() : "", u1246QOy6.ETXmI ? clntcv2m2.W4v6GKmLV() : "");
                    DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                    long j3 = XcKdE5p6S.LjzdkTaiR;
                    PoseTrack_SOH0xex.whjgU(ETXmI2, null, j3, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597824, 0, 262058);
                    if (f < 0.98f) {
                        a9wpCYS3.rinpGNjq6(-599297498);
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.MaUFXo((int) (f * 100.0f)), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                    } else {
                        a9wpCYS3.rinpGNjq6(-606541113);
                    }
                    a9wpCYS3.VqSO4Lt(false);
                    if (!z3 || z2) {
                        a9wpCYS3.rinpGNjq6(-606541113);
                    } else {
                        a9wpCYS3.rinpGNjq6(-599030216);
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.UQmw74(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                        ETXmI(clntcv2m2.TBLtd(), true, null, oeH2scV0n5, a9wpCYS, ((i13 >> 9) & 7168) | 48, 4);
                        a9wpCYS3 = a9wpCYS;
                    }
                    a9wpCYS3.VqSO4Lt(false);
                    int i14 = 3;
                    if (z2) {
                        a9wpCYS3.rinpGNjq6(-598776853);
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.u4ojcAg(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
                        xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i14, Ads_b));
                        xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                        wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(xckivj, rn7KVJ2, a9wpCYS4, 6);
                        int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux3);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.w1oFEcp8) {
                            a9wpCYS4.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, f6rOkeW2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.ul9uLJUM, hnbcH);
                        String fj6lJKQ = clntcv2m2.fj6lJKQ();
                        if (1.0f <= 0.0d) {
                            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        boolean z8 = (i13 & 896) == 256;
                        Object NypfFTf2 = a9wpCYS4.NypfFTf();
                        if (z8 || NypfFTf2 == ss1Var2) {
                            NypfFTf2 = new NDgmBkj(dlg4i5, 1);
                            a9wpCYS4.IlzY9q(NypfFTf2);
                        }
                        ETXmI(fj6lJKQ, false, layoutWeightElement, (OeH2scV0n) NypfFTf2, a9wpCYS4, 48, 0);
                        String QhCrI = clntcv2m2.QhCrI(i);
                        boolean z9 = i > 0;
                        if (2.0f <= 0.0d) {
                            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                        }
                        LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(2.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 2.0f, true);
                        boolean z10 = ((i13 & 7168) == 2048) | ((i13 & Token.DOT) == 32);
                        Object NypfFTf3 = a9wpCYS4.NypfFTf();
                        if (z10 || NypfFTf3 == ss1Var2) {
                            NypfFTf3 = new GLRender_o3c3D(i, oeH2scV0n3);
                            a9wpCYS4.IlzY9q(NypfFTf3);
                        }
                        ETXmI(QhCrI, z9, layoutWeightElement2, (OeH2scV0n) NypfFTf3, a9wpCYS4, 0, 0);
                        a9wpCYS4.VqSO4Lt(true);
                        a9wpCYS4.VqSO4Lt(false);
                        a9wpCYS4.VqSO4Lt(false);
                        a9wpCYS4.VqSO4Lt(false);
                        d1j8kzvbl v1apS = a9wpCYS4.v1apS();
                        if (v1apS != null) {
                            final int i15 = 0;
                            hZG6iE9 = new HZG6iE9() { // from class: Gjtgr
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj, Object obj2) {
                                    int i16 = i15;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    int i17 = i2;
                                    switch (i16) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i17 | 1);
                                            EffectDef_vg0.f6rOkeW(jmuqrVar, wGVkoH, u1246QOy6, f, Ads_z, f2, dlg4i, oeH2scV0n, oeH2scV0n2, dlg4i2, z2, i, dlg4i5, oeH2scV0n3, oeH2scV0n4, z3, oeH2scV0n5, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i17 | 1);
                                            EffectDef_vg0.f6rOkeW(jmuqrVar, wGVkoH, u1246QOy6, f, Ads_z, f2, dlg4i, oeH2scV0n, oeH2scV0n2, dlg4i2, z2, i, dlg4i5, oeH2scV0n3, oeH2scV0n4, z3, oeH2scV0n5, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            d1j8kzvblVar = v1apS;
                            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
                        }
                        return;
                    }
                    PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS3;
                    a9wpCYS5.rinpGNjq6(-606541113);
                    a9wpCYS5.VqSO4Lt(false);
                    if (Ads_z) {
                        clntcv2m = clntcv2m2;
                        a9wpCYS5.rinpGNjq6(-597772918);
                        PoseTrack_SOH0xex.whjgU(clntcv2m.H46R4CHOz(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        xCKivj xckivj2 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
                        xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                        wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(xckivj2, rn7KVJ2, a9wpCYS, 6);
                        int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux4);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, f6rOkeW3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi4);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH2);
                        String abLgSFKWM = clntcv2m.abLgSFKWM();
                        PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                        xxxBs8 ezDzCv62 = jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true);
                        int i16 = i10 & 1879048192;
                        boolean z11 = i16 == 536870912;
                        Object NypfFTf4 = a9wpCYS.NypfFTf();
                        if (z11 || NypfFTf4 == ss1Var2) {
                            dlg4i4 = dlg4i2;
                            NypfFTf4 = new NDgmBkj(dlg4i4, 2);
                            a9wpCYS.IlzY9q(NypfFTf4);
                        } else {
                            dlg4i4 = dlg4i2;
                        }
                        ETXmI(abLgSFKWM, true, ezDzCv62, (OeH2scV0n) NypfFTf4, a9wpCYS, 48, 0);
                        String gc1LjEOa = clntcv2m.gc1LjEOa();
                        xxxBs8 ezDzCv63 = jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true);
                        boolean z12 = i16 == 536870912;
                        Object NypfFTf5 = a9wpCYS.NypfFTf();
                        if (z12 || NypfFTf5 == ss1Var2) {
                            i4 = 3;
                            NypfFTf5 = new NDgmBkj(dlg4i4, i4);
                            a9wpCYS.IlzY9q(NypfFTf5);
                        } else {
                            i4 = 3;
                        }
                        ETXmI(gc1LjEOa, true, ezDzCv63, (OeH2scV0n) NypfFTf5, a9wpCYS, 48, 0);
                        String pI8n5G = clntcv2m.pI8n5G();
                        xxxBs8 ezDzCv64 = jBDvxFC.ezDzCv6(ag92vGOx12, 1.0f, true);
                        boolean z13 = i16 == 536870912;
                        Object NypfFTf6 = a9wpCYS.NypfFTf();
                        if (z13 || NypfFTf6 == ss1Var2) {
                            NypfFTf6 = new NDgmBkj(dlg4i4, 4);
                            a9wpCYS.IlzY9q(NypfFTf6);
                        }
                        ETXmI(pI8n5G, true, ezDzCv64, (OeH2scV0n) NypfFTf6, a9wpCYS, 48, 0);
                        a9wpCYS.VqSO4Lt(true);
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
                        int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx12);
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg4);
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi4);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH3);
                        rn7KVJ = rn7KVJ2;
                        PoseTrack_SOH0xex.whjgU(clntcv2m.lmNVMIH(), K1RHrz.rj2oTU(ag92vGOx12, 84.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((float) (Math.log(f2) / Math.log(4.0d)), -1.0f, 1.0f);
                        PZx69Wt pZx69Wt = new PZx69Wt(-1.0f, 1.0f);
                        PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                        PoseTrack_GAL5vw l844Z2 = PoseTrack_Ecl51LNZV.l844Z(j3, j3, 0L, XcKdE5p6S.O6GpiiET, 0L, 0L, 0L, 0L, a9wpCYS, 1012);
                        a9wpCYS2 = a9wpCYS;
                        ag92vGOx1 = ag92vGOx12;
                        Ads_z4 = true;
                        xxxBs8 ezDzCv65 = jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true);
                        boolean z14 = (i10 & 3670016) == 1048576;
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        ss1Var = ss1Var2;
                        if (z14 || NypfFTf7 == ss1Var) {
                            NypfFTf7 = new iQi7puyI(dlg4i, 2);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        f3 = 1.0f;
                        PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf7, ezDzCv65, false, pZx69Wt, 0, null, l844Z2, null, a9wpCYS2, 0, 360);
                        a9wpCYS2.VqSO4Lt(true);
                        i5 = i13;
                        ETXmI(clntcv2m.IFeBVD(), false, null, oeH2scV0n4, a9wpCYS2, ((i5 >> 3) & 7168) | 48, 4);
                        z5 = false;
                        a9wpCYS2.VqSO4Lt(false);
                    } else {
                        a9wpCYS5.rinpGNjq6(-597948750);
                        clntcv2m = clntcv2m2;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.K802TLKgl(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.VqSO4Lt(false);
                        z5 = false;
                        rn7KVJ = rn7KVJ2;
                        i5 = i13;
                        ag92vGOx1 = ag92vGOx12;
                        ss1Var = ss1Var2;
                        Ads_z4 = true;
                        f3 = 1.0f;
                    }
                    xCKivj xckivj3 = new xCKivj(6.0f, Ads_z4, new EffectDef_bnwYWoiN(3, z5 ? (byte) 1 : (byte) 0));
                    xxxBs8 UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx1, f3);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(xckivj3, rn7KVJ, a9wpCYS2, 6);
                    int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux5);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR53);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi6);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH4);
                    String j1K5669 = clntcv2m.j1K5669();
                    if (f3 <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(f3 > Float.MAX_VALUE ? Float.MAX_VALUE : f3, Ads_z4);
                    boolean z15 = (i5 & 896) == 256 ? Ads_z4 : z5 ? 1 : 0;
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (z15 || NypfFTf8 == ss1Var) {
                        dlg4i5 = dlg4i3;
                        NypfFTf8 = new NDgmBkj(dlg4i5, 5);
                        a9wpCYS2.IlzY9q(NypfFTf8);
                    } else {
                        dlg4i5 = dlg4i3;
                    }
                    ETXmI(j1K5669, false, layoutWeightElement3, (OeH2scV0n) NypfFTf8, a9wpCYS2, 48, 0);
                    String GyIhdqP = clntcv2m.GyIhdqP();
                    if (f3 <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    if (f3 > Float.MAX_VALUE) {
                        f3 = Float.MAX_VALUE;
                    }
                    ETXmI(GyIhdqP, false, new LayoutWeightElement(f3, Ads_z4), oeH2scV0n, a9wpCYS, ((i10 >> 12) & 7168) | 48, 0);
                    a9wpCYS3 = a9wpCYS;
                    a9wpCYS3.VqSO4Lt(Ads_z4);
                    a9wpCYS3.VqSO4Lt(z5);
                }
                a9wpCYS3.VqSO4Lt(z5);
            }
        } else {
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            final int i17 = 1;
            hZG6iE9 = new HZG6iE9() { // from class: Gjtgr
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i162 = i17;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i172 = i2;
                    switch (i162) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i172 | 1);
                            EffectDef_vg0.f6rOkeW(jmuqrVar, wGVkoH, u1246QOy6, f, Ads_z, f2, dlg4i, oeH2scV0n, oeH2scV0n2, dlg4i2, z2, i, dlg4i5, oeH2scV0n3, oeH2scV0n4, z3, oeH2scV0n5, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i172 | 1);
                            EffectDef_vg0.f6rOkeW(jmuqrVar, wGVkoH, u1246QOy6, f, Ads_z, f2, dlg4i, oeH2scV0n, oeH2scV0n2, dlg4i2, z2, i, dlg4i5, oeH2scV0n3, oeH2scV0n4, z3, oeH2scV0n5, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            d1j8kzvblVar = v1apS2;
            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
        }
    }

    public static final PKZt48 j8bBm6Bc() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 2.0f);
        HFMOOd6dn2.ul9uLJUM(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        HFMOOd6dn2.ETXmI(4.49f, 10.0f, 10.0f, 10.0f);
        HFMOOd6dn2.l844Z(1.38f, TimelineKeyframeEngine.ezDzCv6, 2.5f, -1.12f, 2.5f, -2.5f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f);
        HFMOOd6dn2.l844Z(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        HFMOOd6dn2.UgSSdblux(16.0f);
        HFMOOd6dn2.l844Z(3.31f, TimelineKeyframeEngine.ezDzCv6, 6.0f, -2.69f, 6.0f, -6.0f);
        HFMOOd6dn2.ul9uLJUM(22.0f, 6.04f, 17.51f, 2.0f, 12.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.5f, 13.0f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, -0.67f, -1.5f, -1.5f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(1.5f, 0.67f, 1.5f, 1.5f);
        HFMOOd6dn2.ul9uLJUM(19.0f, 12.33f, 18.33f, 13.0f, 17.5f, 13.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.5f, 9.0f);
        HFMOOd6dn2.ul9uLJUM(13.67f, 9.0f, 13.0f, 8.33f, 13.0f, 7.5f);
        HFMOOd6dn2.ul9uLJUM(13.0f, 6.67f, 13.67f, 6.0f, 14.5f, 6.0f);
        HFMOOd6dn2.QVd7WzeM(16.0f, 6.67f, 16.0f, 7.5f);
        HFMOOd6dn2.ul9uLJUM(16.0f, 8.33f, 15.33f, 9.0f, 14.5f, 9.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(5.0f, 11.5f);
        HFMOOd6dn2.ul9uLJUM(5.0f, 10.67f, 5.67f, 10.0f, 6.5f, 10.0f);
        HFMOOd6dn2.QVd7WzeM(8.0f, 10.67f, 8.0f, 11.5f);
        HFMOOd6dn2.ul9uLJUM(8.0f, 12.33f, 7.33f, 13.0f, 6.5f, 13.0f);
        HFMOOd6dn2.QVd7WzeM(5.0f, 12.33f, 5.0f, 11.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(11.0f, 7.5f);
        HFMOOd6dn2.ul9uLJUM(11.0f, 8.33f, 10.33f, 9.0f, 9.5f, 9.0f);
        HFMOOd6dn2.QVd7WzeM(8.0f, 8.33f, 8.0f, 7.5f);
        HFMOOd6dn2.ul9uLJUM(8.0f, 6.67f, 8.67f, 6.0f, 9.5f, 6.0f);
        HFMOOd6dn2.QVd7WzeM(11.0f, 6.67f, 11.0f, 7.5f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    public static final void jFnKp(ArrayList arrayList, long j, float f) {
        if (arrayList.isEmpty() || ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(arrayList)).AAWjF6fH < j) {
            arrayList.add(new AXn6vn2N(null, j, f, d24Zke.BEZIER, null, null, 0, null, null, null, null, 2033));
        }
    }

    public static long kYyJL6z(boolean Ads_z, InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    break;
                }
                j += read;
                outputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                if (Ads_z) {
                    v1apS(inputStream);
                    v1apS(outputStream);
                }
                throw th;
            }
        }
        if (Ads_z) {
            v1apS(inputStream);
            v1apS(outputStream);
        }
        return j;
    }

    public static void krCyMP(int i, int i2, String str) {
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        Integer valueOf = Integer.valueOf(glGetUniformLocation);
        if (glGetUniformLocation < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            GLES20.glUniform1i(valueOf.intValue(), i2);
        }
    }

    public static final boolean l844Z(R7ZJN r7zjn, OSGXH0Fd6 oSGXH0Fd6) {
        return r7zjn != null && oSGXH0Fd6.pCMOplmOO.contains(Integer.valueOf(r7zjn.f6rOkeW));
    }

    public static final PKZt48 lfEweIeJ() {
        PKZt48 pKZt48 = ETXmI;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.MyLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 8.0f);
        HFMOOd6dn2.l844Z(-2.21f, TimelineKeyframeEngine.ezDzCv6, -4.0f, 1.79f, -4.0f, 4.0f);
        HFMOOd6dn2.ETXmI(1.79f, 4.0f, 4.0f, 4.0f);
        HFMOOd6dn2.ETXmI(4.0f, -1.79f, 4.0f, -4.0f);
        HFMOOd6dn2.ETXmI(-1.79f, -4.0f, -4.0f, -4.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(20.94f, 11.0f);
        HFMOOd6dn2.l844Z(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        HFMOOd6dn2.pCMOplmOO(13.0f, 1.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.LyrUgTu(2.06f);
        HFMOOd6dn2.ul9uLJUM(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
        HFMOOd6dn2.pCMOplmOO(1.0f, 11.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(2.06f);
        HFMOOd6dn2.l844Z(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        HFMOOd6dn2.pCMOplmOO(11.0f, 23.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.LyrUgTu(-2.06f);
        HFMOOd6dn2.l844Z(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
        HFMOOd6dn2.pCMOplmOO(23.0f, 13.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.06f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 19.0f);
        HFMOOd6dn2.l844Z(-3.87f, TimelineKeyframeEngine.ezDzCv6, -7.0f, -3.13f, -7.0f, -7.0f);
        HFMOOd6dn2.ETXmI(3.13f, -7.0f, 7.0f, -7.0f);
        HFMOOd6dn2.ETXmI(7.0f, 3.13f, 7.0f, 7.0f);
        HFMOOd6dn2.ETXmI(-3.13f, 7.0f, -7.0f, 7.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ETXmI = whjgU2;
        return whjgU2;
    }

    public static xrwK4I nATouEU(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new xrwK4I(f, f2, obj);
    }

    public static DataModel_yluye nRQYckxJL(String str) {
        str.getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
        } catch (Throwable unused) {
        }
        int i = options.outWidth;
        if (i <= 0 || options.outHeight <= 0) {
            return null;
        }
        return new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(options.outHeight));
    }

    public static final Object nccOKIk2y(long j, Skjdi skjdi) {
        if (j > 0) {
            PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
            fphcpxco.rj2oTU();
            if (j < Long.MAX_VALUE) {
                JDp16(fphcpxco.yzolvGg).qLct9R1Ik(j, fphcpxco);
            }
            Object VqSO4Lt = fphcpxco.VqSO4Lt();
            if (VqSO4Lt == cHVQD.ADIKda) {
                return VqSO4Lt;
            }
        }
        return RHta768t.f6rOkeW;
    }

    public static final String nxY6Wnl(float f) {
        return String.valueOf(ModelVideoImportPipeline.JYycKj(f * 100.0f) / 100.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map] */
    public static Map oi1me3gJ(PoseTrack_YF7Lw yF7Lw, float f) {
        DataModel_ghIqyIBc K9OlLG = K9OlLG(yF7Lw, f);
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        if (K9OlLG == null) {
            return lQieKsISC;
        }
        PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) K9OlLG.ADIKda;
        PoseTrack_Xt3f2 xt3f22 = (PoseTrack_Xt3f2) K9OlLG.AAWjF6fH;
        double doubleValue = ((Number) K9OlLG.QVd7WzeM).doubleValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (doubleValue >= 1.0d) {
            for (Map.Entry entry : xt3f22.whjgU.entrySet()) {
                String str = (String) entry.getKey();
                double[] NypfFTf = Graphics_k91.NypfFTf((H2ruV) entry.getValue());
                if (Graphics_k91.rDKpR1(0.001d, NypfFTf)) {
                    NypfFTf = null;
                }
                if (NypfFTf != null) {
                    linkedHashMap.put(str, NypfFTf);
                }
            }
        } else {
            LQieKsISC lQieKsISC2 = xt3f2 != null ? xt3f2.whjgU : null;
            if (lQieKsISC2 != null) {
                lQieKsISC = lQieKsISC2;
            }
            for (String str2 : MediaCodec_L8WylxF6.AAWjF6fH(lQieKsISC.keySet(), xt3f22.whjgU.keySet())) {
                H2ruV h2ruV = (H2ruV) lQieKsISC.get(str2);
                double[] NypfFTf2 = h2ruV != null ? Graphics_k91.NypfFTf(h2ruV) : Graphics_k91.YjE2wtb2();
                H2ruV h2ruV2 = (H2ruV) xt3f22.whjgU.get(str2);
                double[] Je7HgT = Graphics_k91.Je7HgT(doubleValue, NypfFTf2, h2ruV2 != null ? Graphics_k91.NypfFTf(h2ruV2) : Graphics_k91.YjE2wtb2());
                if (!Graphics_k91.rDKpR1(0.001d, Je7HgT)) {
                    linkedHashMap.put(str2, Je7HgT);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void pCMOplmOO(final Model3D_eCfmV ecfmv, final C1rnDE c1rnDE, final tVNqZI tvnqzi, C6NYz8x c6NYz8x, final Integer num, final dLG4I dlg4i, final String str, final dLG4I dlg4i2, final String str2, final dLG4I dlg4i3, final Float f, final dLG4I dlg4i4, final OeH2scV0n oeH2scV0n, final J2DyI j2DyI, final dLG4I dlg4i5, final HZG6iE9 hZG6iE9, final boolean Ads_z, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        clnTCv2M clntcv2m;
        Integer num2;
        Object obj;
        Integer num3;
        int i2;
        Integer num4;
        dJrprtRJ djrprtrj;
        boolean z2;
        int i3;
        Object obj2;
        int i4;
        Ag92vGOx1 ag92vGOx1;
        boolean z3;
        boolean Ads_z4;
        int i5;
        int i6;
        String cV2DUrIoi;
        C6NYz8x c6NYz8x2 = c6NYz8x;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        AQxJ86p36 aQxJ86p36 = c1rnDE.f6rOkeW;
        dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.QVd7WzeM;
        c6NYz8x2.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        a9wpCYS2.tGbU5au(-2116826375);
        int i7 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.ADIKda(c1rnDE) ? 32 : 16);
        int Ads_i8 = 4;
        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(tvnqzi);
        int UI_i9 = Token.CATCH;
        int i10 = 2;
        int i11 = i7 | (HFMOOd6dn2 ? 256 : 128) | (a9wpCYS2.ADIKda(c6NYz8x2) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(num) ? 16384 : 8192) | (a9wpCYS2.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.HFMOOd6dn(str) ? 1048576 : 524288) | (a9wpCYS2.ADIKda(dlg4i2) ? 8388608 : 4194304) | (a9wpCYS2.HFMOOd6dn(str2) ? 67108864 : 33554432) | (a9wpCYS2.ADIKda(dlg4i3) ? 536870912 : 268435456);
        int i12 = 113442816 | (a9wpCYS2.HFMOOd6dn(f) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i4) ? 32 : 16);
        if (a9wpCYS2.ADIKda(oeH2scV0n)) {
            UI_i9 = 256;
        }
        int i13 = i12 | UI_i9 | (a9wpCYS2.l844Z(j2DyI == null ? -1 : j2DyI.ordinal()) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i5) ? 16384 : 8192) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 1048576 : 524288);
        if (a9wpCYS2.EdgpIq(i11 & 1, ((306783379 & i11) == 306783378 && (i13 & 38347923) == 38347922) ? false : true)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean z5 = (tvnqzi.ezDzCv6() || c6NYz8x2.f6rOkeW.isEmpty()) ? false : true;
            boolean z6 = (tvnqzi.ezDzCv6() || hZG6iE9 == null || aQxJ86p36 == null) ? false : true;
            boolean z7 = (tvnqzi.ezDzCv6() || aQxJ86p36 == null) ? false : true;
            boolean z8 = hZG6iE92 != null;
            boolean z9 = hZG6iE9 != null;
            boolean z10 = hZG6iE93 != null;
            boolean z11 = z5;
            Integer num5 = (z7 && z8) ? 3 : null;
            if (z7 && z9) {
                clntcv2m = clntcv2m2;
                num2 = 2;
            } else {
                clntcv2m = clntcv2m2;
                num2 = null;
            }
            if (z7 && z10) {
                obj = 6;
                num3 = 4;
            } else {
                obj = 6;
                num3 = null;
            }
            if (z11) {
                i2 = i11;
                num4 = 1;
            } else {
                i2 = i11;
                num4 = null;
            }
            ArrayList krCyMP = vgE25n5N.krCyMP(new Integer[]{0, num5, num2, num3, num4});
            int intValue = (Ads_z && z6) ? 2 : (num == null || !krCyMP.contains(num)) ? (z11 && !c1rnDE.whjgU && aQxJ86p36 == null && ecfmv.ul9uLJUM.O6GpiiET == null) ? 1 : 0 : num.intValue();
            FillElement fillElement = K1RHrz.ezDzCv6;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, fillElement);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            int i14 = intValue;
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int size = krCyMP.size();
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            if (size > 1) {
                a9wpCYS2.rinpGNjq6(-1478531933);
                xxxBs8 qLct9R1Ik = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx12, 16.0f, 12.0f, 16.0f, TimelineKeyframeEngine.ezDzCv6, 8);
                ag92vGOx1 = ag92vGOx12;
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(krCyMP, 10));
                int size2 = krCyMP.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj3 = krCyMP.get(i15);
                    i15++;
                    int intValue2 = ((Number) obj3).intValue();
                    if (intValue2 != 1) {
                        i6 = i10;
                        if (intValue2 == i6) {
                            i5 = Ads_i8;
                            cV2DUrIoi = clntcv2m.iJTsKYpa();
                        } else if (intValue2 != 3) {
                            i5 = Ads_i8;
                            cV2DUrIoi = intValue2 != i5 ? clntcv2m.UyMHhyIR3() : clntcv2m.O95VA2YRY();
                        } else {
                            i5 = Ads_i8;
                            cV2DUrIoi = clntcv2m.RXas4Q7Ka();
                        }
                    } else {
                        i5 = Ads_i8;
                        i6 = i10;
                        cV2DUrIoi = clntcv2m.cV2DUrIoi();
                    }
                    arrayList.add(cV2DUrIoi);
                    i10 = i6;
                    Ads_i8 = i5;
                }
                int indexOf = krCyMP.indexOf(Integer.valueOf(i14));
                boolean ADIKda2 = ((i2 & 458752) == 131072) | a9wpCYS2.ADIKda(krCyMP);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                    Ads_z4 = false;
                    NypfFTf = new lbKnaM(dlg4i, krCyMP, null == true ? 1 : 0);
                    a9wpCYS2.IlzY9q(NypfFTf);
                } else {
                    Ads_z4 = false;
                }
                djrprtrj = djrprtrj2;
                z2 = true;
                obj2 = obj;
                i4 = i2;
                z3 = Ads_z4;
                i3 = i14;
                Timeline_L4D3H2.ul9uLJUM(arrayList, indexOf, (dLG4I) NypfFTf, !Ads_z, a9wpCYS2, 0, 0);
                a9wpCYS2.VqSO4Lt(true);
            } else {
                djrprtrj = djrprtrj2;
                z2 = true;
                i3 = i14;
                obj2 = obj;
                i4 = i2;
                ag92vGOx1 = ag92vGOx12;
                z3 = false;
                a9wpCYS2.rinpGNjq6(1403706303);
            }
            a9wpCYS2.VqSO4Lt(z3);
            PoseTrack_jmuqr jmuqrVar = PoseTrack_jmuqr.f6rOkeW;
            if (i3 != z2) {
                if (i3 == 2) {
                    a9wpCYS2.rinpGNjq6(-1478506862);
                    xxxBs8 f6rOkeW3 = jmuqrVar.f6rOkeW(ag92vGOx1, 1.0f, z2);
                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                    int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW3);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                    if (hZG6iE9 == null) {
                        a9wpCYS2.rinpGNjq6(2020867996);
                    } else {
                        a9wpCYS2.rinpGNjq6(-1181736699);
                        hZG6iE9.invoke(a9wpCYS2, obj2);
                    }
                    a9wpCYS2.VqSO4Lt(z3);
                    a9wpCYS2.VqSO4Lt(z2);
                    a9wpCYS2.VqSO4Lt(z3);
                } else if (i3 == 3) {
                    a9wpCYS2.rinpGNjq6(-1478509423);
                    xxxBs8 f6rOkeW4 = jmuqrVar.f6rOkeW(ag92vGOx1, 1.0f, z2);
                    BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                    int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW4);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR53);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi6);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH4);
                    if (hZG6iE92 == null) {
                        a9wpCYS2.rinpGNjq6(-1089025123);
                        a9wpCYS2.VqSO4Lt(z3);
                    } else {
                        a9wpCYS2.rinpGNjq6(-1420603164);
                        hZG6iE92.invoke(a9wpCYS2, obj2);
                        a9wpCYS2.VqSO4Lt(z3);
                    }
                    a9wpCYS2.VqSO4Lt(z2);
                    a9wpCYS2.VqSO4Lt(z3);
                } else if (i3 != 4) {
                    a9wpCYS2.rinpGNjq6(1411081079);
                    int i16 = i4 & Token.VAR;
                    int i17 = i13 << 6;
                    Timeline_an1.pCMOplmOO(ecfmv, c1rnDE, tvnqzi, dlg4i4, oeH2scV0n, a9wpCYS2, (i4 & 1022) | (i17 & 7168) | (i17 & 57344));
                    a9wpCYS2 = a9wpCYS2;
                    if (tvnqzi.ezDzCv6()) {
                        a9wpCYS2.rinpGNjq6(1403706303);
                    } else {
                        a9wpCYS2.rinpGNjq6(-1478497893);
                        xxxBs8 f6rOkeW5 = jmuqrVar.f6rOkeW(ag92vGOx1, 1.0f, z2);
                        BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                        int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW5);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR54);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg6);
                        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi7);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH5);
                        int i18 = i4 >> 12;
                        PoseTrack_vkKG5k.ul9uLJUM(ecfmv, c1rnDE, str, dlg4i2, dlg4i4, j2DyI, dlg4i5, a9wpCYS2, (i18 & 7168) | i16 | (i18 & 896) | ((i13 << 9) & 57344) | (i17 & 458752) | (i17 & 3670016));
                        a9wpCYS2 = a9wpCYS2;
                        a9wpCYS2.VqSO4Lt(z2);
                    }
                    a9wpCYS2.VqSO4Lt(z3);
                    a9wpCYS2.VqSO4Lt(z3);
                } else {
                    a9wpCYS2.rinpGNjq6(-1478504303);
                    xxxBs8 f6rOkeW6 = jmuqrVar.f6rOkeW(ag92vGOx1, 1.0f, z2);
                    BrWb7v ul9uLJUM6 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                    int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW6);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR55 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR55);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM6);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg7);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi8);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH6);
                    if (hZG6iE93 == null) {
                        a9wpCYS2.rinpGNjq6(835791835);
                        a9wpCYS2.VqSO4Lt(z3);
                    } else {
                        a9wpCYS2.rinpGNjq6(-942870298);
                        hZG6iE93.invoke(a9wpCYS2, obj2);
                        a9wpCYS2.VqSO4Lt(z3);
                    }
                    a9wpCYS2.VqSO4Lt(z2);
                    a9wpCYS2.VqSO4Lt(z3);
                }
                c6NYz8x2 = c6NYz8x;
            } else {
                a9wpCYS2.rinpGNjq6(-1478515144);
                xxxBs8 f6rOkeW7 = jmuqrVar.f6rOkeW(ag92vGOx1, 1.0f, z2);
                BrWb7v ul9uLJUM7 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                int hashCode7 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg8 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW7);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR56 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR56);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM7);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg8);
                PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode7))) {
                    v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, b4nhmkOZi9);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH7);
                c6NYz8x2 = c6NYz8x;
                int i19 = i4 >> 18;
                int i20 = (i4 & 14) | (i19 & 896) | (i19 & 7168);
                int DataModel_i21 = i13 << 12;
                ul9uLJUM(ecfmv, c6NYz8x2.f6rOkeW, str2, dlg4i3, f, dlg4i4, a9wpCYS2, i20 | (DataModel_i21 & 57344) | (DataModel_i21 & 458752));
                a9wpCYS2.VqSO4Lt(z2);
                a9wpCYS2.VqSO4Lt(z3);
            }
            a9wpCYS2.VqSO4Lt(z2);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final C6NYz8x c6NYz8x3 = c6NYz8x2;
            v1apS.ul9uLJUM = new HZG6iE9(c1rnDE, tvnqzi, c6NYz8x3, num, dlg4i, str, dlg4i2, str2, dlg4i3, f, dlg4i4, oeH2scV0n, j2DyI, dlg4i5, hZG6iE9, Ads_z, hZG6iE92, hZG6iE93, i) { // from class: dqrWQoA
                public final /* synthetic */ C1rnDE AAWjF6fH;
                public final /* synthetic */ C6NYz8x ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ dLG4I LjzdkTaiR;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ OeH2scV0n O6GpiiET;
                public final /* synthetic */ tVNqZI QVd7WzeM;
                public final /* synthetic */ String VqSO4Lt;
                public final /* synthetic */ HZG6iE9 efpUr;
                public final /* synthetic */ HZG6iE9 kYyJL6z;
                public final /* synthetic */ HZG6iE9 nccOKIk2y;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ Float rj2oTU;
                public final /* synthetic */ boolean u7AVZt5;
                public final /* synthetic */ J2DyI v1apS;
                public final /* synthetic */ String wZgCypW;
                public final /* synthetic */ Integer yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_vg0.pCMOplmOO(Model3D_eCfmV.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj4, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static oc864eBag qLct9R1Ik(oc864eBag oc864ebag, H2ruV h2ruV, float f, float f2, float f3) {
        H2ruV h2ruV2;
        oc864ebag.getClass();
        h2ruV.getClass();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bLo1z0 blo1z0 = (bLo1z0) obj;
            H2ruV l844Z2 = blo1z0.f6rOkeW.ezDzCv6(h2ruV).l844Z(f);
            H2ruV h2ruV3 = new H2ruV((f2 / 2.0f) + l844Z2.f6rOkeW, (f3 / 2.0f) + (-l844Z2.whjgU), l844Z2.ezDzCv6);
            H2ruV h2ruV4 = blo1z0.whjgU;
            float f4 = h2ruV4.f6rOkeW;
            float f5 = -h2ruV4.whjgU;
            float f6 = h2ruV4.ezDzCv6;
            if (Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                return null;
            }
            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5) + (f4 * f4));
            if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                return null;
            }
            float UI_f7 = 1.0f / sqrt;
            H2ruV h2ruV5 = new H2ruV(f4 * UI_f7, f5 * UI_f7, f6 * UI_f7);
            H2ruV h2ruV6 = blo1z0.ezDzCv6;
            if (h2ruV6 != null) {
                float f8 = h2ruV6.f6rOkeW;
                float Ads_f9 = -h2ruV6.whjgU;
                float f10 = h2ruV6.ezDzCv6;
                if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                float sqrt2 = (float) Math.sqrt((f10 * f10) + (Ads_f9 * Ads_f9) + (f8 * f8));
                if (Math.abs(sqrt2) > Float.MAX_VALUE || sqrt2 <= 1.0E-12f) {
                    Analytics_hLre3N.wZgCypW("Degenerate model normal");
                    return null;
                }
                float f11 = 1.0f / sqrt2;
                h2ruV2 = new H2ruV(f8 * f11, Ads_f9 * f11, f10 * f11);
            } else {
                h2ruV2 = null;
            }
            arrayList2.add(bLo1z0.f6rOkeW(blo1z0, h2ruV3, h2ruV5, h2ruV2, -blo1z0.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 16368));
        }
        int[] iArr = oc864ebag.whjgU;
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        int efpUr = EffectDef_P7QN3tBz.efpUr(0, copyOf.length - 1, 3);
        if (efpUr >= 0) {
            while (true) {
                int i3 = i + 1;
                int i4 = copyOf[i3];
                int i5 = i + 2;
                copyOf[i3] = copyOf[i5];
                copyOf[i5] = i4;
                if (i == efpUr) {
                    break;
                }
                i += 3;
            }
        }
        return new oc864eBag(arrayList2, copyOf, oc864ebag.ezDzCv6);
    }

    public static final PKZt48 rDKpR1() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(7.41f, 15.41f));
        arrayList.add(new U8a9StTwD(12.0f, 10.83f));
        arrayList.add(new uonzo3H5s(4.59f, 4.58f));
        arrayList.add(new U8a9StTwD(18.0f, 14.0f));
        arrayList.add(new uonzo3H5s(-6.0f, -6.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static String rGxYDgGQl(String str, VYOb3qYYf vYOb3qYYf) {
        str.getClass();
        vYOb3qYYf.getClass();
        return H6OWkXZ5h.rj2oTU("mask:", str, ":", vYOb3qYYf.getId());
    }

    public static final C6NYz8x rinpGNjq6(PoseTrack_gUo9vfan guo9vfan, PoseTrack_A9wpCYS a9wpCYS) {
        guo9vfan.getClass();
        j3Y7HY j3y7hy = EffectDef_kg2B870dM.ezDzCv6;
        C6NYz8x c6NYz8x = new C6NYz8x(3);
        Object[] objArr = {guo9vfan.f6rOkeW, guo9vfan.whjgU, guo9vfan.O6GpiiET, j3y7hy};
        boolean ADIKda2 = a9wpCYS.ADIKda(guo9vfan) | a9wpCYS.ADIKda(j3y7hy);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new SQJo5u47(guo9vfan, j3y7hy, (Skjdi) null);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (C6NYz8x) EffectDef_lpDEzQ097.DeqBrqJkz(c6NYz8x, objArr, (HZG6iE9) NypfFTf, a9wpCYS).getValue();
    }

    public static String rj2oTU(String str) {
        str.getClass();
        if (IlzY9q(str)) {
            return H6OWkXZ5h.VqSO4Lt("posectl:", str, ":value");
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static int tGbU5au(int i, int i2) {
        int i3 = 1;
        if (i2 > 0 && i > 0) {
            while (true) {
                i /= 2;
                if (i < i2) {
                    break;
                }
                i3 *= 2;
            }
        }
        return i3;
    }

    public static Bitmap u7AVZt5(int i, String str) {
        str.getClass();
        try {
            DataModel_yluye nRQYckxJL = nRQYckxJL(str);
            if (nRQYckxJL == null) {
                return null;
            }
            int tGbU5au = tGbU5au(Math.max(((Number) nRQYckxJL.ADIKda).intValue(), ((Number) nRQYckxJL.AAWjF6fH).intValue()), i);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = tGbU5au;
            Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
            if (decodeFile == null) {
                return null;
            }
            return wZgCypW(decodeFile, QsFrG(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final FloatBuffer udFZ2CUi(int i) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.getClass();
        return asFloatBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50, types: [int] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52, types: [int] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r6v34, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v44 */
    public static final void ul9uLJUM(Model3D_eCfmV ecfmv, List list, String str, dLG4I dlg4i, Float f, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str2;
        PoseTrack_A9wpCYS a9wpCYS2;
        R7ZJN r7zjn;
        boolean Ads_z;
        PoseTrack_gUo9vfan guo9vfan;
        int i2;
        Object obj;
        int i3;
        bcOBOeMNL bcoboemnl;
        clnTCv2M clntcv2m;
        PoseTrack_gUo9vfan guo9vfan2;
        boolean z2;
        char c;
        PoseTrack_PGGFC5a1 pGGFC5a1;
        ArrayList arrayList;
        String str3;
        bcOBOeMNL bcoboemnl2;
        clnTCv2M clntcv2m2;
        R7ZJN r7zjn2;
        bcOBOeMNL bcoboemnl3;
        PoseTrack_A9wpCYS a9wpCYS3;
        byte Ads_b;
        Set set;
        boolean z3;
        Object obj2;
        boolean Ads_z4;
        clnTCv2M clntcv2m3;
        R7ZJN r7zjn3;
        boolean z5;
        boolean z6;
        Object obj3;
        PoseTrack_A9wpCYS a9wpCYS4;
        Object obj4;
        R7ZJN r7zjn4;
        boolean z7;
        boolean z8;
        Model3D_eCfmV ecfmv2;
        dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS5;
        ?? r3;
        boolean z9;
        boolean z10;
        ?? r12;
        xxxBs8 xxxbs8;
        boolean z11;
        int i4;
        ?? UI_r6;
        Iterator it;
        Set set2;
        Object obj5;
        a9wpCYS.tGbU5au(-472288209);
        int i5 = (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS.ADIKda(list) ? 32 : 16);
        if ((i & 384) == 0) {
            i5 |= a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i5 |= a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= a9wpCYS.HFMOOd6dn(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i5 & 1, (74899 & i5) != 74898)) {
            clnTCv2M clntcv2m4 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            PoseTrack_gUo9vfan guo9vfan3 = ecfmv.ul9uLJUM;
            String str4 = ecfmv.VqSO4Lt;
            guo9vfan3.getClass();
            Integer num = guo9vfan3.qLct9R1Ik.f6rOkeW;
            if (num != null) {
                int intValue = num.intValue();
                Iterator it2 = guo9vfan3.VqSO4Lt.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj5 = it2.next();
                        if (((R7ZJN) obj5).f6rOkeW == intValue) {
                            break;
                        }
                    } else {
                        obj5 = null;
                        break;
                    }
                }
                r7zjn = (R7ZJN) obj5;
            } else {
                r7zjn = null;
            }
            if (list == null || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (UgSSdblux(ecfmv, r7zjn, (OSGXH0Fd6) it3.next())) {
                        Ads_z = true;
                        break;
                    }
                }
            }
            Ads_z = false;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(str4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            boolean z12 = Ads_z;
            Object obj6 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj6) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(z12));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(str4);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj6) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk("");
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(list);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf3 == obj6) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj7 : list) {
                    String str5 = ((OSGXH0Fd6) obj7).whjgU;
                    Object obj8 = linkedHashMap.get(str5);
                    if (obj8 == null) {
                        obj8 = lwH0w.rj2oTU(str5, linkedHashMap);
                    }
                    ((List) obj8).add(obj7);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    PoseTrack_gUo9vfan guo9vfan4 = guo9vfan3;
                    if (((List) entry.getValue()).size() > 1) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                    guo9vfan3 = guo9vfan4;
                }
                guo9vfan = guo9vfan3;
                NypfFTf3 = linkedHashMap2.keySet();
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                guo9vfan = guo9vfan3;
            }
            Set set3 = (Set) NypfFTf3;
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                OSGXH0Fd6 oSGXH0Fd6 = (OSGXH0Fd6) next;
                if (!((Boolean) bcoboemnl4.getValue()).booleanValue() || UgSSdblux(ecfmv, r7zjn, oSGXH0Fd6)) {
                    if (FrFCZD.M2b6zB((String) bcoboemnl5.getValue())) {
                        it = it4;
                        set2 = set3;
                    } else {
                        it = it4;
                        set2 = set3;
                        if (!FrFCZD.UhKhm3qDn(HFMOOd6dn(set3, oSGXH0Fd6), FrFCZD.KGq6Kc274((String) bcoboemnl5.getValue()).toString(), true)) {
                        }
                    }
                    arrayList2.add(next);
                } else {
                    it = it4;
                    set2 = set3;
                }
                it4 = it;
                set3 = set2;
            }
            Set set4 = set3;
            PoseTrack_PGGFC5a1 f6rOkeW2 = bX7eL.f6rOkeW(0, 3, a9wpCYS);
            int i6 = i5 & 896;
            boolean ADIKda2 = a9wpCYS.ADIKda(arrayList2) | (i6 == 256) | a9wpCYS.HFMOOd6dn(f6rOkeW2);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf4 == obj6) {
                i2 = i5;
                obj = obj6;
                i3 = i6;
                bcoboemnl = bcoboemnl4;
                clntcv2m = clntcv2m4;
                guo9vfan2 = guo9vfan;
                z2 = true;
                c = 256;
                WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4(arrayList2, f6rOkeW2, str, (Skjdi) null, 19);
                pGGFC5a1 = f6rOkeW2;
                arrayList = arrayList2;
                str3 = str;
                a9wpCYS.IlzY9q(akL4EL2G4);
                NypfFTf4 = akL4EL2G4;
            } else {
                i2 = i5;
                pGGFC5a1 = f6rOkeW2;
                obj = obj6;
                i3 = i6;
                bcoboemnl = bcoboemnl4;
                clntcv2m = clntcv2m4;
                guo9vfan2 = guo9vfan;
                z2 = true;
                c = 256;
                arrayList = arrayList2;
                str3 = str;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf4, str3);
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6, PoseTrack_fr1.QVd7WzeM(a9wpCYS), z2), 12.0f, 8.0f);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            ArrayList arrayList3 = arrayList;
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            PoseTrack_gUo9vfan guo9vfan5 = guo9vfan2;
            e1tzrtY e1tzrty = EffectDef_kg2B870dM.ezDzCv6.pCMOplmOO(guo9vfan5).f6rOkeW;
            if (e1tzrty == e1tzrtY.ADIKda) {
                a9wpCYS.rinpGNjq6(-665573239);
                a9wpCYS.VqSO4Lt(false);
                R7ZJN r7zjn5 = r7zjn;
                a9wpCYS3 = a9wpCYS;
                r7zjn2 = r7zjn5;
                clntcv2m2 = clntcv2m;
                bcoboemnl2 = bcoboemnl5;
                Ads_b = 0;
                bcoboemnl3 = bcoboemnl;
            } else {
                a9wpCYS.rinpGNjq6(1641399834);
                bcoboemnl2 = bcoboemnl5;
                clntcv2m2 = clntcv2m;
                r7zjn2 = r7zjn;
                bcoboemnl3 = bcoboemnl;
                PoseTrack_SOH0xex.whjgU(clntcv2m.QE3ZRjl7(e1tzrty.name()), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS3 = a9wpCYS;
                Ads_b = 0;
                a9wpCYS3.VqSO4Lt(false);
            }
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx1);
            a9wpCYS3.WfEYtijf();
            bcOBOeMNL bcoboemnl6 = bcoboemnl2;
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH2);
            String YaRCkX = clntcv2m2.YaRCkX();
            boolean HFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(bcoboemnl3);
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            Object obj9 = obj;
            if (HFMOOd6dn5 || NypfFTf5 == obj9) {
                NypfFTf5 = new br8pDS(bcoboemnl3, 23);
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            R7ZJN r7zjn6 = r7zjn2;
            bcOBOeMNL bcoboemnl7 = bcoboemnl3;
            PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
            int i7 = i3;
            clnTCv2M clntcv2m5 = clntcv2m2;
            int Ads_i8 = 1;
            Timeline_L4D3H2.f6rOkeW(YaRCkX, (OeH2scV0n) NypfFTf5, ((Boolean) bcoboemnl3.getValue()).booleanValue(), null, false, a9wpCYS6, 0, 24);
            String IzZIzfA = clntcv2m5.IzZIzfA();
            boolean HFMOOd6dn6 = a9wpCYS6.HFMOOd6dn(bcoboemnl7);
            Object NypfFTf6 = a9wpCYS6.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf6 == obj9) {
                NypfFTf6 = new br8pDS(bcoboemnl7, 24);
                a9wpCYS6.IlzY9q(NypfFTf6);
            }
            Timeline_L4D3H2.f6rOkeW(IzZIzfA, (OeH2scV0n) NypfFTf6, !((Boolean) bcoboemnl7.getValue()).booleanValue(), null, false, a9wpCYS6, 0, 24);
            a9wpCYS6.VqSO4Lt(true);
            String str6 = (String) bcoboemnl6.getValue();
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, l844Z), 12.0f);
            boolean ADIKda3 = a9wpCYS6.ADIKda(clntcv2m5);
            Object NypfFTf7 = a9wpCYS6.NypfFTf();
            if (ADIKda3 || NypfFTf7 == obj9) {
                NypfFTf7 = new ROs9uS2J(9, clntcv2m5);
                a9wpCYS6.IlzY9q(NypfFTf7);
            }
            xxxBs8 f6rOkeW5 = PoseTrack_JJERC.f6rOkeW(LyrUgTu, false, (dLG4I) NypfFTf7);
            boolean HFMOOd6dn7 = a9wpCYS6.HFMOOd6dn(bcoboemnl6);
            Object NypfFTf8 = a9wpCYS6.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf8 == obj9) {
                NypfFTf8 = new QIjc9iU(bcoboemnl6, 14);
                a9wpCYS6.IlzY9q(NypfFTf8);
            }
            ZQ9rhrD.whjgU(str6, (dLG4I) NypfFTf8, f6rOkeW5, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(-1116311268, new PoseTrack_lAzwWBu5(clntcv2m5, bcoboemnl6, Ads_i8), a9wpCYS6), a9wpCYS6, 100859904, 221184, 16088);
            if (arrayList3.isEmpty()) {
                a9wpCYS6.rinpGNjq6(1641430224);
                PoseTrack_SOH0xex.whjgU(clntcv2m5.eNbMbkPym(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 24960, 0, 262122);
                a9wpCYS4 = a9wpCYS6;
                a9wpCYS4.VqSO4Lt(false);
                obj3 = obj9;
                z6 = false;
                clntcv2m3 = clntcv2m5;
                r7zjn3 = r7zjn6;
                z5 = true;
                set = set4;
                str2 = str;
            } else {
                a9wpCYS6.rinpGNjq6(1641434931);
                xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 180.0f);
                int UI_i9 = i2;
                boolean ADIKda4 = a9wpCYS6.ADIKda(arrayList3) | (i7 == 256) | ((UI_i9 & 7168) == 2048);
                set = set4;
                boolean ADIKda5 = ADIKda4 | a9wpCYS6.ADIKda(set) | a9wpCYS6.ADIKda(ecfmv) | a9wpCYS6.HFMOOd6dn(r7zjn6) | a9wpCYS6.ADIKda(clntcv2m5);
                Object NypfFTf9 = a9wpCYS6.NypfFTf();
                if (ADIKda5 || NypfFTf9 == obj9) {
                    z3 = true;
                    obj2 = obj9;
                    Ads_z4 = false;
                    ddm1RwU ddm1rwu = new ddm1RwU(arrayList3, str, dlg4i, ecfmv, clntcv2m5, set, r7zjn6, 0);
                    str2 = str;
                    clntcv2m3 = clntcv2m5;
                    r7zjn3 = r7zjn6;
                    a9wpCYS6.IlzY9q(ddm1rwu);
                    NypfFTf9 = ddm1rwu;
                } else {
                    obj2 = obj9;
                    Ads_z4 = false;
                    clntcv2m3 = clntcv2m5;
                    r7zjn3 = r7zjn6;
                    z3 = true;
                    str2 = str;
                }
                z5 = z3;
                i2 = UI_i9;
                z6 = Ads_z4;
                obj3 = obj2;
                EffectDef_gFtJR2g0.QVd7WzeM(pCMOplmOO2, pGGFC5a1, null, null, null, null, false, null, (dLG4I) NypfFTf9, a9wpCYS6, 6, 508);
                a9wpCYS4 = a9wpCYS6;
                a9wpCYS4.VqSO4Lt(z6);
            }
            Iterator it5 = list.iterator();
            while (true) {
                if (it5.hasNext()) {
                    obj4 = it5.next();
                    if (((OSGXH0Fd6) obj4).f6rOkeW.equals(str2)) {
                        break;
                    }
                } else {
                    obj4 = null;
                    break;
                }
            }
            OSGXH0Fd6 oSGXH0Fd62 = (OSGXH0Fd6) obj4;
            if (oSGXH0Fd62 == null) {
                a9wpCYS4.rinpGNjq6(1641486413);
                PoseTrack_SOH0xex.whjgU(clntcv2m3.lOM56Qgp(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS.VqSO4Lt(z6);
                r7zjn4 = r7zjn3;
                dlg4i3 = dlg4i2;
                a9wpCYS5 = a9wpCYS;
                z7 = z5;
                z8 = z6;
                ecfmv2 = ecfmv;
            } else {
                a9wpCYS4.rinpGNjq6(-665573239);
                a9wpCYS4.QsFrG(1641489572, oSGXH0Fd62.f6rOkeW);
                r7zjn4 = r7zjn3;
                PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS4;
                z7 = z5;
                z8 = z6;
                ecfmv2 = ecfmv;
                ezDzCv6(ecfmv2, oSGXH0Fd62, HFMOOd6dn(set, oSGXH0Fd62), l844Z(r7zjn3, oSGXH0Fd62), f, dlg4i2, a9wpCYS7, i2 & 516110);
                dlg4i3 = dlg4i2;
                a9wpCYS7.VqSO4Lt(z8);
                a9wpCYS7.VqSO4Lt(z8);
                a9wpCYS5 = a9wpCYS7;
            }
            if (list.isEmpty()) {
                r3 = z8;
            } else {
                Iterator it6 = list.iterator();
                r3 = z8;
                while (it6.hasNext()) {
                    if (UgSSdblux(ecfmv2, r7zjn4, (OSGXH0Fd6) it6.next()) && (r3 = r3 + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            if (r3 > 8) {
                a9wpCYS5.rinpGNjq6(1641495314);
                z10 = z7;
                z9 = z8;
                PoseTrack_SOH0xex.whjgU(clntcv2m3.m3vXUA3D(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262122);
            } else {
                z9 = z8;
                z10 = z7;
                a9wpCYS5.rinpGNjq6(-665573239);
            }
            a9wpCYS5.VqSO4Lt(z9);
            if (guo9vfan5.LjzdkTaiR.isEmpty()) {
                r12 = z9;
                xxxbs8 = null;
                z11 = z10;
                i4 = 2;
                a9wpCYS5.rinpGNjq6(-665573239);
                UI_r6 = a9wpCYS5;
            } else {
                a9wpCYS5.rinpGNjq6(1641499879);
                String bGTEzX = clntcv2m3.bGTEzX();
                boolean ADIKda6 = ((i2 & 458752) == 131072 ? z10 : z9) | a9wpCYS5.ADIKda(ecfmv2);
                Object NypfFTf10 = a9wpCYS5.NypfFTf();
                if (ADIKda6 || NypfFTf10 == obj3) {
                    i4 = 2;
                    NypfFTf10 = new EuCpmhonq(dlg4i3, ecfmv2, i4);
                    a9wpCYS5.IlzY9q(NypfFTf10);
                } else {
                    i4 = 2;
                }
                xxxbs8 = null;
                r12 = z9;
                z11 = z10;
                Timeline_L4D3H2.f6rOkeW(bGTEzX, (OeH2scV0n) NypfFTf10, false, null, false, a9wpCYS, 0, 28);
                UI_r6 = a9wpCYS;
            }
            UI_r6.VqSO4Lt(r12);
            Timeline_L4D3H2.ETXmI(clntcv2m3.Ik2cBn(), xxxbs8, UI_r6, r12, i4);
            UI_r6.VqSO4Lt(z11);
            a9wpCYS2 = UI_r6;
        } else {
            str2 = str;
            PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS;
            a9wpCYS8.VIhQS3();
            a9wpCYS2 = a9wpCYS8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IvNNCZXV(ecfmv, list, str2, dlg4i, f, dlg4i2, i);
        }
    }

    public static void v1apS(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static QE5a2Fq vm8bbaTX(InputStream inputStream) {
        Object qTFpCLH;
        try {
            qTFpCLH = wG8XtF(new ExifInterface(inputStream).getAttributeInt("Orientation", 1));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = ul9uLJUM;
        }
        return (QE5a2Fq) qTFpCLH;
    }

    public static final void vnhhF08tq(FloatBuffer floatBuffer) {
        floatBuffer.getClass();
        floatBuffer.position(0);
    }

    public static final ByteBuffer w1oFEcp8(int i) {
        ByteBuffer order = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        order.getClass();
        return order;
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(19.0f, 6.41f, 17.59f, 5.0f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 10.59f);
        HFMOOd6dn2.pCMOplmOO(6.41f, 5.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 6.41f);
        HFMOOd6dn2.pCMOplmOO(10.59f, 12.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 17.59f);
        HFMOOd6dn2.pCMOplmOO(6.41f, 19.0f);
        HFMOOd6dn2.pCMOplmOO(12.0f, 13.41f);
        HFMOOd6dn2.pCMOplmOO(17.59f, 19.0f);
        cJndfciT.kYyJL6z(HFMOOd6dn2, 19.0f, 17.59f, 13.41f, 12.0f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    public static QE5a2Fq wG8XtF(int i) {
        switch (i) {
            case 2:
                return new QE5a2Fq(0, true);
            case 3:
                return new QE5a2Fq(Context.VERSION_1_8, false);
            case 4:
                return new QE5a2Fq(Context.VERSION_1_8, true);
            case 5:
                return new QE5a2Fq(90, true);
            case 6:
                return new QE5a2Fq(90, false);
            case 7:
                return new QE5a2Fq(270, true);
            case 8:
                return new QE5a2Fq(270, false);
            default:
                return ul9uLJUM;
        }
    }

    public static Bitmap wZgCypW(Bitmap bitmap, QE5a2Fq qE5a2Fq) {
        if (qE5a2Fq.f6rOkeW()) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int i = qE5a2Fq.f6rOkeW;
        if (i != 0) {
            matrix.postRotate(i);
        }
        if (qE5a2Fq.whjgU) {
            matrix.postScale(-1.0f, 1.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        createBitmap.getClass();
        if (createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static final void whjgU(final float f, final boolean Ads_z, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        a9wpCYS.tGbU5au(1259265953);
        int i2 = i | (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(nxY6Wnl(f));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Float valueOf = Float.valueOf(f);
            boolean z2 = (i2 & 14) == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new f65mcqRT(f, bcoboemnl, null, i3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, valueOf);
            String str = (String) bcoboemnl.getValue();
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            Mh1YfN8t mh1YfN8t = new Mh1YfN8t(9, 0, Token.FOR);
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.rj2oTU(Ag92vGOx1.f6rOkeW, 64.0f), XcKdE5p6S.wZgCypW, kw71SC.whjgU(4.0f)), 8.0f);
            boolean z3 = (i2 & 896) == 256;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new O3UM30(dlg4i, bcoboemnl, i3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            ZQ9rhrD.whjgU(str, (dLG4I) NypfFTf3, LyrUgTu, Ads_z, k9asaxlaz, mh1YfN8t, null, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS, ((i2 << 6) & 7168) | 102432768, 24576, 48784);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(f, Ads_z, dlg4i, i) { // from class: vZcn4BjO
                public final /* synthetic */ boolean AAWjF6fH;
                public final /* synthetic */ float ADIKda;
                public final /* synthetic */ dLG4I QVd7WzeM;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_vg0.whjgU(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void yzolvGg(ZrjUVK zrjUVK, dLG4I dlg4i, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_I5TUgJER i5TUgJER2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_I5TUgJER i5TUgJER3;
        PoseTrack_I5TUgJER i5TUgJER4;
        zrjUVK.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(982127424);
        int i2 = i | (a9wpCYS.l844Z(zrjUVK.ordinal()) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024);
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            i5TUgJER3 = i5TUgJER;
            i5TUgJER4 = i5TUgJER2;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, null, EffectDef_ahYTF0COw.ABtCvv(-1449405695, new PoseTrack_DVVBRCex((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW), zrjUVK, dlg4i, EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS), 0), a9wpCYS), null, null, null, EffectDef_ahYTF0COw.ABtCvv(-619694611, new EffectDef_yTfyK(i3, zrjUVK, i5TUgJER3, i5TUgJER4), a9wpCYS), a9wpCYS, 100687878 | ((i2 >> 6) & Token.DOT), 236);
        } else {
            i5TUgJER3 = i5TUgJER;
            i5TUgJER4 = i5TUgJER2;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_ByU3R(zrjUVK, dlg4i, oeH2scV0n, xxxbs8, i5TUgJER3, i5TUgJER4, i, 0);
        }
    }
}
