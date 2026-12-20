package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public class Graphics_gYOzq72AO implements e7PLrfMc0, TLzcRwqY, Lavgh, INDktqpx, TTD2x, eDfWaj, RqQtPn, qq, cj, RWbbh8Tkq {
    public static Graphics_gYOzq72AO AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ Graphics_gYOzq72AO QVd7WzeM = new Graphics_gYOzq72AO(26);
    public static final /* synthetic */ Graphics_gYOzq72AO ETXmI = new Graphics_gYOzq72AO(27);

    public /* synthetic */ Graphics_gYOzq72AO(int i) {
        this.ADIKda = i;
    }

    public static final boolean JDp16(Context context, cm cmVar, PoFOmwxb poFOmwxb, yJuho yjuho, da0 da0Var, String str) {
        int i = 0;
        if (cmVar == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("No intent data for launcher overlay.");
            return false;
        }
        PoseTrack_tc.f6rOkeW(context);
        Intent intent = cmVar.K9OlLG;
        if (intent != null) {
            return YjE2wtb2(context, intent, poFOmwxb, yjuho, cmVar.qLct9R1Ik, da0Var, str, cmVar.rj2oTU);
        }
        Intent intent2 = new Intent();
        String str2 = cmVar.AAWjF6fH;
        if (TextUtils.isEmpty(str2)) {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn("Open GMSG did not contain a URL.");
            return false;
        }
        String str3 = cmVar.QVd7WzeM;
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str2));
        } else {
            intent2.setDataAndType(Uri.parse(str2), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        String str4 = cmVar.ETXmI;
        if (!TextUtils.isEmpty(str4)) {
            intent2.setPackage(str4);
        }
        String str5 = cmVar.yzolvGg;
        if (!TextUtils.isEmpty(str5)) {
            String[] split = str5.split("/", 2);
            if (split.length < 2) {
                int i4 = s90.whjgU;
                s90.HFMOOd6dn("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(split[0], split[1]);
        }
        String str6 = cmVar.LyrUgTu;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                int i5 = s90.whjgU;
                s90.HFMOOd6dn("Could not parse intent flags.");
            }
            intent2.addFlags(i);
        }
        qc qcVar = PoseTrack_tc.ROry8QFPC;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xfPz6xtJ)).booleanValue()) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_d22.BeCsUfuE(context, intent2);
            }
        }
        return YjE2wtb2(context, intent2, poFOmwxb, yjuho, cmVar.qLct9R1Ik, da0Var, str, cmVar.rj2oTU);
    }

    public static Typeface O6GpiiET(String str, ZSYDwg6 zSYDwg6, int i) {
        if (i == 0 && EffectDef_kpF3wsvz.efpUr(zSYDwg6, ZSYDwg6.yzolvGg) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int rj2oTU = EffectDef_q6Jrxn.rj2oTU(zSYDwg6, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(rj2oTU) : Typeface.create(str, rj2oTU);
    }

    public static final boolean YjE2wtb2(Context context, Intent intent, PoFOmwxb poFOmwxb, yJuho yjuho, boolean Ads_z, da0 da0Var, String str, Bundle bundle) {
        int i;
        if (Ads_z) {
            try {
                i = h32.YjE2wtb2.ezDzCv6.Nz1TwXGk(context, intent.getData(), bundle);
                if (poFOmwxb != null) {
                    poFOmwxb.QVd7WzeM();
                }
            } catch (ActivityNotFoundException e) {
                String message = e.getMessage();
                int i2 = s90.whjgU;
                s90.HFMOOd6dn(message);
                i = 6;
            }
            if (yjuho != null) {
                yjuho.kYyJL6z(i);
            }
            return i == 5;
        }
        try {
            String uri = intent.toURI();
            StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 21);
            sb.append("Launching an intent: ");
            sb.append(uri);
            s90.f6rOkeW(sb.toString());
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v2bbm)).booleanValue()) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_d22.v1apS(context, intent, da0Var, str);
            } else {
                UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                UI_d22.rj2oTU(context, intent);
            }
            if (poFOmwxb != null) {
                poFOmwxb.QVd7WzeM();
            }
            if (yjuho != null) {
                yjuho.rinpGNjq6(true);
            }
            return true;
        } catch (ActivityNotFoundException e2) {
            String message2 = e2.getMessage();
            int i3 = s90.whjgU;
            s90.HFMOOd6dn(message2);
            if (yjuho != null) {
                yjuho.rinpGNjq6(false);
            }
            return false;
        }
    }

    public static w2 efpUr(final long j) {
        return w2.UgSSdblux(new q2() { // from class: y1
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                try {
                    ((s2) obj).f6rOkeW.ul9uLJUM(w2.whjgU(j));
                    return Optional.empty();
                } catch (l2 unused) {
                    return Optional.Ads_of(m1.AAWjF6fH);
                }
            }
        });
    }

    public static yNf4kkN kYyJL6z(yNf4kkN ynf4kkn) {
        return yNf4kkN.f6rOkeW(ynf4kkn.whjgU(), null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, iSrlW8ZYG.ADIKda, null, null, null, null, null, null, null, 2039779);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0493 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:122:0x03be, B:124:0x03da, B:126:0x03de, B:127:0x03ef, B:129:0x0412, B:131:0x0420, B:138:0x0432, B:140:0x043a, B:143:0x0449, B:153:0x0493, B:154:0x049a, B:156:0x04ce, B:160:0x0529, B:162:0x04d5, B:164:0x04d9, B:166:0x04ea, B:168:0x04f1, B:170:0x04f5, B:174:0x0503, B:176:0x0507, B:177:0x050d, B:180:0x0478, B:181:0x045f, B:189:0x0548, B:190:0x054d), top: B:121:0x03be }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04ce A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:122:0x03be, B:124:0x03da, B:126:0x03de, B:127:0x03ef, B:129:0x0412, B:131:0x0420, B:138:0x0432, B:140:0x043a, B:143:0x0449, B:153:0x0493, B:154:0x049a, B:156:0x04ce, B:160:0x0529, B:162:0x04d5, B:164:0x04d9, B:166:0x04ea, B:168:0x04f1, B:170:0x04f5, B:174:0x0503, B:176:0x0507, B:177:0x050d, B:180:0x0478, B:181:0x045f, B:189:0x0548, B:190:0x054d), top: B:121:0x03be }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0478 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:122:0x03be, B:124:0x03da, B:126:0x03de, B:127:0x03ef, B:129:0x0412, B:131:0x0420, B:138:0x0432, B:140:0x043a, B:143:0x0449, B:153:0x0493, B:154:0x049a, B:156:0x04ce, B:160:0x0529, B:162:0x04d5, B:164:0x04d9, B:166:0x04ea, B:168:0x04f1, B:170:0x04f5, B:174:0x0503, B:176:0x0507, B:177:0x050d, B:180:0x0478, B:181:0x045f, B:189:0x0548, B:190:0x054d), top: B:121:0x03be }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x045f A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:122:0x03be, B:124:0x03da, B:126:0x03de, B:127:0x03ef, B:129:0x0412, B:131:0x0420, B:138:0x0432, B:140:0x043a, B:143:0x0449, B:153:0x0493, B:154:0x049a, B:156:0x04ce, B:160:0x0529, B:162:0x04d5, B:164:0x04d9, B:166:0x04ea, B:168:0x04f1, B:170:0x04f5, B:174:0x0503, B:176:0x0507, B:177:0x050d, B:180:0x0478, B:181:0x045f, B:189:0x0548, B:190:0x054d), top: B:121:0x03be }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v11 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Graphics_IEu2ot qLct9R1Ik(yNf4kkN ynf4kkn, VflyhM vflyhM, QM13DLl5f qM13DLl5f, float f, boolean Ads_z, U3IbN2i u3IbN2i) {
        float f2;
        Graphics_IEu2ot iEu2ot;
        String str;
        float[] fArr;
        float f3;
        float f4;
        aqA7R aqa7r;
        Bitmap bitmap;
        ?? r33;
        Canvas canvas;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list;
        nqDRk efpUr;
        char c;
        long j;
        int size;
        int i;
        int i2;
        float f5;
        Map map;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        boolean Ads_z4;
        ArrayList arrayList3;
        QM13DLl5f qM13DLl5f2;
        String valueOf;
        long j2;
        final Canvas canvas2;
        Canvas canvas3;
        Jga6Kqg4 jga6Kqg4;
        Paint paint;
        G47j96X f6rOkeW;
        float f6;
        float UI_f7;
        long j3 = qM13DLl5f.ezDzCv6;
        DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
        String str2 = ynf4kkn.f6rOkeW;
        long j4 = ynf4kkn.ul9uLJUM;
        long j5 = ynf4kkn.ezDzCv6;
        kYvkGUN kyvkgun = new kYvkGUN(str2);
        int[] iArr = (int[]) kyvkgun.ETXmI;
        float RB9Whqf = dCw78.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(1));
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 0.05f, 8.0f);
        boolean whjgU = toCbuPNa.whjgU(ynf4kkn);
        List list2 = XVlhE5l1x.f6rOkeW;
        float f8 = ynf4kkn.whjgU;
        float ceil = ((float) Math.ceil((EffectDef_lr.NypfFTf(ynf4kkn, RB9Whqf) + (whjgU ? EffectDef_p54LN8d.j8bBm6Bc((f8 * RB9Whqf) * 0.5f, 1.0f, 512.0f) : EffectDef_p54LN8d.j8bBm6Bc((f8 * RB9Whqf) * 0.25f, 1.0f, 256.0f))) * j8bBm6Bc)) / j8bBm6Bc;
        yLL1s vm8bbaTX = FrFCZD.vm8bbaTX(str2);
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(vm8bbaTX, 10));
        Iterator it = vm8bbaTX.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            f2 = j8bBm6Bc;
            iEu2ot = null;
            r33 = 0;
            r33 = 0;
            iEu2ot = null;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            if (kyvkgun.ul9uLJUM(nextInt)) {
                try {
                    f6rOkeW = wycap.f6rOkeW(qM13DLl5f, nextInt, iArr[nextInt]);
                } catch (Exception unused) {
                }
                float f6rOkeW2 = f6rOkeW == null ? XVlhE5l1x.f6rOkeW(qM13DLl5f, qM13DLl5f.whjgU.ul9uLJUM(nextInt)) : TimelineKeyframeEngine.ezDzCv6;
                float Ads_f9 = f6rOkeW == null ? f6rOkeW.f6rOkeW : TimelineKeyframeEngine.ezDzCv6;
                float f10 = f6rOkeW == null ? f6rOkeW.whjgU : TimelineKeyframeEngine.ezDzCv6;
                if (f6rOkeW == null) {
                    f6 = RB9Whqf;
                    UI_f7 = f6rOkeW.ezDzCv6 - f6rOkeW.f6rOkeW;
                } else {
                    f6 = RB9Whqf;
                    UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                }
                arrayList4.add(new Jga6Kqg4(Ads_f9, f10, UI_f7, f6rOkeW == null ? f6rOkeW.ul9uLJUM - f6rOkeW.whjgU : TimelineKeyframeEngine.ezDzCv6, f6rOkeW == null && !EffectDef_ahYTF0COw.nxY6Wnl(str2.charAt(nextInt)) && f6rOkeW.ezDzCv6 - f6rOkeW.f6rOkeW >= 0.1f, ceil, ceil, ceil, ceil, f6rOkeW2));
                j8bBm6Bc = f2;
                RB9Whqf = f6;
            }
            f6rOkeW = null;
            if (f6rOkeW == null) {
            }
            if (f6rOkeW == null) {
            }
            if (f6rOkeW == null) {
            }
            if (f6rOkeW == null) {
            }
            arrayList4.add(new Jga6Kqg4(Ads_f9, f10, UI_f7, f6rOkeW == null ? f6rOkeW.ul9uLJUM - f6rOkeW.whjgU : TimelineKeyframeEngine.ezDzCv6, f6rOkeW == null && !EffectDef_ahYTF0COw.nxY6Wnl(str2.charAt(nextInt)) && f6rOkeW.ezDzCv6 - f6rOkeW.f6rOkeW >= 0.1f, ceil, ceil, ceil, ceil, f6rOkeW2));
            j8bBm6Bc = f2;
            RB9Whqf = f6;
        }
        float f11 = RB9Whqf;
        if (u3IbN2i != null) {
            nAWvZYE nawvzye = W76vKx.f6rOkeW;
            str = u3IbN2i == U3IbN2i.FULL_UNICODE ? BVWVeKmIb.RB9Whqf(new nAWvZYE('!', '~'), "", null, null, null, 62) : "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            for (int i5 = 0; i5 < str2.length(); i5++) {
                char charAt = str2.charAt(i5);
                nAWvZYE nawvzye2 = W76vKx.f6rOkeW;
                char c2 = nawvzye2.ADIKda;
                if (charAt > nawvzye2.AAWjF6fH || c2 > charAt) {
                    nAWvZYE nawvzye3 = W76vKx.whjgU;
                    char c3 = nawvzye3.ADIKda;
                    if (charAt > nawvzye3.AAWjF6fH || c3 > charAt) {
                    }
                }
                str = v9PYFr2V.ETXmI(str, BVWVeKmIb.RB9Whqf(nawvzye2, "", null, null, null, 62), BVWVeKmIb.RB9Whqf(W76vKx.whjgU, "", null, null, null, 62));
            }
        } else {
            str = "";
        }
        String str3 = str;
        k9aSAXlAz jdqpC = Graphics_yhKfRoIU.jdqpC(ynf4kkn, Timeline_an1.ezDzCv6(j5), true);
        ArrayList arrayList5 = new ArrayList(str3.length());
        for (int i6 = 0; i6 < str3.length(); i6++) {
            arrayList5.add(VflyhM.f6rOkeW(vflyhM, String.valueOf(str3.charAt(i6)), jdqpC, 0L, 1020));
        }
        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
        int size2 = arrayList5.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList5.get(i7);
            i7++;
            QM13DLl5f qM13DLl5f3 = (QM13DLl5f) obj;
            G47j96X whjgU2 = qM13DLl5f3.whjgU(0);
            float f12 = whjgU2.f6rOkeW;
            ArrayList arrayList7 = arrayList5;
            float f13 = whjgU2.whjgU;
            arrayList6.add(new Jga6Kqg4(f12, f13, whjgU2.ezDzCv6 - f12, whjgU2.ul9uLJUM - f13, true, ceil, ceil, ceil, ceil, XVlhE5l1x.f6rOkeW(qM13DLl5f3, 0)));
            arrayList5 = arrayList7;
        }
        ArrayList arrayList8 = arrayList5;
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList6, arrayList4);
        ArrayList UwABhz2 = Ads_z ? BVWVeKmIb.UwABhz(UwABhz, UwABhz) : UwABhz;
        ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(UwABhz2, 10));
        int size3 = UwABhz2.size();
        int Ads_i8 = 0;
        while (Ads_i8 < size3) {
            Object obj2 = UwABhz2.get(Ads_i8);
            Ads_i8++;
            arrayList9.add(Float.valueOf(((Jga6Kqg4) obj2).whjgU()));
        }
        float[] yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList9);
        ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(UwABhz2, 10));
        int size4 = UwABhz2.size();
        int UI_i9 = 0;
        while (UI_i9 < size4) {
            Object obj3 = UwABhz2.get(UI_i9);
            UI_i9++;
            arrayList10.add(Float.valueOf(((Jga6Kqg4) obj3).f6rOkeW()));
        }
        float[] yAWRFT8N2 = BVWVeKmIb.yAWRFT8N(arrayList10);
        ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(UwABhz2, 10));
        int size5 = UwABhz2.size();
        int i10 = 0;
        while (i10 < size5) {
            Object obj4 = UwABhz2.get(i10);
            i10++;
            arrayList11.add(Boolean.valueOf(((Jga6Kqg4) obj4).l844Z));
        }
        boolean[] zArr = new boolean[arrayList11.size()];
        int size6 = arrayList11.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size6) {
            Object obj5 = arrayList11.get(i11);
            i11++;
            zArr[i12] = ((Boolean) obj5).booleanValue();
            i12++;
        }
        aqA7R nxY6Wnl = EffectDef_dw.nxY6Wnl(yAWRFT8N, yAWRFT8N2, zArr, 2.0f / f2, 4096.0f / f2);
        float f14 = f2;
        int i13 = 0;
        while (true) {
            fArr = (float[]) nxY6Wnl.f6rOkeW;
            f3 = nxY6Wnl.whjgU;
            f4 = nxY6Wnl.ezDzCv6;
            aqa7r = nxY6Wnl;
            if (i13 >= 4) {
                break;
            }
            float min = Math.min(1.0f, Math.min(4096.0f / (f3 * f14), 4096.0f / (f4 * f14)));
            if (min < 1.0f) {
                float f15 = min * 0.98f * f14;
                f14 = f15;
                nxY6Wnl = EffectDef_dw.nxY6Wnl(yAWRFT8N, yAWRFT8N2, zArr, 2.0f / f15, 4096.0f / f15);
            } else {
                nxY6Wnl = aqa7r;
            }
            i13++;
        }
        if (f3 * f14 <= 4096.0f) {
            if (f4 * f14 <= 4096.0f) {
                ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(UwABhz2, 10));
                int i14 = 0;
                int i15 = 0;
                for (int size7 = UwABhz2.size(); i15 < size7; size7 = size7) {
                    Object obj6 = UwABhz2.get(i15);
                    i15++;
                    int i16 = i14 + 1;
                    if (i14 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    ArrayList arrayList13 = UwABhz2;
                    Jga6Kqg4 jga6Kqg42 = (Jga6Kqg4) obj6;
                    int i17 = i14 * 2;
                    arrayList12.add(new Jga6Kqg4(jga6Kqg42.f6rOkeW, jga6Kqg42.whjgU, jga6Kqg42.ezDzCv6, jga6Kqg42.ul9uLJUM, jga6Kqg42.l844Z, ceil, ceil, ceil, ceil, ((float) Math.rint(fArr[i17] * f14)) / f14, ((float) Math.rint(fArr[i17 + 1] * f14)) / f14, jga6Kqg42.ETXmI));
                    UwABhz2 = arrayList13;
                    i14 = i16;
                }
                int ceil2 = (int) Math.ceil(r0);
                if (ceil2 < 1) {
                    ceil2 = 1;
                }
                int ceil3 = (int) Math.ceil(UI_r6);
                if (ceil3 < 1) {
                    ceil3 = 1;
                }
                Bitmap createBitmap = Bitmap.createBitmap(ceil2, ceil3, Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                try {
                    Canvas canvas4 = new Canvas(createBitmap);
                    canvas4.scale(f14, f14);
                    bitmap = createBitmap;
                    canvas = canvas4;
                    try {
                        arrayList = arrayList8;
                        arrayList2 = arrayList12;
                        list = null;
                        try {
                            try {
                                efpUr = Timeline_t78RT.efpUr(ynf4kkn, Timeline_an1.ezDzCv6(j5), Timeline_an1.ezDzCv6(j4), f11, null, 48);
                                c = ' ';
                                j = 4294967295L;
                                efpUr.ezDzCv6((int) (j3 >> 32), (int) (j3 & 4294967295L));
                                Paint paint2 = efpUr.whjgU;
                                if (paint2 == null && (paint2 = efpUr.f6rOkeW) == null) {
                                    paint2 = new Paint();
                                }
                                Paint paint3 = new Paint(paint2);
                                paint3.setShader(null);
                                paint3.setStyle(Paint.Style.FILL);
                                paint3.setColor(-16777216);
                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                size = arrayList2.size();
                                i = 0;
                                i2 = 0;
                            } catch (OutOfMemoryError e) {
                                e = e;
                                bitmap = bitmap;
                                bitmap.recycle();
                                throw e;
                            }
                        } catch (Exception unused2) {
                            r33 = list;
                        }
                    } catch (Exception unused3) {
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                    }
                } catch (Exception unused4) {
                    bitmap = createBitmap;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    bitmap = createBitmap;
                }
                while (i2 < size) {
                    char c4 = c;
                    ArrayList arrayList14 = arrayList2;
                    Object obj7 = arrayList14.get(i2);
                    int i18 = i2 + 1;
                    int i19 = i + 1;
                    if (i < 0) {
                        r33 = list;
                        oq9Xze3p.Je7HgT();
                        throw r33;
                    }
                    long j6 = j;
                    final Jga6Kqg4 jga6Kqg43 = (Jga6Kqg4) obj7;
                    boolean z5 = jga6Kqg43.l844Z;
                    r33 = list;
                    float f16 = jga6Kqg43.AAWjF6fH;
                    int i20 = size;
                    float f17 = jga6Kqg43.QVd7WzeM;
                    if (z5) {
                        try {
                            int size8 = i % UwABhz.size();
                            if (Ads_z) {
                                i3 = i18;
                                if (i >= UwABhz.size()) {
                                    z2 = true;
                                    z3 = size8 >= str2.length();
                                    if (z3) {
                                        i4 = size8;
                                        Ads_z4 = z2;
                                        arrayList3 = arrayList;
                                        qM13DLl5f2 = (QM13DLl5f) arrayList3.get(i4 - str2.length());
                                    } else {
                                        i4 = size8;
                                        Ads_z4 = z2;
                                        arrayList3 = arrayList;
                                        qM13DLl5f2 = qM13DLl5f;
                                    }
                                    if (z3) {
                                        arrayList = arrayList3;
                                        valueOf = String.valueOf(str3.charAt(i4 - str2.length()));
                                    } else {
                                        arrayList = arrayList3;
                                        valueOf = str2;
                                    }
                                    int DataModel_i21 = !z3 ? i4 : 0;
                                    int i22 = !z3 ? iArr[DataModel_i21] : 1;
                                    final int ul9uLJUM = qM13DLl5f2.whjgU.ul9uLJUM(DataModel_i21);
                                    int save = canvas.save();
                                    final QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    final int i23 = DataModel_i21;
                                    j2 = j3;
                                    Canvas canvas5 = canvas;
                                    canvas5.clipRect(f16, f17, f16 + jga6Kqg43.whjgU(), f17 + jga6Kqg43.f6rOkeW());
                                    canvas5.translate((f16 + ceil) - jga6Kqg43.f6rOkeW, (f17 + ceil) - jga6Kqg43.whjgU);
                                    efpUr.whjgU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    if (Ads_z4) {
                                        canvas2 = canvas5;
                                        if (Ads_z) {
                                            Paint paint4 = efpUr.whjgU;
                                            if (paint4 != null) {
                                                rj2oTU(canvas2, valueOf, i23, i22, qM13DLl5f4, ul9uLJUM, jga6Kqg43, paint4);
                                            }
                                        } else {
                                            final int i24 = i22;
                                            final String str4 = valueOf;
                                            canvas3 = canvas2;
                                            efpUr.f6rOkeW(new dLG4I() { // from class: QenC3R
                                                @Override // defpackage.dLG4I
                                                public final Object invoke(Object obj8) {
                                                    Paint paint5 = (Paint) obj8;
                                                    paint5.getClass();
                                                    Graphics_gYOzq72AO.rj2oTU(canvas2, str4, i23, i24, qM13DLl5f4, ul9uLJUM, jga6Kqg43, paint5);
                                                    return RHta768t.f6rOkeW;
                                                }
                                            });
                                            canvas3.restoreToCount(save);
                                        }
                                    } else {
                                        Paint paint5 = efpUr.f6rOkeW;
                                        if (paint5 == null) {
                                            canvas2 = canvas5;
                                        } else {
                                            Paint paint6 = efpUr.pCMOplmOO;
                                            if (paint6 != null) {
                                                jga6Kqg4 = jga6Kqg43;
                                                canvas2 = canvas5;
                                                rj2oTU(canvas2, valueOf, i23, i22, qM13DLl5f4, ul9uLJUM, jga6Kqg4, paint6);
                                            } else {
                                                jga6Kqg4 = jga6Kqg43;
                                                canvas2 = canvas5;
                                            }
                                            rj2oTU(canvas2, valueOf, i23, i22, qM13DLl5f4, ul9uLJUM, jga6Kqg4, paint5);
                                            if (efpUr.whjgU == null && (paint = efpUr.ezDzCv6) != null) {
                                                rj2oTU(canvas2, valueOf, i23, i22, qM13DLl5f4, ul9uLJUM, jga6Kqg4, paint);
                                            }
                                        }
                                    }
                                    canvas3 = canvas2;
                                    canvas3.restoreToCount(save);
                                }
                            } else {
                                i3 = i18;
                            }
                            z2 = false;
                            if (size8 >= str2.length()) {
                            }
                            if (z3) {
                            }
                            if (z3) {
                            }
                            if (!z3) {
                            }
                            if (!z3) {
                            }
                            final int ul9uLJUM2 = qM13DLl5f2.whjgU.ul9uLJUM(DataModel_i21);
                            int save2 = canvas.save();
                            final QM13DLl5f qM13DLl5f42 = qM13DLl5f2;
                            final int i232 = DataModel_i21;
                            j2 = j3;
                            Canvas canvas52 = canvas;
                            canvas52.clipRect(f16, f17, f16 + jga6Kqg43.whjgU(), f17 + jga6Kqg43.f6rOkeW());
                            canvas52.translate((f16 + ceil) - jga6Kqg43.f6rOkeW, (f17 + ceil) - jga6Kqg43.whjgU);
                            efpUr.whjgU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            if (Ads_z4) {
                            }
                            canvas3 = canvas2;
                            canvas3.restoreToCount(save2);
                        } catch (Exception unused5) {
                        }
                    } else {
                        i3 = i18;
                        j2 = j3;
                        canvas3 = canvas;
                    }
                    size = i20;
                    i2 = i3;
                    arrayList2 = arrayList14;
                    canvas = canvas3;
                    i = i19;
                    j = j6;
                    j3 = j2;
                    list = r33;
                    c = c4;
                    bitmap = bitmap;
                    bitmap.recycle();
                    iEu2ot = r33;
                }
                char c5 = c;
                long j7 = j;
                List list3 = list;
                long j8 = j3;
                float f18 = TimelineKeyframeEngine.ezDzCv6;
                ArrayList arrayList15 = arrayList2;
                List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList15, UwABhz.size());
                List ICM9sxe = Ads_z ? BVWVeKmIb.ICM9sxe(arrayList15, UwABhz.size()) : list3;
                float f19 = (int) (j8 >> c5);
                float f20 = (int) (j8 & j7);
                List tDwmhV292 = BVWVeKmIb.tDwmhV29(tDwmhV29, str2.length());
                float f21 = aqa7r.whjgU;
                float f22 = aqa7r.ezDzCv6;
                List tDwmhV293 = ICM9sxe != null ? BVWVeKmIb.tDwmhV29(ICM9sxe, str2.length()) : list3;
                yLL1s vm8bbaTX2 = FrFCZD.vm8bbaTX(str3);
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(vm8bbaTX2, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                Iterator it2 = vm8bbaTX2.iterator();
                while (true) {
                    vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                    f5 = f18;
                    if (!vga4y9fVar2.QVd7WzeM) {
                        break;
                    }
                    int nextInt2 = vga4y9fVar2.nextInt();
                    linkedHashMap.put(Character.valueOf(str3.charAt(nextInt2)), tDwmhV29.get(str2.length() + nextInt2));
                    f18 = f5;
                }
                if (ICM9sxe == null) {
                    map = LQieKsISC.ADIKda;
                } else {
                    yLL1s vm8bbaTX3 = FrFCZD.vm8bbaTX(str3);
                    int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(vm8bbaTX3, 10));
                    Map linkedHashMap2 = new LinkedHashMap(ABtCvv2 >= 16 ? ABtCvv2 : 16);
                    Iterator it3 = vm8bbaTX3.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                        if (!vga4y9fVar3.QVd7WzeM) {
                            break;
                        }
                        int nextInt3 = vga4y9fVar3.nextInt();
                        linkedHashMap2.put(Character.valueOf(str3.charAt(nextInt3)), ICM9sxe.get(str2.length() + nextInt3));
                    }
                    map = linkedHashMap2;
                }
                return new Graphics_IEu2ot(bitmap, f19, f20, tDwmhV292, f21, f22, tDwmhV293, linkedHashMap, map, ICM9sxe != null && XVlhE5l1x.whjgU(ynf4kkn) && ynf4kkn.l844Z > f5 && (j4 >>> 24) != 0, (ICM9sxe == null || ynf4kkn.rj2oTU == Zp39t.OUTSIDE) ? false : true, 2048);
            }
        }
        return iEu2ot;
    }

    public static Graphics_IEu2ot rGxYDgGQl(yNf4kkN ynf4kkn, QM13DLl5f qM13DLl5f, float f) {
        float f2;
        String str;
        float f3;
        DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
        long ezDzCv6 = Timeline_an1.ezDzCv6(ynf4kkn.ezDzCv6);
        long ezDzCv62 = Timeline_an1.ezDzCv6(ynf4kkn.ul9uLJUM);
        long j = qM13DLl5f.ezDzCv6;
        float f4 = (int) (j >> 32);
        float f5 = (int) (j & 4294967295L);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 0.05f, 8.0f);
        float RB9Whqf = dCw78.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(1));
        boolean whjgU = toCbuPNa.whjgU(ynf4kkn);
        List list = XVlhE5l1x.f6rOkeW;
        float f6 = ynf4kkn.whjgU;
        float ceil = ((float) Math.ceil((EffectDef_lr.NypfFTf(ynf4kkn, RB9Whqf) + (whjgU ? EffectDef_p54LN8d.j8bBm6Bc((f6 * RB9Whqf) * 0.5f, 1.0f, 512.0f) : EffectDef_p54LN8d.j8bBm6Bc((f6 * RB9Whqf) * 0.25f, 1.0f, 256.0f))) * j8bBm6Bc)) / j8bBm6Bc;
        String str2 = ynf4kkn.f6rOkeW;
        int length = str2.length();
        kYvkGUN kyvkgun = new kYvkGUN(str2);
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[length];
        float[] fArr4 = new float[length];
        boolean[] zArr = new boolean[length];
        float[] fArr5 = new float[length];
        float[] fArr6 = new float[length];
        float[] fArr7 = new float[length];
        int i = 0;
        int i2 = 0;
        while (true) {
            f2 = RB9Whqf;
            G47j96X g47j96X = null;
            if (i >= str2.length()) {
                break;
            }
            char charAt = str2.charAt(i);
            int i3 = i2 + 1;
            if (kyvkgun.ul9uLJUM(i2)) {
                try {
                    g47j96X = wycap.f6rOkeW(qM13DLl5f, i2, ((int[]) kyvkgun.ETXmI)[i2]);
                } catch (Exception unused) {
                }
                G47j96X g47j96X2 = g47j96X;
                if (g47j96X2 != null) {
                    str = str2;
                    float UI_f7 = g47j96X2.whjgU;
                    float f8 = g47j96X2.ul9uLJUM;
                    float Ads_f9 = g47j96X2.ezDzCv6;
                    float f10 = g47j96X2.f6rOkeW;
                    fArr[i2] = f10;
                    fArr2[i2] = UI_f7;
                    fArr3[i2] = Ads_f9;
                    fArr4[i2] = f8;
                    try {
                        f3 = XVlhE5l1x.f6rOkeW(qM13DLl5f, qM13DLl5f.whjgU.ul9uLJUM(i2));
                    } catch (Exception unused2) {
                        f3 = f8;
                    }
                    fArr5[i2] = f3;
                    zArr[i2] = (EffectDef_ahYTF0COw.nxY6Wnl(charAt) || charAt == '\n' || charAt == '\r' || Ads_f9 - f10 < 0.1f) ? false : true;
                    float f11 = 2.0f * ceil;
                    fArr6[i2] = (Ads_f9 - f10) + f11;
                    fArr7[i2] = (f8 - UI_f7) + f11;
                    i++;
                    RB9Whqf = f2;
                    i2 = i3;
                    str2 = str;
                }
            }
            str = str2;
            i++;
            RB9Whqf = f2;
            i2 = i3;
            str2 = str;
        }
        String str3 = str2;
        aqA7R nxY6Wnl = EffectDef_dw.nxY6Wnl(fArr6, fArr7, zArr, 2.0f / j8bBm6Bc, 4096.0f / j8bBm6Bc);
        float f12 = nxY6Wnl.ezDzCv6;
        if (f12 * j8bBm6Bc > 4096.0f) {
            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(4096.0f / f12, 0.02f, j8bBm6Bc);
            nxY6Wnl = EffectDef_dw.nxY6Wnl(fArr6, fArr7, zArr, 2.0f / j8bBm6Bc, 4096.0f / j8bBm6Bc);
        }
        float[] fArr8 = (float[]) nxY6Wnl.f6rOkeW;
        int length2 = fArr8.length;
        for (int i4 = 0; i4 < length2; i4++) {
            fArr8[i4] = Math.round(fArr8[i4] * j8bBm6Bc) / j8bBm6Bc;
        }
        float f13 = nxY6Wnl.whjgU;
        float f14 = nxY6Wnl.ezDzCv6;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f13 * j8bBm6Bc), 1, 4096);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f14 * j8bBm6Bc), 1, 4096);
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, length);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (vga4y9fVar.QVd7WzeM) {
                int nextInt = vga4y9fVar.nextInt();
                float f15 = fArr[nextInt];
                float f16 = fArr2[nextInt];
                float f17 = fArr3[nextInt] - f15;
                float f18 = fArr4[nextInt] - f16;
                boolean Ads_z = zArr[nextInt];
                int i5 = nextInt * 2;
                arrayList.add(new Jga6Kqg4(f15, f16, f17, f18, Ads_z, Ads_z ? ceil : 0.0f, Ads_z ? ceil : 0.0f, Ads_z ? ceil : 0.0f, Ads_z ? ceil : 0.0f, fArr8[i5], fArr8[i5 + 1], fArr5[nextInt]));
            } else {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(Nz1TwXGk, Nz1TwXGk2, Bitmap.Config.ARGB_8888);
                    createBitmap.getClass();
                    try {
                        v1apS(createBitmap, str3, qM13DLl5f, arrayList, ynf4kkn, ezDzCv6, ezDzCv62, f2, ceil, j8bBm6Bc);
                        return new Graphics_IEu2ot(createBitmap, f4, f5, (List) arrayList, f13, f14, (List) null, (LinkedHashMap) null, (Map) null, false, false, 4032);
                    } catch (Exception unused3) {
                        createBitmap.recycle();
                        return null;
                    }
                } catch (Exception unused4) {
                }
            }
        }
    }

    public static final void rj2oTU(Canvas canvas, String str, int i, int i2, QM13DLl5f qM13DLl5f, int i3, Jga6Kqg4 jga6Kqg4, Paint paint) {
        canvas.drawTextRun((CharSequence) str, i, i2, qM13DLl5f.HFMOOd6dn(i3), qM13DLl5f.whjgU.ezDzCv6(i3, false), jga6Kqg4.f6rOkeW, jga6Kqg4.ETXmI, false, paint);
    }

    public static void v1apS(Bitmap bitmap, final String str, QM13DLl5f qM13DLl5f, ArrayList arrayList, yNf4kkN ynf4kkn, long j, long j2, float f, float f2, float f3) {
        QM13DLl5f qM13DLl5f2 = qM13DLl5f;
        final Canvas canvas = new Canvas(bitmap);
        final kYvkGUN kyvkgun = new kYvkGUN(str);
        canvas.scale(f3, f3);
        nqDRk efpUr = Timeline_t78RT.efpUr(ynf4kkn, j, j2, f, null, 48);
        if (efpUr.f6rOkeW == null && efpUr.whjgU == null && efpUr.ezDzCv6 == null) {
            return;
        }
        long j3 = qM13DLl5f2.ezDzCv6;
        k7lr2I k7lr2i = qM13DLl5f2.whjgU;
        efpUr.ezDzCv6((int) (j3 >> 32), (int) (j3 & 4294967295L));
        efpUr.whjgU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        int size = arrayList.size();
        boolean Ads_z = false;
        int i = 0;
        final int i2 = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            int i3 = i + 1;
            int i4 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            final Jga6Kqg4 jga6Kqg4 = (Jga6Kqg4) obj;
            boolean z2 = jga6Kqg4.l844Z;
            float f4 = jga6Kqg4.AAWjF6fH;
            float f5 = jga6Kqg4.QVd7WzeM;
            if (z2) {
                try {
                    int ul9uLJUM = k7lr2i.ul9uLJUM(i2);
                    final int HFMOOd6dn = qM13DLl5f2.HFMOOd6dn(ul9uLJUM);
                    final int ezDzCv6 = k7lr2i.ezDzCv6(ul9uLJUM, Ads_z);
                    if (i2 >= HFMOOd6dn && i2 < ezDzCv6) {
                        float UgSSdblux = k7lr2i.UgSSdblux(ul9uLJUM);
                        final float f6rOkeW = XVlhE5l1x.f6rOkeW(qM13DLl5f2, ul9uLJUM);
                        int save = canvas.save();
                        canvas.clipRect(f4, f5, jga6Kqg4.whjgU() + f4, jga6Kqg4.f6rOkeW() + f5);
                        canvas.translate((f4 + f2) - jga6Kqg4.f6rOkeW, (f5 + f2) - UgSSdblux);
                        efpUr.f6rOkeW(new dLG4I() { // from class: NDbR8Mg
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj2) {
                                Paint paint = (Paint) obj2;
                                paint.getClass();
                                int[] iArr = (int[]) kyvkgun.ETXmI;
                                int i5 = i2;
                                canvas.drawTextRun((CharSequence) str, i5, iArr[i5], HFMOOd6dn, ezDzCv6, jga6Kqg4.f6rOkeW, f6rOkeW, false, paint);
                                return RHta768t.f6rOkeW;
                            }
                        });
                        canvas.restoreToCount(save);
                    }
                } catch (Exception unused) {
                }
            }
            qM13DLl5f2 = qM13DLl5f;
            i = i3;
            i2 = i4;
            Ads_z = false;
        }
    }

    public static void wDcZsq(long j, gUgBW1mY gugbw1my, boolean Ads_z) {
        long[] jArr = {2000490107, 1476547902, 1834034217, 268849430, 1839467528, 4368198174L, 449620248, 1652701270, 1629190168};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = (((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7) + j8;
        long j11 = j9 % 1629190168;
        long j12 = Ads_z ? (j + j) ^ (j >> 63) : j;
        int i = 1;
        while (true) {
            long j13 = j10 ^ j11;
            long j14 = j12 >>> 7;
            boolean z2 = j14 != 0 || i < 0;
            int i2 = (int) (j12 & j13);
            if (z2) {
                i2 = ((i2 | Token.CATCH) << 24) >> 24;
            }
            ((ByteArrayOutputStream) gugbw1my.AAWjF6fH).write((byte) i2);
            if (!z2) {
                return;
            }
            i++;
            j12 = j14;
        }
    }

    public static final fa wG8XtF(Context context, da daVar) {
        JFQRMx jFQRMx = new JFQRMx(context, 8);
        fa faVar = new fa(jFQRMx);
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(4, jFQRMx, daVar, faVar);
        v01 v01Var = new v01(jFQRMx, faVar, false, 17);
        synchronized (jFQRMx.ETXmI) {
            Ads_ca caVar = new Ads_ca(context, h32.YjE2wtb2.rGxYDgGQl.l844Z(), m1A8Hm7, v01Var, 0);
            jFQRMx.QVd7WzeM = caVar;
            caVar.yzolvGg();
        }
        return faVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:10:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object yzolvGg(FileOutputStream fileOutputStream, ZoQjxgQI zoQjxgQI) {
        qYzaL6 qyzal6;
        int i;
        long j;
        qYzaL6 qyzal62;
        if (zoQjxgQI instanceof qYzaL6) {
            qyzal6 = (qYzaL6) zoQjxgQI;
            int i2 = qyzal6.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qyzal6.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = qyzal6.QVd7WzeM;
                i = qyzal6.ETXmI;
                if (i == 0) {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = qyzal6.AAWjF6fH;
                    fileOutputStream = qyzal6.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    qyzal62 = qyzal6;
                    j *= 2;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e) {
                        String message = e.getMessage();
                        if (message == null || !FrFCZD.UhKhm3qDn(message, "Resource deadlock would occur", false)) {
                            throw e;
                        }
                        qyzal62.ADIKda = fileOutputStream;
                        qyzal62.AAWjF6fH = j;
                        qyzal62.ETXmI = 1;
                        Object nccOKIk2y = EffectDef_vg0.nccOKIk2y(j, qyzal62);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (nccOKIk2y == chvqd) {
                            return chvqd;
                        }
                    }
                    FileLock lock2 = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                j = 10;
                qyzal62 = qyzal6;
                if (j <= 60000) {
                }
            }
        }
        qyzal6 = new qYzaL6(zoQjxgQI);
        Object obj2 = qyzal6.QVd7WzeM;
        i = qyzal6.ETXmI;
        if (i == 0) {
        }
    }

    @Override // defpackage.RqQtPn
    public WfVAZebBs AAWjF6fH(i42 i42Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.e7PLrfMc0
    public int ADIKda() {
        return 16;
    }

    @Override // defpackage.e7PLrfMc0
    public void ETXmI(MKA2OqNGg mKA2OqNGg, long j, G0TDE g0tde, int i, boolean Ads_z) {
        mKA2OqNGg.efpUr(j, g0tde, i, Ads_z);
    }

    @Override // defpackage.eDfWaj
    public void EdgpIq(q9tsaq q9tsaqVar) {
    }

    @Override // defpackage.TTD2x
    public long HFMOOd6dn(long j) {
        return j;
    }

    @Override // defpackage.e7PLrfMc0
    public boolean K9OlLG(MKA2OqNGg mKA2OqNGg) {
        return true;
    }

    public boolean LjzdkTaiR(CharSequence charSequence) {
        return charSequence instanceof irLrcqJwv;
    }

    @Override // defpackage.RqQtPn
    public boolean LyrUgTu(i42 i42Var) {
        return false;
    }

    @Override // defpackage.Lavgh
    public long QVd7WzeM() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.TLzcRwqY
    public Typeface UgSSdblux(ZSYDwg6 zSYDwg6, int i) {
        return O6GpiiET(null, zSYDwg6, i);
    }

    @Override // defpackage.eDfWaj
    public void UhKhm3qDn() {
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0166 A[Catch: Exception | OutOfMemoryError -> 0x018f, TryCatch #0 {Exception | OutOfMemoryError -> 0x018f, blocks: (B:78:0x0152, B:83:0x015c, B:86:0x018a, B:91:0x0166, B:94:0x0187, B:96:0x016d, B:98:0x0173), top: B:77:0x0152 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_IEu2ot VqSO4Lt(wrznDVW wrzndvw, VflyhM vflyhM, float f) {
        boolean Ads_z;
        Graphics_IEu2ot iEu2ot;
        Graphics_IEu2ot iEu2ot2;
        boolean z2;
        U3IbN2i u3IbN2i;
        VflyhM vflyhM2;
        U3IbN2i u3IbN2i2;
        Set set;
        wrzndvw.getClass();
        vflyhM.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
        if (ynf4kkn == null) {
            return null;
        }
        yNf4kkN whjgU = ynf4kkn.whjgU();
        if (whjgU.f6rOkeW.length() == 0) {
            return null;
        }
        try {
            QM13DLl5f rinpGNjq6 = Graphics_yhKfRoIU.rinpGNjq6(vflyhM, whjgU, Timeline_an1.ezDzCv6(whjgU.ezDzCv6), true, null, 16);
            long j = rinpGNjq6.ezDzCv6;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            nccOKIk2y(whjgU, f2, f3);
            if (f2 < 1.0f || f3 < 1.0f) {
                return null;
            }
            int[] f8UnRI8 = Graphics_yhKfRoIU.f8UnRI8(rinpGNjq6);
            List list = whjgU.LyrUgTu;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                if (xsf5ve8ae.ul9uLJUM && xsf5ve8ae.l844Z()) {
                    Set set2 = xsf5ve8ae.HFMOOd6dn.f6rOkeW;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                WelpCxzvB welpCxzvB = (WelpCxzvB) it.next();
                                WelpCxzvB.Companion.getClass();
                                set = WelpCxzvB.GLYPH_FX_GROUPS;
                                if (set.contains(welpCxzvB)) {
                                    arrayList.add(obj);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            int i = 0;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                loop4: while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    Set<WelpCxzvB> set3 = ((Timeline_xsf5Ve8AE) obj2).HFMOOd6dn.f6rOkeW;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (WelpCxzvB welpCxzvB2 : set3) {
                            if (welpCxzvB2 == WelpCxzvB.FILL_COLOR || welpCxzvB2 == WelpCxzvB.FILL_HSB || welpCxzvB2 == WelpCxzvB.STROKE_COLOR || welpCxzvB2 == WelpCxzvB.STROKE_HSB) {
                                Ads_z = true;
                                break loop4;
                            }
                        }
                    }
                }
            }
            Ads_z = false;
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((Timeline_xsf5Ve8AE) obj3).HFMOOd6dn.f6rOkeW.contains(WelpCxzvB.CHARACTER_OFFSET)) {
                    arrayList2.add(obj3);
                }
            }
            boolean z3 = XVlhE5l1x.whjgU(whjgU) && whjgU.l844Z > TimelineKeyframeEngine.ezDzCv6 && (whjgU.ul9uLJUM >>> 24) != 0;
            if (Ads_z || z3 || !arrayList2.isEmpty()) {
                try {
                    Graphics_gYOzq72AO gyozq72ao = Graphics_IEu2ot.yzolvGg;
                } catch (Exception | OutOfMemoryError unused) {
                    iEu2ot = null;
                }
                if (!Ads_z && !z3) {
                    z2 = false;
                    if (arrayList2.isEmpty()) {
                        if (!arrayList2.isEmpty()) {
                            int size3 = arrayList2.size();
                            while (i < size3) {
                                Object obj4 = arrayList2.get(i);
                                i++;
                                U3IbN2i u3IbN2i3 = ((Timeline_xsf5Ve8AE) obj4).HFMOOd6dn.ul9uLJUM;
                                u3IbN2i = U3IbN2i.FULL_UNICODE;
                                if (u3IbN2i3 == u3IbN2i) {
                                    break;
                                }
                            }
                        }
                        u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        vflyhM2 = vflyhM;
                        u3IbN2i2 = u3IbN2i;
                    } else {
                        vflyhM2 = vflyhM;
                        u3IbN2i2 = null;
                    }
                    iEu2ot = qLct9R1Ik(whjgU, vflyhM2, rinpGNjq6, f, z2, u3IbN2i2);
                    if (iEu2ot != null) {
                        Graphics_gYOzq72AO gyozq72ao2 = Graphics_IEu2ot.yzolvGg;
                        iEu2ot2 = rGxYDgGQl(whjgU, rinpGNjq6, f);
                    } else {
                        iEu2ot2 = iEu2ot;
                    }
                }
                z2 = true;
                if (arrayList2.isEmpty()) {
                }
                iEu2ot = qLct9R1Ik(whjgU, vflyhM2, rinpGNjq6, f, z2, u3IbN2i2);
                if (iEu2ot != null) {
                }
            } else {
                iEu2ot2 = rGxYDgGQl(whjgU, rinpGNjq6, f);
            }
            if (iEu2ot2 != null) {
                return f8UnRI8 == null ? iEu2ot2 : new Graphics_IEu2ot(iEu2ot2.f6rOkeW, iEu2ot2.whjgU, iEu2ot2.ezDzCv6, iEu2ot2.ul9uLJUM, iEu2ot2.l844Z, iEu2ot2.UgSSdblux, iEu2ot2.HFMOOd6dn, iEu2ot2.pCMOplmOO, iEu2ot2.ADIKda, iEu2ot2.AAWjF6fH, iEu2ot2.QVd7WzeM, f8UnRI8);
            }
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.INDktqpx
    public /* synthetic */ Object ezDzCv6() {
        switch (this.ADIKda) {
            case 16:
                return new yNOWUvCA();
            default:
                return new SKWcI1I();
        }
    }

    @Override // defpackage.qq
    /* renamed from: f6rOkeW */
    public /* synthetic */ void mo4f6rOkeW() {
    }

    @Override // defpackage.eDfWaj
    public Y9v3dfF5 l844Z(int i, int i2) {
        return new pq0Rv();
    }

    public synchronized void nccOKIk2y(yNf4kkN ynf4kkn, float f, float f2) {
        if (ynf4kkn.K9OlLG == null) {
            return;
        }
        yNf4kkN kYyJL6z = kYyJL6z(ynf4kkn);
        LinkedHashMap linkedHashMap = Graphics_IEu2ot.LyrUgTu;
        linkedHashMap.remove(kYyJL6z);
        linkedHashMap.put(kYyJL6z, new DataModel_yluye(Float.valueOf(f), Float.valueOf(f2)));
        while (true) {
            LinkedHashMap linkedHashMap2 = Graphics_IEu2ot.LyrUgTu;
            if (linkedHashMap2.size() <= 64) {
                return;
            }
            Set keySet = linkedHashMap2.keySet();
            keySet.getClass();
            linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(keySet));
        }
    }

    @Override // defpackage.RqQtPn
    public int pCMOplmOO(i42 i42Var) {
        return 1;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 10:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    public synchronized DataModel_yluye u7AVZt5(yNf4kkN ynf4kkn) {
        return (DataModel_yluye) Graphics_IEu2ot.LyrUgTu.get(kYyJL6z(ynf4kkn));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.e7PLrfMc0
    public boolean ul9uLJUM(WPeoRG wPeoRG) {
        ?? r0 = 0;
        while (true) {
            int i = 0;
            if (wPeoRG == 0) {
                return false;
            }
            if (wPeoRG instanceof S75vzb) {
                ((S75vzb) wPeoRG).w1oFEcp8();
            } else if ((wPeoRG.QVd7WzeM & 16) != 0 && (wPeoRG instanceof QHaOL)) {
                WPeoRG wPeoRG2 = wPeoRG.kYyJL6z;
                r0 = r0;
                wPeoRG = wPeoRG;
                while (wPeoRG2 != null) {
                    if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                        i++;
                        r0 = r0;
                        if (i == 1) {
                            wPeoRG = wPeoRG2;
                        } else {
                            if (r0 == 0) {
                                r0 = new vu2EyTO(new WPeoRG[16]);
                            }
                            if (wPeoRG != 0) {
                                r0.ezDzCv6(wPeoRG);
                                wPeoRG = 0;
                            }
                            r0.ezDzCv6(wPeoRG2);
                        }
                    }
                    wPeoRG2 = wPeoRG2.LyrUgTu;
                    r0 = r0;
                    wPeoRG = wPeoRG;
                }
                if (i == 1) {
                }
            }
            wPeoRG = EffectDef_ts0.j8bBm6Bc(r0);
        }
    }

    @Override // defpackage.TLzcRwqY
    public Typeface wZgCypW(r5AKkNX r5akknx, ZSYDwg6 zSYDwg6, int i) {
        String str = r5akknx.LyrUgTu;
        int i2 = zSYDwg6.ADIKda / 100;
        if (i2 >= 0 && i2 < 2) {
            str = str.concat("-thin");
        } else if (2 <= i2 && i2 < 4) {
            str = str.concat("-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                str = str.concat("-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                str = str.concat("-black");
            }
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface O6GpiiET = O6GpiiET(str, zSYDwg6, i);
            if (!EffectDef_kpF3wsvz.efpUr(O6GpiiET, Typeface.create(Typeface.DEFAULT, EffectDef_q6Jrxn.rj2oTU(zSYDwg6, i))) && !EffectDef_kpF3wsvz.efpUr(O6GpiiET, O6GpiiET(null, zSYDwg6, i))) {
                typeface = O6GpiiET;
            }
        }
        return typeface == null ? O6GpiiET(r5akknx.LyrUgTu, zSYDwg6, i) : typeface;
    }

    @Override // defpackage.cj
    public /* synthetic */ Object whjgU(JSONObject jSONObject) {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
    }
}
