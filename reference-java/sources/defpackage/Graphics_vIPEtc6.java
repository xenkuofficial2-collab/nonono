package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Graphics_vIPEtc6 implements VduczD, WfVAZebBs, aeJj2uU, INDktqpx {
    public static final Analytics_Jk8VOc9D K9OlLG = new Analytics_Jk8VOc9D(0);
    public static final byte[] VqSO4Lt = {0, 7, 8, 15};
    public static final byte[] qLct9R1Ik = {0, 119, -120, -1};
    public static final byte[] rj2oTU = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object wZgCypW;
    public Object yzolvGg;

    public Graphics_vIPEtc6(int i) {
        switch (i) {
            case 8:
                this.ADIKda = null;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.yzolvGg = null;
                this.LyrUgTu = null;
                this.wZgCypW = null;
                break;
            default:
                this.LyrUgTu = new ZFJHZ41h(0);
                this.wZgCypW = new ZFJHZ41h(0);
                break;
        }
    }

    public static NE8husDNN AAWjF6fH(NJ5EkSD nJ5EkSD, Ads_VXsn68o vXsn68o) {
        List f6rOkeW = ((bz8BEpgZV) vXsn68o.LyrUgTu).f6rOkeW();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < f6rOkeW.size(); i++) {
            Lzzkzwr lzzkzwr = (Lzzkzwr) f6rOkeW.get(i);
            lzzkzwr.getClass();
            KTj4aV kTj4aV = new KTj4aV();
            c42eB63W8 c42eb63w8 = (c42eB63W8) lzzkzwr;
            String str = c42eb63w8.l844Z;
            if (str == null) {
                Analytics_hLre3N.HFMOOd6dn("Null variantId");
                return null;
            }
            String str2 = c42eb63w8.whjgU;
            if (str2 == null) {
                Analytics_hLre3N.HFMOOd6dn("Null rolloutId");
                return null;
            }
            kTj4aV.f6rOkeW = new gbxDH(str2, str);
            String str3 = c42eb63w8.ezDzCv6;
            if (str3 == null) {
                Analytics_hLre3N.HFMOOd6dn("Null parameterKey");
                return null;
            }
            kTj4aV.whjgU = str3;
            kTj4aV.ezDzCv6 = c42eb63w8.ul9uLJUM;
            kTj4aV.ul9uLJUM = c42eb63w8.UgSSdblux;
            kTj4aV.l844Z = (byte) (kTj4aV.l844Z | 1);
            arrayList.add(kTj4aV.f6rOkeW());
        }
        if (arrayList.isEmpty()) {
            return nJ5EkSD;
        }
        fHKXuHB f6rOkeW2 = nJ5EkSD.f6rOkeW();
        f6rOkeW2.UgSSdblux = new X2XLfXAt4(arrayList);
        return f6rOkeW2.f6rOkeW();
    }

    public static String ETXmI(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] JDp16(int i, int i2, tg0 tg0Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) tg0Var.pCMOplmOO(i2);
        }
        return bArr;
    }

    public static List K9OlLG(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                Analytics_hLre3N.HFMOOd6dn("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                Analytics_hLre3N.HFMOOd6dn("Null value");
                return null;
            }
            arrayList.add(new ikKuui(str, str2));
        }
        Collections.sort(arrayList, new TKHsI1(9));
        return Collections.unmodifiableList(arrayList);
    }

    public static int[] YjE2wtb2() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = (((i & 2) != 0 ? 255 : 0) << 8) | ((1 != (i & 1) ? 0 : 255) << 16) | 1056964608 | ((i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & Token.LOOP;
                if (i2 == 0) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = ((((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = (((((i & 2) != 0 ? 43 : 0) + Token.WITH) + ((i & 32) != 0 ? 85 : 0)) << 8) | ((((1 != (i & 1) ? 0 : 43) + Token.WITH) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + Token.WITH + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = ((((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0)) << 8) | (((1 != (i & 1) ? 0 : 43) + ((i & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int[] efpUr() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            int i2 = i & 4;
            int i3 = i & 2;
            int i4 = i & 1;
            if (i < 8) {
                iArr[i] = ((1 != i4 ? 0 : 255) << 16) | (-16777216) | ((i3 != 0 ? 255 : 0) << 8) | (i2 == 0 ? 0 : 255);
            } else {
                int i5 = Token.WITH;
                int i6 = 1 != i4 ? 0 : 127;
                int i7 = i3 != 0 ? 127 : 0;
                if (i2 == 0) {
                    i5 = 0;
                }
                iArr[i] = (i6 << 16) | (-16777216) | (i7 << 8) | i5;
            }
        }
        return iArr;
    }

    public static NXbkWL5fX nccOKIk2y(tg0 tg0Var) {
        byte[] bArr;
        int pCMOplmOO = tg0Var.pCMOplmOO(16);
        tg0Var.UgSSdblux(4);
        int pCMOplmOO2 = tg0Var.pCMOplmOO(2);
        boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
        tg0Var.UgSSdblux(1);
        byte[] bArr2 = to0.whjgU;
        if (pCMOplmOO2 == 1) {
            tg0Var.UgSSdblux(tg0Var.pCMOplmOO(8) * 16);
        } else if (pCMOplmOO2 == 0) {
            int pCMOplmOO3 = tg0Var.pCMOplmOO(16);
            int pCMOplmOO4 = tg0Var.pCMOplmOO(16);
            if (pCMOplmOO3 > 0) {
                bArr2 = new byte[pCMOplmOO3];
                PoseTrack_ATPsxy9L.QsFrG(tg0Var.ezDzCv6 == 0);
                System.arraycopy(tg0Var.f6rOkeW, tg0Var.whjgU, bArr2, 0, pCMOplmOO3);
                tg0Var.whjgU += pCMOplmOO3;
                tg0Var.yzolvGg();
            }
            if (pCMOplmOO4 > 0) {
                bArr = new byte[pCMOplmOO4];
                PoseTrack_ATPsxy9L.QsFrG(tg0Var.ezDzCv6 == 0);
                System.arraycopy(tg0Var.f6rOkeW, tg0Var.whjgU, bArr, 0, pCMOplmOO4);
                tg0Var.whjgU += pCMOplmOO4;
                tg0Var.yzolvGg();
                return new NXbkWL5fX(pCMOplmOO, HFMOOd6dn, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new NXbkWL5fX(pCMOplmOO, HFMOOd6dn, bArr2, bArr);
    }

    public static YROTQaL u7AVZt5(tg0 tg0Var, int i) {
        int pCMOplmOO;
        int pCMOplmOO2;
        int i2;
        int i3;
        int i4 = 8;
        int pCMOplmOO3 = tg0Var.pCMOplmOO(8);
        tg0Var.UgSSdblux(8);
        int i5 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] efpUr = efpUr();
        int[] YjE2wtb2 = YjE2wtb2();
        int i6 = i - 2;
        while (i6 > 0) {
            int pCMOplmOO4 = tg0Var.pCMOplmOO(i4);
            int pCMOplmOO5 = tg0Var.pCMOplmOO(i4);
            int[] iArr2 = (pCMOplmOO5 & Token.CATCH) != 0 ? iArr : (pCMOplmOO5 & 64) != 0 ? efpUr : YjE2wtb2;
            if ((pCMOplmOO5 & 1) != 0) {
                i2 = tg0Var.pCMOplmOO(i4);
                i3 = tg0Var.pCMOplmOO(i4);
                pCMOplmOO = tg0Var.pCMOplmOO(i4);
                pCMOplmOO2 = tg0Var.pCMOplmOO(i4);
                i6 -= 6;
            } else {
                int pCMOplmOO6 = tg0Var.pCMOplmOO(6) << 2;
                int pCMOplmOO7 = tg0Var.pCMOplmOO(4) << 4;
                i6 -= 4;
                pCMOplmOO = tg0Var.pCMOplmOO(4) << 4;
                pCMOplmOO2 = tg0Var.pCMOplmOO(2) << 6;
                i2 = pCMOplmOO6;
                i3 = pCMOplmOO7;
            }
            if (i2 == 0) {
                pCMOplmOO2 = 255;
            }
            if (i2 == 0) {
                pCMOplmOO = i5;
            }
            if (i2 == 0) {
                i3 = i5;
            }
            int i7 = i4;
            double d = i2;
            String str = to0.f6rOkeW;
            double d2 = i3 - 128;
            double d3 = pCMOplmOO - 128;
            iArr2[pCMOplmOO4] = Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255)) | (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | (((byte) (255 - (pCMOplmOO2 & 255))) << 24) | (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << i7);
            i5 = 0;
            i4 = i7;
            pCMOplmOO3 = pCMOplmOO3;
            YjE2wtb2 = YjE2wtb2;
        }
        return new YROTQaL(pCMOplmOO3, iArr, efpUr, YjE2wtb2);
    }

    public static NJ5EkSD ul9uLJUM(NJ5EkSD nJ5EkSD, WorkMgr_kKz4q kkz4q, Ads_VXsn68o vXsn68o, Map map) {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        Map unmodifiableMap3;
        fHKXuHB f6rOkeW = nJ5EkSD.f6rOkeW();
        String l844Z = ((XoJ7yTU9t) kkz4q.QVd7WzeM).l844Z();
        if (l844Z != null) {
            f6rOkeW.l844Z = new VaOMv(l844Z);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        boolean isEmpty = map.isEmpty();
        dFMsijD dfmsijd = (dFMsijD) vXsn68o.ETXmI;
        if (isEmpty) {
            EGfFHTl eGfFHTl = (EGfFHTl) ((AtomicMarkableReference) dfmsijd.AAWjF6fH).getReference();
            synchronized (eGfFHTl) {
                unmodifiableMap2 = Collections.unmodifiableMap(new HashMap(eGfFHTl.f6rOkeW));
            }
        } else {
            EGfFHTl eGfFHTl2 = (EGfFHTl) ((AtomicMarkableReference) dfmsijd.AAWjF6fH).getReference();
            synchronized (eGfFHTl2) {
                unmodifiableMap = Collections.unmodifiableMap(new HashMap(eGfFHTl2.f6rOkeW));
            }
            HashMap hashMap = new HashMap(unmodifiableMap);
            for (Map.Entry entry : map.entrySet()) {
                String f6rOkeW2 = EGfFHTl.f6rOkeW(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(f6rOkeW2)) {
                    hashMap.put(f6rOkeW2, EGfFHTl.f6rOkeW(1024, (String) entry.getValue()));
                }
            }
            unmodifiableMap2 = Collections.unmodifiableMap(hashMap);
        }
        List K9OlLG2 = K9OlLG(unmodifiableMap2);
        EGfFHTl eGfFHTl3 = (EGfFHTl) ((AtomicMarkableReference) ((dFMsijD) vXsn68o.yzolvGg).AAWjF6fH).getReference();
        synchronized (eGfFHTl3) {
            unmodifiableMap3 = Collections.unmodifiableMap(new HashMap(eGfFHTl3.f6rOkeW));
        }
        List K9OlLG3 = K9OlLG(unmodifiableMap3);
        if (!K9OlLG2.isEmpty() || !K9OlLG3.isEmpty()) {
            CLBfahgd f6rOkeW3 = nJ5EkSD.ezDzCv6.f6rOkeW();
            f6rOkeW3.whjgU = K9OlLG2;
            f6rOkeW3.ezDzCv6 = K9OlLG3;
            f6rOkeW.ezDzCv6 = f6rOkeW3.f6rOkeW();
        }
        return f6rOkeW.f6rOkeW();
    }

    public static ArrayList v1apS(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201 A[LOOP:3: B:85:0x0163->B:98:0x0201, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void wDcZsq(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        int pCMOplmOO;
        char c;
        int i5;
        int i6;
        int i7;
        int pCMOplmOO2;
        int Ads_i8;
        int UI_i9;
        boolean Ads_z;
        int pCMOplmOO3;
        int pCMOplmOO4;
        int i10;
        int i11;
        int i12;
        int pCMOplmOO5;
        int i13;
        Paint paint2 = paint;
        tg0 tg0Var = new tg0(bArr.length, bArr);
        int i14 = i2;
        int i15 = i3;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        while (tg0Var.whjgU() != 0) {
            int pCMOplmOO6 = tg0Var.pCMOplmOO(8);
            if (pCMOplmOO6 != 240) {
                int i16 = 4;
                int i17 = 1;
                int i18 = 2;
                switch (pCMOplmOO6) {
                    case 16:
                        int i19 = 1;
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                            } else if (bArr6 == null) {
                                bArr3 = VqSO4Lt;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArr6;
                            }
                            i4 = 0;
                            while (true) {
                                pCMOplmOO = tg0Var.pCMOplmOO(2);
                                if (pCMOplmOO != 0) {
                                }
                                i5 = i4;
                                c = 4;
                                if (i7 != 0) {
                                }
                                Ads_i8 = i14;
                                i14 = Ads_i8 + i7;
                                if (i5 != 0) {
                                }
                                paint2 = paint;
                                i4 = i5;
                                i19 = 1;
                            }
                        } else if (bArr4 == null) {
                            bArr3 = qLct9R1Ik;
                            bArr2 = bArr3;
                            i4 = 0;
                            while (true) {
                                pCMOplmOO = tg0Var.pCMOplmOO(2);
                                if (pCMOplmOO != 0) {
                                    i7 = i19;
                                    i6 = pCMOplmOO;
                                } else {
                                    if (tg0Var.HFMOOd6dn()) {
                                        pCMOplmOO2 = tg0Var.pCMOplmOO(3) + 3;
                                        i6 = tg0Var.pCMOplmOO(2);
                                    } else {
                                        if (tg0Var.HFMOOd6dn()) {
                                            i7 = i19;
                                            i5 = i4;
                                            i6 = 0;
                                        } else {
                                            int pCMOplmOO7 = tg0Var.pCMOplmOO(2);
                                            if (pCMOplmOO7 == 0) {
                                                c = 4;
                                                i5 = i19;
                                                i6 = 0;
                                                i7 = 0;
                                            } else if (pCMOplmOO7 == i19) {
                                                c = 4;
                                                i5 = i4;
                                                i7 = 2;
                                                i6 = 0;
                                            } else if (pCMOplmOO7 == 2) {
                                                c = 4;
                                                i5 = i4;
                                                i7 = tg0Var.pCMOplmOO(4) + 12;
                                                i6 = tg0Var.pCMOplmOO(2);
                                            } else if (pCMOplmOO7 != 3) {
                                                i5 = i4;
                                                i6 = 0;
                                                i7 = 0;
                                            } else {
                                                pCMOplmOO2 = tg0Var.pCMOplmOO(8) + 29;
                                                i6 = tg0Var.pCMOplmOO(2);
                                            }
                                            if (i7 != 0 || paint2 == null) {
                                                Ads_i8 = i14;
                                            } else {
                                                int i20 = i15 + 1;
                                                float f = i15;
                                                if (bArr2 != 0) {
                                                    i6 = bArr2[i6];
                                                }
                                                paint2.setColor(iArr[i6]);
                                                Ads_i8 = i14;
                                                canvas.drawRect(i14, f, i14 + i7, i20, paint2);
                                            }
                                            i14 = Ads_i8 + i7;
                                            if (i5 != 0) {
                                                tg0Var.QVd7WzeM();
                                                break;
                                            } else {
                                                paint2 = paint;
                                                i4 = i5;
                                                i19 = 1;
                                            }
                                        }
                                        c = 4;
                                        if (i7 != 0) {
                                        }
                                        Ads_i8 = i14;
                                        i14 = Ads_i8 + i7;
                                        if (i5 != 0) {
                                        }
                                    }
                                    i7 = pCMOplmOO2;
                                }
                                i5 = i4;
                                c = 4;
                                if (i7 != 0) {
                                }
                                Ads_i8 = i14;
                                i14 = Ads_i8 + i7;
                                if (i5 != 0) {
                                }
                            }
                        } else {
                            bArr2 = bArr4;
                            i4 = 0;
                            while (true) {
                                pCMOplmOO = tg0Var.pCMOplmOO(2);
                                if (pCMOplmOO != 0) {
                                }
                                i5 = i4;
                                c = 4;
                                if (i7 != 0) {
                                }
                                Ads_i8 = i14;
                                i14 = Ads_i8 + i7;
                                if (i5 != 0) {
                                }
                                paint2 = paint;
                                i4 = i5;
                                i19 = 1;
                            }
                        }
                    case 17:
                        byte[] bArr7 = i == 3 ? bArr5 == null ? rj2oTU : bArr5 : null;
                        boolean z2 = false;
                        while (true) {
                            int pCMOplmOO8 = tg0Var.pCMOplmOO(i16);
                            if (pCMOplmOO8 != 0) {
                                UI_i9 = 1;
                                Ads_z = z2;
                            } else if (tg0Var.HFMOOd6dn()) {
                                if (tg0Var.HFMOOd6dn()) {
                                    int pCMOplmOO9 = tg0Var.pCMOplmOO(i18);
                                    if (pCMOplmOO9 == 0) {
                                        UI_i9 = 1;
                                        Ads_z = z2;
                                        pCMOplmOO8 = 0;
                                    } else if (pCMOplmOO9 == 1) {
                                        Ads_z = z2;
                                        UI_i9 = i18;
                                        pCMOplmOO8 = 0;
                                    } else if (pCMOplmOO9 == i18) {
                                        pCMOplmOO3 = tg0Var.pCMOplmOO(i16) + 9;
                                        pCMOplmOO4 = tg0Var.pCMOplmOO(i16);
                                    } else if (pCMOplmOO9 != 3) {
                                        Ads_z = z2;
                                        pCMOplmOO8 = 0;
                                        UI_i9 = 0;
                                    } else {
                                        pCMOplmOO3 = tg0Var.pCMOplmOO(8) + 25;
                                        pCMOplmOO4 = tg0Var.pCMOplmOO(i16);
                                    }
                                } else {
                                    pCMOplmOO3 = tg0Var.pCMOplmOO(i18) + i16;
                                    pCMOplmOO4 = tg0Var.pCMOplmOO(i16);
                                }
                                UI_i9 = pCMOplmOO3;
                                Ads_z = z2;
                                pCMOplmOO8 = pCMOplmOO4;
                            } else {
                                int pCMOplmOO10 = tg0Var.pCMOplmOO(3);
                                if (pCMOplmOO10 != 0) {
                                    UI_i9 = pCMOplmOO10 + 2;
                                    Ads_z = z2;
                                    pCMOplmOO8 = 0;
                                } else {
                                    Ads_z = true;
                                    pCMOplmOO8 = 0;
                                    UI_i9 = 0;
                                }
                            }
                            if (UI_i9 == 0 || paint2 == null) {
                                i10 = i14;
                                i11 = i18;
                            } else {
                                int DataModel_i21 = i15 + 1;
                                float f2 = i15;
                                if (bArr7 != 0) {
                                    pCMOplmOO8 = bArr7[pCMOplmOO8];
                                }
                                paint2.setColor(iArr[pCMOplmOO8]);
                                i10 = i14;
                                i11 = 2;
                                canvas.drawRect(i14, f2, i14 + UI_i9, DataModel_i21, paint2);
                            }
                            i14 = i10 + UI_i9;
                            if (Ads_z) {
                                tg0Var.QVd7WzeM();
                                continue;
                            } else {
                                i18 = i11;
                                z2 = Ads_z;
                                i16 = 4;
                            }
                        }
                    case 18:
                        int i22 = i14;
                        int i23 = 0;
                        while (true) {
                            int pCMOplmOO11 = tg0Var.pCMOplmOO(8);
                            if (pCMOplmOO11 != 0) {
                                i12 = i23;
                                pCMOplmOO5 = i17;
                            } else if (tg0Var.HFMOOd6dn()) {
                                i12 = i23;
                                pCMOplmOO5 = tg0Var.pCMOplmOO(7);
                                pCMOplmOO11 = tg0Var.pCMOplmOO(8);
                            } else {
                                int pCMOplmOO12 = tg0Var.pCMOplmOO(7);
                                if (pCMOplmOO12 != 0) {
                                    i12 = i23;
                                    pCMOplmOO5 = pCMOplmOO12;
                                    pCMOplmOO11 = 0;
                                } else {
                                    i12 = i17;
                                    pCMOplmOO11 = 0;
                                    pCMOplmOO5 = 0;
                                }
                            }
                            if (pCMOplmOO5 == 0 || paint2 == null) {
                                i13 = i17;
                            } else {
                                paint2.setColor(iArr[pCMOplmOO11]);
                                i13 = i17;
                                canvas.drawRect(i22, i15, i22 + pCMOplmOO5, i15 + 1, paint2);
                            }
                            i22 += pCMOplmOO5;
                            if (i12 == 0) {
                                i17 = i13;
                                i23 = i12;
                            } else {
                                i14 = i22;
                                continue;
                            }
                        }
                    default:
                        switch (pCMOplmOO6) {
                            case 32:
                                bArr6 = JDp16(4, 4, tg0Var);
                                break;
                            case Token.GETPROP /* 33 */:
                                bArr4 = JDp16(4, 8, tg0Var);
                                break;
                            case Token.GETPROPNOWARN /* 34 */:
                                bArr5 = JDp16(16, 8, tg0Var);
                                break;
                            default:
                                continue;
                        }
                }
            } else {
                i15 += 2;
                i14 = i2;
            }
            paint2 = paint;
        }
    }

    public static Graphics_vIPEtc6 yzolvGg(Context context, Analytics_VTCCSLK vtccslk, Ads_VXsn68o vXsn68o, Net_bTOPMZH btopmzh, WorkMgr_kKz4q kkz4q, Ads_VXsn68o vXsn68o2, WorkMgr_kKz4q kkz4q2, MLInfer_uJAF4F ujaf4f, v01 v01Var, fcNDybMR fcndybmr, UI_un0 un0Var) {
        dNXb2UIQd dnxb2uiqd = new dNXb2UIQd(context, vtccslk, btopmzh, kkz4q2, ujaf4f);
        AekjZoDu aekjZoDu = new AekjZoDu(vXsn68o, ujaf4f, fcndybmr);
        MLInfer_UrjbLyl7b urjbLyl7b = khZwP.whjgU;
        HJNK3PWbq.whjgU(context);
        return new Graphics_vIPEtc6(dnxb2uiqd, aekjZoDu, new khZwP(new LyYQMOGGk(HJNK3PWbq.f6rOkeW().ezDzCv6(new XPtua(khZwP.ezDzCv6, khZwP.ul9uLJUM)).f6rOkeW("FIREBASE_CRASHLYTICS_REPORT", new kXHpHa("json"), khZwP.l844Z), ujaf4f.HFMOOd6dn(), v01Var)), kkz4q, vXsn68o2, vtccslk, un0Var);
    }

    @Override // defpackage.VduczD
    public llfS79duH HFMOOd6dn(oOwmwT oowmwt) {
        LBGuNyY pCMOplmOO = pCMOplmOO(oowmwt);
        return pCMOplmOO == null ? new llfS79duH(llfS79duH.ezDzCv6, llfS79duH.ul9uLJUM) : pCMOplmOO instanceof llfS79duH ? (llfS79duH) pCMOplmOO : new llfS79duH(null, pCMOplmOO);
    }

    public wrznDVW LjzdkTaiR(String str, String str2) {
        Object obj;
        Object obj2;
        Object obj3;
        str.getClass();
        List list = (List) ((OeH2scV0n) this.ADIKda).f6rOkeW();
        Object obj4 = null;
        if (str2 != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it.next();
                wrznDVW wrzndvw = (wrznDVW) obj3;
                if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, str2)) {
                    BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                    if ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof FLGIkr)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw2 = (wrznDVW) obj3;
            if (wrzndvw2 != null) {
                return wrzndvw2;
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            wrznDVW wrzndvw3 = (wrznDVW) obj;
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw3.f6rOkeW, str)) {
                BR5hKZl9 bR5hKZl92 = wrzndvw3.ul9uLJUM;
                if ((bR5hKZl92 instanceof hXQHzPE1) || (bR5hKZl92 instanceof FLGIkr)) {
                    break;
                }
            }
        }
        wrznDVW wrzndvw4 = (wrznDVW) obj;
        if (wrzndvw4 != null) {
            return wrzndvw4;
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it3.next();
            if (((wrznDVW) obj2).ul9uLJUM instanceof hXQHzPE1) {
                break;
            }
        }
        wrznDVW wrzndvw5 = (wrznDVW) obj2;
        if (wrzndvw5 != null) {
            return wrzndvw5;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            if (((wrznDVW) next).ul9uLJUM instanceof FLGIkr) {
                obj4 = next;
                break;
            }
        }
        return (wrznDVW) obj4;
    }

    public void LyrUgTu(HashMap hashMap, boolean Ads_z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            FUSQDn fUSQDn = (FUSQDn) entry.getKey();
            LBGuNyY lBGuNyY = (LBGuNyY) entry.getValue();
            int i = fUSQDn.ul9uLJUM;
            if (i == 1 || (i == 2 && Ads_z)) {
                lBGuNyY.get();
            }
        }
        iY60Nzk iy60nzk = (iY60Nzk) this.yzolvGg;
        synchronized (iy60nzk) {
            try {
                arrayDeque = iy60nzk.f6rOkeW;
                if (arrayDeque != null) {
                    iy60nzk.f6rOkeW = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                Analytics_hLre3N.K9OlLG();
            }
        }
    }

    public w42 O6GpiiET(String str, Executor executor) {
        ZoK0I6 zoK0I6;
        pvwaZB pvwazb;
        ArrayList ezDzCv6 = ((AekjZoDu) this.AAWjF6fH).ezDzCv6();
        ArrayList arrayList = new ArrayList();
        int size = ezDzCv6.size();
        int i = 0;
        while (i < size) {
            Object obj = ezDzCv6.get(i);
            i++;
            File file = (File) obj;
            try {
                MLInfer_UrjbLyl7b urjbLyl7b = AekjZoDu.HFMOOd6dn;
                String UgSSdblux = AekjZoDu.UgSSdblux(file);
                urjbLyl7b.getClass();
                arrayList.add(new ZoK0I6(MLInfer_UrjbLyl7b.pCMOplmOO(UgSSdblux), file.getName(), file));
            } catch (IOException unused) {
                Objects.toString(file);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ZoK0I6 zoK0I62 = (ZoK0I6) obj2;
            if (str == null || str.equals(zoK0I62.whjgU)) {
                khZwP khzwp = (khZwP) this.QVd7WzeM;
                Analytics_fWQCqv fwqcqv = zoK0I62.f6rOkeW;
                if (fwqcqv.UgSSdblux == null || fwqcqv.HFMOOd6dn == null) {
                    YKbtek whjgU = ((Analytics_VTCCSLK) this.LyrUgTu).whjgU(true);
                    Analytics_fWQCqv fwqcqv2 = zoK0I62.f6rOkeW;
                    String str2 = whjgU.f6rOkeW;
                    yOTtfOg9 f6rOkeW = fwqcqv2.f6rOkeW();
                    f6rOkeW.l844Z = str2;
                    Analytics_fWQCqv f6rOkeW2 = f6rOkeW.f6rOkeW();
                    String str3 = whjgU.whjgU;
                    yOTtfOg9 f6rOkeW3 = f6rOkeW2.f6rOkeW();
                    f6rOkeW3.UgSSdblux = str3;
                    zoK0I6 = new ZoK0I6(f6rOkeW3.f6rOkeW(), zoK0I62.whjgU, zoK0I62.ezDzCv6);
                } else {
                    zoK0I6 = zoK0I62;
                }
                boolean Ads_z = str != null;
                LyYQMOGGk lyYQMOGGk = khzwp.f6rOkeW;
                synchronized (lyYQMOGGk.UgSSdblux) {
                    try {
                        pvwaZB pvwazb2 = new pvwaZB();
                        if (Ads_z) {
                            ((AtomicInteger) lyYQMOGGk.ADIKda.AAWjF6fH).getAndIncrement();
                            if (lyYQMOGGk.UgSSdblux.size() < lyYQMOGGk.l844Z) {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                lyYQMOGGk.UgSSdblux.size();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                pvwazb = pvwazb2;
                                lyYQMOGGk.HFMOOd6dn.execute(new WorkMgr_Kbtp3P(1, lyYQMOGGk, zoK0I6, pvwazb2, false));
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                pvwazb.ezDzCv6(zoK0I6);
                            } else {
                                pvwazb = pvwazb2;
                                lyYQMOGGk.f6rOkeW();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                ((AtomicInteger) lyYQMOGGk.ADIKda.QVd7WzeM).getAndIncrement();
                                pvwazb.ezDzCv6(zoK0I6);
                            }
                        } else {
                            pvwazb = pvwazb2;
                            lyYQMOGGk.whjgU(zoK0I6, pvwazb);
                        }
                    } finally {
                    }
                }
                arrayList2.add(pvwazb.f6rOkeW.l844Z(executor, new MLInfer_w0AmcI(this)));
            }
        }
        return PoseTrack_RG1xsfDXV.O6GpiiET(arrayList2);
    }

    @Override // defpackage.WfVAZebBs
    public void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        boolean Ads_z;
        jc66USgmO jc66usgmo;
        char c;
        char c2;
        char c3;
        int i3;
        int i4;
        int i5;
        cY0C8Fn cy0c8fn;
        q17af q17afVar;
        SparseArray sparseArray;
        dsS3s dss3s;
        int i6;
        int i7;
        int Ads_i8;
        ArrayList arrayList;
        int UI_i9;
        q17af q17afVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        Canvas canvas = (Canvas) this.QVd7WzeM;
        cY0C8Fn cy0c8fn2 = (cY0C8Fn) this.LyrUgTu;
        tg0 tg0Var = new tg0(i + i2, bArr);
        tg0Var.ul9uLJUM(i);
        while (true) {
            Ads_z = true;
            if (tg0Var.whjgU() >= 48 && tg0Var.pCMOplmOO(8) == 15) {
                int pCMOplmOO = tg0Var.pCMOplmOO(8);
                int i14 = 16;
                int pCMOplmOO2 = tg0Var.pCMOplmOO(16);
                int pCMOplmOO3 = tg0Var.pCMOplmOO(16);
                int ezDzCv6 = tg0Var.ezDzCv6() + pCMOplmOO3;
                if (pCMOplmOO3 * 8 > tg0Var.whjgU()) {
                    EffectDef_ZbzY8.EdgpIq("Data field length exceeds limit");
                    tg0Var.UgSSdblux(tg0Var.whjgU());
                } else {
                    switch (pCMOplmOO) {
                        case 16:
                            if (pCMOplmOO2 == cy0c8fn2.f6rOkeW) {
                                FSKUaP fSKUaP = cy0c8fn2.ADIKda;
                                tg0Var.pCMOplmOO(8);
                                int pCMOplmOO4 = tg0Var.pCMOplmOO(4);
                                int pCMOplmOO5 = tg0Var.pCMOplmOO(2);
                                tg0Var.UgSSdblux(2);
                                SparseArray sparseArray2 = new SparseArray();
                                for (int i15 = pCMOplmOO3 - 2; i15 > 0; i15 -= 6) {
                                    int pCMOplmOO6 = tg0Var.pCMOplmOO(8);
                                    tg0Var.UgSSdblux(8);
                                    sparseArray2.put(pCMOplmOO6, new Z909QPC(tg0Var.pCMOplmOO(16), tg0Var.pCMOplmOO(16)));
                                }
                                FSKUaP fSKUaP2 = new FSKUaP(pCMOplmOO4, pCMOplmOO5, sparseArray2);
                                if (pCMOplmOO5 != 0) {
                                    cy0c8fn2.ADIKda = fSKUaP2;
                                    cy0c8fn2.ezDzCv6.clear();
                                    cy0c8fn2.ul9uLJUM.clear();
                                    cy0c8fn2.l844Z.clear();
                                    break;
                                } else if (fSKUaP != null && fSKUaP.ADIKda != pCMOplmOO4) {
                                    cy0c8fn2.ADIKda = fSKUaP2;
                                    break;
                                }
                            }
                            break;
                        case 17:
                            FSKUaP fSKUaP3 = cy0c8fn2.ADIKda;
                            SparseArray sparseArray3 = cy0c8fn2.ezDzCv6;
                            if (pCMOplmOO2 == cy0c8fn2.f6rOkeW && fSKUaP3 != null) {
                                int pCMOplmOO7 = tg0Var.pCMOplmOO(8);
                                tg0Var.UgSSdblux(4);
                                boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
                                tg0Var.UgSSdblux(3);
                                int pCMOplmOO8 = tg0Var.pCMOplmOO(16);
                                int pCMOplmOO9 = tg0Var.pCMOplmOO(16);
                                tg0Var.pCMOplmOO(3);
                                int pCMOplmOO10 = tg0Var.pCMOplmOO(3);
                                tg0Var.UgSSdblux(2);
                                int pCMOplmOO11 = tg0Var.pCMOplmOO(8);
                                int pCMOplmOO12 = tg0Var.pCMOplmOO(8);
                                int pCMOplmOO13 = tg0Var.pCMOplmOO(4);
                                int pCMOplmOO14 = tg0Var.pCMOplmOO(2);
                                tg0Var.UgSSdblux(2);
                                int i16 = pCMOplmOO3 - 10;
                                SparseArray sparseArray4 = new SparseArray();
                                while (i16 > 0) {
                                    int pCMOplmOO15 = tg0Var.pCMOplmOO(i14);
                                    int pCMOplmOO16 = tg0Var.pCMOplmOO(2);
                                    tg0Var.pCMOplmOO(2);
                                    int pCMOplmOO17 = tg0Var.pCMOplmOO(12);
                                    tg0Var.UgSSdblux(4);
                                    int pCMOplmOO18 = tg0Var.pCMOplmOO(12);
                                    int i17 = i16 - 6;
                                    if (pCMOplmOO16 == 1 || pCMOplmOO16 == 2) {
                                        tg0Var.pCMOplmOO(8);
                                        tg0Var.pCMOplmOO(8);
                                        i16 -= 8;
                                    } else {
                                        i16 = i17;
                                    }
                                    sparseArray4.put(pCMOplmOO15, new EiWf4uk(pCMOplmOO17, pCMOplmOO18));
                                    i14 = 16;
                                }
                                q17af q17afVar3 = new q17af(pCMOplmOO7, HFMOOd6dn, pCMOplmOO8, pCMOplmOO9, pCMOplmOO10, pCMOplmOO11, pCMOplmOO12, pCMOplmOO13, pCMOplmOO14, sparseArray4);
                                if (fSKUaP3.AAWjF6fH == 0 && (q17afVar2 = (q17af) sparseArray3.get(pCMOplmOO7)) != null) {
                                    int i18 = 0;
                                    while (true) {
                                        SparseArray sparseArray5 = q17afVar2.AAWjF6fH;
                                        if (i18 < sparseArray5.size()) {
                                            q17afVar3.AAWjF6fH.put(sparseArray5.keyAt(i18), (EiWf4uk) sparseArray5.valueAt(i18));
                                            i18++;
                                        }
                                    }
                                }
                                sparseArray3.put(q17afVar3.f6rOkeW, q17afVar3);
                                break;
                            }
                            break;
                        case 18:
                            if (pCMOplmOO2 == cy0c8fn2.f6rOkeW) {
                                YROTQaL u7AVZt5 = u7AVZt5(tg0Var, pCMOplmOO3);
                                cy0c8fn2.ul9uLJUM.put(u7AVZt5.f6rOkeW, u7AVZt5);
                                break;
                            } else if (pCMOplmOO2 == cy0c8fn2.whjgU) {
                                YROTQaL u7AVZt52 = u7AVZt5(tg0Var, pCMOplmOO3);
                                cy0c8fn2.UgSSdblux.put(u7AVZt52.f6rOkeW, u7AVZt52);
                                break;
                            }
                            break;
                        case 19:
                            if (pCMOplmOO2 == cy0c8fn2.f6rOkeW) {
                                NXbkWL5fX nccOKIk2y = nccOKIk2y(tg0Var);
                                cy0c8fn2.l844Z.put(nccOKIk2y.f6rOkeW, nccOKIk2y);
                                break;
                            } else if (pCMOplmOO2 == cy0c8fn2.whjgU) {
                                NXbkWL5fX nccOKIk2y2 = nccOKIk2y(tg0Var);
                                cy0c8fn2.HFMOOd6dn.put(nccOKIk2y2.f6rOkeW, nccOKIk2y2);
                                break;
                            }
                            break;
                        case 20:
                            if (pCMOplmOO2 == cy0c8fn2.f6rOkeW) {
                                tg0Var.UgSSdblux(4);
                                boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
                                tg0Var.UgSSdblux(3);
                                int pCMOplmOO19 = tg0Var.pCMOplmOO(16);
                                int pCMOplmOO20 = tg0Var.pCMOplmOO(16);
                                if (HFMOOd6dn2) {
                                    int pCMOplmOO21 = tg0Var.pCMOplmOO(16);
                                    i10 = tg0Var.pCMOplmOO(16);
                                    i13 = tg0Var.pCMOplmOO(16);
                                    i11 = tg0Var.pCMOplmOO(16);
                                    i12 = pCMOplmOO21;
                                } else {
                                    i10 = pCMOplmOO19;
                                    i11 = pCMOplmOO20;
                                    i12 = 0;
                                    i13 = 0;
                                }
                                cy0c8fn2.pCMOplmOO = new dsS3s(pCMOplmOO19, pCMOplmOO20, i12, i10, i13, i11);
                                break;
                            }
                            break;
                    }
                    tg0Var.ETXmI(ezDzCv6 - tg0Var.ezDzCv6());
                }
            }
        }
        FSKUaP fSKUaP4 = cy0c8fn2.ADIKda;
        if (fSKUaP4 == null) {
            d41 d41Var = h41.AAWjF6fH;
            jc66usgmo = new jc66USgmO(-9223372036854775807L, -9223372036854775807L, l51.yzolvGg);
        } else {
            dsS3s dss3s2 = cy0c8fn2.pCMOplmOO;
            if (dss3s2 == null) {
                dss3s2 = (dsS3s) this.ETXmI;
            }
            dsS3s dss3s3 = dss3s2;
            Bitmap bitmap = (Bitmap) this.wZgCypW;
            if (bitmap == null || dss3s3.f6rOkeW + 1 != bitmap.getWidth() || dss3s3.whjgU + 1 != ((Bitmap) this.wZgCypW).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(dss3s3.f6rOkeW + 1, dss3s3.whjgU + 1, Bitmap.Config.ARGB_8888);
                this.wZgCypW = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray6 = (SparseArray) fSKUaP4.QVd7WzeM;
            int i19 = 0;
            while (i19 < sparseArray6.size()) {
                canvas.save();
                Z909QPC z909qpc = (Z909QPC) sparseArray6.valueAt(i19);
                q17af q17afVar4 = (q17af) cy0c8fn2.ezDzCv6.get(sparseArray6.keyAt(i19));
                int i20 = z909qpc.f6rOkeW + dss3s3.ezDzCv6;
                int DataModel_i21 = z909qpc.whjgU + dss3s3.l844Z;
                int i22 = q17afVar4.ezDzCv6;
                int i23 = i20 + i22;
                int min = Math.min(i23, dss3s3.ul9uLJUM);
                boolean z2 = Ads_z;
                int i24 = q17afVar4.ul9uLJUM;
                int i25 = DataModel_i21 + i24;
                canvas.clipRect(i20, DataModel_i21, min, Math.min(i25, dss3s3.UgSSdblux));
                int i26 = q17afVar4.UgSSdblux;
                YROTQaL yROTQaL = (YROTQaL) cy0c8fn2.ul9uLJUM.get(i26);
                if (yROTQaL == null && (yROTQaL = (YROTQaL) cy0c8fn2.UgSSdblux.get(i26)) == null) {
                    yROTQaL = (YROTQaL) this.yzolvGg;
                }
                SparseArray sparseArray7 = q17afVar4.AAWjF6fH;
                SparseArray sparseArray8 = sparseArray6;
                int i27 = DataModel_i21;
                int i28 = 0;
                while (i28 < sparseArray7.size()) {
                    int keyAt = sparseArray7.keyAt(i28);
                    int i29 = i28;
                    EiWf4uk eiWf4uk = (EiWf4uk) sparseArray7.valueAt(i28);
                    int i30 = i20;
                    NXbkWL5fX nXbkWL5fX = (NXbkWL5fX) cy0c8fn2.l844Z.get(keyAt);
                    if (nXbkWL5fX == null) {
                        nXbkWL5fX = (NXbkWL5fX) cy0c8fn2.HFMOOd6dn.get(keyAt);
                    }
                    NXbkWL5fX nXbkWL5fX2 = nXbkWL5fX;
                    if (nXbkWL5fX2 != null) {
                        Paint paint = nXbkWL5fX2.whjgU ? null : (Paint) this.ADIKda;
                        cy0c8fn = cy0c8fn2;
                        int i31 = q17afVar4.l844Z;
                        q17af q17afVar5 = q17afVar4;
                        int i32 = i30 + eiWf4uk.f6rOkeW;
                        int i33 = i27 + eiWf4uk.whjgU;
                        int[] iArr = i31 == 3 ? yROTQaL.ul9uLJUM : i31 == 2 ? yROTQaL.ezDzCv6 : yROTQaL.whjgU;
                        q17afVar = q17afVar5;
                        dss3s = dss3s3;
                        Ads_i8 = i23;
                        sparseArray = sparseArray7;
                        Paint paint2 = paint;
                        i7 = i30;
                        arrayList = arrayList2;
                        UI_i9 = i22;
                        i6 = i24;
                        int i34 = i27;
                        i4 = i19;
                        i5 = i34;
                        wDcZsq(nXbkWL5fX2.ezDzCv6, iArr, i31, i32, i33, paint2, canvas);
                        wDcZsq(nXbkWL5fX2.ul9uLJUM, iArr, i31, i32, i33 + 1, paint2, canvas);
                    } else {
                        int i35 = i27;
                        i4 = i19;
                        i5 = i35;
                        cy0c8fn = cy0c8fn2;
                        q17afVar = q17afVar4;
                        sparseArray = sparseArray7;
                        dss3s = dss3s3;
                        i6 = i24;
                        i7 = i30;
                        Ads_i8 = i23;
                        arrayList = arrayList2;
                        UI_i9 = i22;
                    }
                    int i36 = i4;
                    i27 = i5;
                    i19 = i36;
                    q17afVar4 = q17afVar;
                    i20 = i7;
                    i28 = i29 + 1;
                    i23 = Ads_i8;
                    i22 = UI_i9;
                    arrayList2 = arrayList;
                    cy0c8fn2 = cy0c8fn;
                    dss3s3 = dss3s;
                    sparseArray7 = sparseArray;
                    i24 = i6;
                }
                int i37 = i27;
                int i38 = i19;
                cY0C8Fn cy0c8fn3 = cy0c8fn2;
                q17af q17afVar6 = q17afVar4;
                int i39 = i20;
                dsS3s dss3s4 = dss3s3;
                int i40 = i24;
                ArrayList arrayList3 = arrayList2;
                int i41 = i22;
                int i42 = i23;
                float f = i37;
                float f2 = i39;
                if (q17afVar6.whjgU) {
                    int i43 = q17afVar6.l844Z;
                    c2 = 3;
                    if (i43 == 3) {
                        i3 = yROTQaL.ul9uLJUM[q17afVar6.HFMOOd6dn];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i3 = i43 == 2 ? yROTQaL.ezDzCv6[q17afVar6.pCMOplmOO] : yROTQaL.whjgU[q17afVar6.ADIKda];
                    }
                    Paint paint3 = (Paint) this.AAWjF6fH;
                    paint3.setColor(i3);
                    c = c3;
                    canvas.drawRect(f2, f, i42, i25, paint3);
                } else {
                    c = 2;
                    c2 = 3;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.wZgCypW, i39, i37, i41, i40);
                float f3 = dss3s4.f6rOkeW;
                float f4 = f2 / f3;
                float f5 = dss3s4.whjgU;
                arrayList3.add(new Graphics_my(null, null, null, createBitmap2, f / f5, 0, 0, f4, 0, Integer.MIN_VALUE, -3.4028235E38f, i41 / f3, i40 / f5, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i19 = i38 + 1;
                arrayList2 = arrayList3;
                dss3s3 = dss3s4;
                sparseArray6 = sparseArray8;
                cy0c8fn2 = cy0c8fn3;
                Ads_z = z2;
            }
            jc66usgmo = new jc66USgmO(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        dvnaz1rfe.mo5wZgCypW(jc66usgmo);
    }

    @Override // defpackage.VduczD
    public synchronized LBGuNyY UgSSdblux(oOwmwT oowmwt) {
        kJLNwZHL kjlnwzhl = (kJLNwZHL) ((HashMap) this.QVd7WzeM).get(oowmwt);
        if (kjlnwzhl != null) {
            return kjlnwzhl;
        }
        return K9OlLG;
    }

    public void VqSO4Lt(Throwable th, Thread thread, String str, final xRXz3OJ xrxz3oj, boolean Ads_z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        final boolean equals = str.equals("crash");
        dNXb2UIQd dnxb2uiqd = (dNXb2UIQd) this.ADIKda;
        long j = xrxz3oj.whjgU;
        Context context = dnxb2uiqd.f6rOkeW;
        int i = context.getResources().getConfiguration().orientation;
        WorkMgr_kKz4q kkz4q = dnxb2uiqd.ul9uLJUM;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Graphics_hp hpVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            hpVar = new Graphics_hp(th3.getLocalizedMessage(), th3.getClass().getName(), kkz4q.HFMOOd6dn(th3.getStackTrace()), hpVar, 8);
        }
        Graphics_hp hpVar2 = hpVar;
        fHKXuHB fhkxuhb = new fHKXuHB();
        fhkxuhb.whjgU = str;
        fhkxuhb.f6rOkeW = j;
        fhkxuhb.HFMOOd6dn = (byte) (fhkxuhb.HFMOOd6dn | 1);
        REQBECyw VIhQS3 = Graphics_yhKfRoIU.rGxYDgGQl.VIhQS3(context);
        int i2 = ((gHCoHol9H) VIhQS3).ezDzCv6;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList A05T2PMh = Graphics_yhKfRoIU.A05T2PMh(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hpVar2.ETXmI;
        String name = thread.getName();
        if (name == null) {
            Analytics_hLre3N.HFMOOd6dn("Null name");
            return;
        }
        List ul9uLJUM = dNXb2UIQd.ul9uLJUM(stackTraceElementArr, 4);
        if (ul9uLJUM == null) {
            Analytics_hLre3N.HFMOOd6dn("Null frames");
            return;
        }
        arrayList.add(new uOWJkVUq(name, 4, ul9uLJUM));
        if (Ads_z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] HFMOOd6dn = kkz4q.HFMOOd6dn(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        Analytics_hLre3N.HFMOOd6dn("Null name");
                        return;
                    }
                    it = it2;
                    List ul9uLJUM2 = dNXb2UIQd.ul9uLJUM(HFMOOd6dn, 0);
                    if (ul9uLJUM2 == null) {
                        Analytics_hLre3N.HFMOOd6dn("Null frames");
                        return;
                    }
                    arrayList.add(new uOWJkVUq(name2, 0, ul9uLJUM2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        mqfeEJ88 ezDzCv6 = dNXb2UIQd.ezDzCv6(hpVar2, 0);
        UcNYi51T l844Z = dNXb2UIQd.l844Z();
        List f6rOkeW = dnxb2uiqd.f6rOkeW();
        if (f6rOkeW == null) {
            Analytics_hLre3N.HFMOOd6dn("Null binaries");
            return;
        }
        fhkxuhb.ezDzCv6 = new SKnBT6R(new G8HCX73(unmodifiableList, ezDzCv6, null, null, l844Z, f6rOkeW), null, null, valueOf, VIhQS3, A05T2PMh, i);
        fhkxuhb.ul9uLJUM = dnxb2uiqd.whjgU(i);
        NJ5EkSD f6rOkeW2 = fhkxuhb.f6rOkeW();
        Map map = xrxz3oj.ezDzCv6;
        WorkMgr_kKz4q kkz4q2 = (WorkMgr_kKz4q) this.ETXmI;
        Ads_VXsn68o vXsn68o = (Ads_VXsn68o) this.yzolvGg;
        final NE8husDNN AAWjF6fH = AAWjF6fH(ul9uLJUM(f6rOkeW2, kkz4q2, vXsn68o, map), vXsn68o);
        if (Ads_z) {
            ((AekjZoDu) this.AAWjF6fH).l844Z(AAWjF6fH, xrxz3oj.f6rOkeW, equals);
        } else {
            ((oTeQW) ((UI_un0) this.wZgCypW).QVd7WzeM).f6rOkeW(new Runnable() { // from class: WFPoZaEkl
                @Override // java.lang.Runnable
                public final void run() {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    ((AekjZoDu) Graphics_vIPEtc6.this.AAWjF6fH).l844Z(AAWjF6fH, xrxz3oj.f6rOkeW, equals);
                }
            });
        }
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        String str = (String) ((VEpzW) this.ADIKda).ezDzCv6();
        Object ezDzCv6 = ((VEpzW) this.AAWjF6fH).ezDzCv6();
        Object ezDzCv62 = ((VEpzW) this.QVd7WzeM).ezDzCv6();
        Context context = ((xPgZWIjS) ((UI_uv0) this.ETXmI).AAWjF6fH).AAWjF6fH;
        Object ezDzCv63 = ((VEpzW) this.yzolvGg).ezDzCv6();
        return new ROaJSeDg(str != null ? new File(context.getExternalFilesDir(null), str) : context.getExternalFilesDir(null), (gqQv0) ezDzCv6, (SKWcI1I) ezDzCv62, context, (oJID90Wrz) ezDzCv63, new VEpzW(new Ads_rg0(18, (VEpzW) this.LyrUgTu)), (NmlOR8) ((VEpzW) this.wZgCypW).ezDzCv6());
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new MLInfer_uJAF4F((Context) ((fEPHY8l) this.ADIKda).get(), (ryEePtx) ((fEPHY8l) this.AAWjF6fH).get(), (pcD6QGD1) ((fEPHY8l) this.QVd7WzeM).get(), (UI_un0) ((GLRender_lv1) this.ETXmI).get(), (Executor) ((fEPHY8l) this.yzolvGg).get(), (pcD6QGD1) ((fEPHY8l) this.LyrUgTu).get(), new Graphics_gYOzq72AO(15), new PoseTrack_SidGeT8(14), (pcD6QGD1) ((fEPHY8l) this.wZgCypW).get(), 6);
    }

    public void kYyJL6z() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            c12 whjgU = c12.whjgU();
            t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
            Context context = (Context) this.AAWjF6fH;
            String str = (String) this.QVd7WzeM;
            Ads_nj njVar = (Ads_nj) this.LyrUgTu;
            t1Var.getClass();
            mi miVar = (mi) new Ads_M9RMA(t1Var, context, whjgU, str, njVar).ul9uLJUM(context, false);
            this.ADIKda = miVar;
            if (miVar != null) {
                nc0 nc0Var = (nc0) this.ETXmI;
                nc0Var.yzolvGg = currentTimeMillis;
                miVar.pKfbhz1(new Ads_p9((ub0) this.yzolvGg, str));
                mi miVar2 = (mi) this.ADIKda;
                ((as1) this.wZgCypW).getClass();
                miVar2.NrZbcH(as1.VqSO4Lt(context, nc0Var));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.VduczD
    public synchronized LBGuNyY pCMOplmOO(oOwmwT oowmwt) {
        EffectDef_IbZHUkiv.rDKpR1(oowmwt, "Null interface requested.");
        return (LBGuNyY) ((HashMap) this.AAWjF6fH).get(oowmwt);
    }

    public void qLct9R1Ik() {
        HashMap hashMap = (HashMap) this.AAWjF6fH;
        HashMap hashMap2 = (HashMap) this.QVd7WzeM;
        for (FUSQDn fUSQDn : ((HashMap) this.ADIKda).keySet()) {
            for (CWnn3LT3 cWnn3LT3 : fUSQDn.ezDzCv6) {
                boolean Ads_z = cWnn3LT3.whjgU == 2;
                oOwmwT oowmwt = cWnn3LT3.f6rOkeW;
                if (Ads_z && !hashMap2.containsKey(oowmwt)) {
                    Set set = Collections.EMPTY_SET;
                    kJLNwZHL kjlnwzhl = new kJLNwZHL();
                    kjlnwzhl.whjgU = null;
                    kjlnwzhl.f6rOkeW = Collections.newSetFromMap(new ConcurrentHashMap());
                    kjlnwzhl.f6rOkeW.addAll(set);
                    hashMap2.put(oowmwt, kjlnwzhl);
                } else if (hashMap.containsKey(oowmwt)) {
                    continue;
                } else {
                    int i = cWnn3LT3.whjgU;
                    if (i == 1) {
                        throw new kGm8R5("Unsatisfied dependency for component " + fUSQDn + ": " + oowmwt, 1);
                    }
                    if (i != 2) {
                        hashMap.put(oowmwt, new llfS79duH(llfS79duH.ezDzCv6, llfS79duH.ul9uLJUM));
                    }
                }
            }
        }
    }

    public ArrayList rGxYDgGQl() {
        HashMap hashMap = (HashMap) this.QVd7WzeM;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.ADIKda).entrySet()) {
            FUSQDn fUSQDn = (FUSQDn) entry.getKey();
            if (fUSQDn.l844Z != 0) {
                LBGuNyY lBGuNyY = (LBGuNyY) entry.getValue();
                for (oOwmwT oowmwt : fUSQDn.whjgU) {
                    if (!hashMap2.containsKey(oowmwt)) {
                        hashMap2.put(oowmwt, new HashSet());
                    }
                    ((Set) hashMap2.get(oowmwt)).add(lBGuNyY);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                kJLNwZHL kjlnwzhl = (kJLNwZHL) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new Graphics_gSRIzyH7(kjlnwzhl, 4, (LBGuNyY) it.next()));
                }
            } else {
                oOwmwT oowmwt2 = (oOwmwT) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                kJLNwZHL kjlnwzhl2 = new kJLNwZHL();
                kjlnwzhl2.whjgU = null;
                kjlnwzhl2.f6rOkeW = Collections.newSetFromMap(new ConcurrentHashMap());
                kjlnwzhl2.f6rOkeW.addAll(set);
                hashMap.put(oowmwt2, kjlnwzhl2);
            }
        }
        return arrayList;
    }

    public ArrayList rj2oTU(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.AAWjF6fH;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            FUSQDn fUSQDn = (FUSQDn) obj;
            if (fUSQDn.l844Z == 0) {
                LBGuNyY lBGuNyY = (LBGuNyY) ((HashMap) this.ADIKda).get(fUSQDn);
                for (oOwmwT oowmwt : fUSQDn.whjgU) {
                    if (hashMap.containsKey(oowmwt)) {
                        arrayList2.add(new Graphics_gSRIzyH7((llfS79duH) ((LBGuNyY) hashMap.get(oowmwt)), 3, lBGuNyY));
                    } else {
                        hashMap.put(oowmwt, lBGuNyY);
                    }
                }
            }
        }
        return arrayList2;
    }

    public qj1 wG8XtF() {
        UI_kt ktVar;
        UI_kt ktVar2;
        rj1 rj1Var = (rj1) this.ADIKda;
        if (rj1Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        UI_kt ktVar3 = (UI_kt) this.QVd7WzeM;
        if (ktVar3 == null || (ktVar = (UI_kt) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without prime factors");
            return null;
        }
        UI_kt ktVar4 = (UI_kt) this.AAWjF6fH;
        if (ktVar4 == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without private exponent");
            return null;
        }
        UI_kt ktVar5 = (UI_kt) this.yzolvGg;
        if (ktVar5 == null || (ktVar2 = (UI_kt) this.LyrUgTu) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without prime exponents");
            return null;
        }
        UI_kt ktVar6 = (UI_kt) this.wZgCypW;
        if (ktVar6 == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigInteger = rj1Var.yzolvGg.whjgU;
        BigInteger bigInteger2 = rj1Var.LyrUgTu;
        BigInteger bigInteger3 = (BigInteger) ktVar3.AAWjF6fH;
        BigInteger bigInteger4 = (BigInteger) ktVar.AAWjF6fH;
        BigInteger bigInteger5 = (BigInteger) ktVar4.AAWjF6fH;
        BigInteger bigInteger6 = (BigInteger) ktVar5.AAWjF6fH;
        BigInteger bigInteger7 = (BigInteger) ktVar2.AAWjF6fH;
        BigInteger bigInteger8 = (BigInteger) ktVar6.AAWjF6fH;
        if (!bigInteger3.isProbablePrime(10)) {
            Analytics_BvM6dqV.QVd7WzeM("p Net_is not a prime");
            return null;
        }
        if (!bigInteger4.isProbablePrime(10)) {
            Analytics_BvM6dqV.QVd7WzeM("q Net_is not a prime");
            return null;
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            Analytics_BvM6dqV.QVd7WzeM("Prime p times prime q Net_is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger subtract = bigInteger3.subtract(bigInteger9);
        BigInteger subtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2)).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("D Net_is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger6).mod(subtract).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("dP Net_is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger7).mod(subtract2).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("dQ Net_is invalid.");
            return null;
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new qj1((rj1) this.ADIKda, (UI_kt) this.QVd7WzeM, (UI_kt) this.ETXmI, (UI_kt) this.AAWjF6fH, (UI_kt) this.yzolvGg, (UI_kt) this.LyrUgTu, (UI_kt) this.wZgCypW);
        }
        Analytics_BvM6dqV.QVd7WzeM("qInv Net_is invalid.");
        return null;
    }

    public ApplicationExitInfo wZgCypW(String str, List list, Predicate predicate) {
        long timestamp;
        long lastModified = ((AekjZoDu) this.AAWjF6fH).whjgU.ezDzCv6(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo ADIKda = saBwNACiN.ADIKda(it.next());
            timestamp = ADIKda.getTimestamp();
            if (timestamp >= lastModified && predicate.test(ADIKda)) {
                return ADIKda;
            }
        }
        return null;
    }

    public /* synthetic */ Graphics_vIPEtc6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
        this.LyrUgTu = obj6;
        this.wZgCypW = obj7;
    }

    public Graphics_vIPEtc6(Context context, String str, nc0 nc0Var, ub0 ub0Var) {
        this.LyrUgTu = new Ads_nj();
        this.AAWjF6fH = context;
        this.QVd7WzeM = str;
        this.ETXmI = nc0Var;
        this.yzolvGg = ub0Var;
        this.wZgCypW = as1.rj2oTU;
    }

    public Graphics_vIPEtc6(OeH2scV0n oeH2scV0n, hykPaUvU hykpauvu, Iq5AhYq iq5AhYq) {
        hykpauvu.getClass();
        this.ADIKda = oeH2scV0n;
        this.AAWjF6fH = hykpauvu;
        this.QVd7WzeM = iq5AhYq;
        this.ETXmI = new MediaCodec_khwFzL(12);
        this.yzolvGg = new pv(64, 3);
        this.LyrUgTu = new gUgBW1mY(7);
        this.wZgCypW = new gUgBW1mY(7);
    }
}
