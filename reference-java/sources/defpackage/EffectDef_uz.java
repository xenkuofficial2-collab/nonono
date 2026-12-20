package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Base64;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_uz {
    public static final UXKMcjV ETXmI;
    public static Boolean f6rOkeW;
    public static PKZt48 qLct9R1Ik;
    public static PKZt48 rj2oTU;
    public static final PoseTrack_I5TUgJER whjgU;
    public static final char[] ezDzCv6 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] ul9uLJUM = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'Ads_b', 'c', 'd', 'e', 'f'};
    public static final h7SNN l844Z = h7SNN.rGxYDgGQl;
    public static final h7SNN UgSSdblux = h7SNN.LjzdkTaiR;
    public static final UXKMcjV HFMOOd6dn = new UXKMcjV(new jIrlR(20), new JXCpp(7));
    public static final UXKMcjV pCMOplmOO = new UXKMcjV(new jIrlR(21), new jIrlR(22));
    public static final UXKMcjV ADIKda = new UXKMcjV(new jIrlR(23), new jIrlR(24));
    public static final UXKMcjV AAWjF6fH = new UXKMcjV(new jIrlR(25), new jIrlR(26));
    public static final UXKMcjV QVd7WzeM = new UXKMcjV(new jIrlR(27), new jIrlR(28));
    public static final UXKMcjV yzolvGg = new UXKMcjV(new JXCpp(1), new JXCpp(2));
    public static final UXKMcjV LyrUgTu = new UXKMcjV(new JXCpp(3), new JXCpp(4));
    public static final UXKMcjV wZgCypW = new UXKMcjV(new JXCpp(5), new JXCpp(6));
    public static final a9 K9OlLG = new a9(17);
    public static final ak0 VqSO4Lt = new ak0(8);

    static {
        int i = 0;
        whjgU = new PoseTrack_I5TUgJER(new EffectDef_XjXER(i), false, -710544896);
        ETXmI = new UXKMcjV(new jIrlR(29), new JXCpp(i));
    }

    public static String AAWjF6fH(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i = 0;
        for (byte Ads_b : bArr) {
            char[] cArr2 = ul9uLJUM;
            cArr[i] = cArr2[(Ads_b & 255) >>> 4];
            cArr[i + 1] = cArr2[Ads_b & 15];
            i += 2;
        }
        return new String(cArr);
    }

    public static final List ADIKda(String str, r6tv99dhV r6tv99dhv, BiWD0 biWD0, Float f, Float f2, dLG4I dlg4i, dLG4I dlg4i2, String str2, String str3, long j, HZG6iE9 hZG6iE9) {
        dlg4i.getClass();
        dlg4i2.getClass();
        str2.getClass();
        str3.getClass();
        hZG6iE9.getClass();
        return oq9Xze3p.w1oFEcp8(new Tsph5O("blend:opacity", str2, biWD0, str, r6tv99dhv, f, dlg4i, j, hZG6iE9), new Tsph5O("blend:strength", str3, biWD0, str, r6tv99dhv, f2, dlg4i2, j, hZG6iE9));
    }

    public static String BeCsUfuE(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        return v9PYFr2V.ETXmI(H6OWkXZ5h.VqSO4Lt("thisComp.layer(", HyZdy(str), ")"), ".", IexGxNR(str2, str3));
    }

    public static double DeqBrqJkz(float f) {
        return Math.rint(f * 100.0d) / 100.0d;
    }

    public static final float ETXmI(httcPZQ httcpzq, float f) {
        hXeIg6i hxeig6i = httcpzq.f6rOkeW;
        YWZ9qI yWZ9qI = new YWZ9qI(TimelineKeyframeEngine.ezDzCv6);
        int whjgU2 = yWZ9qI.whjgU();
        int i = 0;
        while (i < whjgU2) {
            yWZ9qI.l844Z(hxeig6i.BeCsUfuE(TimelineKeyframeEngine.ezDzCv6, i == 0 ? f : 0.0f), i);
            i++;
        }
        return yWZ9qI.f6rOkeW;
    }

    public static final PKZt48 HFMOOd6dn(String str, dLG4I dlg4i) {
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        dlg4i.invoke(d5fsfvv1s);
        return d5fsfvv1s.whjgU();
    }

    public static String HyZdy(String str) {
        return H6OWkXZ5h.VqSO4Lt("\"", T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str, "\\", "\\\\"), "\"", "\\\""), "\"");
    }

    public static String IexGxNR(String str, String str2) {
        str.getClass();
        str2.getClass();
        return cJndfciT.qLct9R1Ik("effect(", HyZdy(str), ")(", HyZdy(str2), ")");
    }

    public static double[] JDp16(float[] fArr) {
        fArr.getClass();
        if (fArr.length != 16) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        double[] dArr = new double[16];
        for (int i = 0; i < 16; i++) {
            dArr[i] = fArr[i];
        }
        double[] dArr2 = new double[16];
        double d = dArr[5];
        double d2 = dArr[10];
        double d3 = dArr[15];
        double d4 = dArr[11];
        double d5 = dArr[14];
        double d6 = dArr[9];
        double d7 = dArr[6];
        double d8 = dArr[7];
        double f6rOkeW2 = x81uH1X.f6rOkeW(d6, d8, d5, (((d * d2) * d3) - ((d * d4) * d5)) - ((d6 * d7) * d3));
        double Ads_d9 = dArr[13];
        double f6rOkeW3 = x81uH1X.f6rOkeW(Ads_d9, d7, d4, f6rOkeW2) - ((Ads_d9 * d8) * d2);
        dArr2[0] = f6rOkeW3;
        double Graphics_d10 = dArr[4];
        double f6rOkeW4 = x81uH1X.f6rOkeW(Graphics_d10, d4, d5, (-Graphics_d10) * d2 * d3);
        double UI_d11 = dArr[8];
        double d12 = UI_d11 * d8;
        double f6rOkeW5 = x81uH1X.f6rOkeW(UI_d11, d7, d3, f6rOkeW4) - (d12 * d5);
        double d13 = dArr[12];
        double d14 = d13 * d7;
        double d15 = d13 * d8;
        double d16 = (d15 * d2) + (f6rOkeW5 - (d14 * d4));
        dArr2[4] = d16;
        double d17 = dArr[4];
        double d18 = (d12 * Ads_d9) + ((((d17 * d6) * d3) - ((d17 * d4) * Ads_d9)) - ((UI_d11 * d) * d3));
        double d19 = d13 * d;
        double d20 = ((d19 * d4) + d18) - (d15 * d6);
        dArr2[8] = d20;
        double f6rOkeW6 = x81uH1X.f6rOkeW(d17, d2, Ads_d9, (-d17) * d6 * d5);
        double d21 = dArr[8];
        double f6rOkeW7 = (d14 * d6) + ((x81uH1X.f6rOkeW(d21, d, d5, f6rOkeW6) - ((d21 * d7) * Ads_d9)) - (d19 * d2));
        dArr2[12] = f6rOkeW7;
        double UI_d22 = dArr[1];
        double f6rOkeW8 = x81uH1X.f6rOkeW(UI_d22, d4, d5, (-UI_d22) * d2 * d3);
        double d23 = dArr[2];
        double f6rOkeW9 = x81uH1X.f6rOkeW(d6, d23, d3, f6rOkeW8);
        double d24 = dArr[3];
        dArr2[1] = x81uH1X.f6rOkeW(Ads_d9, d24, d2, (f6rOkeW9 - ((d6 * d24) * d5)) - ((Ads_d9 * d23) * d4));
        double d25 = dArr[0];
        double d26 = d25 * d2;
        double d27 = d25 * d4;
        double d28 = d21 * d23;
        double d29 = d21 * d24;
        double d30 = dArr[12];
        double d31 = d30 * d23;
        double d32 = (d31 * d4) + (d29 * d5) + (((d26 * d3) - (d27 * d5)) - (d28 * d3));
        double d33 = d30 * d24;
        dArr2[5] = d32 - (d33 * d2);
        double d34 = -d25;
        double d35 = dArr[1];
        double d36 = d21 * d35;
        double d37 = ((d36 * d3) + ((d27 * Ads_d9) + ((d34 * d6) * d3))) - (d29 * Ads_d9);
        double d38 = d30 * d35;
        dArr2[9] = (d33 * d6) + (d37 - (d38 * d4));
        double d39 = dArr[9];
        dArr2[13] = ((d2 * d38) + ((d28 * Ads_d9) + ((((d25 * d39) * d5) - (d26 * Ads_d9)) - (d36 * d5)))) - (d31 * d39);
        double d40 = d35 * d8;
        double d41 = dArr[5];
        double d42 = d41 * d24;
        double d43 = dArr[13];
        dArr2[2] = x81uH1X.f6rOkeW(d43, d23, d8, (d42 * d5) + ((((d35 * d7) * d3) - (d40 * d5)) - ((d41 * d23) * d3))) - ((d43 * d24) * d7);
        double d44 = d25 * d8;
        double d45 = (d44 * d5) + (d34 * d7 * d3);
        double d46 = dArr[2];
        double d47 = d17 * d46;
        double d48 = (d47 * d3) + d45;
        double d49 = d17 * d24;
        double UI_d50 = d30 * d46;
        dArr2[6] = (d7 * d33) + ((d48 - (d49 * d5)) - (UI_d50 * d8));
        double d51 = d25 * d41;
        double MediaCodec_d52 = d17 * d35;
        dArr2[10] = ((d38 * d8) + ((d49 * d43) + (((d51 * d3) - (d44 * d43)) - (d3 * MediaCodec_d52)))) - (d33 * d41);
        double d53 = d34 * d41;
        double d54 = dArr[6];
        double d55 = d25 * d54;
        dArr2[14] = (UI_d50 * d41) + ((((d5 * MediaCodec_d52) + ((d55 * d43) + (d53 * d5))) - (d43 * d47)) - (d38 * d54));
        double d56 = dArr[10];
        dArr2[3] = x81uH1X.f6rOkeW(d39, d24, d54, (x81uH1X.f6rOkeW(d41, d46, d4, (d40 * d56) + (((-d35) * d54) * d4)) - (d42 * d56)) - ((d39 * d46) * d8));
        double d57 = dArr[3];
        double d58 = d17 * d57;
        double d59 = d21 * d46;
        double UI_d60 = d21 * d57;
        dArr2[7] = ((d8 * d59) + ((d58 * d56) + (((d55 * d4) - (d44 * d56)) - (d47 * d4)))) - (UI_d60 * d54);
        double d61 = dArr[7];
        dArr2[11] = (UI_d60 * d41) + ((((d4 * MediaCodec_d52) + x81uH1X.f6rOkeW(d25, d61, d39, d53 * d4)) - (d58 * d39)) - (d61 * d36));
        dArr2[15] = ((d36 * d54) + ((d47 * d39) + (((d51 * d56) - (d55 * d39)) - (MediaCodec_d52 * d56)))) - (d59 * d41);
        double d62 = d57 * f6rOkeW7;
        double d63 = d62 + (d46 * d20) + (d35 * d16) + (d25 * f6rOkeW3);
        if (d63 == 0.0d || Math.abs(d63) > Double.MAX_VALUE) {
            return null;
        }
        for (int i2 = 0; i2 < 16; i2++) {
            dArr2[i2] = dArr2[i2] / d63;
        }
        return dArr2;
    }

    public static final int K9OlLG(GLRender_eiF65DCY eif65dcy, int i, int i2, int i3, int i4) {
        eif65dcy.getClass();
        int VqSO4Lt2 = VqSO4Lt(eif65dcy, 3553, 9729, 9729, 33071, 33071);
        eif65dcy.ul9uLJUM(i3, i, i2, 6408, i4, null);
        return VqSO4Lt2;
    }

    public static final int LjzdkTaiR(List list, int i) {
        int i2;
        int i3 = ((dHZPTyi) BVWVeKmIb.Kw4VCW3(list)).ezDzCv6;
        if (i > ((dHZPTyi) BVWVeKmIb.Kw4VCW3(list)).ezDzCv6) {
            ZI9iNdU.f6rOkeW("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            dHZPTyi dhzptyi = (dHZPTyi) list.get(i2);
            char c = dhzptyi.whjgU > i ? (char) 1 : dhzptyi.ezDzCv6 <= i ? (char) 65535 : (char) 0;
            if (c >= 0) {
                if (c <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        StringBuilder VqSO4Lt2 = lwH0w.VqSO4Lt(i2, "Found paragraph index ", " should be in range [0, ");
        VqSO4Lt2.append(list.size());
        VqSO4Lt2.append(").\nDebug info: index=");
        VqSO4Lt2.append(i);
        VqSO4Lt2.append(", paragraphs=[");
        VqSO4Lt2.append(YoWW48r.f6rOkeW(list, null, new PoseTrack_rr7SV(2), 31));
        VqSO4Lt2.append(']');
        ZI9iNdU.f6rOkeW(VqSO4Lt2.toString());
        return i2;
    }

    public static final YrPbMf LyrUgTu(Context context) {
        return new YrPbMf(new MediaCodec_ir6TacJiO(context), new a3hjzic1f(Build.VERSION.SDK_INT >= 31 ? OOMASn.f6rOkeW.f6rOkeW(context) : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final hLW7qcz NypfFTf(Zmx3Uz2p zmx3Uz2p) {
        List list;
        char c;
        List list2 = zmx3Uz2p.QVd7WzeM;
        List list3 = iSrlW8ZYG.ADIKda;
        List list4 = list2 == null ? list3 : list2;
        String str = zmx3Uz2p.AAWjF6fH;
        if (!list4.isEmpty()) {
            SpannableString spannableString = new SpannableString(str);
            Ads_rg0 rg0Var = new Ads_rg0(8, false);
            rg0Var.AAWjF6fH = Parcel.obtain();
            if (list2 == null) {
                list2 = list3;
            }
            int size = list2.size();
            int i = 0;
            while (i < size) {
                EMVySC3 eMVySC3 = (EMVySC3) list2.get(i);
                lgwbZ1J lgwbz1j = (lgwbZ1J) eMVySC3.f6rOkeW;
                int i2 = eMVySC3.whjgU;
                int i3 = eMVySC3.ezDzCv6;
                ((Parcel) rg0Var.AAWjF6fH).recycle();
                rg0Var.AAWjF6fH = Parcel.obtain();
                IqrNW8 iqrNW8 = lgwbz1j.f6rOkeW;
                long j = lgwbz1j.ETXmI;
                long j2 = lgwbz1j.pCMOplmOO;
                int i4 = i;
                long j3 = lgwbz1j.whjgU;
                long f6rOkeW2 = iqrNW8.f6rOkeW();
                List list5 = list2;
                int i5 = size;
                long j4 = FLGa5.yzolvGg;
                if (FLGa5.ul9uLJUM(f6rOkeW2, j4)) {
                    list = list5;
                } else {
                    rg0Var.yzolvGg((byte) 1);
                    list = list5;
                    ((Parcel) rg0Var.AAWjF6fH).writeLong(lgwbz1j.f6rOkeW.f6rOkeW());
                }
                long j5 = zqRE0.ezDzCv6;
                byte Ads_b = 2;
                if (!zqRE0.f6rOkeW(j3, j5)) {
                    rg0Var.yzolvGg((byte) 2);
                    rg0Var.wZgCypW(j3);
                }
                ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                if (zSYDwg6 != null) {
                    rg0Var.yzolvGg((byte) 3);
                    ((Parcel) rg0Var.AAWjF6fH).writeInt(zSYDwg6.ADIKda);
                }
                guTeYB guteyb = lgwbz1j.ul9uLJUM;
                if (guteyb != null) {
                    int i6 = guteyb.f6rOkeW;
                    rg0Var.yzolvGg((byte) 4);
                    rg0Var.yzolvGg((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
                if (wBBd5wyS != null) {
                    int i7 = wBBd5wyS.f6rOkeW;
                    rg0Var.yzolvGg((byte) 5);
                    if (i7 != 0) {
                        if (i7 == 65535) {
                            Ads_b = 1;
                        } else if (i7 != 1) {
                            if (i7 == 2) {
                                Ads_b = 3;
                            }
                        }
                        rg0Var.yzolvGg(Ads_b);
                    }
                    Ads_b = 0;
                    rg0Var.yzolvGg(Ads_b);
                }
                String str2 = lgwbz1j.HFMOOd6dn;
                if (str2 != null) {
                    rg0Var.yzolvGg((byte) 6);
                    ((Parcel) rg0Var.AAWjF6fH).writeString(str2);
                }
                if (!zqRE0.f6rOkeW(j2, j5)) {
                    rg0Var.yzolvGg((byte) 7);
                    rg0Var.wZgCypW(j2);
                }
                eCyatNGFH ecyatngfh = lgwbz1j.ADIKda;
                if (ecyatngfh != null) {
                    float f = ecyatngfh.f6rOkeW;
                    c = '\Ads_b';
                    rg0Var.yzolvGg((byte) 8);
                    rg0Var.LyrUgTu(f);
                } else {
                    c = '\Ads_b';
                }
                ecOudK ecoudk = lgwbz1j.AAWjF6fH;
                if (ecoudk != null) {
                    rg0Var.yzolvGg((byte) 9);
                    rg0Var.LyrUgTu(ecoudk.f6rOkeW);
                    rg0Var.LyrUgTu(ecoudk.whjgU);
                }
                if (!FLGa5.ul9uLJUM(j, j4)) {
                    rg0Var.yzolvGg((byte) 10);
                    ((Parcel) rg0Var.AAWjF6fH).writeLong(j);
                }
                YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
                if (yTBtfvRE4 != null) {
                    rg0Var.yzolvGg((byte) 11);
                    ((Parcel) rg0Var.AAWjF6fH).writeInt(yTBtfvRE4.f6rOkeW);
                }
                PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
                if (pjpjxCns != null) {
                    rg0Var.yzolvGg((byte) 12);
                    ((Parcel) rg0Var.AAWjF6fH).writeLong(pjpjxCns.f6rOkeW);
                    long j6 = pjpjxCns.whjgU;
                    rg0Var.LyrUgTu(Float.intBitsToFloat((int) (j6 >> 32)));
                    rg0Var.LyrUgTu(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    rg0Var.LyrUgTu(pjpjxCns.ezDzCv6);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) rg0Var.AAWjF6fH).marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                size = i5;
                list2 = list;
            }
            str = spannableString;
        }
        return new hLW7qcz(ClipData.newPlainText("plain text", str));
    }

    public static final DataModel_j7erPF Nz1TwXGk(float f) {
        return new DataModel_j7erPF(f);
    }

    public static final void O6GpiiET(GLRender_iAknp iaknp, int... iArr) {
        iaknp.getClass();
        for (int i : iArr) {
            if (i >= 0) {
                GLES20.glDisableVertexAttribArray(i);
            }
        }
        GLES20.glBindBuffer(34962, 0);
        for (int i2 : iArr) {
            if (i2 >= 0) {
                GLRender_iAknp.whjgU(iaknp, i2, yd76zTXPk.f6rOkeW);
            }
        }
    }

    public static String QVd7WzeM(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i = 0; i < length; i++) {
            int i2 = (bArr[i] & 240) >>> 4;
            char[] cArr = ezDzCv6;
            sb.append(cArr[i2]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public static final void UgSSdblux(d5fsFvv1S d5fsfvv1s, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, TimelineKeyframeEngine.ezDzCv6, 0, 0, 4.0f);
    }

    public static boolean UhKhm3qDn(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        LP8aN lP8aN = guo9vfan.ETXmI.AAWjF6fH;
        if (!lP8aN.f6rOkeW || lP8aN.whjgU <= TimelineKeyframeEngine.ezDzCv6) {
            return false;
        }
        List<kwxop> list = guo9vfan.ADIKda;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (kwxop kwxopVar : list) {
            if (EffectDef_kpF3wsvz.efpUr(kwxopVar.ezDzCv6, "standard") || EffectDef_kpF3wsvz.efpUr(kwxopVar.ezDzCv6, "toon")) {
                return true;
            }
        }
        return false;
    }

    public static final int VqSO4Lt(GLRender_eiF65DCY eif65dcy, int i, int i2, int i3, int i4, int i5) {
        eif65dcy.getClass();
        int[] iArr = eif65dcy.whjgU;
        iArr.getClass();
        GLES20.glGenTextures(1, iArr, 0);
        int i6 = iArr[0];
        eif65dcy.f6rOkeW.getClass();
        GLES20.glBindTexture(i, i6);
        if (i2 != 0) {
            GLES20.glTexParameteri(i, 10241, i2);
        }
        if (i3 != 0) {
            GLES20.glTexParameteri(i, 10240, i3);
        }
        if (i4 != 0) {
            GLES20.glTexParameteri(i, 10242, i4);
        }
        if (i5 != 0) {
            GLES20.glTexParameteri(i, 10243, i5);
        }
        return i6;
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(15.41f, 16.59f));
        arrayList.add(new U8a9StTwD(10.83f, 12.0f));
        arrayList.add(new uonzo3H5s(4.58f, -4.59f));
        arrayList.add(new U8a9StTwD(14.0f, 6.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(1.41f, -1.41f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rj2oTU = whjgU2;
        return whjgU2;
    }

    public static Tx97RK8 efpUr(String str, utsFAYc utsfayc, ArrayList arrayList) {
        int i;
        char c;
        utsFAYc utsfayc2 = utsfayc;
        str.getClass();
        utsfayc2.getClass();
        LinkedHashMap linkedHashMap = U0IYZoP.whjgU;
        String whjgU2 = U0IYZoP.whjgU(str, arrayList);
        gUgBW1mY gugbw1my = U0IYZoP.f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            Tx97RK8 tx97RK8 = (Tx97RK8) linkedHashMap.remove(whjgU2);
            if (tx97RK8 != null && tx97RK8.f6rOkeW == utsfayc2) {
                linkedHashMap.put(whjgU2, tx97RK8);
                gugbw1my.A05T2PMh();
                return tx97RK8;
            }
            if (tx97RK8 != null) {
                U0IYZoP.ezDzCv6 -= tx97RK8.f6rOkeW();
            }
            gugbw1my.A05T2PMh();
            int whjgU3 = utsfayc2.whjgU();
            int f6rOkeW2 = utsfayc2.f6rOkeW();
            int[] iArr = utsfayc2.whjgU;
            float[] fArr = utsfayc2.f6rOkeW;
            Analytics_xm xmVar = new Analytics_xm(utsfayc2);
            int[] iArr2 = new int[arrayList.size() + 1];
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            double[] dArr = new double[whjgU3];
            int max = Math.max(16, whjgU3 * 4);
            char c2 = 0;
            WorkMgr_w0 w0Var = new WorkMgr_w0(c2, 3);
            w0Var.QVd7WzeM = new int[max];
            w0Var.ETXmI = new double[max];
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = i2 + 1;
                va9WMP va9wmp = (va9WMP) it.next();
                iArr2[i2] = arrayList2.size();
                float f = va9wmp.ul9uLJUM;
                Iterator it2 = it;
                float f2 = va9wmp.ezDzCv6;
                float f3 = va9wmp.whjgU;
                gUgBW1mY gugbw1my2 = gugbw1my;
                int[] iArr3 = iArr2;
                double d = f;
                int ezDzCv62 = (Math.abs(f3) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE) ? -1 : HnToppe.ezDzCv6(utsfayc2, f3, f2);
                if (ezDzCv62 < 0 || d <= 0.0d) {
                    i = whjgU3;
                    c = 0;
                } else {
                    for (int i4 = 0; i4 < whjgU3; i4++) {
                        dArr[i4] = Double.POSITIVE_INFINITY;
                    }
                    w0Var.AAWjF6fH = 0;
                    i = whjgU3;
                    double d2 = f3;
                    double d3 = f2;
                    int i5 = 0;
                    while (i5 < 3) {
                        int i6 = iArr[(ezDzCv62 * 3) + i5];
                        int i7 = i6 * 2;
                        double d4 = d3;
                        double d5 = fArr[i7] - d2;
                        double d6 = fArr[i7 + 1] - d4;
                        double sqrt = Math.sqrt((d6 * d6) + (d5 * d5));
                        if (sqrt < dArr[i6]) {
                            dArr[i6] = sqrt;
                            w0Var.wDcZsq(sqrt, i6);
                        }
                        i5++;
                        d3 = d4;
                    }
                    while (true) {
                        int Ads_i8 = w0Var.AAWjF6fH;
                        if (Ads_i8 <= 0) {
                            c = 0;
                            break;
                        }
                        int[] iArr4 = (int[]) w0Var.QVd7WzeM;
                        c = 0;
                        int UI_i9 = iArr4[0];
                        double[] dArr2 = (double[]) w0Var.ETXmI;
                        double d7 = dArr2[0];
                        int i10 = Ads_i8 - 1;
                        w0Var.AAWjF6fH = i10;
                        if (i10 != 0) {
                            iArr4[0] = iArr4[i10];
                            dArr2[0] = dArr2[i10];
                            int i11 = 0;
                            while (true) {
                                int i12 = i11 * 2;
                                int i13 = i12 + 1;
                                int i14 = i12 + 2;
                                if (i13 >= w0Var.AAWjF6fH || !w0Var.u7AVZt5(i13, i11)) {
                                    i13 = i11;
                                }
                                if (i14 >= w0Var.AAWjF6fH || !w0Var.u7AVZt5(i14, i13)) {
                                    i14 = i13;
                                }
                                if (i14 == i11) {
                                    break;
                                }
                                int[] iArr5 = (int[]) w0Var.QVd7WzeM;
                                int i15 = iArr5[i11];
                                iArr5[i11] = iArr5[i14];
                                iArr5[i14] = i15;
                                double[] dArr3 = (double[]) w0Var.ETXmI;
                                double d8 = dArr3[i11];
                                dArr3[i11] = dArr3[i14];
                                dArr3[i14] = d8;
                                i11 = i14;
                            }
                        }
                        if (d7 <= dArr[UI_i9]) {
                            if (d7 > d) {
                                break;
                            }
                            int[] iArr6 = (int[]) xmVar.AAWjF6fH;
                            int i16 = iArr6[UI_i9];
                            int i17 = iArr6[UI_i9 + 1];
                            while (i16 < i17) {
                                int i18 = ((int[]) xmVar.QVd7WzeM)[i16];
                                int i19 = i18 * 2;
                                int i20 = i17;
                                int DataModel_i21 = i16;
                                int i22 = UI_i9 * 2;
                                double Ads_d9 = fArr[i19] - fArr[i22];
                                double Graphics_d10 = fArr[i19 + 1] - fArr[i22 + 1];
                                double sqrt2 = Math.sqrt((Graphics_d10 * Graphics_d10) + (Ads_d9 * Ads_d9)) + d7;
                                if (sqrt2 < dArr[i18]) {
                                    dArr[i18] = sqrt2;
                                    w0Var.wDcZsq(sqrt2, i18);
                                }
                                i16 = DataModel_i21 + 1;
                                i17 = i20;
                            }
                        }
                    }
                    int i23 = c;
                    while (i23 < f6rOkeW2) {
                        int i24 = c;
                        double UI_d11 = 0.0d;
                        while (i24 < 3) {
                            UI_d11 += Math.min(dArr[iArr[(i23 * 3) + i24]], d);
                            i24++;
                            i23 = i23;
                        }
                        int i25 = i23;
                        double d12 = 1.0d - ((UI_d11 / 3.0d) / d);
                        if (d12 > 0.0d) {
                            double f6rOkeW3 = d12 < 1.0d ? lwH0w.f6rOkeW(d12, 2.0d, 3.0d, d12 * d12) : 1.0d;
                            if (f6rOkeW3 > 0.0d) {
                                arrayList2.add(Integer.valueOf(i25));
                                arrayList3.add(Double.valueOf(f6rOkeW3));
                            }
                        }
                        i23 = i25 + 1;
                    }
                }
                utsfayc2 = utsfayc;
                i2 = i3;
                it = it2;
                c2 = c;
                gugbw1my = gugbw1my2;
                iArr2 = iArr3;
                whjgU3 = i;
            }
            gUgBW1mY gugbw1my3 = gugbw1my;
            int[] iArr7 = iArr2;
            char c3 = c2;
            iArr7[arrayList.size()] = arrayList2.size();
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size = arrayList.size();
            int i26 = c3;
            while (i26 < size) {
                Object obj = arrayList.get(i26);
                i26++;
                arrayList4.add(((va9WMP) obj).f6rOkeW);
            }
            long[] wZgCypW2 = EffectDef_r20.wZgCypW(utsfayc);
            int size2 = arrayList2.size();
            int[] iArr8 = new int[size2];
            for (int i27 = c3; i27 < size2; i27++) {
                Object obj2 = arrayList2.get(i27);
                obj2.getClass();
                iArr8[i27] = ((Number) obj2).intValue();
            }
            int size3 = arrayList3.size();
            double[] dArr4 = new double[size3];
            for (int i28 = c3; i28 < size3; i28++) {
                Object obj3 = arrayList3.get(i28);
                obj3.getClass();
                dArr4[i28] = ((Number) obj3).doubleValue();
            }
            Tx97RK8 tx97RK82 = new Tx97RK8(utsfayc, arrayList4, wZgCypW2, iArr7, iArr8, dArr4);
            gugbw1my3.DeqBrqJkz();
            try {
                Tx97RK8 tx97RK83 = (Tx97RK8) linkedHashMap.remove(whjgU2);
                if (tx97RK83 != null) {
                    U0IYZoP.ezDzCv6 -= tx97RK83.f6rOkeW();
                }
                linkedHashMap.put(whjgU2, tx97RK82);
                U0IYZoP.ezDzCv6 += tx97RK82.f6rOkeW();
                U0IYZoP.f6rOkeW(8388608L);
                gugbw1my3.A05T2PMh();
                return tx97RK82;
            } catch (Throwable th) {
                gugbw1my3.A05T2PMh();
                throw th;
            }
        } catch (Throwable th2) {
            gugbw1my.A05T2PMh();
            throw th2;
        }
    }

    public static Object ezDzCv6(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r27v0, types: [PoseTrack_A9wpCYS] */
    public static final void f6rOkeW(Model3D_eCfmV ecfmv, Rm7UYhg rm7UYhg, float f, String str, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object x97Gr705l;
        VflyhM vflyhM;
        boolean Ads_z;
        ?? r14;
        rm7UYhg.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1801259358);
        int i2 = i | (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 32 : 16) | (a9wpCYS.ul9uLJUM(f) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(str) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(rm7UYhg, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(str, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
            List list = ecfmv.ul9uLJUM.ETXmI.UgSSdblux;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((KluSSK) it.next()).f6rOkeW);
            }
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 176.0f);
            int i3 = i2 & 896;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | (i3 == 256) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == ss1Var) {
                vflyhM = kYyJL6z;
                Ads_z = false;
                x97Gr705l = new PoseTrack_X97Gr705l(nxY6Wnl, f, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, nxY6Wnl5);
                a9wpCYS.IlzY9q(x97Gr705l);
            } else {
                vflyhM = kYyJL6z;
                x97Gr705l = NypfFTf;
                Ads_z = false;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(wZgCypW2, RHta768t.f6rOkeW, (PointerInputEventHandler) x97Gr705l);
            boolean ADIKda2 = a9wpCYS.ADIKda(arrayList) | a9wpCYS.ADIKda(ecfmv) | ((i2 & Token.DOT) == 32 ? true : Ads_z) | (i3 == 256 ? true : Ads_z) | ((i2 & 7168) != 2048 ? Ads_z : true) | a9wpCYS.HFMOOd6dn(vflyhM) | a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == ss1Var) {
                r14 = Ads_z;
                Graphics_szUOpf szuopf = new Graphics_szUOpf(arrayList, ecfmv, rm7UYhg, f, str, vflyhM, clntcv2m, 2);
                a9wpCYS.IlzY9q(szuopf);
                NypfFTf2 = szuopf;
            } else {
                r14 = Ads_z;
            }
            EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf2, a9wpCYS, r14);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoYYKj(ecfmv, rm7UYhg, f, str, dlg4i, dlg4i2, i);
        }
    }

    public static final H2ruV j8bBm6Bc(Model3D_eCfmV ecfmv, String str, Rm7UYhg rm7UYhg, float f) {
        H2ruV UgSSdblux2;
        ecfmv.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        str.getClass();
        rm7UYhg.getClass();
        float Wfzx5PyIL = ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "direction.x"));
        float Wfzx5PyIL2 = ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "direction.y"));
        float Wfzx5PyIL3 = ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "direction.Ads_z"));
        if (Math.abs(Wfzx5PyIL) > Float.MAX_VALUE || Math.abs(Wfzx5PyIL2) > Float.MAX_VALUE || Math.abs(Wfzx5PyIL3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f2 = (Wfzx5PyIL3 * Wfzx5PyIL3) + (Wfzx5PyIL2 * Wfzx5PyIL2) + (Wfzx5PyIL * Wfzx5PyIL);
        if (f2 <= 1.0E-12f) {
            for (KluSSK kluSSK : guo9vfan.ETXmI.UgSSdblux) {
                if (EffectDef_kpF3wsvz.efpUr(kluSSK.f6rOkeW, str)) {
                    UgSSdblux2 = kluSSK.whjgU.UgSSdblux();
                }
            }
            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
            return null;
        }
        float sqrt = (float) Math.sqrt(f2);
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f3 = 1.0f / sqrt;
        UgSSdblux2 = new H2ruV(Wfzx5PyIL * f3, Wfzx5PyIL2 * f3, Wfzx5PyIL3 * f3);
        return EffectDef_wMIEmhTEE.vw9q9qHLp(rm7UYhg.ul9uLJUM(guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO, f), UgSSdblux2).UgSSdblux();
    }

    public static final int kYyJL6z(List list, int i) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            dHZPTyi dhzptyi = (dHZPTyi) list.get(i3);
            char c = dhzptyi.ul9uLJUM > i ? (char) 1 : dhzptyi.l844Z <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final float l844Z(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final H2ruV lfEweIeJ(Model3D_eCfmV ecfmv, H2ruV h2ruV, Rm7UYhg rm7UYhg, float f) {
        rm7UYhg.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        float[] ul9uLJUM2 = rm7UYhg.ul9uLJUM(guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO, f);
        float f2 = ul9uLJUM2[0];
        float f3 = h2ruV.f6rOkeW;
        float f4 = ul9uLJUM2[1];
        float f5 = h2ruV.whjgU;
        float f6 = (f4 * f5) + (f2 * f3);
        float UI_f7 = ul9uLJUM2[2];
        float f8 = h2ruV.ezDzCv6;
        float Ads_f9 = (UI_f7 * f8) + f6;
        float f10 = (ul9uLJUM2[6] * f8) + (ul9uLJUM2[5] * f5) + (ul9uLJUM2[4] * f3);
        float f11 = (ul9uLJUM2[10] * f8) + (ul9uLJUM2[9] * f5) + (ul9uLJUM2[8] * f3);
        if (Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float sqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10) + (Ads_f9 * Ads_f9));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f12 = 1.0f / sqrt;
        return new H2ruV(Ads_f9 * f12, f10 * f12, f11 * f12);
    }

    public static final void nccOKIk2y(ArrayList arrayList, long j, dLG4I dlg4i) {
        int size = arrayList.size();
        for (int LjzdkTaiR = LjzdkTaiR(arrayList, daAp3zg.UgSSdblux(j)); LjzdkTaiR < size; LjzdkTaiR++) {
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(LjzdkTaiR);
            if (dhzptyi.whjgU >= daAp3zg.l844Z(j)) {
                return;
            }
            if (dhzptyi.whjgU != dhzptyi.ezDzCv6) {
                dlg4i.invoke(dhzptyi);
            }
        }
    }

    public static DataModel_yluye nxY6Wnl(float f, float f2, float[] fArr) {
        double[] vnhhF08tq;
        double[] vnhhF08tq2;
        fArr.getClass();
        double[] JDp16 = JDp16(fArr);
        if (JDp16 == null || (vnhhF08tq = vnhhF08tq(JDp16, f, f2, -1.0d)) == null || (vnhhF08tq2 = vnhhF08tq(JDp16, f, f2, 1.0d)) == null) {
            return null;
        }
        double[] dArr = {vnhhF08tq2[0] - vnhhF08tq[0], vnhhF08tq2[1] - vnhhF08tq[1], vnhhF08tq2[2] - vnhhF08tq[2]};
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = (d2 * d2) + (d * d);
        double d4 = dArr[2];
        double sqrt = Math.sqrt((d4 * d4) + d3);
        if (sqrt <= 0.0d || Math.abs(sqrt) > Double.MAX_VALUE) {
            return null;
        }
        return new DataModel_yluye(new H2ruV((float) vnhhF08tq[0], (float) vnhhF08tq[1], (float) vnhhF08tq[2]), new H2ruV((float) (dArr[0] / sqrt), (float) (dArr[1] / sqrt), (float) (dArr[2] / sqrt)));
    }

    public static final void pCMOplmOO(d5fsFvv1S d5fsfvv1s, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, 2.0f, 1, 1, 4.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.ArrayList] */
    public static Map qLct9R1Ik(Gs0LuPN gs0LuPN) {
        Set set;
        List list;
        B8naNB b8naNB;
        Gs0LuPN gs0LuPN2 = gs0LuPN;
        if (gs0LuPN2 == null) {
            return LQieKsISC.ADIKda;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator AAWjF6fH2 = gs0LuPN2.AAWjF6fH();
        while (AAWjF6fH2.hasNext()) {
            String str = (String) AAWjF6fH2.next();
            Gs0LuPN wZgCypW2 = gs0LuPN2.wZgCypW(str);
            if (wZgCypW2 != null) {
                owCtUf LyrUgTu2 = wZgCypW2.LyrUgTu("pts");
                if (LyrUgTu2 == null) {
                    LyrUgTu2 = new owCtUf();
                }
                int yzolvGg2 = wZgCypW2.yzolvGg(6, "fields");
                int i = yzolvGg2 >= 6 ? yzolvGg2 : 6;
                int size = LyrUgTu2.f6rOkeW.size() / i;
                ArrayList arrayList = new ArrayList(size);
                int i2 = 0;
                while (i2 < size) {
                    int i3 = i2 * i;
                    int i4 = i2;
                    float pCMOplmOO2 = (float) LyrUgTu2.pCMOplmOO(0.0d, i3);
                    float pCMOplmOO3 = (float) LyrUgTu2.pCMOplmOO(0.0d, i3 + 1);
                    String str2 = str;
                    int i5 = size;
                    float pCMOplmOO4 = (float) LyrUgTu2.pCMOplmOO(0.0d, i3 + 2);
                    long QVd7WzeM2 = LyrUgTu2.QVd7WzeM(i3 + 3);
                    long QVd7WzeM3 = LyrUgTu2.QVd7WzeM(i3 + 4);
                    float pCMOplmOO5 = (float) LyrUgTu2.pCMOplmOO(0.0d, i3 + 5);
                    int i6 = -1;
                    if (i >= 7) {
                        i6 = LyrUgTu2.ADIKda(i3 + 6, -1);
                    }
                    arrayList.add(new IT7vTij4(pCMOplmOO2, pCMOplmOO3, pCMOplmOO4, QVd7WzeM2, QVd7WzeM3, pCMOplmOO5, i6));
                    i2 = i4 + 1;
                    str = str2;
                    size = i5;
                }
                String str3 = str;
                owCtUf LyrUgTu3 = wZgCypW2.LyrUgTu("excluded");
                if (LyrUgTu3 != null) {
                    int i7 = 0;
                    yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu3.f6rOkeW.size());
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                    Iterator it = rinpGNjq6.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.QVd7WzeM) {
                            break;
                        }
                        arrayList2.add(Integer.valueOf(LyrUgTu3.ADIKda(vga4y9fVar.nextInt(), i7)));
                        i7 = 0;
                    }
                    set = BVWVeKmIb.veVFw0SX(arrayList2);
                } else {
                    set = null;
                }
                owCtUf LyrUgTu4 = wZgCypW2.LyrUgTu("created");
                if (LyrUgTu4 != null) {
                    yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu4.f6rOkeW.size());
                    list = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                    Iterator it2 = rinpGNjq62.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                        if (!vga4y9fVar2.QVd7WzeM) {
                            break;
                        }
                        list.add(LyrUgTu4.ETXmI(vga4y9fVar2.nextInt(), ""));
                    }
                } else {
                    list = 0;
                }
                String rj2oTU2 = wZgCypW2.f6rOkeW.containsKey("camera") ? wZgCypW2.rj2oTU("camera", "") : null;
                float ETXmI2 = (float) wZgCypW2.ETXmI("error", 0.0d);
                float ETXmI3 = (float) wZgCypW2.ETXmI("fov", 40.0d);
                boolean QVd7WzeM4 = wZgCypW2.QVd7WzeM("tripod", false);
                long VqSO4Lt2 = wZgCypW2.VqSO4Lt(0L, "ref");
                long VqSO4Lt3 = wZgCypW2.VqSO4Lt(0L, "from");
                long VqSO4Lt4 = wZgCypW2.VqSO4Lt(0L, "to");
                if (set == null) {
                    set = u3kuG.ADIKda;
                }
                if (list == 0) {
                    list = iSrlW8ZYG.ADIKda;
                }
                boolean QVd7WzeM5 = wZgCypW2.QVd7WzeM("ground", false);
                Gs0LuPN wZgCypW3 = wZgCypW2.wZgCypW("baked");
                if (wZgCypW3 != null) {
                    owCtUf LyrUgTu5 = wZgCypW3.LyrUgTu("src");
                    if (LyrUgTu5 == null) {
                        LyrUgTu5 = new owCtUf();
                    }
                    long VqSO4Lt5 = wZgCypW3.VqSO4Lt(0L, "in");
                    long VqSO4Lt6 = wZgCypW3.VqSO4Lt(0L, "out");
                    int yzolvGg3 = wZgCypW3.yzolvGg(30, "fps");
                    yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu5.f6rOkeW.size());
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(rinpGNjq63, 10));
                    Iterator it3 = rinpGNjq63.iterator();
                    long j = 0;
                    while (true) {
                        vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                        if (!vga4y9fVar3.QVd7WzeM) {
                            break;
                        }
                        j = LyrUgTu5.QVd7WzeM(vga4y9fVar3.nextInt()) + j;
                        arrayList3.add(Long.valueOf(j));
                    }
                    b8naNB = new B8naNB(VqSO4Lt5, VqSO4Lt6, yzolvGg3, arrayList3);
                } else {
                    b8naNB = null;
                }
                linkedHashMap.put(str3, new U1246QOy6(str3, rj2oTU2, arrayList, ETXmI2, ETXmI3, QVd7WzeM4, VqSO4Lt2, VqSO4Lt3, VqSO4Lt4, set, list, QVd7WzeM5, b8naNB));
            }
            gs0LuPN2 = gs0LuPN;
        }
        return linkedHashMap;
    }

    public static final long rDKpR1(Model3D_eCfmV ecfmv, String str) {
        return Timeline_an1.ul9uLJUM(EffectDef_p54LN8d.j8bBm6Bc(ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "color.r")), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "color.g")), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX(str, "color.Ads_b")), TimelineKeyframeEngine.ezDzCv6, 1.0f), TimelineKeyframeEngine.ezDzCv6, 24);
    }

    public static Gs0LuPN rGxYDgGQl(Map map) {
        Iterator it;
        map.getClass();
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            U1246QOy6 u1246QOy6 = (U1246QOy6) entry.getValue();
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            Object obj = u1246QOy6.whjgU;
            List list = u1246QOy6.QVd7WzeM;
            Set set = u1246QOy6.AAWjF6fH;
            if (obj != null) {
                gs0LuPN2.v1apS(obj, "camera");
            }
            gs0LuPN2.LjzdkTaiR("error", DeqBrqJkz(u1246QOy6.ul9uLJUM));
            gs0LuPN2.LjzdkTaiR("fov", DeqBrqJkz(u1246QOy6.l844Z));
            Boolean valueOf = Boolean.valueOf(u1246QOy6.UgSSdblux);
            LinkedHashMap linkedHashMap = gs0LuPN2.f6rOkeW;
            linkedHashMap.put("tripod", valueOf);
            linkedHashMap.put("ref", Long.valueOf(u1246QOy6.HFMOOd6dn));
            linkedHashMap.put("from", Long.valueOf(u1246QOy6.pCMOplmOO));
            linkedHashMap.put("to", Long.valueOf(u1246QOy6.ADIKda));
            if (u1246QOy6.ETXmI) {
                linkedHashMap.put("ground", Boolean.TRUE);
            }
            B8naNB b8naNB = u1246QOy6.yzolvGg;
            if (b8naNB != null) {
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                Long valueOf2 = Long.valueOf(b8naNB.f6rOkeW);
                LinkedHashMap linkedHashMap2 = gs0LuPN3.f6rOkeW;
                linkedHashMap2.put("in", valueOf2);
                linkedHashMap2.put("out", Long.valueOf(b8naNB.whjgU));
                linkedHashMap2.put("fps", Integer.valueOf(b8naNB.ezDzCv6));
                owCtUf owctuf = new owCtUf();
                ArrayList arrayList = b8naNB.ul9uLJUM;
                int size = arrayList.size();
                long j = 0;
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    long longValue = ((Number) obj2).longValue();
                    owctuf.f6rOkeW.add(Long.valueOf(longValue - j));
                    it2 = it2;
                    j = longValue;
                }
                it = it2;
                gs0LuPN3.v1apS(owctuf, "src");
                gs0LuPN2.v1apS(gs0LuPN3, "baked");
            } else {
                it = it2;
            }
            if (!set.isEmpty()) {
                owCtUf owctuf2 = new owCtUf();
                Iterator it3 = BVWVeKmIb.kpJ6UDC(set).iterator();
                while (it3.hasNext()) {
                    owctuf2.f6rOkeW.add(Integer.valueOf(((Number) it3.next()).intValue()));
                }
                gs0LuPN2.v1apS(owctuf2, "excluded");
            }
            if (!list.isEmpty()) {
                owCtUf owctuf3 = new owCtUf();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    owctuf3.LyrUgTu((String) it4.next());
                }
                gs0LuPN2.v1apS(owctuf3, "created");
            }
            linkedHashMap.put("fields", 7);
            owCtUf owctuf4 = new owCtUf();
            for (IT7vTij4 iT7vTij4 : u1246QOy6.ezDzCv6) {
                owctuf4.yzolvGg(DeqBrqJkz(iT7vTij4.f6rOkeW));
                owctuf4.yzolvGg(DeqBrqJkz(iT7vTij4.whjgU));
                owctuf4.yzolvGg(DeqBrqJkz(iT7vTij4.ezDzCv6));
                Long valueOf3 = Long.valueOf(iT7vTij4.ul9uLJUM);
                ArrayList arrayList2 = owctuf4.f6rOkeW;
                arrayList2.add(valueOf3);
                arrayList2.add(Long.valueOf(iT7vTij4.l844Z));
                owctuf4.yzolvGg(DeqBrqJkz(iT7vTij4.UgSSdblux));
                arrayList2.add(Integer.valueOf(iT7vTij4.HFMOOd6dn));
            }
            gs0LuPN2.v1apS(owctuf4, "pts");
            gs0LuPN.v1apS(gs0LuPN2, str);
            it2 = it;
        }
        return gs0LuPN;
    }

    public static final void rj2oTU(GH189hEdB gH189hEdB, long j, long j2, boolean Ads_z, boolean z2) {
        GH189hEdB gH189hEdB2;
        float JYycKj = gH189hEdB.JYycKj(8.0f);
        if (Ads_z) {
            GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(j2, 0.7f), JYycKj, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
            gH189hEdB2 = gH189hEdB;
        } else {
            gH189hEdB2 = gH189hEdB;
            GH189hEdB.nRQYckxJL(gH189hEdB2, j2, JYycKj, j, TimelineKeyframeEngine.ezDzCv6, null, 120);
        }
        if (z2) {
            GH189hEdB.nRQYckxJL(gH189hEdB2, XcKdE5p6S.IexGxNR, JYycKj + gH189hEdB2.JYycKj(3.0f), j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
        }
    }

    public static final int u7AVZt5(ArrayList arrayList, float f) {
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return 0;
        }
        if (f >= ((dHZPTyi) BVWVeKmIb.Kw4VCW3(arrayList)).HFMOOd6dn) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i2);
            char c = dhzptyi.UgSSdblux > f ? (char) 1 : dhzptyi.HFMOOd6dn <= f ? (char) 65535 : (char) 0;
            if (c < 0) {
                i = i2 + 1;
            } else {
                if (c <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static byte[] udFZ2CUi(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            Analytics_hLre3N.wZgCypW("Hex string has odd number Ads_of characters");
            return null;
        }
        byte[] bArr = new byte[length / 2];
        int i = 0;
        while (i < length) {
            int i2 = i + 2;
            bArr[i / 2] = (byte) Integer.parseInt(str.substring(i, i2), 16);
            i = i2;
        }
        return bArr;
    }

    public static final void ul9uLJUM(oL8HshFc ol8hshfc, float f, float f2, float f3) {
        ol8hshfc.AAWjF6fH(f - f3, f2);
        ol8hshfc.whjgU(f3, f3, true, true, f3 * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.whjgU(f3, f3, true, true, (-f3) * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ezDzCv6();
    }

    public static final int v1apS(int i, prLbgvk prlbgvk, Object obj) {
        int l844Z2;
        return (obj == null || prlbgvk.f6rOkeW() == 0 || (i < prlbgvk.f6rOkeW() && obj.equals(prlbgvk.ezDzCv6(i))) || (l844Z2 = prlbgvk.l844Z(obj)) == -1) ? i : l844Z2;
    }

    public static final double[] vnhhF08tq(double[] dArr, float f, float f2, double d) {
        double[] dArr2 = new double[4];
        for (int i = 0; i < 4; i++) {
            dArr2[i] = (dArr[i + 8] * d) + (dArr[i + 4] * f2) + (dArr[i] * f) + dArr[i + 12];
        }
        if (Math.abs(dArr2[3]) < 1.0E-15d) {
            return null;
        }
        double d2 = dArr2[0];
        double d3 = dArr2[3];
        return new double[]{d2 / d3, dArr2[1] / d3, dArr2[2] / d3};
    }

    public static final void w1oFEcp8(GLRender_eiF65DCY eif65dcy, int i, byte[] bArr) {
        eif65dcy.getClass();
        ByteBuffer w1oFEcp8 = EffectDef_vg0.w1oFEcp8(bArr.length);
        EffectDef_vg0.LjzdkTaiR(w1oFEcp8, bArr, bArr.length);
        eif65dcy.f6rOkeW.getClass();
        GLES20.glBindTexture(3553, i);
        eif65dcy.ul9uLJUM(6408, 256, 1, 6408, 5121, w1oFEcp8);
    }

    public static final Rect wG8XtF(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int nextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    metricAffectingSpanArr.getClass();
                    int i4 = 0;
                    while (true) {
                        if (!(i4 < metricAffectingSpanArr.length)) {
                            break;
                        }
                        int i5 = i4 + 1;
                        try {
                            MetricAffectingSpan metricAffectingSpan = metricAffectingSpanArr[i4];
                            if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                                metricAffectingSpan.updateMeasureState(textPaint2);
                            }
                            i4 = i5;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            MLInfer_w0AmcI.rGxYDgGQl(e.getMessage());
                            return null;
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        textPaint2.getTextBounds(charSequence, i3, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            textPaint.getTextBounds(charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    public static final void whjgU(Model3D_eCfmV ecfmv, Rm7UYhg rm7UYhg, float f, String str, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        rm7UYhg.getClass();
        str.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(-1101444280);
        int i2 = i | (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 32 : 16) | (a9wpCYS.ul9uLJUM(f) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(str) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            boolean ADIKda2 = ((i2 & Token.DOT) == 32) | a9wpCYS.ADIKda(ecfmv) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | a9wpCYS.HFMOOd6dn(kYyJL6z) | a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                Object hMp9Rvc0A = new Graphics_HMp9Rvc0A(ecfmv, rm7UYhg, f, str, kYyJL6z, clntcv2m);
                a9wpCYS.IlzY9q(hMp9Rvc0A);
                NypfFTf = hMp9Rvc0A;
            }
            xxxbs82 = xxxbs8;
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf, a9wpCYS, 6);
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_ty8u8Er0(ecfmv, rm7UYhg, f, str, xxxbs82, i);
        }
    }

    public static final long yzolvGg(Graphics_x1Yof7A x1yof7a) {
        Activity activity;
        int round;
        long j;
        Context context = x1yof7a.getContext();
        Context context2 = context;
        while (true) {
            if (!(context2 instanceof Activity)) {
                if (!(context2 instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            } else {
                activity = (Activity) context2;
                break;
            }
        }
        if (activity != null) {
            int i = Build.VERSION.SDK_INT;
            Rect ul9uLJUM2 = (i >= 30 ? h2Qy7X9.ADIKda : i >= 29 ? Graphics_k91.AAWjF6fH : i >= 28 ? UI_KM7m9.AAWjF6fH : Timeline_t78RT.AAWjF6fH).ul9uLJUM(activity);
            int width = ul9uLJUM2.width();
            round = ul9uLJUM2.height();
            j = width;
        } else {
            Configuration configuration = context.getResources().getConfiguration();
            float f = context.getResources().getDisplayMetrics().density;
            int round2 = Math.round(configuration.screenWidthDp * f);
            round = Math.round(configuration.screenHeightDp * f);
            j = round2;
        }
        return (round & 4294967295L) | (j << 32);
    }

    public abstract Object jFnKp(Intent intent, int i);

    public UI_ld9AgrP2i wDcZsq(Context context, Object obj) {
        return null;
    }

    public abstract Intent wZgCypW(Context context, Object obj);
}
