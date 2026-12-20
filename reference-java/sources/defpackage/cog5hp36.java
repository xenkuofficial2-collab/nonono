package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public abstract class cog5hp36 {
    public static final BitmapEffectRenderer_Merged f6rOkeW;
    public static final aTQs3 whjgU;

    static {
        PoseTrack_fr1.ezDzCv6("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f6rOkeW = new AMlAeY();
        } else if (i >= 28) {
            f6rOkeW = new uNC4I();
        } else {
            f6rOkeW = new Ag7ghf();
        }
        whjgU = new aTQs3(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r3.equals(r9) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface f6rOkeW(Context context, PO8ff pO8ff, Resources resources, int i, String str, int i2, int i3, UI_gvdXcGa4 gvdxcga4, boolean Ads_z) {
        Typeface QVd7WzeM;
        Typeface typeface;
        List unmodifiableList;
        int i4 = 23;
        if (pO8ff instanceof MpeoilIt0) {
            MpeoilIt0 mpeoilIt0 = (MpeoilIt0) pO8ff;
            String str2 = mpeoilIt0.l844Z;
            Typeface typeface2 = null;
            char c = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (gvdxcga4 != null) {
                    new Handler(Looper.getMainLooper()).post(new Graphics_gSRIzyH7(gvdxcga4, i4, typeface));
                }
                return typeface;
            }
            int i5 = 1;
            boolean z2 = !Ads_z ? gvdxcga4 != null : mpeoilIt0.ul9uLJUM != 0;
            int i6 = Ads_z ? mpeoilIt0.ezDzCv6 : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(c, 18);
            oDfsaj.AAWjF6fH = gvdxcga4;
            XuDD69K2 xuDD69K2 = mpeoilIt0.whjgU;
            XuDD69K2 xuDD69K22 = mpeoilIt0.f6rOkeW;
            int i7 = 2;
            if (xuDD69K2 != null) {
                Object[] objArr = {xuDD69K22, xuDD69K2};
                ArrayList arrayList = new ArrayList(2);
                for (int Ads_i8 = 0; Ads_i8 < 2; Ads_i8++) {
                    Object obj = objArr[Ads_i8];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = new Object[]{xuDD69K22}[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            wQbYB0Rfh wqbyb0rfh = new wQbYB0Rfh(handler, 0);
            WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(oDfsaj, i7, wqbyb0rfh);
            if (!z2) {
                String f6rOkeW2 = Tvdh24s.f6rOkeW(unmodifiableList, i3);
                Typeface typeface3 = (Typeface) Tvdh24s.f6rOkeW.f6rOkeW(f6rOkeW2);
                if (typeface3 != null) {
                    wqbyb0rfh.execute(new Graphics_d10(oDfsaj, i5, typeface3));
                    typeface2 = typeface3;
                } else {
                    ndJKljr9 ndjkljr9 = new ndJKljr9(c, utE8I3HR0);
                    synchronized (Tvdh24s.ezDzCv6) {
                        try {
                            ZFJHZ41h zFJHZ41h = Tvdh24s.ul9uLJUM;
                            ArrayList arrayList3 = (ArrayList) zFJHZ41h.get(f6rOkeW2);
                            if (arrayList3 != null) {
                                arrayList3.add(ndjkljr9);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(ndjkljr9);
                                zFJHZ41h.put(f6rOkeW2, arrayList4);
                                cAGY6v4 cagy6v4 = new cAGY6v4(f6rOkeW2, context, unmodifiableList, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = Tvdh24s.whjgU;
                                ndJKljr9 ndjkljr92 = new ndJKljr9(i5, f6rOkeW2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                WorkMgr_Kbtp3P kbtp3P = new WorkMgr_Kbtp3P();
                                kbtp3P.AAWjF6fH = cagy6v4;
                                kbtp3P.QVd7WzeM = ndjkljr92;
                                kbtp3P.ETXmI = handler2;
                                threadPoolExecutor.execute(kbtp3P);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    Analytics_hLre3N.wZgCypW("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                XuDD69K2 xuDD69K23 = (XuDD69K2) unmodifiableList.get(0);
                aTQs3 atqs3 = Tvdh24s.f6rOkeW;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{xuDD69K23}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String f6rOkeW3 = Tvdh24s.f6rOkeW(Collections.unmodifiableList(arrayList5), i3);
                Typeface typeface4 = (Typeface) Tvdh24s.f6rOkeW.f6rOkeW(f6rOkeW3);
                if (typeface4 != null) {
                    wqbyb0rfh.execute(new Graphics_d10(oDfsaj, i5, typeface4));
                    typeface2 = typeface4;
                } else if (i6 == -1) {
                    Object[] objArr2 = {xuDD69K23};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr2[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    BSw04AUW7 whjgU2 = Tvdh24s.whjgU(f6rOkeW3, context, Collections.unmodifiableList(arrayList6), i3);
                    utE8I3HR0.QVd7WzeM(whjgU2);
                    typeface2 = whjgU2.f6rOkeW;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    BSw04AUW7 bSw04AUW7 = (BSw04AUW7) Tvdh24s.whjgU.submit(new cAGY6v4(f6rOkeW3, context, xuDD69K23, i3, 0)).get(i6, TimeUnit.MILLISECONDS);
                                    utE8I3HR0.QVd7WzeM(bSw04AUW7);
                                    typeface2 = bSw04AUW7.f6rOkeW;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        ((wQbYB0Rfh) utE8I3HR0.QVd7WzeM).execute(new UI_Xmx261((WorkMgr_ODfsaj) utE8I3HR0.AAWjF6fH, -3));
                    }
                }
            }
            QVd7WzeM = typeface2;
        } else {
            QVd7WzeM = f6rOkeW.QVd7WzeM(context, (OBIHl) pO8ff, resources, i3);
            if (gvdxcga4 != null) {
                if (QVd7WzeM != null) {
                    new Handler(Looper.getMainLooper()).post(new Graphics_gSRIzyH7(gvdxcga4, i4, QVd7WzeM));
                } else {
                    gvdxcga4.f6rOkeW(-3);
                }
            }
        }
        if (QVd7WzeM != null) {
            whjgU.whjgU(whjgU(resources, i, str, i2, i3), QVd7WzeM);
        }
        return QVd7WzeM;
    }

    public static String whjgU(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
