package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.EOFException;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_ucfY3hUbt implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_ucfY3hUbt(int i) {
        this.ADIKda = i;
    }

    public static final List AAWjF6fH(sV0X9q sv0x9q) {
        float f = sv0x9q.l844Z;
        float f2 = sv0x9q.UgSSdblux;
        GXIrryl0 gXIrryl0 = new GXIrryl0((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        float f3 = sv0x9q.HFMOOd6dn;
        GXIrryl0 gXIrryl02 = new GXIrryl0((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        float f4 = sv0x9q.pCMOplmOO;
        return oq9Xze3p.w1oFEcp8(gXIrryl0, gXIrryl02, new GXIrryl0((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(sv0x9q.l844Z) << 32)));
    }

    public static void BeCsUfuE(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }

    public static final float ETXmI(List list, float f, int i) {
        return (((AXn6vn2N) list.get(i + 1)).QVd7WzeM * f) - (((AXn6vn2N) list.get(i)).QVd7WzeM * f);
    }

    public static float HFMOOd6dn(float[] fArr) {
        if (fArr.length < 6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float whjgU = x81uH1X.whjgU(f, f6, (((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3), 0.5f);
        return whjgU < TimelineKeyframeEngine.ezDzCv6 ? -whjgU : whjgU;
    }

    public static boolean HyZdy(File file) {
        boolean Ads_z;
        if (!file.exists()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            Ads_z = true;
            for (int i = 0; i < listFiles.length; i++) {
                File file2 = listFiles[i];
                Ads_z = file2 != null && HyZdy(file2) && Ads_z;
            }
        } else {
            Ads_z = true;
        }
        return file.delete() && Ads_z;
    }

    public static File IexGxNR(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static Object JDp16(Future future) {
        Object obj;
        boolean Ads_z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                Ads_z = true;
            } catch (Throwable th) {
                if (Ads_z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static byte[] K9OlLG(String str) {
        try {
            byte[] decode = Base64.getDecoder().decode(FrFCZD.KGq6Kc274(str).toString());
            decode.getClass();
            if (decode.length == 0) {
                return null;
            }
            return decode;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static boolean LjzdkTaiR(long j, long[] jArr) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j2 < j) {
                i = i2 + 1;
            } else {
                if (j2 <= j) {
                    return true;
                }
                length = i2 - 1;
            }
        }
        return false;
    }

    public static void LyrUgTu(byte[] bArr, DataInputStream dataInputStream, Jz9kNB2Ko jz9kNB2Ko, int i, long j) {
        if (i < 0) {
            Analytics_hLre3N.ETXmI("copyLength negative");
            return;
        }
        if (i > j) {
            Analytics_hLre3N.ETXmI("Output length overrun");
            return;
        }
        while (i > 0) {
            try {
                int min = Math.min(i, 16384);
                dataInputStream.readFully(bArr, 0, min);
                jz9kNB2Ko.write(bArr, 0, min);
                i -= min;
            } catch (EOFException unused) {
                Analytics_hLre3N.ETXmI("patch underrun");
                return;
            }
        }
    }

    public static Uri Nz1TwXGk(String str, String str2, String str3) {
        int indexOf = str.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = str.indexOf("?adurl");
        }
        if (indexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = indexOf + 1;
        StringBuilder sb = new StringBuilder(str.substring(0, i));
        x81uH1X.O6GpiiET(sb, str2, "=", str3, "&");
        sb.append(str.substring(i));
        return Uri.parse(sb.toString());
    }

    public static final float O6GpiiET(jpJVk jpjvk) {
        if (jpjvk instanceof oXd3UsLWG) {
            oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
            if (oxd3uslwg.ul9uLJUM <= 1) {
                eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
                float f = en7m3vla.f6rOkeW;
                if (f < 0.999f) {
                    return (1.0f - en7m3vla.whjgU) / (1.0f - f);
                }
            }
        }
        return (jpjvk.whjgU(1.0f) - jpjvk.whjgU(0.996f)) / 0.004f;
    }

    public static final float QVd7WzeM(List list, int i) {
        long j = ((AXn6vn2N) list.get(i + 1)).AAWjF6fH - ((AXn6vn2N) list.get(i)).AAWjF6fH;
        if (j < 1) {
            j = 1;
        }
        return j;
    }

    public static void UgSSdblux(syBOD sybod, InputStream inputStream, Jz9kNB2Ko jz9kNB2Ko, long j) {
        Jz9kNB2Ko jz9kNB2Ko2;
        DataInputStream dataInputStream;
        syBOD sybod2;
        int readUnsignedShort;
        byte[] bArr = new byte[16384];
        DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(inputStream, 4096));
        int readInt = dataInputStream2.readInt();
        if (readInt != -771763713) {
            throw new orx3nr("Unexpected magic=".concat(String.format("%x", Integer.valueOf(readInt))));
        }
        int read = dataInputStream2.read();
        if (read != 4) {
            throw new orx3nr(lwH0w.pCMOplmOO(read, "Unexpected version="));
        }
        long j2 = 0;
        while (true) {
            long j3 = j - j2;
            try {
                int read2 = dataInputStream2.read();
                if (read2 == -1) {
                    throw new IOException("Patch file overrun");
                }
                if (read2 == 0) {
                    jz9kNB2Ko.flush();
                    return;
                }
                switch (read2) {
                    case 247:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        read2 = dataInputStream2.readUnsignedShort();
                        LyrUgTu(bArr, dataInputStream2, jz9kNB2Ko2, read2, j3);
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 248:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        read2 = dataInputStream2.readInt();
                        LyrUgTu(bArr, dataInputStream2, jz9kNB2Ko2, read2, j3);
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 249:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        DataInputStream dataInputStream3 = dataInputStream2;
                        syBOD sybod3 = sybod;
                        long readUnsignedShort2 = dataInputStream3.readUnsignedShort();
                        int read3 = dataInputStream3.read();
                        if (read3 == -1) {
                            throw new IOException("Unexpected end Ads_of patch");
                        }
                        pCMOplmOO(bArr, sybod3, jz9kNB2Ko2, readUnsignedShort2, read3, j3);
                        sybod = sybod3;
                        dataInputStream2 = dataInputStream3;
                        read2 = read3;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 250:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        sybod2 = sybod;
                        long readUnsignedShort3 = dataInputStream.readUnsignedShort();
                        readUnsignedShort = dataInputStream.readUnsignedShort();
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readUnsignedShort3, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 251:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        sybod2 = sybod;
                        long readUnsignedShort4 = dataInputStream.readUnsignedShort();
                        readUnsignedShort = dataInputStream.readInt();
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readUnsignedShort4, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 252:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        sybod2 = sybod;
                        long readInt2 = dataInputStream.readInt();
                        readUnsignedShort = dataInputStream.read();
                        if (readUnsignedShort == -1) {
                            throw new IOException("Unexpected end Ads_of patch");
                        }
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readInt2, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 253:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        sybod2 = sybod;
                        long readInt3 = dataInputStream.readInt();
                        readUnsignedShort = dataInputStream.readUnsignedShort();
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readInt3, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 254:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        sybod2 = sybod;
                        long readInt4 = dataInputStream.readInt();
                        readUnsignedShort = dataInputStream.readInt();
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readInt4, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    case 255:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        dataInputStream = dataInputStream2;
                        long readLong = dataInputStream.readLong();
                        readUnsignedShort = dataInputStream.readInt();
                        sybod2 = sybod;
                        pCMOplmOO(bArr, sybod2, jz9kNB2Ko2, readLong, readUnsignedShort, j3);
                        sybod = sybod2;
                        read2 = readUnsignedShort;
                        dataInputStream2 = dataInputStream;
                        j2 += read2;
                        jz9kNB2Ko = jz9kNB2Ko2;
                    default:
                        jz9kNB2Ko2 = jz9kNB2Ko;
                        try {
                            LyrUgTu(bArr, dataInputStream2, jz9kNB2Ko2, read2, j3);
                            dataInputStream = dataInputStream2;
                            dataInputStream2 = dataInputStream;
                            j2 += read2;
                            jz9kNB2Ko = jz9kNB2Ko2;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            jz9kNB2Ko2.flush();
                            throw th2;
                        }
                }
            } catch (Throwable th3) {
                th = th3;
                jz9kNB2Ko2 = jz9kNB2Ko;
            }
        }
    }

    public static final float YjE2wtb2(jpJVk jpjvk) {
        if (jpjvk instanceof oXd3UsLWG) {
            oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
            if (oxd3uslwg.ul9uLJUM <= 1) {
                eN7m3vlA en7m3vla = oxd3uslwg.whjgU;
                float f = en7m3vla.f6rOkeW;
                if (f > 0.001f) {
                    return en7m3vla.whjgU / f;
                }
            }
        }
        return (jpjvk.whjgU(0.004f) - jpjvk.whjgU(TimelineKeyframeEngine.ezDzCv6)) / 0.004f;
    }

    public static boolean efpUr(String str) {
        Object qTFpCLH;
        vga4y9f vga4y9fVar;
        str.getClass();
        try {
            qTFpCLH = new JSONObject(str);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        JSONObject jSONObject = (JSONObject) qTFpCLH;
        if (jSONObject == null || !EffectDef_kpF3wsvz.efpUr(jSONObject.optString("packageName"), "com.angkin.keyflow") || jSONObject.optInt("purchaseState", 0) == 4) {
            return false;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("productIds");
        if (optJSONArray == null) {
            return EffectDef_kpF3wsvz.efpUr(jSONObject.optString("productId"), "keyflow_pro");
        }
        Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, optJSONArray.length());
        if ((rinpGNjq6 instanceof Collection) && ((Collection) rinpGNjq6).isEmpty()) {
            return false;
        }
        Iterator it = rinpGNjq6.iterator();
        do {
            vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return false;
            }
        } while (!EffectDef_kpF3wsvz.efpUr(optJSONArray.optString(vga4y9fVar.nextInt()), "keyflow_pro"));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x07b0 A[LOOP:6: B:132:0x07ae->B:133:0x07b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x09a7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0a3e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a6e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0a78 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0822  */
    /* JADX WARN: Type inference failed for: r12v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r2v42, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final Timeline_UoL0jgaR uoL0jgaR, jpJVk jpjvk, dLG4I dlg4i, final boolean Ads_z, final E3sj12I e3sj12I, xxxBs8 xxxbs8, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i) {
        GDlMcAC gDlMcAC2;
        PoseTrack_A9wpCYS a9wpCYS2;
        ?? arrayList;
        List list;
        boolean z2;
        int size;
        int i2;
        Object NypfFTf;
        Object obj;
        Object NypfFTf2;
        boolean z3;
        Object NypfFTf3;
        Object NypfFTf4;
        int hashCode;
        boolean HFMOOd6dn;
        Object obj2;
        Object obj3;
        ?? r12;
        boolean Ads_z4;
        final bcOBOeMNL bcoboemnl;
        int i3;
        boolean ADIKda;
        Object NypfFTf5;
        PoseTrack_A9wpCYS a9wpCYS3;
        String str;
        String v6O74;
        PoseTrack_A9wpCYS a9wpCYS4;
        List list2;
        int i4;
        Float f;
        ArrayList arrayList2;
        Float f2;
        int i5;
        int i6;
        jpJVk whjgU;
        jpjvk.getClass();
        dlg4i.getClass();
        e3sj12I.getClass();
        a9wpCYS.tGbU5au(-1183165245);
        int i7 = i | (a9wpCYS.ADIKda(uoL0jgaR) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(jpjvk) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(e3sj12I) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i7 & 1, (599187 & i7) != 599186)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
            List list3 = uoL0jgaR.f6rOkeW;
            int size2 = list3.size();
            float f3 = 0.0f;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(uoL0jgaR.whjgU, 0, size2 - 2);
            int Ads_i8 = size2 - 1;
            ArrayList arrayList3 = new ArrayList(Ads_i8);
            for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
                if (UI_i9 == Nz1TwXGk) {
                    whjgU = jpjvk;
                } else {
                    jpJVk.f6rOkeW.getClass();
                    whjgU = UWR1GYI6.whjgU(list3, UI_i9);
                }
                arrayList3.add(whjgU);
            }
            float f4 = uoL0jgaR.l844Z;
            ArrayList arrayList4 = new ArrayList(Ads_i8);
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            int i10 = 0;
            while (true) {
                if (i10 >= Ads_i8) {
                    break;
                }
                jpJVk jpjvk2 = (jpJVk) arrayList3.get(i10);
                ArrayList arrayList7 = new ArrayList(65);
                if (Ads_z && kYyJL6z(jpjvk2)) {
                    i5 = Nz1TwXGk;
                    i6 = Ads_i8;
                    arrayList7.add(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i10)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)));
                    arrayList7.add(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i10 + 1)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)));
                    List list4 = pZuL4W.f6rOkeW;
                    d24Zke d24zke = d24Zke.STEPS;
                    jpjvk2.getClass();
                    LGma1wH l844Z = pZuL4W.l844Z(d24zke, ((IUa3s0Q0v) jpjvk2).ezDzCv6);
                    int i11 = 0;
                    for (int rint = (int) Math.rint(l844Z.f6rOkeW); i11 < rint; rint = rint) {
                        LGma1wH lGma1wH = l844Z;
                        arrayList5.add(new GXIrryl0((Float.floatToRawIntBits((QVd7WzeM(list3, i10) * ((l844Z.ul9uLJUM == jveii3.IN ? i11 : i11 + 1) / rint)) + ((AXn6vn2N) list3.get(i10)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)));
                        i11++;
                        l844Z = lGma1wH;
                    }
                    arrayList6.add(valueOf);
                } else {
                    i5 = Nz1TwXGk;
                    i6 = Ads_i8;
                    int i12 = 0;
                    for (int i13 = 65; i12 < i13; i13 = 65) {
                        float f5 = i12 / 64.0f;
                        float yzolvGg = Ads_z ? yzolvGg(uoL0jgaR, list3, f4, i10) * wG8XtF(jpjvk2, f5) : (ETXmI(list3, f4, i10) * jpjvk2.whjgU(f5)) + (((AXn6vn2N) list3.get(i10)).QVd7WzeM * f4);
                        arrayList7.add(new GXIrryl0((Float.floatToRawIntBits((QVd7WzeM(list3, i10) * f5) + ((AXn6vn2N) list3.get(i10)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(yzolvGg) & 4294967295L)));
                        arrayList6.add(Float.valueOf(yzolvGg));
                        i12++;
                        jpjvk2 = jpjvk2;
                    }
                }
                arrayList4.add(arrayList7);
                i10++;
                Nz1TwXGk = i5;
                Ads_i8 = i6;
            }
            int i14 = Nz1TwXGk;
            int i15 = Ads_i8;
            if (Ads_z) {
                arrayList = iSrlW8ZYG.ADIKda;
            } else {
                List list5 = uoL0jgaR.HFMOOd6dn;
                ArrayList arrayList8 = new ArrayList();
                for (Object obj4 : list5) {
                    if (((List) obj4).size() >= 2) {
                        arrayList8.add(obj4);
                    }
                }
                arrayList = new ArrayList(vughN.nRQYckxJL(arrayList8, 10));
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj5 = arrayList8.get(i16);
                    i16++;
                    ArrayList arrayList9 = arrayList8;
                    List pKfbhz1 = BVWVeKmIb.pKfbhz1((List) obj5, new sYPHYbc(23));
                    ArrayList arrayList10 = new ArrayList();
                    int size4 = pKfbhz1.size() - 1;
                    int i17 = size3;
                    int i18 = 0;
                    while (i18 < size4) {
                        jpJVk.f6rOkeW.getClass();
                        ArrayList arrayList11 = arrayList4;
                        jpJVk whjgU2 = UWR1GYI6.whjgU(pKfbhz1, i18);
                        int i19 = i18;
                        AXn6vn2N aXn6vn2N = (AXn6vn2N) pKfbhz1.get(i18);
                        ArrayList arrayList12 = arrayList5;
                        int i20 = i19 + 1;
                        List list6 = pKfbhz1;
                        AXn6vn2N aXn6vn2N2 = (AXn6vn2N) pKfbhz1.get(i20);
                        Float f6 = valueOf;
                        long j = aXn6vn2N2.AAWjF6fH;
                        long j2 = aXn6vn2N.AAWjF6fH;
                        float UI_f7 = aXn6vn2N.QVd7WzeM;
                        long j3 = j - j2;
                        float f8 = j3 < 1 ? 1L : j3;
                        int DataModel_i21 = 0;
                        while (DataModel_i21 < 65) {
                            jpJVk jpjvk3 = whjgU2;
                            float whjgU3 = (((aXn6vn2N2.QVd7WzeM - UI_f7) * whjgU2.whjgU(DataModel_i21 / 64.0f)) + UI_f7) * f4;
                            arrayList10.add(new GXIrryl0((Float.floatToRawIntBits((r7 * f8) + aXn6vn2N.AAWjF6fH) << 32) | (Float.floatToRawIntBits(whjgU3) & 4294967295L)));
                            arrayList6.add(Float.valueOf(whjgU3));
                            DataModel_i21++;
                            aXn6vn2N2 = aXn6vn2N2;
                            whjgU2 = jpjvk3;
                            aXn6vn2N = aXn6vn2N;
                        }
                        arrayList4 = arrayList11;
                        arrayList5 = arrayList12;
                        valueOf = f6;
                        pKfbhz1 = list6;
                        i18 = i20;
                    }
                    arrayList.add(arrayList10);
                    arrayList8 = arrayList9;
                    size3 = i17;
                }
            }
            ArrayList arrayList13 = arrayList4;
            ArrayList arrayList14 = arrayList5;
            Float Ads_f9 = valueOf;
            ArrayList arrayList15 = new ArrayList(size2);
            ArrayList arrayList16 = new ArrayList();
            int i22 = 0;
            List list7 = arrayList;
            while (i22 < size2) {
                if (Ads_z) {
                    list2 = list7;
                    i4 = i15;
                    Float valueOf2 = i22 < i4 ? Float.valueOf(kYyJL6z((jpJVk) arrayList3.get(i22)) ? TimelineKeyframeEngine.ezDzCv6 : yzolvGg(uoL0jgaR, list3, f4, i22) * YjE2wtb2((jpJVk) arrayList3.get(i22))) : null;
                    if (i22 > 0) {
                        int i23 = i22 - 1;
                        f = Float.valueOf(kYyJL6z((jpJVk) arrayList3.get(i23)) ? TimelineKeyframeEngine.ezDzCv6 : yzolvGg(uoL0jgaR, list3, f4, i23) * O6GpiiET((jpJVk) arrayList3.get(i23)));
                    } else {
                        f = null;
                    }
                    float floatValue = valueOf2 != null ? valueOf2.floatValue() : f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                    arrayList15.add(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(floatValue) & 4294967295L)));
                    arrayList6.add(Float.valueOf(floatValue));
                    if (valueOf2 != null && f != null && Math.abs(valueOf2.floatValue() - f.floatValue()) > (Math.abs(valueOf2.floatValue()) + 1.0f) * 0.001f) {
                        arrayList2 = arrayList15;
                        arrayList16.add(new DataModel_yluye(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(f.floatValue()) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(valueOf2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32))));
                        arrayList6.add(f);
                        i22++;
                        arrayList15 = arrayList2;
                        list7 = list2;
                        f3 = TimelineKeyframeEngine.ezDzCv6;
                        i15 = i4;
                    }
                } else {
                    arrayList15.add(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).QVd7WzeM * f4) & 4294967295L) | (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32)));
                    if (i22 > 0) {
                        int i24 = i22 - 1;
                        f2 = Float.valueOf((ETXmI(list3, f4, i24) * ((jpJVk) arrayList3.get(i24)).whjgU(1.0f)) + (((AXn6vn2N) list3.get(i24)).QVd7WzeM * f4));
                    } else {
                        f2 = null;
                    }
                    i4 = i15;
                    ArrayList krCyMP = vgE25n5N.krCyMP(new Float[]{f2, i22 < i4 ? Float.valueOf((ETXmI(list3, f4, i22) * ((jpJVk) arrayList3.get(i22)).whjgU(f3)) + (((AXn6vn2N) list3.get(i22)).QVd7WzeM * f4)) : null});
                    int size5 = krCyMP.size();
                    int i25 = 0;
                    while (i25 < size5) {
                        Object obj6 = krCyMP.get(i25);
                        i25++;
                        if (Math.abs(((Number) obj6).floatValue() - (((AXn6vn2N) list3.get(i22)).QVd7WzeM * f4)) > (Math.abs(((AXn6vn2N) list3.get(i22)).QVd7WzeM * f4) + 1.0f) * 1.0E-4f) {
                            arrayList16.add(new DataModel_yluye(new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(r19) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i22)).QVd7WzeM * f4) & 4294967295L))));
                            size5 = size5;
                            i25 = i25;
                            list7 = list7;
                        }
                    }
                    list2 = list7;
                }
                arrayList2 = arrayList15;
                i22++;
                arrayList15 = arrayList2;
                list7 = list2;
                f3 = TimelineKeyframeEngine.ezDzCv6;
                i15 = i4;
            }
            List list8 = list7;
            int i26 = i15;
            ArrayList arrayList17 = arrayList15;
            ArrayList arrayList18 = new ArrayList();
            boolean z5 = Math.abs(ETXmI(list3, f4, i14)) < 1.0E-6f;
            if (Ads_z) {
                if (jpjvk instanceof oXd3UsLWG) {
                    if (((oXd3UsLWG) jpjvk).ul9uLJUM <= 1) {
                        float yzolvGg2 = yzolvGg(uoL0jgaR, list3, f4, i14) * YjE2wtb2(jpjvk);
                        float yzolvGg3 = yzolvGg(uoL0jgaR, list3, f4, i14) * O6GpiiET(jpjvk);
                        list = list3;
                        arrayList18.add(new ZKIuYSfuQ(1, (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i14)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(yzolvGg2) & 4294967295L), (Float.floatToRawIntBits((QVd7WzeM(list, i14) * UI_r6.whjgU.f6rOkeW) + ((AXn6vn2N) list.get(i14)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(yzolvGg2) & 4294967295L), XcKdE5p6S.LjzdkTaiR));
                        int i27 = i14 + 1;
                        arrayList18.add(new ZKIuYSfuQ(2, (Float.floatToRawIntBits(((AXn6vn2N) list.get(i27)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(yzolvGg3) & 4294967295L), (Float.floatToRawIntBits(((AXn6vn2N) list.get(i27)).AAWjF6fH - (QVd7WzeM(list, i14) * (1.0f - UI_r6.ezDzCv6.f6rOkeW))) << 32) | (Float.floatToRawIntBits(yzolvGg3) & 4294967295L), tIm1TTabZ.nxY6Wnl));
                    }
                }
                list = list3;
                z2 = true;
                size = arrayList18.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList18.get(i2);
                    i2++;
                    arrayList6.add(Float.valueOf(Float.intBitsToFloat((int) (((ZKIuYSfuQ) obj7).ezDzCv6 & 4294967295L))));
                }
                if (Ads_z) {
                    arrayList6.add(Ads_f9);
                    if (uoL0jgaR.UgSSdblux) {
                        arrayList6.add(Float.valueOf(1.0f));
                    }
                }
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((EffectDef_p54LN8d.j8bBm6Bc(uoL0jgaR.ezDzCv6, ((AXn6vn2N) list.get(0)).AAWjF6fH, ((AXn6vn2N) list.get(i26)).AAWjF6fH) - ((AXn6vn2N) list.get(i14)).AAWjF6fH) / QVd7WzeM(list, i14), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                long floatToRawIntBits = (Float.floatToRawIntBits(!Ads_z ? kYyJL6z(jpjvk) ? 0.0f : yzolvGg(uoL0jgaR, list, f4, i14) * wG8XtF(jpjvk, j8bBm6Bc) : (ETXmI(list, f4, i14) * jpjvk.whjgU(j8bBm6Bc)) + (((AXn6vn2N) list.get(i14)).QVd7WzeM * f4)) & 4294967295L) | (Float.floatToRawIntBits(UI_r6) << 32);
                Float ofb4fG = BVWVeKmIb.ofb4fG(arrayList6);
                float floatValue2 = ofb4fG == null ? ofb4fG.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                Float KGq6Kc274 = BVWVeKmIb.KGq6Kc274(arrayList6);
                final PM1SZWfCC pM1SZWfCC = new PM1SZWfCC(list, i14, arrayList13, list8, arrayList14, arrayList17, arrayList16, arrayList18, floatToRawIntBits, floatValue2, KGq6Kc274 == null ? KGq6Kc274.floatValue() : 1.0f, z5, z2);
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(pM1SZWfCC, a9wpCYS);
                bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(uoL0jgaR, a9wpCYS);
                bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(jpjvk, a9wpCYS);
                bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
                bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(e3sj12I, a9wpCYS);
                NypfFTf = a9wpCYS.NypfFTf();
                obj = FIgRr.f6rOkeW;
                Object obj8 = NypfFTf;
                if (NypfFTf == obj) {
                    R2V4CfB r2V4CfB = new R2V4CfB();
                    r2V4CfB.ezDzCv6 = 1.0f;
                    r2V4CfB.ul9uLJUM = 1.0f;
                    r2V4CfB.UgSSdblux = 1.0f;
                    r2V4CfB.pCMOplmOO = 1.0f;
                    r2V4CfB.AAWjF6fH = 1.0f;
                    a9wpCYS.IlzY9q(r2V4CfB);
                    obj8 = r2V4CfB;
                }
                final R2V4CfB r2V4CfB2 = (R2V4CfB) obj8;
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == obj) {
                    NypfFTf2 = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
                }
                final DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf2;
                int i28 = i7 & 7168;
                z3 = i28 != 2048;
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (!z3 || NypfFTf3 == obj) {
                    NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
                NypfFTf4 = a9wpCYS.NypfFTf();
                if (NypfFTf4 != obj) {
                    NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(new DataModel_yluye(null, null));
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                final bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf4;
                bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(a9wpCYS.QVd7WzeM(RyRPy.ETXmI), a9wpCYS);
                float UgSSdblux = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
                final VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
                xxxBs8 whjgU4 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(xxxbs8, kw71SC.whjgU(10.0f)), XcKdE5p6S.AAWjF6fH, EffectDef_vg0.l844Z);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU4);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.tbvUv();
                } else {
                    a9wpCYS.ETXmI(oeH2scV0n);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                xxxBs8 resolveInnerCurveCanvasModifier = LandscapeIdlePanel.resolveInnerCurveCanvasModifier(K1RHrz.ezDzCv6);
                Boolean valueOf3 = Boolean.valueOf(Ads_z);
                HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.ADIKda(r2V4CfB2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | (i28 != 2048) | a9wpCYS.HFMOOd6dn(nxY6Wnl6) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.ul9uLJUM(UgSSdblux);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn) {
                    obj2 = obj;
                    if (NypfFTf6 != obj2) {
                        bcoboemnl = bcoboemnl2;
                        i3 = i28;
                        r12 = 0;
                        obj3 = NypfFTf6;
                        Ads_z4 = true;
                        xxxBs8 f6rOkeW = PoseTrack_xSvDYbMr.f6rOkeW(resolveInnerCurveCanvasModifier, valueOf3, (PointerInputEventHandler) obj3);
                        ADIKda = a9wpCYS.ADIKda(pM1SZWfCC) | a9wpCYS.ADIKda(r2V4CfB2) | ((i7 & 57344) == 16384 ? Ads_z4 : r12) | a9wpCYS.HFMOOd6dn(bcoboemnl) | (i3 == 2048 ? Ads_z4 : r12) | a9wpCYS.ADIKda(uoL0jgaR) | a9wpCYS.HFMOOd6dn(kYyJL6z) | a9wpCYS.ADIKda(clntcv2m);
                        NypfFTf5 = a9wpCYS.NypfFTf();
                        if (!ADIKda || NypfFTf5 == obj2) {
                            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
                            Object obj9 = new dLG4I() { // from class: M3M5rj
                                @Override // defpackage.dLG4I
                                public final Object invoke(Object obj10) {
                                    boolean z6;
                                    R2V4CfB r2V4CfB3;
                                    float f10;
                                    int i29;
                                    int i30;
                                    List list9;
                                    float f11;
                                    int i31;
                                    int i32;
                                    ArrayList arrayList19;
                                    int i33;
                                    int i34;
                                    ZKIuYSfuQ zKIuYSfuQ;
                                    long j4;
                                    UI_un0 un0Var;
                                    long j5;
                                    float f12;
                                    float f13;
                                    Timeline_UoL0jgaR uoL0jgaR2 = uoL0jgaR;
                                    float f14 = uoL0jgaR2.l844Z;
                                    boolean z7 = uoL0jgaR2.UgSSdblux;
                                    GH189hEdB gH189hEdB = (GH189hEdB) obj10;
                                    gH189hEdB.getClass();
                                    PM1SZWfCC pM1SZWfCC2 = PM1SZWfCC.this;
                                    List list10 = pM1SZWfCC2.f6rOkeW;
                                    long j6 = pM1SZWfCC2.ADIKda;
                                    ArrayList arrayList20 = pM1SZWfCC2.ezDzCv6;
                                    float f15 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list10)).AAWjF6fH;
                                    float f16 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(list10)).AAWjF6fH;
                                    float f17 = f16 - f15;
                                    if (f17 < 1.0f) {
                                        f17 = 1.0f;
                                    }
                                    float f18 = pM1SZWfCC2.AAWjF6fH;
                                    float f19 = pM1SZWfCC2.QVd7WzeM;
                                    float f20 = f19 - f18;
                                    float f21 = f20 < 1.0E-6f ? 1.0f : f20 * 0.1f;
                                    float f22 = f18 - f21;
                                    float f23 = f19 + f21;
                                    float JYycKj = gH189hEdB.JYycKj(12.0f);
                                    ArrayList arrayList21 = arrayList20;
                                    R2V4CfB r2V4CfB4 = r2V4CfB2;
                                    r2V4CfB4.f6rOkeW = JYycKj;
                                    r2V4CfB4.whjgU = gH189hEdB.JYycKj(34.0f);
                                    r2V4CfB4.ezDzCv6 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - (gH189hEdB.JYycKj(12.0f) * 2.0f);
                                    r2V4CfB4.ul9uLJUM = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - gH189hEdB.JYycKj(34.0f)) - gH189hEdB.JYycKj(12.0f);
                                    float f24 = f17 * 0.04f;
                                    r2V4CfB4.ADIKda = f15 - f24;
                                    r2V4CfB4.AAWjF6fH = f16 + f24;
                                    DataModel_yluye yluyeVar = (DataModel_yluye) e3sj12I.f6rOkeW.getValue();
                                    if (yluyeVar == null) {
                                        yluyeVar = new DataModel_yluye(Float.valueOf(r2V4CfB4.ADIKda), Float.valueOf(r2V4CfB4.AAWjF6fH));
                                    }
                                    float floatValue3 = ((Number) yluyeVar.ADIKda).floatValue();
                                    float floatValue4 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                    DataModel_yluye yluyeVar2 = (DataModel_yluye) bcoboemnl.getValue();
                                    if (yluyeVar2 == null) {
                                        yluyeVar2 = new DataModel_yluye(Float.valueOf(f22), Float.valueOf(f23));
                                    }
                                    float floatValue5 = ((Number) yluyeVar2.ADIKda).floatValue();
                                    float floatValue6 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                                    r2V4CfB4.l844Z = floatValue3;
                                    r2V4CfB4.UgSSdblux = floatValue4;
                                    r2V4CfB4.HFMOOd6dn = floatValue5;
                                    r2V4CfB4.pCMOplmOO = floatValue6;
                                    float f25 = r2V4CfB4.whjgU;
                                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                    int i35 = pM1SZWfCC2.whjgU;
                                    float whjgU5 = r2V4CfB4.whjgU(((AXn6vn2N) list10.get(i35)).AAWjF6fH);
                                    GH189hEdB gH189hEdB2 = gH189hEdB;
                                    int i36 = i35 + 1;
                                    GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.04f), (Float.floatToRawIntBits(whjgU5) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(r2V4CfB4.whjgU(((AXn6vn2N) list10.get(r13)).AAWjF6fH) - whjgU5) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    boolean z8 = Ads_z;
                                    if (z8 && z7 && floatValue6 > 4.0f) {
                                        float ezDzCv6 = r2V4CfB4.ezDzCv6(4.0f);
                                        float f26 = ezDzCv6 > intBitsToFloat ? intBitsToFloat : ezDzCv6;
                                        long j7 = XcKdE5p6S.JDp16;
                                        long ezDzCv62 = FLGa5.ezDzCv6(j7, 0.1f);
                                        long floatToRawIntBits2 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32));
                                        float f27 = f26 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f26;
                                        r2V4CfB3 = r2V4CfB4;
                                        long floatToRawIntBits3 = Float.floatToRawIntBits(intBitsToFloat2);
                                        z6 = z8;
                                        GH189hEdB.IexGxNR(gH189hEdB2, ezDzCv62, floatToRawIntBits2, (Float.floatToRawIntBits(f27) & 4294967295L) | (floatToRawIntBits3 << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        if (f26 > f25) {
                                            QM13DLl5f f6rOkeW2 = VflyhM.f6rOkeW(kYyJL6z, clntcv2m.DKrJny(), new k9aSAXlAz(j7, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
                                            long j8 = f6rOkeW2.ezDzCv6;
                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB2, f6rOkeW2, 0L, (Float.floatToRawIntBits((f26 - ((int) (j8 & 4294967295L))) - gH189hEdB2.JYycKj(2.0f)) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - ((int) (j8 >> 32))) - gH189hEdB2.JYycKj(6.0f)) << 32), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                        }
                                    } else {
                                        z6 = z8;
                                        r2V4CfB3 = r2V4CfB4;
                                    }
                                    float nccOKIk2y = Graphics_ucfY3hUbt.nccOKIk2y(floatValue6 - floatValue5, 4);
                                    float ceil = ((float) Math.ceil(floatValue5 / nccOKIk2y)) * nccOKIk2y;
                                    int i37 = 0;
                                    while (true) {
                                        f10 = 0.06f;
                                        i29 = 40;
                                        if (ceil > floatValue6) {
                                            break;
                                        }
                                        int i38 = i37 + 1;
                                        if (i37 >= 40) {
                                            break;
                                        }
                                        float ezDzCv63 = r2V4CfB3.ezDzCv6(ceil);
                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.06f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                        ceil += nccOKIk2y;
                                        i36 = i36;
                                        z6 = z6;
                                        r2V4CfB3 = r2V4CfB3;
                                        pM1SZWfCC2 = pM1SZWfCC2;
                                        i37 = i38;
                                    }
                                    int i39 = i36;
                                    boolean z9 = z6;
                                    R2V4CfB r2V4CfB5 = r2V4CfB3;
                                    PM1SZWfCC pM1SZWfCC3 = pM1SZWfCC2;
                                    float nccOKIk2y2 = Graphics_ucfY3hUbt.nccOKIk2y(floatValue4 - floatValue3, 5);
                                    float ceil2 = ((float) Math.ceil(floatValue3 / nccOKIk2y2)) * nccOKIk2y2;
                                    int i40 = 0;
                                    while (ceil2 <= floatValue4) {
                                        int i41 = i40 + 1;
                                        if (i40 >= i29) {
                                            break;
                                        }
                                        float whjgU6 = r2V4CfB5.whjgU(ceil2);
                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f10), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                        ceil2 += nccOKIk2y2;
                                        i40 = i41;
                                        i29 = i29;
                                        f10 = f10;
                                    }
                                    if (z9) {
                                        long j9 = FLGa5.l844Z;
                                        i30 = i39;
                                        list9 = list10;
                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.22f), (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                        if (z7) {
                                            f11 = 1.0f;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.35f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 472);
                                        } else {
                                            f11 = 1.0f;
                                        }
                                    } else {
                                        i30 = i39;
                                        list9 = list10;
                                        f11 = 1.0f;
                                    }
                                    if (z9) {
                                        i31 = i30;
                                        i32 = i35;
                                    } else {
                                        List list11 = list9;
                                        float whjgU7 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i35)).AAWjF6fH);
                                        int i42 = i30;
                                        float whjgU8 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i42)).AAWjF6fH);
                                        float ezDzCv64 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i35)).QVd7WzeM * f14);
                                        float ezDzCv65 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i42)).QVd7WzeM * f14);
                                        float min = Math.min(ezDzCv64, ezDzCv65);
                                        float max = Math.max(ezDzCv64, ezDzCv65) - min;
                                        GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.28f), (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(min) & 4294967295L), (Float.floatToRawIntBits(max) & 4294967295L) | (Float.floatToRawIntBits(whjgU8 - whjgU7) << 32), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(f11), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                                        DataModel_yluye yluyeVar3 = (DataModel_yluye) bcoboemnl3.getValue();
                                        Integer num = (Integer) yluyeVar3.ADIKda;
                                        Integer num2 = (Integer) yluyeVar3.AAWjF6fH;
                                        float JYycKj2 = gH189hEdB2.JYycKj(1.5f);
                                        if (num != null) {
                                            float f28 = num.intValue() == 0 ? whjgU7 : whjgU8;
                                            long j10 = XcKdE5p6S.LjzdkTaiR;
                                            long floatToRawIntBits4 = (Float.floatToRawIntBits(f28) << 32) | (Float.floatToRawIntBits(min) & 4294967295L);
                                            long floatToRawIntBits5 = Float.floatToRawIntBits(f28);
                                            int floatToRawIntBits6 = Float.floatToRawIntBits(min + max);
                                            f12 = ezDzCv64;
                                            f13 = ezDzCv65;
                                            i31 = i42;
                                            gH189hEdB2 = gH189hEdB2;
                                            i32 = i35;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, j10, floatToRawIntBits4, (floatToRawIntBits6 & 4294967295L) | (floatToRawIntBits5 << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                        } else {
                                            f12 = ezDzCv64;
                                            f13 = ezDzCv65;
                                            gH189hEdB2 = gH189hEdB2;
                                            i32 = i35;
                                            i31 = i42;
                                        }
                                        if (num2 != null) {
                                            float f29 = num2.intValue() == 0 ? f12 : f13;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), (Float.floatToRawIntBits(whjgU8) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                        }
                                    }
                                    PM1SZWfCC pM1SZWfCC4 = pM1SZWfCC3;
                                    Iterator it = pM1SZWfCC4.ul9uLJUM.iterator();
                                    while (it.hasNext()) {
                                        GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) it.next()), FLGa5.ezDzCv6(XcKdE5p6S.vnhhF08tq, 0.6f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                    }
                                    int size6 = arrayList21.size();
                                    int i43 = 0;
                                    int i44 = 0;
                                    while (true) {
                                        float f30 = 0.5f;
                                        if (i44 >= size6) {
                                            GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) arrayList21.get(i32)), FLGa5.l844Z, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                            ArrayList arrayList22 = pM1SZWfCC4.l844Z;
                                            int i45 = 0;
                                            for (int size7 = arrayList22.size(); i45 < size7; size7 = size7) {
                                                int i46 = i45 + 1;
                                                long f6rOkeW3 = r2V4CfB5.f6rOkeW(((GXIrryl0) arrayList22.get(i45)).f6rOkeW);
                                                int i47 = (int) (f6rOkeW3 >> 32);
                                                int i48 = (int) (f6rOkeW3 & 4294967295L);
                                                GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f30), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48) - gH189hEdB2.JYycKj(8.0f)) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                pM1SZWfCC4 = pM1SZWfCC4;
                                                i45 = i46;
                                                f30 = 0.5f;
                                                arrayList22 = arrayList22;
                                            }
                                            PM1SZWfCC pM1SZWfCC5 = pM1SZWfCC4;
                                            ArrayList arrayList23 = pM1SZWfCC5.HFMOOd6dn;
                                            int i49 = 0;
                                            for (int size8 = arrayList23.size(); i49 < size8; size8 = size8) {
                                                int i50 = i49 + 1;
                                                DataModel_yluye yluyeVar4 = (DataModel_yluye) arrayList23.get(i49);
                                                long j11 = ((GXIrryl0) yluyeVar4.ADIKda).f6rOkeW;
                                                long j12 = ((GXIrryl0) yluyeVar4.AAWjF6fH).f6rOkeW;
                                                long ezDzCv66 = FLGa5.ezDzCv6(FLGa5.l844Z, 0.3f);
                                                long f6rOkeW4 = r2V4CfB5.f6rOkeW(j11);
                                                long f6rOkeW5 = r2V4CfB5.f6rOkeW(j12);
                                                Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(2.0f), gH189hEdB2.JYycKj(2.0f)}, TimelineKeyframeEngine.ezDzCv6));
                                                gH189hEdB2 = gH189hEdB2;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB2, ezDzCv66, f6rOkeW4, f6rOkeW5, TimelineKeyframeEngine.ezDzCv6, 0, mwicn, TimelineKeyframeEngine.ezDzCv6, 472);
                                                i49 = i50;
                                                arrayList23 = arrayList23;
                                            }
                                            float whjgU9 = r2V4CfB5.whjgU(Float.intBitsToFloat((int) (j6 >> 32)));
                                            long j13 = XcKdE5p6S.LjzdkTaiR;
                                            int DataModel_i51 = i32;
                                            int UI_i52 = i31;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j13, 0.9f), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                            GH189hEdB.nRQYckxJL(gH189hEdB2, j13, gH189hEdB2.JYycKj(3.0f), r2V4CfB5.f6rOkeW(j6), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            ArrayList arrayList24 = pM1SZWfCC5.UgSSdblux;
                                            int size9 = arrayList24.size();
                                            int i53 = 0;
                                            int i54 = 0;
                                            while (i54 < size9) {
                                                Object obj11 = arrayList24.get(i54);
                                                int i55 = i54 + 1;
                                                int i56 = i53 + 1;
                                                if (i53 < 0) {
                                                    oq9Xze3p.Je7HgT();
                                                    throw null;
                                                }
                                                long f6rOkeW6 = r2V4CfB5.f6rOkeW(((GXIrryl0) obj11).f6rOkeW);
                                                int i57 = DataModel_i51;
                                                int i58 = UI_i52;
                                                long j14 = (i53 == i57 || i53 == i58) ? FLGa5.l844Z : XcKdE5p6S.vnhhF08tq;
                                                float JYycKj3 = gH189hEdB2.JYycKj(4.5f);
                                                float JYycKj4 = gH189hEdB2.JYycKj(1.5f);
                                                UI_un0 krCyMP2 = gH189hEdB2.krCyMP();
                                                long kYyJL6z2 = krCyMP2.kYyJL6z();
                                                krCyMP2.rGxYDgGQl().HFMOOd6dn();
                                                try {
                                                    ArrayList arrayList25 = arrayList24;
                                                    ((UI_UCRH6ME) krCyMP2.AAWjF6fH).kYyJL6z(f6rOkeW6, 45.0f);
                                                    long j15 = XcKdE5p6S.AAWjF6fH;
                                                    int i59 = size9;
                                                    float intBitsToFloat3 = (Float.intBitsToFloat((int) (f6rOkeW6 >> 32)) - JYycKj3) - JYycKj4;
                                                    float intBitsToFloat4 = (Float.intBitsToFloat((int) (f6rOkeW6 & 4294967295L)) - JYycKj3) - JYycKj4;
                                                    float f31 = (JYycKj3 + JYycKj4) * 2.0f;
                                                    un0Var = krCyMP2;
                                                    j5 = kYyJL6z2;
                                                    try {
                                                        GH189hEdB.IexGxNR(gH189hEdB2, j15, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f31) << 32) | (Float.floatToRawIntBits(f31) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                        float f32 = 2.0f * JYycKj3;
                                                        GH189hEdB.IexGxNR(gH189hEdB2, j14, (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) & 4294967295L), (Float.floatToRawIntBits(f32) & 4294967295L) | (Float.floatToRawIntBits(f32) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                        v9PYFr2V.kYyJL6z(un0Var, j5);
                                                        i54 = i55;
                                                        arrayList24 = arrayList25;
                                                        UI_i52 = i58;
                                                        i53 = i56;
                                                        DataModel_i51 = i57;
                                                        size9 = i59;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        v9PYFr2V.kYyJL6z(un0Var, j5);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    un0Var = krCyMP2;
                                                    j5 = kYyJL6z2;
                                                }
                                            }
                                            ArrayList arrayList26 = pM1SZWfCC5.pCMOplmOO;
                                            int size10 = arrayList26.size();
                                            int i60 = 0;
                                            while (i60 < size10) {
                                                Object obj12 = arrayList26.get(i60);
                                                int i61 = i60 + 1;
                                                ZKIuYSfuQ zKIuYSfuQ2 = (ZKIuYSfuQ) obj12;
                                                int i62 = zKIuYSfuQ2.f6rOkeW;
                                                long j16 = zKIuYSfuQ2.ezDzCv6;
                                                if (i62 != 3) {
                                                    arrayList19 = arrayList26;
                                                    i33 = size10;
                                                    zKIuYSfuQ = zKIuYSfuQ2;
                                                    i34 = i61;
                                                    j4 = j16;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(zKIuYSfuQ2.ul9uLJUM, 0.7f), r2V4CfB5.f6rOkeW(zKIuYSfuQ2.whjgU), r2V4CfB5.f6rOkeW(j16), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                } else {
                                                    arrayList19 = arrayList26;
                                                    i33 = size10;
                                                    i34 = i61;
                                                    zKIuYSfuQ = zKIuYSfuQ2;
                                                    j4 = j16;
                                                }
                                                EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB2, r2V4CfB5.f6rOkeW(j4), zKIuYSfuQ.ul9uLJUM, rdgezzxe.HFMOOd6dn() == zKIuYSfuQ.f6rOkeW);
                                                size10 = i33;
                                                i60 = i34;
                                                arrayList26 = arrayList19;
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                        ArrayList arrayList27 = arrayList21;
                                        Object obj13 = arrayList27.get(i44);
                                        int i63 = i44 + 1;
                                        int i64 = i43 + 1;
                                        if (i43 < 0) {
                                            oq9Xze3p.Je7HgT();
                                            throw null;
                                        }
                                        List list12 = (List) obj13;
                                        if (i43 != i32) {
                                            GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, list12), FLGa5.ezDzCv6(FLGa5.l844Z, 0.5f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                        }
                                        i44 = i63;
                                        i43 = i64;
                                        arrayList21 = arrayList27;
                                    }
                                }
                            };
                            a9wpCYS5.IlzY9q(obj9);
                            NypfFTf5 = obj9;
                            a9wpCYS3 = a9wpCYS5;
                        } else {
                            a9wpCYS3 = a9wpCYS;
                        }
                        EffectDef_wUzRf.f6rOkeW(f6rOkeW, (dLG4I) NypfFTf5, a9wpCYS3, r12);
                        BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
                        GDlMcAC gDlMcAC3 = gDlMcAC;
                        gDlMcAC3.whjgU(bJ6if9D7, a9wpCYS3, 54);
                        if (!Ads_z && z2) {
                            v6O74 = clntcv2m.x83PT3c();
                        } else if (Ads_z && z5) {
                            v6O74 = clntcv2m.v6O74();
                        } else {
                            str = null;
                            if (str == null) {
                                a9wpCYS3.rinpGNjq6(-2020326333);
                                PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
                                PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(Ag92vGOx1.f6rOkeW, DepthMeshTextureRenderer.yzolvGg), TimelineKeyframeEngine.ezDzCv6, 11.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, 9), XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS6, 24960, 24576, 245736);
                                a9wpCYS4 = a9wpCYS6;
                            } else {
                                a9wpCYS3.rinpGNjq6(-2054736519);
                                a9wpCYS4 = a9wpCYS3;
                            }
                            a9wpCYS4.VqSO4Lt(r12);
                            a9wpCYS4.VqSO4Lt(Ads_z4);
                            gDlMcAC2 = gDlMcAC3;
                            a9wpCYS2 = a9wpCYS4;
                        }
                        str = v6O74;
                        if (str == null) {
                        }
                        a9wpCYS4.VqSO4Lt(r12);
                        a9wpCYS4.VqSO4Lt(Ads_z4);
                        gDlMcAC2 = gDlMcAC3;
                        a9wpCYS2 = a9wpCYS4;
                    }
                } else {
                    obj2 = obj;
                }
                i3 = i28;
                Ads_z4 = true;
                r12 = 0;
                obj3 = new PoseTrack_s9NpIm(nxY6Wnl, r2V4CfB2, UgSSdblux, nxY6Wnl2, bcoboemnl2, rdgezzxe, nxY6Wnl3, Ads_z, nxY6Wnl6, nxY6Wnl4, bcoboemnl3, nxY6Wnl5);
                bcoboemnl = bcoboemnl2;
                a9wpCYS.IlzY9q(obj3);
                xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(resolveInnerCurveCanvasModifier, valueOf3, (PointerInputEventHandler) obj3);
                ADIKda = a9wpCYS.ADIKda(pM1SZWfCC) | a9wpCYS.ADIKda(r2V4CfB2) | ((i7 & 57344) == 16384 ? Ads_z4 : r12) | a9wpCYS.HFMOOd6dn(bcoboemnl) | (i3 == 2048 ? Ads_z4 : r12) | a9wpCYS.ADIKda(uoL0jgaR) | a9wpCYS.HFMOOd6dn(kYyJL6z) | a9wpCYS.ADIKda(clntcv2m);
                NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda) {
                }
                PoseTrack_A9wpCYS a9wpCYS52 = a9wpCYS;
                Object obj92 = new dLG4I() { // from class: M3M5rj
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj10) {
                        boolean z6;
                        R2V4CfB r2V4CfB3;
                        float f10;
                        int i29;
                        int i30;
                        List list9;
                        float f11;
                        int i31;
                        int i32;
                        ArrayList arrayList19;
                        int i33;
                        int i34;
                        ZKIuYSfuQ zKIuYSfuQ;
                        long j4;
                        UI_un0 un0Var;
                        long j5;
                        float f12;
                        float f13;
                        Timeline_UoL0jgaR uoL0jgaR2 = uoL0jgaR;
                        float f14 = uoL0jgaR2.l844Z;
                        boolean z7 = uoL0jgaR2.UgSSdblux;
                        GH189hEdB gH189hEdB = (GH189hEdB) obj10;
                        gH189hEdB.getClass();
                        PM1SZWfCC pM1SZWfCC2 = PM1SZWfCC.this;
                        List list10 = pM1SZWfCC2.f6rOkeW;
                        long j6 = pM1SZWfCC2.ADIKda;
                        ArrayList arrayList20 = pM1SZWfCC2.ezDzCv6;
                        float f15 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list10)).AAWjF6fH;
                        float f16 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(list10)).AAWjF6fH;
                        float f17 = f16 - f15;
                        if (f17 < 1.0f) {
                            f17 = 1.0f;
                        }
                        float f18 = pM1SZWfCC2.AAWjF6fH;
                        float f19 = pM1SZWfCC2.QVd7WzeM;
                        float f20 = f19 - f18;
                        float f21 = f20 < 1.0E-6f ? 1.0f : f20 * 0.1f;
                        float f22 = f18 - f21;
                        float f23 = f19 + f21;
                        float JYycKj = gH189hEdB.JYycKj(12.0f);
                        ArrayList arrayList21 = arrayList20;
                        R2V4CfB r2V4CfB4 = r2V4CfB2;
                        r2V4CfB4.f6rOkeW = JYycKj;
                        r2V4CfB4.whjgU = gH189hEdB.JYycKj(34.0f);
                        r2V4CfB4.ezDzCv6 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - (gH189hEdB.JYycKj(12.0f) * 2.0f);
                        r2V4CfB4.ul9uLJUM = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - gH189hEdB.JYycKj(34.0f)) - gH189hEdB.JYycKj(12.0f);
                        float f24 = f17 * 0.04f;
                        r2V4CfB4.ADIKda = f15 - f24;
                        r2V4CfB4.AAWjF6fH = f16 + f24;
                        DataModel_yluye yluyeVar = (DataModel_yluye) e3sj12I.f6rOkeW.getValue();
                        if (yluyeVar == null) {
                            yluyeVar = new DataModel_yluye(Float.valueOf(r2V4CfB4.ADIKda), Float.valueOf(r2V4CfB4.AAWjF6fH));
                        }
                        float floatValue3 = ((Number) yluyeVar.ADIKda).floatValue();
                        float floatValue4 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                        DataModel_yluye yluyeVar2 = (DataModel_yluye) bcoboemnl.getValue();
                        if (yluyeVar2 == null) {
                            yluyeVar2 = new DataModel_yluye(Float.valueOf(f22), Float.valueOf(f23));
                        }
                        float floatValue5 = ((Number) yluyeVar2.ADIKda).floatValue();
                        float floatValue6 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                        r2V4CfB4.l844Z = floatValue3;
                        r2V4CfB4.UgSSdblux = floatValue4;
                        r2V4CfB4.HFMOOd6dn = floatValue5;
                        r2V4CfB4.pCMOplmOO = floatValue6;
                        float f25 = r2V4CfB4.whjgU;
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                        int i35 = pM1SZWfCC2.whjgU;
                        float whjgU5 = r2V4CfB4.whjgU(((AXn6vn2N) list10.get(i35)).AAWjF6fH);
                        GH189hEdB gH189hEdB2 = gH189hEdB;
                        int i36 = i35 + 1;
                        GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.04f), (Float.floatToRawIntBits(whjgU5) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(r2V4CfB4.whjgU(((AXn6vn2N) list10.get(r13)).AAWjF6fH) - whjgU5) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        boolean z8 = Ads_z;
                        if (z8 && z7 && floatValue6 > 4.0f) {
                            float ezDzCv6 = r2V4CfB4.ezDzCv6(4.0f);
                            float f26 = ezDzCv6 > intBitsToFloat ? intBitsToFloat : ezDzCv6;
                            long j7 = XcKdE5p6S.JDp16;
                            long ezDzCv62 = FLGa5.ezDzCv6(j7, 0.1f);
                            long floatToRawIntBits2 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32));
                            float f27 = f26 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f26;
                            r2V4CfB3 = r2V4CfB4;
                            long floatToRawIntBits3 = Float.floatToRawIntBits(intBitsToFloat2);
                            z6 = z8;
                            GH189hEdB.IexGxNR(gH189hEdB2, ezDzCv62, floatToRawIntBits2, (Float.floatToRawIntBits(f27) & 4294967295L) | (floatToRawIntBits3 << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                            if (f26 > f25) {
                                QM13DLl5f f6rOkeW22 = VflyhM.f6rOkeW(kYyJL6z, clntcv2m.DKrJny(), new k9aSAXlAz(j7, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
                                long j8 = f6rOkeW22.ezDzCv6;
                                EffectDef_lpDEzQ097.v1apS(gH189hEdB2, f6rOkeW22, 0L, (Float.floatToRawIntBits((f26 - ((int) (j8 & 4294967295L))) - gH189hEdB2.JYycKj(2.0f)) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - ((int) (j8 >> 32))) - gH189hEdB2.JYycKj(6.0f)) << 32), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                            }
                        } else {
                            z6 = z8;
                            r2V4CfB3 = r2V4CfB4;
                        }
                        float nccOKIk2y = Graphics_ucfY3hUbt.nccOKIk2y(floatValue6 - floatValue5, 4);
                        float ceil = ((float) Math.ceil(floatValue5 / nccOKIk2y)) * nccOKIk2y;
                        int i37 = 0;
                        while (true) {
                            f10 = 0.06f;
                            i29 = 40;
                            if (ceil > floatValue6) {
                                break;
                            }
                            int i38 = i37 + 1;
                            if (i37 >= 40) {
                                break;
                            }
                            float ezDzCv63 = r2V4CfB3.ezDzCv6(ceil);
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.06f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            ceil += nccOKIk2y;
                            i36 = i36;
                            z6 = z6;
                            r2V4CfB3 = r2V4CfB3;
                            pM1SZWfCC2 = pM1SZWfCC2;
                            i37 = i38;
                        }
                        int i39 = i36;
                        boolean z9 = z6;
                        R2V4CfB r2V4CfB5 = r2V4CfB3;
                        PM1SZWfCC pM1SZWfCC3 = pM1SZWfCC2;
                        float nccOKIk2y2 = Graphics_ucfY3hUbt.nccOKIk2y(floatValue4 - floatValue3, 5);
                        float ceil2 = ((float) Math.ceil(floatValue3 / nccOKIk2y2)) * nccOKIk2y2;
                        int i40 = 0;
                        while (ceil2 <= floatValue4) {
                            int i41 = i40 + 1;
                            if (i40 >= i29) {
                                break;
                            }
                            float whjgU6 = r2V4CfB5.whjgU(ceil2);
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f10), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            ceil2 += nccOKIk2y2;
                            i40 = i41;
                            i29 = i29;
                            f10 = f10;
                        }
                        if (z9) {
                            long j9 = FLGa5.l844Z;
                            i30 = i39;
                            list9 = list10;
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.22f), (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            if (z7) {
                                f11 = 1.0f;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.35f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 472);
                            } else {
                                f11 = 1.0f;
                            }
                        } else {
                            i30 = i39;
                            list9 = list10;
                            f11 = 1.0f;
                        }
                        if (z9) {
                            i31 = i30;
                            i32 = i35;
                        } else {
                            List list11 = list9;
                            float whjgU7 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i35)).AAWjF6fH);
                            int i42 = i30;
                            float whjgU8 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i42)).AAWjF6fH);
                            float ezDzCv64 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i35)).QVd7WzeM * f14);
                            float ezDzCv65 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i42)).QVd7WzeM * f14);
                            float min = Math.min(ezDzCv64, ezDzCv65);
                            float max = Math.max(ezDzCv64, ezDzCv65) - min;
                            GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.28f), (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(min) & 4294967295L), (Float.floatToRawIntBits(max) & 4294967295L) | (Float.floatToRawIntBits(whjgU8 - whjgU7) << 32), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(f11), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                            DataModel_yluye yluyeVar3 = (DataModel_yluye) bcoboemnl3.getValue();
                            Integer num = (Integer) yluyeVar3.ADIKda;
                            Integer num2 = (Integer) yluyeVar3.AAWjF6fH;
                            float JYycKj2 = gH189hEdB2.JYycKj(1.5f);
                            if (num != null) {
                                float f28 = num.intValue() == 0 ? whjgU7 : whjgU8;
                                long j10 = XcKdE5p6S.LjzdkTaiR;
                                long floatToRawIntBits4 = (Float.floatToRawIntBits(f28) << 32) | (Float.floatToRawIntBits(min) & 4294967295L);
                                long floatToRawIntBits5 = Float.floatToRawIntBits(f28);
                                int floatToRawIntBits6 = Float.floatToRawIntBits(min + max);
                                f12 = ezDzCv64;
                                f13 = ezDzCv65;
                                i31 = i42;
                                gH189hEdB2 = gH189hEdB2;
                                i32 = i35;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, j10, floatToRawIntBits4, (floatToRawIntBits6 & 4294967295L) | (floatToRawIntBits5 << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            } else {
                                f12 = ezDzCv64;
                                f13 = ezDzCv65;
                                gH189hEdB2 = gH189hEdB2;
                                i32 = i35;
                                i31 = i42;
                            }
                            if (num2 != null) {
                                float f29 = num2.intValue() == 0 ? f12 : f13;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), (Float.floatToRawIntBits(whjgU8) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            }
                        }
                        PM1SZWfCC pM1SZWfCC4 = pM1SZWfCC3;
                        Iterator it = pM1SZWfCC4.ul9uLJUM.iterator();
                        while (it.hasNext()) {
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) it.next()), FLGa5.ezDzCv6(XcKdE5p6S.vnhhF08tq, 0.6f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                        }
                        int size6 = arrayList21.size();
                        int i43 = 0;
                        int i44 = 0;
                        while (true) {
                            float f30 = 0.5f;
                            if (i44 >= size6) {
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) arrayList21.get(i32)), FLGa5.l844Z, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                ArrayList arrayList22 = pM1SZWfCC4.l844Z;
                                int i45 = 0;
                                for (int size7 = arrayList22.size(); i45 < size7; size7 = size7) {
                                    int i46 = i45 + 1;
                                    long f6rOkeW3 = r2V4CfB5.f6rOkeW(((GXIrryl0) arrayList22.get(i45)).f6rOkeW);
                                    int i47 = (int) (f6rOkeW3 >> 32);
                                    int i48 = (int) (f6rOkeW3 & 4294967295L);
                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f30), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48) - gH189hEdB2.JYycKj(8.0f)) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    pM1SZWfCC4 = pM1SZWfCC4;
                                    i45 = i46;
                                    f30 = 0.5f;
                                    arrayList22 = arrayList22;
                                }
                                PM1SZWfCC pM1SZWfCC5 = pM1SZWfCC4;
                                ArrayList arrayList23 = pM1SZWfCC5.HFMOOd6dn;
                                int i49 = 0;
                                for (int size8 = arrayList23.size(); i49 < size8; size8 = size8) {
                                    int i50 = i49 + 1;
                                    DataModel_yluye yluyeVar4 = (DataModel_yluye) arrayList23.get(i49);
                                    long j11 = ((GXIrryl0) yluyeVar4.ADIKda).f6rOkeW;
                                    long j12 = ((GXIrryl0) yluyeVar4.AAWjF6fH).f6rOkeW;
                                    long ezDzCv66 = FLGa5.ezDzCv6(FLGa5.l844Z, 0.3f);
                                    long f6rOkeW4 = r2V4CfB5.f6rOkeW(j11);
                                    long f6rOkeW5 = r2V4CfB5.f6rOkeW(j12);
                                    Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(2.0f), gH189hEdB2.JYycKj(2.0f)}, TimelineKeyframeEngine.ezDzCv6));
                                    gH189hEdB2 = gH189hEdB2;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, ezDzCv66, f6rOkeW4, f6rOkeW5, TimelineKeyframeEngine.ezDzCv6, 0, mwicn, TimelineKeyframeEngine.ezDzCv6, 472);
                                    i49 = i50;
                                    arrayList23 = arrayList23;
                                }
                                float whjgU9 = r2V4CfB5.whjgU(Float.intBitsToFloat((int) (j6 >> 32)));
                                long j13 = XcKdE5p6S.LjzdkTaiR;
                                int DataModel_i51 = i32;
                                int UI_i52 = i31;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j13, 0.9f), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                GH189hEdB.nRQYckxJL(gH189hEdB2, j13, gH189hEdB2.JYycKj(3.0f), r2V4CfB5.f6rOkeW(j6), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                ArrayList arrayList24 = pM1SZWfCC5.UgSSdblux;
                                int size9 = arrayList24.size();
                                int i53 = 0;
                                int i54 = 0;
                                while (i54 < size9) {
                                    Object obj11 = arrayList24.get(i54);
                                    int i55 = i54 + 1;
                                    int i56 = i53 + 1;
                                    if (i53 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    long f6rOkeW6 = r2V4CfB5.f6rOkeW(((GXIrryl0) obj11).f6rOkeW);
                                    int i57 = DataModel_i51;
                                    int i58 = UI_i52;
                                    long j14 = (i53 == i57 || i53 == i58) ? FLGa5.l844Z : XcKdE5p6S.vnhhF08tq;
                                    float JYycKj3 = gH189hEdB2.JYycKj(4.5f);
                                    float JYycKj4 = gH189hEdB2.JYycKj(1.5f);
                                    UI_un0 krCyMP2 = gH189hEdB2.krCyMP();
                                    long kYyJL6z2 = krCyMP2.kYyJL6z();
                                    krCyMP2.rGxYDgGQl().HFMOOd6dn();
                                    try {
                                        ArrayList arrayList25 = arrayList24;
                                        ((UI_UCRH6ME) krCyMP2.AAWjF6fH).kYyJL6z(f6rOkeW6, 45.0f);
                                        long j15 = XcKdE5p6S.AAWjF6fH;
                                        int i59 = size9;
                                        float intBitsToFloat3 = (Float.intBitsToFloat((int) (f6rOkeW6 >> 32)) - JYycKj3) - JYycKj4;
                                        float intBitsToFloat4 = (Float.intBitsToFloat((int) (f6rOkeW6 & 4294967295L)) - JYycKj3) - JYycKj4;
                                        float f31 = (JYycKj3 + JYycKj4) * 2.0f;
                                        un0Var = krCyMP2;
                                        j5 = kYyJL6z2;
                                        try {
                                            GH189hEdB.IexGxNR(gH189hEdB2, j15, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f31) << 32) | (Float.floatToRawIntBits(f31) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            float f32 = 2.0f * JYycKj3;
                                            GH189hEdB.IexGxNR(gH189hEdB2, j14, (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) & 4294967295L), (Float.floatToRawIntBits(f32) & 4294967295L) | (Float.floatToRawIntBits(f32) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            v9PYFr2V.kYyJL6z(un0Var, j5);
                                            i54 = i55;
                                            arrayList24 = arrayList25;
                                            UI_i52 = i58;
                                            i53 = i56;
                                            DataModel_i51 = i57;
                                            size9 = i59;
                                        } catch (Throwable th) {
                                            th = th;
                                            v9PYFr2V.kYyJL6z(un0Var, j5);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        un0Var = krCyMP2;
                                        j5 = kYyJL6z2;
                                    }
                                }
                                ArrayList arrayList26 = pM1SZWfCC5.pCMOplmOO;
                                int size10 = arrayList26.size();
                                int i60 = 0;
                                while (i60 < size10) {
                                    Object obj12 = arrayList26.get(i60);
                                    int i61 = i60 + 1;
                                    ZKIuYSfuQ zKIuYSfuQ2 = (ZKIuYSfuQ) obj12;
                                    int i62 = zKIuYSfuQ2.f6rOkeW;
                                    long j16 = zKIuYSfuQ2.ezDzCv6;
                                    if (i62 != 3) {
                                        arrayList19 = arrayList26;
                                        i33 = size10;
                                        zKIuYSfuQ = zKIuYSfuQ2;
                                        i34 = i61;
                                        j4 = j16;
                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(zKIuYSfuQ2.ul9uLJUM, 0.7f), r2V4CfB5.f6rOkeW(zKIuYSfuQ2.whjgU), r2V4CfB5.f6rOkeW(j16), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    } else {
                                        arrayList19 = arrayList26;
                                        i33 = size10;
                                        i34 = i61;
                                        zKIuYSfuQ = zKIuYSfuQ2;
                                        j4 = j16;
                                    }
                                    EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB2, r2V4CfB5.f6rOkeW(j4), zKIuYSfuQ.ul9uLJUM, rdgezzxe.HFMOOd6dn() == zKIuYSfuQ.f6rOkeW);
                                    size10 = i33;
                                    i60 = i34;
                                    arrayList26 = arrayList19;
                                }
                                return RHta768t.f6rOkeW;
                            }
                            ArrayList arrayList27 = arrayList21;
                            Object obj13 = arrayList27.get(i44);
                            int i63 = i44 + 1;
                            int i64 = i43 + 1;
                            if (i43 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            List list12 = (List) obj13;
                            if (i43 != i32) {
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, list12), FLGa5.ezDzCv6(FLGa5.l844Z, 0.5f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                            }
                            i44 = i63;
                            i43 = i64;
                            arrayList21 = arrayList27;
                        }
                    }
                };
                a9wpCYS52.IlzY9q(obj92);
                NypfFTf5 = obj92;
                a9wpCYS3 = a9wpCYS52;
                EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf5, a9wpCYS3, r12);
                BJ6if9D7 bJ6if9D72 = BJ6if9D7.f6rOkeW;
                GDlMcAC gDlMcAC32 = gDlMcAC;
                gDlMcAC32.whjgU(bJ6if9D72, a9wpCYS3, 54);
                if (!Ads_z) {
                }
                if (Ads_z) {
                }
                str = null;
                if (str == null) {
                }
                a9wpCYS4.VqSO4Lt(r12);
                a9wpCYS4.VqSO4Lt(Ads_z4);
                gDlMcAC2 = gDlMcAC32;
                a9wpCYS2 = a9wpCYS4;
            } else {
                if (jpjvk instanceof oXd3UsLWG) {
                    float f10 = ((AXn6vn2N) list3.get(i14)).AAWjF6fH;
                    oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
                    eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
                    eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
                    arrayList18.add(new ZKIuYSfuQ(1, (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i14)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i14)).QVd7WzeM * f4) & 4294967295L), (Float.floatToRawIntBits((QVd7WzeM(list3, i14) * en7m3vla2.f6rOkeW) + f10) << 32) | (Float.floatToRawIntBits((ETXmI(list3, f4, i14) * en7m3vla2.whjgU) + (((AXn6vn2N) list3.get(i14)).QVd7WzeM * f4)) & 4294967295L), XcKdE5p6S.LjzdkTaiR));
                    int i29 = i14 + 1;
                    arrayList18.add(new ZKIuYSfuQ(2, (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i29)).AAWjF6fH) << 32) | (Float.floatToRawIntBits(((AXn6vn2N) list3.get(i29)).QVd7WzeM * f4) & 4294967295L), (Float.floatToRawIntBits((QVd7WzeM(list3, i14) * en7m3vla.f6rOkeW) + ((AXn6vn2N) list3.get(i14)).AAWjF6fH) << 32) | (Float.floatToRawIntBits((ETXmI(list3, f4, i14) * en7m3vla.whjgU) + (((AXn6vn2N) list3.get(i14)).QVd7WzeM * f4)) & 4294967295L), tIm1TTabZ.nxY6Wnl));
                } else {
                    if (!(jpjvk instanceof IUa3s0Q0v)) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                    List list9 = pZuL4W.f6rOkeW;
                    IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
                    if (pZuL4W.ezDzCv6(iUa3s0Q0v.whjgU, iUa3s0Q0v.ezDzCv6) != null) {
                        long floatToRawIntBits2 = (Float.floatToRawIntBits((QVd7WzeM(list3, i14) * ((Number) UI_r6.ADIKda).floatValue()) + ((AXn6vn2N) list3.get(i14)).AAWjF6fH) << 32) | (Float.floatToRawIntBits((ETXmI(list3, f4, i14) * ((Number) UI_r6.AAWjF6fH).floatValue()) + (((AXn6vn2N) list3.get(i14)).QVd7WzeM * f4)) & 4294967295L);
                        arrayList18.add(new ZKIuYSfuQ(3, floatToRawIntBits2, floatToRawIntBits2, XcKdE5p6S.LjzdkTaiR));
                    }
                }
                list = list3;
            }
            z2 = false;
            size = arrayList18.size();
            i2 = 0;
            while (i2 < size) {
            }
            if (Ads_z) {
            }
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc((EffectDef_p54LN8d.j8bBm6Bc(uoL0jgaR.ezDzCv6, ((AXn6vn2N) list.get(0)).AAWjF6fH, ((AXn6vn2N) list.get(i26)).AAWjF6fH) - ((AXn6vn2N) list.get(i14)).AAWjF6fH) / QVd7WzeM(list, i14), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            long floatToRawIntBits3 = (Float.floatToRawIntBits(!Ads_z ? kYyJL6z(jpjvk) ? 0.0f : yzolvGg(uoL0jgaR, list, f4, i14) * wG8XtF(jpjvk, j8bBm6Bc2) : (ETXmI(list, f4, i14) * jpjvk.whjgU(j8bBm6Bc2)) + (((AXn6vn2N) list.get(i14)).QVd7WzeM * f4)) & 4294967295L) | (Float.floatToRawIntBits(UI_r6) << 32);
            Float ofb4fG2 = BVWVeKmIb.ofb4fG(arrayList6);
            if (ofb4fG2 == null) {
            }
            Float KGq6Kc2742 = BVWVeKmIb.KGq6Kc274(arrayList6);
            final PM1SZWfCC pM1SZWfCC2 = new PM1SZWfCC(list, i14, arrayList13, list8, arrayList14, arrayList17, arrayList16, arrayList18, floatToRawIntBits3, floatValue2, KGq6Kc2742 == null ? KGq6Kc2742.floatValue() : 1.0f, z5, z2);
            bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(pM1SZWfCC2, a9wpCYS);
            bcOBOeMNL nxY6Wnl22 = EffectDef_lpDEzQ097.nxY6Wnl(uoL0jgaR, a9wpCYS);
            bcOBOeMNL nxY6Wnl32 = EffectDef_lpDEzQ097.nxY6Wnl(jpjvk, a9wpCYS);
            bcOBOeMNL nxY6Wnl42 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl52 = EffectDef_lpDEzQ097.nxY6Wnl(e3sj12I, a9wpCYS);
            NypfFTf = a9wpCYS.NypfFTf();
            obj = FIgRr.f6rOkeW;
            Object obj82 = NypfFTf;
            if (NypfFTf == obj) {
            }
            final R2V4CfB r2V4CfB22 = (R2V4CfB) obj82;
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
            }
            final DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) NypfFTf2;
            int i282 = i7 & 7168;
            if (i282 != 2048) {
            }
            NypfFTf3 = a9wpCYS.NypfFTf();
            if (!z3) {
            }
            NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS.IlzY9q(NypfFTf3);
            bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) NypfFTf3;
            NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 != obj) {
            }
            final bcOBOeMNL bcoboemnl32 = (bcOBOeMNL) NypfFTf4;
            bcOBOeMNL nxY6Wnl62 = EffectDef_lpDEzQ097.nxY6Wnl(a9wpCYS.QVd7WzeM(RyRPy.ETXmI), a9wpCYS);
            float UgSSdblux2 = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            final VflyhM kYyJL6z2 = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            xxxBs8 whjgU42 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(xxxbs8, kw71SC.whjgU(10.0f)), XcKdE5p6S.AAWjF6fH, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg42 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU42);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg42);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH2);
            xxxBs8 resolveInnerCurveCanvasModifier2 = LandscapeIdlePanel.resolveInnerCurveCanvasModifier(K1RHrz.ezDzCv6);
            Boolean valueOf32 = Boolean.valueOf(Ads_z);
            HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl7) | a9wpCYS.HFMOOd6dn(nxY6Wnl22) | a9wpCYS.ADIKda(r2V4CfB22) | a9wpCYS.HFMOOd6dn(nxY6Wnl32) | (i282 != 2048) | a9wpCYS.HFMOOd6dn(nxY6Wnl62) | a9wpCYS.HFMOOd6dn(nxY6Wnl42) | a9wpCYS.HFMOOd6dn(nxY6Wnl52) | a9wpCYS.HFMOOd6dn(bcoboemnl22) | a9wpCYS.ul9uLJUM(UgSSdblux2);
            Object NypfFTf62 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn) {
            }
            i3 = i282;
            Ads_z4 = true;
            r12 = 0;
            obj3 = new PoseTrack_s9NpIm(nxY6Wnl7, r2V4CfB22, UgSSdblux2, nxY6Wnl22, bcoboemnl22, rdgezzxe2, nxY6Wnl32, Ads_z, nxY6Wnl62, nxY6Wnl42, bcoboemnl32, nxY6Wnl52);
            bcoboemnl = bcoboemnl22;
            a9wpCYS.IlzY9q(obj3);
            xxxBs8 f6rOkeW22 = PoseTrack_xSvDYbMr.f6rOkeW(resolveInnerCurveCanvasModifier2, valueOf32, (PointerInputEventHandler) obj3);
            ADIKda = a9wpCYS.ADIKda(pM1SZWfCC2) | a9wpCYS.ADIKda(r2V4CfB22) | ((i7 & 57344) == 16384 ? Ads_z4 : r12) | a9wpCYS.HFMOOd6dn(bcoboemnl) | (i3 == 2048 ? Ads_z4 : r12) | a9wpCYS.ADIKda(uoL0jgaR) | a9wpCYS.HFMOOd6dn(kYyJL6z2) | a9wpCYS.ADIKda(clntcv2m);
            NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda) {
            }
            PoseTrack_A9wpCYS a9wpCYS522 = a9wpCYS;
            Object obj922 = new dLG4I() { // from class: M3M5rj
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj10) {
                    boolean z6;
                    R2V4CfB r2V4CfB3;
                    float f102;
                    int i292;
                    int i30;
                    List list92;
                    float f11;
                    int i31;
                    int i32;
                    ArrayList arrayList19;
                    int i33;
                    int i34;
                    ZKIuYSfuQ zKIuYSfuQ;
                    long j4;
                    UI_un0 un0Var;
                    long j5;
                    float f12;
                    float f13;
                    Timeline_UoL0jgaR uoL0jgaR2 = uoL0jgaR;
                    float f14 = uoL0jgaR2.l844Z;
                    boolean z7 = uoL0jgaR2.UgSSdblux;
                    GH189hEdB gH189hEdB = (GH189hEdB) obj10;
                    gH189hEdB.getClass();
                    PM1SZWfCC pM1SZWfCC22 = PM1SZWfCC.this;
                    List list10 = pM1SZWfCC22.f6rOkeW;
                    long j6 = pM1SZWfCC22.ADIKda;
                    ArrayList arrayList20 = pM1SZWfCC22.ezDzCv6;
                    float f15 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list10)).AAWjF6fH;
                    float f16 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(list10)).AAWjF6fH;
                    float f17 = f16 - f15;
                    if (f17 < 1.0f) {
                        f17 = 1.0f;
                    }
                    float f18 = pM1SZWfCC22.AAWjF6fH;
                    float f19 = pM1SZWfCC22.QVd7WzeM;
                    float f20 = f19 - f18;
                    float f21 = f20 < 1.0E-6f ? 1.0f : f20 * 0.1f;
                    float f22 = f18 - f21;
                    float f23 = f19 + f21;
                    float JYycKj = gH189hEdB.JYycKj(12.0f);
                    ArrayList arrayList21 = arrayList20;
                    R2V4CfB r2V4CfB4 = r2V4CfB22;
                    r2V4CfB4.f6rOkeW = JYycKj;
                    r2V4CfB4.whjgU = gH189hEdB.JYycKj(34.0f);
                    r2V4CfB4.ezDzCv6 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - (gH189hEdB.JYycKj(12.0f) * 2.0f);
                    r2V4CfB4.ul9uLJUM = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - gH189hEdB.JYycKj(34.0f)) - gH189hEdB.JYycKj(12.0f);
                    float f24 = f17 * 0.04f;
                    r2V4CfB4.ADIKda = f15 - f24;
                    r2V4CfB4.AAWjF6fH = f16 + f24;
                    DataModel_yluye yluyeVar = (DataModel_yluye) e3sj12I.f6rOkeW.getValue();
                    if (yluyeVar == null) {
                        yluyeVar = new DataModel_yluye(Float.valueOf(r2V4CfB4.ADIKda), Float.valueOf(r2V4CfB4.AAWjF6fH));
                    }
                    float floatValue3 = ((Number) yluyeVar.ADIKda).floatValue();
                    float floatValue4 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) bcoboemnl.getValue();
                    if (yluyeVar2 == null) {
                        yluyeVar2 = new DataModel_yluye(Float.valueOf(f22), Float.valueOf(f23));
                    }
                    float floatValue5 = ((Number) yluyeVar2.ADIKda).floatValue();
                    float floatValue6 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                    r2V4CfB4.l844Z = floatValue3;
                    r2V4CfB4.UgSSdblux = floatValue4;
                    r2V4CfB4.HFMOOd6dn = floatValue5;
                    r2V4CfB4.pCMOplmOO = floatValue6;
                    float f25 = r2V4CfB4.whjgU;
                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                    int i35 = pM1SZWfCC22.whjgU;
                    float whjgU5 = r2V4CfB4.whjgU(((AXn6vn2N) list10.get(i35)).AAWjF6fH);
                    GH189hEdB gH189hEdB2 = gH189hEdB;
                    int i36 = i35 + 1;
                    GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.04f), (Float.floatToRawIntBits(whjgU5) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(r2V4CfB4.whjgU(((AXn6vn2N) list10.get(r13)).AAWjF6fH) - whjgU5) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                    boolean z8 = Ads_z;
                    if (z8 && z7 && floatValue6 > 4.0f) {
                        float ezDzCv6 = r2V4CfB4.ezDzCv6(4.0f);
                        float f26 = ezDzCv6 > intBitsToFloat ? intBitsToFloat : ezDzCv6;
                        long j7 = XcKdE5p6S.JDp16;
                        long ezDzCv62 = FLGa5.ezDzCv6(j7, 0.1f);
                        long floatToRawIntBits22 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32));
                        float f27 = f26 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f26;
                        r2V4CfB3 = r2V4CfB4;
                        long floatToRawIntBits32 = Float.floatToRawIntBits(intBitsToFloat2);
                        z6 = z8;
                        GH189hEdB.IexGxNR(gH189hEdB2, ezDzCv62, floatToRawIntBits22, (Float.floatToRawIntBits(f27) & 4294967295L) | (floatToRawIntBits32 << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        if (f26 > f25) {
                            QM13DLl5f f6rOkeW222 = VflyhM.f6rOkeW(kYyJL6z2, clntcv2m.DKrJny(), new k9aSAXlAz(j7, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
                            long j8 = f6rOkeW222.ezDzCv6;
                            EffectDef_lpDEzQ097.v1apS(gH189hEdB2, f6rOkeW222, 0L, (Float.floatToRawIntBits((f26 - ((int) (j8 & 4294967295L))) - gH189hEdB2.JYycKj(2.0f)) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - ((int) (j8 >> 32))) - gH189hEdB2.JYycKj(6.0f)) << 32), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                        }
                    } else {
                        z6 = z8;
                        r2V4CfB3 = r2V4CfB4;
                    }
                    float nccOKIk2y = Graphics_ucfY3hUbt.nccOKIk2y(floatValue6 - floatValue5, 4);
                    float ceil = ((float) Math.ceil(floatValue5 / nccOKIk2y)) * nccOKIk2y;
                    int i37 = 0;
                    while (true) {
                        f102 = 0.06f;
                        i292 = 40;
                        if (ceil > floatValue6) {
                            break;
                        }
                        int i38 = i37 + 1;
                        if (i37 >= 40) {
                            break;
                        }
                        float ezDzCv63 = r2V4CfB3.ezDzCv6(ceil);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.06f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                        ceil += nccOKIk2y;
                        i36 = i36;
                        z6 = z6;
                        r2V4CfB3 = r2V4CfB3;
                        pM1SZWfCC22 = pM1SZWfCC22;
                        i37 = i38;
                    }
                    int i39 = i36;
                    boolean z9 = z6;
                    R2V4CfB r2V4CfB5 = r2V4CfB3;
                    PM1SZWfCC pM1SZWfCC3 = pM1SZWfCC22;
                    float nccOKIk2y2 = Graphics_ucfY3hUbt.nccOKIk2y(floatValue4 - floatValue3, 5);
                    float ceil2 = ((float) Math.ceil(floatValue3 / nccOKIk2y2)) * nccOKIk2y2;
                    int i40 = 0;
                    while (ceil2 <= floatValue4) {
                        int i41 = i40 + 1;
                        if (i40 >= i292) {
                            break;
                        }
                        float whjgU6 = r2V4CfB5.whjgU(ceil2);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f102), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU6) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                        ceil2 += nccOKIk2y2;
                        i40 = i41;
                        i292 = i292;
                        f102 = f102;
                    }
                    if (z9) {
                        long j9 = FLGa5.l844Z;
                        i30 = i39;
                        list92 = list10;
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.22f), (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(TimelineKeyframeEngine.ezDzCv6)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                        if (z7) {
                            f11 = 1.0f;
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j9, 0.35f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(r2V4CfB5.ezDzCv6(1.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 472);
                        } else {
                            f11 = 1.0f;
                        }
                    } else {
                        i30 = i39;
                        list92 = list10;
                        f11 = 1.0f;
                    }
                    if (z9) {
                        i31 = i30;
                        i32 = i35;
                    } else {
                        List list11 = list92;
                        float whjgU7 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i35)).AAWjF6fH);
                        int i42 = i30;
                        float whjgU8 = r2V4CfB5.whjgU(((AXn6vn2N) list11.get(i42)).AAWjF6fH);
                        float ezDzCv64 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i35)).QVd7WzeM * f14);
                        float ezDzCv65 = r2V4CfB5.ezDzCv6(((AXn6vn2N) list11.get(i42)).QVd7WzeM * f14);
                        float min = Math.min(ezDzCv64, ezDzCv65);
                        float max = Math.max(ezDzCv64, ezDzCv65) - min;
                        GH189hEdB.IexGxNR(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, 0.28f), (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(min) & 4294967295L), (Float.floatToRawIntBits(max) & 4294967295L) | (Float.floatToRawIntBits(whjgU8 - whjgU7) << 32), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(f11), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        DataModel_yluye yluyeVar3 = (DataModel_yluye) bcoboemnl32.getValue();
                        Integer num = (Integer) yluyeVar3.ADIKda;
                        Integer num2 = (Integer) yluyeVar3.AAWjF6fH;
                        float JYycKj2 = gH189hEdB2.JYycKj(1.5f);
                        if (num != null) {
                            float f28 = num.intValue() == 0 ? whjgU7 : whjgU8;
                            long j10 = XcKdE5p6S.LjzdkTaiR;
                            long floatToRawIntBits4 = (Float.floatToRawIntBits(f28) << 32) | (Float.floatToRawIntBits(min) & 4294967295L);
                            long floatToRawIntBits5 = Float.floatToRawIntBits(f28);
                            int floatToRawIntBits6 = Float.floatToRawIntBits(min + max);
                            f12 = ezDzCv64;
                            f13 = ezDzCv65;
                            i31 = i42;
                            gH189hEdB2 = gH189hEdB2;
                            i32 = i35;
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, j10, floatToRawIntBits4, (floatToRawIntBits6 & 4294967295L) | (floatToRawIntBits5 << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        } else {
                            f12 = ezDzCv64;
                            f13 = ezDzCv65;
                            gH189hEdB2 = gH189hEdB2;
                            i32 = i35;
                            i31 = i42;
                        }
                        if (num2 != null) {
                            float f29 = num2.intValue() == 0 ? f12 : f13;
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(whjgU7) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), (Float.floatToRawIntBits(whjgU8) << 32) | (Float.floatToRawIntBits(f29) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        }
                    }
                    PM1SZWfCC pM1SZWfCC4 = pM1SZWfCC3;
                    Iterator it = pM1SZWfCC4.ul9uLJUM.iterator();
                    while (it.hasNext()) {
                        GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) it.next()), FLGa5.ezDzCv6(XcKdE5p6S.vnhhF08tq, 0.6f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                    }
                    int size6 = arrayList21.size();
                    int i43 = 0;
                    int i44 = 0;
                    while (true) {
                        float f30 = 0.5f;
                        if (i44 >= size6) {
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, (List) arrayList21.get(i32)), FLGa5.l844Z, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                            ArrayList arrayList22 = pM1SZWfCC4.l844Z;
                            int i45 = 0;
                            for (int size7 = arrayList22.size(); i45 < size7; size7 = size7) {
                                int i46 = i45 + 1;
                                long f6rOkeW3 = r2V4CfB5.f6rOkeW(((GXIrryl0) arrayList22.get(i45)).f6rOkeW);
                                int i47 = (int) (f6rOkeW3 >> 32);
                                int i48 = (int) (f6rOkeW3 & 4294967295L);
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(FLGa5.l844Z, f30), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i47)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i48) - gH189hEdB2.JYycKj(8.0f)) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                pM1SZWfCC4 = pM1SZWfCC4;
                                i45 = i46;
                                f30 = 0.5f;
                                arrayList22 = arrayList22;
                            }
                            PM1SZWfCC pM1SZWfCC5 = pM1SZWfCC4;
                            ArrayList arrayList23 = pM1SZWfCC5.HFMOOd6dn;
                            int i49 = 0;
                            for (int size8 = arrayList23.size(); i49 < size8; size8 = size8) {
                                int i50 = i49 + 1;
                                DataModel_yluye yluyeVar4 = (DataModel_yluye) arrayList23.get(i49);
                                long j11 = ((GXIrryl0) yluyeVar4.ADIKda).f6rOkeW;
                                long j12 = ((GXIrryl0) yluyeVar4.AAWjF6fH).f6rOkeW;
                                long ezDzCv66 = FLGa5.ezDzCv6(FLGa5.l844Z, 0.3f);
                                long f6rOkeW4 = r2V4CfB5.f6rOkeW(j11);
                                long f6rOkeW5 = r2V4CfB5.f6rOkeW(j12);
                                Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(2.0f), gH189hEdB2.JYycKj(2.0f)}, TimelineKeyframeEngine.ezDzCv6));
                                gH189hEdB2 = gH189hEdB2;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, ezDzCv66, f6rOkeW4, f6rOkeW5, TimelineKeyframeEngine.ezDzCv6, 0, mwicn, TimelineKeyframeEngine.ezDzCv6, 472);
                                i49 = i50;
                                arrayList23 = arrayList23;
                            }
                            float whjgU9 = r2V4CfB5.whjgU(Float.intBitsToFloat((int) (j6 >> 32)));
                            long j13 = XcKdE5p6S.LjzdkTaiR;
                            int DataModel_i51 = i32;
                            int UI_i52 = i31;
                            GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j13, 0.9f), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), gH189hEdB2.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(3.0f), gH189hEdB2.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                            GH189hEdB.nRQYckxJL(gH189hEdB2, j13, gH189hEdB2.JYycKj(3.0f), r2V4CfB5.f6rOkeW(j6), TimelineKeyframeEngine.ezDzCv6, null, 120);
                            ArrayList arrayList24 = pM1SZWfCC5.UgSSdblux;
                            int size9 = arrayList24.size();
                            int i53 = 0;
                            int i54 = 0;
                            while (i54 < size9) {
                                Object obj11 = arrayList24.get(i54);
                                int i55 = i54 + 1;
                                int i56 = i53 + 1;
                                if (i53 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                long f6rOkeW6 = r2V4CfB5.f6rOkeW(((GXIrryl0) obj11).f6rOkeW);
                                int i57 = DataModel_i51;
                                int i58 = UI_i52;
                                long j14 = (i53 == i57 || i53 == i58) ? FLGa5.l844Z : XcKdE5p6S.vnhhF08tq;
                                float JYycKj3 = gH189hEdB2.JYycKj(4.5f);
                                float JYycKj4 = gH189hEdB2.JYycKj(1.5f);
                                UI_un0 krCyMP2 = gH189hEdB2.krCyMP();
                                long kYyJL6z22 = krCyMP2.kYyJL6z();
                                krCyMP2.rGxYDgGQl().HFMOOd6dn();
                                try {
                                    ArrayList arrayList25 = arrayList24;
                                    ((UI_UCRH6ME) krCyMP2.AAWjF6fH).kYyJL6z(f6rOkeW6, 45.0f);
                                    long j15 = XcKdE5p6S.AAWjF6fH;
                                    int i59 = size9;
                                    float intBitsToFloat3 = (Float.intBitsToFloat((int) (f6rOkeW6 >> 32)) - JYycKj3) - JYycKj4;
                                    float intBitsToFloat4 = (Float.intBitsToFloat((int) (f6rOkeW6 & 4294967295L)) - JYycKj3) - JYycKj4;
                                    float f31 = (JYycKj3 + JYycKj4) * 2.0f;
                                    un0Var = krCyMP2;
                                    j5 = kYyJL6z22;
                                    try {
                                        GH189hEdB.IexGxNR(gH189hEdB2, j15, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f31) << 32) | (Float.floatToRawIntBits(f31) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        float f32 = 2.0f * JYycKj3;
                                        GH189hEdB.IexGxNR(gH189hEdB2, j14, (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r1) - JYycKj3) & 4294967295L), (Float.floatToRawIntBits(f32) & 4294967295L) | (Float.floatToRawIntBits(f32) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        v9PYFr2V.kYyJL6z(un0Var, j5);
                                        i54 = i55;
                                        arrayList24 = arrayList25;
                                        UI_i52 = i58;
                                        i53 = i56;
                                        DataModel_i51 = i57;
                                        size9 = i59;
                                    } catch (Throwable th) {
                                        th = th;
                                        v9PYFr2V.kYyJL6z(un0Var, j5);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    un0Var = krCyMP2;
                                    j5 = kYyJL6z22;
                                }
                            }
                            ArrayList arrayList26 = pM1SZWfCC5.pCMOplmOO;
                            int size10 = arrayList26.size();
                            int i60 = 0;
                            while (i60 < size10) {
                                Object obj12 = arrayList26.get(i60);
                                int i61 = i60 + 1;
                                ZKIuYSfuQ zKIuYSfuQ2 = (ZKIuYSfuQ) obj12;
                                int i62 = zKIuYSfuQ2.f6rOkeW;
                                long j16 = zKIuYSfuQ2.ezDzCv6;
                                if (i62 != 3) {
                                    arrayList19 = arrayList26;
                                    i33 = size10;
                                    zKIuYSfuQ = zKIuYSfuQ2;
                                    i34 = i61;
                                    j4 = j16;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(zKIuYSfuQ2.ul9uLJUM, 0.7f), r2V4CfB5.f6rOkeW(zKIuYSfuQ2.whjgU), r2V4CfB5.f6rOkeW(j16), gH189hEdB2.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                } else {
                                    arrayList19 = arrayList26;
                                    i33 = size10;
                                    i34 = i61;
                                    zKIuYSfuQ = zKIuYSfuQ2;
                                    j4 = j16;
                                }
                                EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB2, r2V4CfB5.f6rOkeW(j4), zKIuYSfuQ.ul9uLJUM, rdgezzxe2.HFMOOd6dn() == zKIuYSfuQ.f6rOkeW);
                                size10 = i33;
                                i60 = i34;
                                arrayList26 = arrayList19;
                            }
                            return RHta768t.f6rOkeW;
                        }
                        ArrayList arrayList27 = arrayList21;
                        Object obj13 = arrayList27.get(i44);
                        int i63 = i44 + 1;
                        int i64 = i43 + 1;
                        if (i43 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        List list12 = (List) obj13;
                        if (i43 != i32) {
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, Graphics_ucfY3hUbt.ul9uLJUM(r2V4CfB5, list12), FLGa5.ezDzCv6(FLGa5.l844Z, 0.5f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                        }
                        i44 = i63;
                        i43 = i64;
                        arrayList21 = arrayList27;
                    }
                }
            };
            a9wpCYS522.IlzY9q(obj922);
            NypfFTf5 = obj922;
            a9wpCYS3 = a9wpCYS522;
            EffectDef_wUzRf.f6rOkeW(f6rOkeW22, (dLG4I) NypfFTf5, a9wpCYS3, r12);
            BJ6if9D7 bJ6if9D722 = BJ6if9D7.f6rOkeW;
            GDlMcAC gDlMcAC322 = gDlMcAC;
            gDlMcAC322.whjgU(bJ6if9D722, a9wpCYS3, 54);
            if (!Ads_z) {
            }
            if (Ads_z) {
            }
            str = null;
            if (str == null) {
            }
            a9wpCYS4.VqSO4Lt(r12);
            a9wpCYS4.VqSO4Lt(Ads_z4);
            gDlMcAC2 = gDlMcAC322;
            a9wpCYS2 = a9wpCYS4;
        } else {
            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
            gDlMcAC2 = gDlMcAC;
            a9wpCYS7.VIhQS3();
            a9wpCYS2 = a9wpCYS7;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ezmZP4ul(uoL0jgaR, jpjvk, dlg4i, Ads_z, e3sj12I, xxxbs8, gDlMcAC2, i);
        }
    }

    public static boolean j8bBm6Bc(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                EffectDef_vg0.v1apS(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                EffectDef_vg0.v1apS(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                EffectDef_vg0.v1apS(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String jFnKp(Context context, String str) {
        h32 h32Var = h32.YjE2wtb2;
        String whjgU = h32Var.u7AVZt5.whjgU(context);
        String ezDzCv6 = h32Var.u7AVZt5.ezDzCv6(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(whjgU)) {
            str = Nz1TwXGk(str, "gmp_app_id", whjgU).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(ezDzCv6)) ? str : Nz1TwXGk(str, "fbs_aiid", ezDzCv6).toString();
    }

    public static final boolean kYyJL6z(jpJVk jpjvk) {
        return (jpjvk instanceof IUa3s0Q0v) && ((IUa3s0Q0v) jpjvk).whjgU == d24Zke.STEPS;
    }

    public static final void l844Z(pG1II pg1ii, yuVIJjIt yuvijjit, long j, xIoW1C xiow1c, float f, long j2, HZG6iE9 hZG6iE9, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        float f2;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        pg1ii.getClass();
        yuvijjit.getClass();
        hZG6iE9.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-134609142);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(pg1ii) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(yuvijjit) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f2 = f;
            i2 |= a9wpCYS.ul9uLJUM(f2) ? 16384 : 8192;
        } else {
            f2 = f;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (38347923 & i2) != 38347922)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            K77fg k77fg = (K77fg) a9wpCYS.QVd7WzeM(RyRPy.ETXmI);
            float UgSSdblux = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(pg1ii, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(yuvijjit, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(new gGXc3OEx(j), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(xiow1c, a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f2), a9wpCYS);
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j2), a9wpCYS);
            bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS);
            bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl9 = EffectDef_lpDEzQ097.nxY6Wnl(k77fg, a9wpCYS);
            String AHJEORv6k = clntcv2m.AHJEORv6k();
            xxxBs8 l844Z = xxxbs8.l844Z(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(AHJEORv6k);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj) {
                NypfFTf = new dJXlO9avQ(AHJEORv6k, 16);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(l844Z, false, (dLG4I) NypfFTf);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl6) | a9wpCYS.HFMOOd6dn(nxY6Wnl9) | a9wpCYS.HFMOOd6dn(nxY6Wnl7) | a9wpCYS.HFMOOd6dn(nxY6Wnl8) | a9wpCYS.ul9uLJUM(UgSSdblux);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                NypfFTf2 = new PoseTrack_U4mDyNAu4(UgSSdblux, nxY6Wnl, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl6, nxY6Wnl9, nxY6Wnl7, nxY6Wnl8);
                bcoboemnl = nxY6Wnl;
                bcoboemnl2 = nxY6Wnl2;
                bcoboemnl3 = nxY6Wnl3;
                bcoboemnl4 = nxY6Wnl4;
                bcoboemnl5 = nxY6Wnl5;
                bcoboemnl6 = nxY6Wnl6;
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                bcoboemnl6 = nxY6Wnl6;
                bcoboemnl5 = nxY6Wnl5;
                bcoboemnl4 = nxY6Wnl4;
                bcoboemnl3 = nxY6Wnl3;
                bcoboemnl2 = nxY6Wnl2;
                bcoboemnl = nxY6Wnl;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf2);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl5) | a9wpCYS.HFMOOd6dn(bcoboemnl6);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == obj) {
                NypfFTf3 = new Graphics_LduklpuEk(bcoboemnl, bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, bcoboemnl6, 3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf3, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new UdjJ6wawk(pg1ii, yuvijjit, j, xiow1c, f, j2, hZG6iE9, dlg4i, xxxbs8, i);
        }
    }

    public static void lfEweIeJ(Object obj) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final float nccOKIk2y(float f, int i) {
        float f2 = f / i;
        if (f2 < 1.0E-6f) {
            f2 = 1.0E-6f;
        }
        float pow = (float) Math.pow(10.0d, (float) Math.floor((float) Math.log10(f2)));
        float f3 = f2 / pow;
        return (f3 < 1.5f ? 1.0f : f3 < 3.5f ? 2.0f : f3 < 7.5f ? 5.0f : 10.0f) * pow;
    }

    public static void pCMOplmOO(byte[] bArr, syBOD sybod, Jz9kNB2Ko jz9kNB2Ko, long j, int i, long j2) {
        InputStream f6rOkeW;
        if (i < 0) {
            Analytics_hLre3N.ETXmI("copyLength negative");
            return;
        }
        if (j < 0) {
            Analytics_hLre3N.ETXmI("inputOffset negative");
            return;
        }
        long j3 = i;
        if (j3 > j2) {
            Analytics_hLre3N.ETXmI("Output length overrun");
            return;
        }
        try {
            GiDVMaCe giDVMaCe = new GiDVMaCe(sybod, j, j3);
            synchronized (giDVMaCe) {
                f6rOkeW = giDVMaCe.f6rOkeW(0L, giDVMaCe.QVd7WzeM - giDVMaCe.AAWjF6fH);
            }
            int i2 = i;
            while (i2 > 0) {
                try {
                    int min = Math.min(i2, 16384);
                    int i3 = 0;
                    while (i3 < min) {
                        int read = f6rOkeW.read(bArr, i3, min - i3);
                        if (read == -1) {
                            throw new IOException("truncated input stream");
                        }
                        i3 += read;
                    }
                    jz9kNB2Ko.write(bArr, 0, min);
                    i2 -= min;
                } finally {
                }
            }
            f6rOkeW.close();
        } catch (EOFException e) {
            throw new IOException("patch underrun", e);
        }
    }

    public static final void qLct9R1Ik(a1eFj a1efj, float[] fArr, epRcyLS eprcyls, OEaAD oEaAD, int i, dLG4I dlg4i) {
        if (i < 0) {
            return;
        }
        int i2 = 0;
        boolean Ads_z = false;
        while (true) {
            DataModel_yluye yluyeVar = (DataModel_yluye) dlg4i.invoke(Integer.valueOf(i2));
            a1efj.whjgU(((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue(), 0, fArr);
            GXIrryl0 whjgU = eprcyls.whjgU(fArr[0], fArr[1]);
            if (whjgU == null) {
                Ads_z = false;
            } else {
                long j = whjgU.f6rOkeW;
                if (Ads_z) {
                    oEaAD.ADIKda(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                } else {
                    oEaAD.AAWjF6fH(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                    Ads_z = true;
                }
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static String rDKpR1(String str, Context context, boolean Ads_z, HashMap hashMap) {
        String ul9uLJUM;
        qc qcVar = PoseTrack_tc.VyNX2;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() && !Ads_z) {
            return str;
        }
        h32 h32Var = h32.YjE2wtb2;
        Analytics_lp lpVar = h32Var.u7AVZt5;
        UI_d22 d22Var = h32Var.ezDzCv6;
        Analytics_lp lpVar2 = h32Var.u7AVZt5;
        if (!lpVar.f6rOkeW(context) || TextUtils.isEmpty(str) || (ul9uLJUM = lpVar2.ul9uLJUM(context)) == null) {
            return str;
        }
        String str2 = (String) scVar2.f6rOkeW(PoseTrack_tc.mGCpGuKJ);
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.WAs82OgJ)).booleanValue() && str.contains(str2)) {
            if (d22Var.JDp16(str)) {
                Map map = (Map) hashMap.get("_ac");
                lpVar2.getClass();
                lpVar2.pCMOplmOO(context, "_ac", ul9uLJUM, Analytics_lp.UgSSdblux(map));
                return jFnKp(context, str).replace(str2, ul9uLJUM);
            }
            if (!d22Var.rDKpR1(str)) {
                return str;
            }
            Map map2 = (Map) hashMap.get("_ai");
            lpVar2.getClass();
            lpVar2.pCMOplmOO(context, "_ai", ul9uLJUM, Analytics_lp.UgSSdblux(map2));
            return jFnKp(context, str).replace(str2, ul9uLJUM);
        }
        if (str.contains("fbs_aeid") || ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.xBmcM)).booleanValue()) {
            return str;
        }
        if (d22Var.JDp16(str)) {
            Map map3 = (Map) hashMap.get("_ac");
            lpVar2.getClass();
            lpVar2.pCMOplmOO(context, "_ac", ul9uLJUM, Analytics_lp.UgSSdblux(map3));
            return Nz1TwXGk(jFnKp(context, str), "fbs_aeid", ul9uLJUM).toString();
        }
        if (!d22Var.rDKpR1(str)) {
            return str;
        }
        Map map4 = (Map) hashMap.get("_ai");
        lpVar2.getClass();
        lpVar2.pCMOplmOO(context, "_ai", ul9uLJUM, Analytics_lp.UgSSdblux(map4));
        return Nz1TwXGk(jFnKp(context, str), "fbs_aeid", ul9uLJUM).toString();
    }

    public static long rj2oTU(int i, int i2) {
        long j;
        long j2;
        if (i < i2) {
            j = i << 32;
            j2 = i2;
        } else {
            j = i2 << 32;
            j2 = i;
        }
        return (j2 & 4294967295L) | j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List u7AVZt5(yCstJF ycstjf, int i, yCstJF ycstjf2, boolean Ads_z, boolean z2, boolean z3) {
        iSrlW8ZYG isrlw8zyg;
        boolean Ads_z4;
        int i2;
        int i3;
        int rGxYDgGQl = ycstjf.rGxYDgGQl(i);
        int i4 = i + rGxYDgGQl;
        int UgSSdblux = ycstjf.UgSSdblux(i);
        int UgSSdblux2 = ycstjf.UgSSdblux(i4);
        int i5 = UgSSdblux2 - UgSSdblux;
        boolean z5 = i >= 0 && (ycstjf.whjgU[(ycstjf.qLct9R1Ik(i) * 5) + 1] & 201326592) != 0;
        ycstjf2.v1apS(rGxYDgGQl);
        ycstjf2.LjzdkTaiR(i5, ycstjf2.rGxYDgGQl);
        if (ycstjf.HFMOOd6dn < i4) {
            ycstjf.efpUr(i4);
        }
        if (ycstjf.QVd7WzeM < UgSSdblux2) {
            ycstjf.wG8XtF(UgSSdblux2, i4);
        }
        int[] iArr = ycstjf2.whjgU;
        int i6 = ycstjf2.rGxYDgGQl;
        int i7 = i6 * 5;
        vgE25n5N.EdgpIq(i7, i * 5, i4 * 5, ycstjf.whjgU, iArr);
        Object[] objArr = ycstjf2.ezDzCv6;
        int Ads_i8 = ycstjf2.ADIKda;
        System.arraycopy(ycstjf.ezDzCv6, UgSSdblux, objArr, Ads_i8, i5);
        int UI_i9 = ycstjf2.v1apS;
        iArr[i7 + 2] = UI_i9;
        int i10 = i6 - i;
        int i11 = i6 + rGxYDgGQl;
        int HFMOOd6dn = Ads_i8 - ycstjf2.HFMOOd6dn(i6, iArr);
        int i12 = ycstjf2.yzolvGg;
        int i13 = ycstjf2.ETXmI;
        int length = objArr.length;
        boolean z6 = z5;
        int i14 = i12;
        int i15 = i6;
        while (i15 < i11) {
            if (i15 != i6) {
                int i16 = (i15 * 5) + 2;
                iArr[i16] = iArr[i16] + i10;
            }
            int[] iArr2 = iArr;
            int HFMOOd6dn2 = ycstjf2.HFMOOd6dn(i15, iArr) + HFMOOd6dn;
            if (i14 < i15) {
                i2 = i6;
                i3 = 0;
            } else {
                i2 = i6;
                i3 = ycstjf2.QVd7WzeM;
            }
            iArr2[(i15 * 5) + 4] = yCstJF.ADIKda(HFMOOd6dn2, i3, i13, length);
            if (i15 == i14) {
                i14++;
            }
            i15++;
            i6 = i2;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        ycstjf2.yzolvGg = i14;
        int f6rOkeW = KP7JerG8.f6rOkeW(ycstjf.ul9uLJUM, i, ycstjf.K9OlLG());
        int f6rOkeW2 = KP7JerG8.f6rOkeW(ycstjf.ul9uLJUM, i4, ycstjf.K9OlLG());
        if (f6rOkeW < f6rOkeW2) {
            ArrayList arrayList = ycstjf.ul9uLJUM;
            ArrayList arrayList2 = new ArrayList(f6rOkeW2 - f6rOkeW);
            for (int i17 = f6rOkeW; i17 < f6rOkeW2; i17++) {
                mZqYa7MrZ mzqya7mrz = (mZqYa7MrZ) arrayList.get(i17);
                mzqya7mrz.f6rOkeW += i10;
                arrayList2.add(mzqya7mrz);
            }
            ycstjf2.ul9uLJUM.addAll(KP7JerG8.f6rOkeW(ycstjf2.ul9uLJUM, ycstjf2.rGxYDgGQl, ycstjf2.K9OlLG()), arrayList2);
            arrayList.subList(f6rOkeW, f6rOkeW2).clear();
            isrlw8zyg = arrayList2;
        } else {
            isrlw8zyg = iSrlW8ZYG.ADIKda;
        }
        if (!isrlw8zyg.isEmpty()) {
            HashMap hashMap = ycstjf.l844Z;
            HashMap hashMap2 = ycstjf2.l844Z;
            if (hashMap != null && hashMap2 != null) {
                int size = isrlw8zyg.size();
                for (int i18 = 0; i18 < size; i18++) {
                }
            }
        }
        int i19 = ycstjf2.v1apS;
        ycstjf2.DeqBrqJkz(UI_i9);
        int wDcZsq = ycstjf.wDcZsq(i, ycstjf.whjgU);
        if (!z3) {
            Ads_z4 = false;
        } else if (Ads_z) {
            boolean z7 = wDcZsq >= 0;
            if (z7) {
                ycstjf.nxY6Wnl();
                ycstjf.f6rOkeW(wDcZsq - ycstjf.rGxYDgGQl);
                ycstjf.nxY6Wnl();
            }
            ycstjf.f6rOkeW(i - ycstjf.rGxYDgGQl);
            boolean lfEweIeJ = ycstjf.lfEweIeJ();
            if (z7) {
                ycstjf.jFnKp();
                ycstjf.AAWjF6fH();
                ycstjf.jFnKp();
                ycstjf.AAWjF6fH();
            }
            Ads_z4 = lfEweIeJ;
        } else {
            boolean j8bBm6Bc = ycstjf.j8bBm6Bc(i, rGxYDgGQl);
            ycstjf.Nz1TwXGk(UgSSdblux, i5, i - 1);
            Ads_z4 = j8bBm6Bc;
        }
        if (Ads_z4) {
            PoseTrack_ozfQRXd.ezDzCv6("Unexpectedly removed anchors");
        }
        int i20 = ycstjf2.wZgCypW;
        int DataModel_i21 = iArr3[i7 + 1];
        ycstjf2.wZgCypW = i20 + ((1073741824 & DataModel_i21) != 0 ? 1 : DataModel_i21 & 67108863);
        if (z2) {
            ycstjf2.rGxYDgGQl = i11;
            ycstjf2.ADIKda = Ads_i8 + i5;
        }
        if (z6) {
            ycstjf2.w1oFEcp8(UI_i9);
        }
        return isrlw8zyg;
    }

    public static final OEaAD ul9uLJUM(R2V4CfB r2V4CfB, List list) {
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            long f6rOkeW2 = r2V4CfB.f6rOkeW(((GXIrryl0) obj).f6rOkeW);
            if (i == 0) {
                f6rOkeW.AAWjF6fH(Float.intBitsToFloat((int) (f6rOkeW2 >> 32)), Float.intBitsToFloat((int) (f6rOkeW2 & 4294967295L)));
            } else {
                f6rOkeW.ADIKda(Float.intBitsToFloat((int) (f6rOkeW2 >> 32)), Float.intBitsToFloat((int) (f6rOkeW2 & 4294967295L)));
            }
            i = i2;
        }
        return f6rOkeW;
    }

    public static String v1apS(OHcOk oHcOk) {
        StringBuilder sb = new StringBuilder(oHcOk.size());
        for (int i = 0; i < oHcOk.size(); i++) {
            byte l844Z = oHcOk.l844Z(i);
            if (l844Z == 34) {
                sb.append("\\\"");
            } else if (l844Z == 39) {
                sb.append("\\'");
            } else if (l844Z != 92) {
                switch (l844Z) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\Ads_b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (l844Z < 32 || l844Z > 126) {
                            sb.append('\\');
                            sb.append((char) (((l844Z >>> 6) & 3) + 48));
                            sb.append((char) (((l844Z >>> 3) & 7) + 48));
                            sb.append((char) ((l844Z & 7) + 48));
                            break;
                        } else {
                            sb.append((char) l844Z);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static File wDcZsq(String str, String str2, File file) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new File(IexGxNR(file, str), str2);
    }

    public static final float wG8XtF(jpJVk jpjvk, float f) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f - 0.002f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f + 0.002f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        return j8bBm6Bc2 > j8bBm6Bc ? (jpjvk.whjgU(j8bBm6Bc2) - jpjvk.whjgU(j8bBm6Bc)) / (j8bBm6Bc2 - j8bBm6Bc) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static uD7Bdup3 wZgCypW(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            uD7Bdup3 ud7bdup3 = new uD7Bdup3();
            new LinkedHashMap();
            ud7bdup3.f6rOkeW = new Graphics_VfGLH9F(LQieKsISC.ADIKda);
            return ud7bdup3;
        }
        ClassLoader classLoader = uD7Bdup3.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            cg2ol92z7.put(str, bundle.get(str));
        }
        CG2OL92Z7 whjgU = cg2ol92z7.whjgU();
        uD7Bdup3 ud7bdup32 = new uD7Bdup3();
        new LinkedHashMap();
        ud7bdup32.f6rOkeW = new Graphics_VfGLH9F(whjgU);
        return ud7bdup32;
    }

    public static bEFdO whjgU() {
        return new bEFdO(null);
    }

    public static final float yzolvGg(Timeline_UoL0jgaR uoL0jgaR, List list, float f, int i) {
        float ETXmI;
        float QVd7WzeM;
        if (uoL0jgaR.UgSSdblux) {
            ETXmI = ((AXn6vn2N) list.get(i + 1)).QVd7WzeM - ((AXn6vn2N) list.get(i)).QVd7WzeM;
            QVd7WzeM = QVd7WzeM(list, i);
        } else {
            ETXmI = ETXmI(list, f, i);
            QVd7WzeM = QVd7WzeM(list, i) / 1000.0f;
        }
        return ETXmI / QVd7WzeM;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String VqSO4Lt(byte[] bArr, int i, int i2) {
        switch (this.ADIKda) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i3 = i + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (i < i3) {
                    byte Ads_b = bArr[i];
                    if (Ads_b < 0) {
                        while (i < i3) {
                            int i5 = i + 1;
                            byte b2 = bArr[i];
                            if (b2 >= 0) {
                                int i6 = i4 + 1;
                                cArr[i4] = (char) b2;
                                while (i5 < i3) {
                                    byte b3 = bArr[i5];
                                    if (b3 >= 0) {
                                        i5++;
                                        cArr[i6] = (char) b3;
                                        i6++;
                                    } else {
                                        i4 = i6;
                                        i = i5;
                                    }
                                }
                                i4 = i6;
                                i = i5;
                            } else if (b2 < -32) {
                                if (i5 >= i3) {
                                    throw aQyFXlK.f6rOkeW();
                                }
                                i += 2;
                                byte b4 = bArr[i5];
                                int i7 = i4 + 1;
                                if (b2 < -62 || PoseTrack_fr1.pCMOplmOO(b4)) {
                                    throw aQyFXlK.f6rOkeW();
                                }
                                cArr[i4] = (char) ((b4 & 63) | ((b2 & 31) << 6));
                                i4 = i7;
                            } else {
                                if (b2 >= -16) {
                                    if (i5 >= i3 - 2) {
                                        throw aQyFXlK.f6rOkeW();
                                    }
                                    byte b5 = bArr[i5];
                                    int Ads_i8 = i + 3;
                                    byte MLInfer_b6 = bArr[i + 2];
                                    i += 4;
                                    byte EffectDef_b7 = bArr[Ads_i8];
                                    int UI_i9 = i4 + 1;
                                    if (!PoseTrack_fr1.pCMOplmOO(b5)) {
                                        if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && !PoseTrack_fr1.pCMOplmOO(MLInfer_b6) && !PoseTrack_fr1.pCMOplmOO(EffectDef_b7)) {
                                            int i10 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((MLInfer_b6 & 63) << 6) | (EffectDef_b7 & 63);
                                            cArr[i4] = (char) ((i10 >>> 10) + 55232);
                                            cArr[UI_i9] = (char) ((i10 & 1023) + 56320);
                                            i4 += 2;
                                        }
                                    }
                                    throw aQyFXlK.f6rOkeW();
                                }
                                if (i5 >= i3 - 1) {
                                    throw aQyFXlK.f6rOkeW();
                                }
                                int i11 = i + 2;
                                byte b8 = bArr[i5];
                                i += 3;
                                byte b9 = bArr[i11];
                                int i12 = i4 + 1;
                                if (PoseTrack_fr1.pCMOplmOO(b8) || ((b2 == -32 && b8 < -96) || ((b2 == -19 && b8 >= -96) || PoseTrack_fr1.pCMOplmOO(b9)))) {
                                    throw aQyFXlK.f6rOkeW();
                                }
                                cArr[i4] = (char) (((b8 & 63) << 6) | ((b2 & 15) << 12) | (b9 & 63));
                                i4 = i12;
                            }
                        }
                        return new String(cArr, 0, i4);
                    }
                    i++;
                    cArr[i4] = (char) Ads_b;
                    i4++;
                }
                while (i < i3) {
                }
                return new String(cArr, 0, i4);
            default:
                Charset charset = rrq6Us.f6rOkeW;
                String str = new String(bArr, i, i2, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw aQyFXlK.f6rOkeW();
                }
                return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int rGxYDgGQl(String str, byte[] bArr, int i, int i2) {
        int i3;
        char charAt;
        int i4;
        char charAt2;
        char c = 2048;
        char c2 = 55296;
        switch (this.ADIKda) {
            case 0:
                int length = str.length();
                int i5 = i2 + i;
                int i6 = 0;
                while (i6 < length) {
                    int i7 = i6 + i;
                    if (i7 < i5 && (charAt = str.charAt(i6)) < 128) {
                        bArr[i7] = (byte) charAt;
                        i6++;
                    }
                    if (i6 != length) {
                        return i + length;
                    }
                    int Ads_i8 = i + i6;
                    while (i6 < length) {
                        char charAt3 = str.charAt(i6);
                        if (charAt3 < 128 && Ads_i8 < i5) {
                            bArr[Ads_i8] = (byte) charAt3;
                            Ads_i8++;
                        } else if (charAt3 < 2048 && Ads_i8 <= i5 - 2) {
                            int UI_i9 = Ads_i8 + 1;
                            bArr[Ads_i8] = (byte) ((charAt3 >>> 6) | 960);
                            Ads_i8 += 2;
                            bArr[UI_i9] = (byte) ((charAt3 & '?') | Token.CATCH);
                        } else {
                            if ((charAt3 >= 55296 && 57343 >= charAt3) || Ads_i8 > i5 - 3) {
                                if (Ads_i8 > i5 - 4) {
                                    if (55296 <= charAt3 && charAt3 <= 57343 && ((i3 = i6 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i3)))) {
                                        throw new tyKLEWny(i6, length);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + Ads_i8);
                                }
                                int i10 = i6 + 1;
                                if (i10 != str.length()) {
                                    char charAt4 = str.charAt(i10);
                                    if (Character.isSurrogatePair(charAt3, charAt4)) {
                                        int codePoint = Character.toCodePoint(charAt3, charAt4);
                                        bArr[Ads_i8] = (byte) ((codePoint >>> 18) | 240);
                                        bArr[Ads_i8 + 1] = (byte) (((codePoint >>> 12) & 63) | Token.CATCH);
                                        int i11 = Ads_i8 + 3;
                                        bArr[Ads_i8 + 2] = (byte) (((codePoint >>> 6) & 63) | Token.CATCH);
                                        Ads_i8 += 4;
                                        bArr[i11] = (byte) ((codePoint & 63) | Token.CATCH);
                                        i6 = i10;
                                    } else {
                                        i6 = i10;
                                    }
                                }
                                throw new tyKLEWny(i6 - 1, length);
                            }
                            bArr[Ads_i8] = (byte) ((charAt3 >>> '\f') | 480);
                            int i12 = Ads_i8 + 2;
                            bArr[Ads_i8 + 1] = (byte) (((charAt3 >>> 6) & 63) | Token.CATCH);
                            Ads_i8 += 3;
                            bArr[i12] = (byte) ((charAt3 & '?') | Token.CATCH);
                        }
                        i6++;
                    }
                    return Ads_i8;
                }
                if (i6 != length) {
                }
                break;
            default:
                long j = i;
                long j2 = i2 + j;
                int length2 = str.length();
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i13 = 0;
                while (i13 < length2 && (charAt2 = str.charAt(i13)) < 128) {
                    HXfQI.AAWjF6fH(bArr, j, (byte) charAt2);
                    i13++;
                    j++;
                }
                if (i13 != length2) {
                    while (i13 < length2) {
                        char charAt5 = str.charAt(i13);
                        if (charAt5 < 128 && j < j2) {
                            HXfQI.AAWjF6fH(bArr, j, (byte) charAt5);
                            j++;
                        } else if (charAt5 >= c || j > j2 - 2) {
                            int i14 = i13;
                            if ((charAt5 >= c2 && 57343 >= charAt5) || j > j2 - 3) {
                                if (j > j2 - 4) {
                                    if (55296 <= charAt5 && charAt5 <= 57343 && ((i4 = i14 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i4)))) {
                                        throw new tyKLEWny(i14, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j);
                                }
                                i13 = i14 + 1;
                                if (i13 != length2) {
                                    char charAt6 = str.charAt(i13);
                                    if (Character.isSurrogatePair(charAt5, charAt6)) {
                                        int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                        HXfQI.AAWjF6fH(bArr, j, (byte) ((codePoint2 >>> 18) | 240));
                                        HXfQI.AAWjF6fH(bArr, j + 1, (byte) (((codePoint2 >>> 12) & 63) | Token.CATCH));
                                        long j3 = j + 3;
                                        HXfQI.AAWjF6fH(bArr, j + 2, (byte) (((codePoint2 >>> 6) & 63) | Token.CATCH));
                                        j += 4;
                                        HXfQI.AAWjF6fH(bArr, j3, (byte) ((codePoint2 & 63) | Token.CATCH));
                                    }
                                } else {
                                    i13 = i14;
                                }
                                throw new tyKLEWny(i13 - 1, length2);
                            }
                            HXfQI.AAWjF6fH(bArr, j, (byte) ((charAt5 >>> '\f') | 480));
                            long j4 = j + 2;
                            HXfQI.AAWjF6fH(bArr, j + 1, (byte) (((charAt5 >>> 6) & 63) | Token.CATCH));
                            j += 3;
                            HXfQI.AAWjF6fH(bArr, j4, (byte) ((charAt5 & '?') | Token.CATCH));
                            i13 = i14;
                        } else {
                            long j5 = j + 1;
                            HXfQI.AAWjF6fH(bArr, j, (byte) ((charAt5 >>> 6) | 960));
                            j += 2;
                            HXfQI.AAWjF6fH(bArr, j5, (byte) ((charAt5 & '?') | Token.CATCH));
                            i13 = i13;
                        }
                        i13++;
                        c = 2048;
                        c2 = 55296;
                    }
                }
                return (int) j;
        }
    }
}
