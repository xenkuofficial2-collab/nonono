package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.Ads_io.BufferedReader;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.Ads_io.OutputStreamWriter;
import java.Ads_io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MLInfer_uJAF4F implements INDktqpx {
    public static MLInfer_uJAF4F rj2oTU;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object VqSO4Lt;
    public Object qLct9R1Ik;
    public Object wZgCypW;
    public Object yzolvGg;

    public MLInfer_uJAF4F(Application application) {
        this.ADIKda = 0;
        this.AAWjF6fH = this;
        MediaCodec_q20 q20Var = new MediaCodec_q20(17, application);
        this.QVd7WzeM = q20Var;
        l32 f6rOkeW = l32.f6rOkeW(new UI_UCRH6ME(22, q20Var));
        this.ETXmI = f6rOkeW;
        l32 f6rOkeW2 = l32.f6rOkeW(EffectDef_mkhcLAB.pCMOplmOO);
        this.yzolvGg = f6rOkeW2;
        int i = 20;
        l32 f6rOkeW3 = l32.f6rOkeW(new WorkMgr_ODfsaj(28, new UI_UCRH6ME(i, this)));
        this.LyrUgTu = f6rOkeW3;
        int i2 = 1;
        qw1 qw1Var = new qw1(q20Var, f6rOkeW, i2);
        l32 f6rOkeW4 = l32.f6rOkeW(new un(21));
        this.wZgCypW = f6rOkeW4;
        QMPlca qMPlca = new QMPlca(q20Var, f6rOkeW, l32.f6rOkeW(new qw1(q20Var, l32.f6rOkeW(new g6(i, q20Var)), 0)));
        this.qLct9R1Ik = qMPlca;
        l32 f6rOkeW5 = l32.f6rOkeW(new UI_SfPYoFu(8, f6rOkeW2, q20Var, l32.f6rOkeW(new Billing_jm(i2, q20Var))));
        this.K9OlLG = f6rOkeW5;
        this.VqSO4Lt = l32.f6rOkeW(new PoseTrack_BwRocq(f6rOkeW, new Net_bTOPMZH(q20Var, f6rOkeW2, f6rOkeW, f6rOkeW3, qw1Var, new Graphics_hp(f6rOkeW4, qMPlca, f6rOkeW, f6rOkeW5, 10), f6rOkeW4, f6rOkeW5), f6rOkeW3, f6rOkeW5));
    }

    public static final H2ruV ETXmI(String str, Map map) {
        tCN3uD tcn3ud;
        if (str == null || (tcn3ud = (tCN3uD) map.get(str)) == null) {
            return null;
        }
        return tcn3ud.f6rOkeW;
    }

    public static MLInfer_uJAF4F wZgCypW(Context context) {
        MLInfer_uJAF4F ujaf4f;
        synchronized (MLInfer_uJAF4F.class) {
            try {
                if (rj2oTU == null) {
                    Application application = (Application) context.getApplicationContext();
                    application.getClass();
                    rj2oTU = new MLInfer_uJAF4F(application);
                }
                ujaf4f = rj2oTU;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ujaf4f;
    }

    public static H2ruV yzolvGg(H2ruV h2ruV, H2ruV h2ruV2) {
        Object obj;
        h2ruV.getClass();
        h2ruV2.getClass();
        H2ruV h2ruV3 = UIZMtGUH.whjgU;
        H2ruV l844Z = h2ruV3.l844Z(-1.0f);
        H2ruV h2ruV4 = UIZMtGUH.ezDzCv6;
        H2ruV l844Z2 = h2ruV4.l844Z(-1.0f);
        H2ruV h2ruV5 = UIZMtGUH.ul9uLJUM;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(h2ruV3, l844Z, h2ruV4, l844Z2, h2ruV5, h2ruV5.l844Z(-1.0f));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : w1oFEcp8) {
            DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
            if (Math.abs(UIZMtGUH.whjgU((H2ruV) obj2, h2ruV2)) < 0.5f) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                float whjgU = UIZMtGUH.whjgU((H2ruV) next, h2ruV);
                do {
                    Object next2 = it.next();
                    DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                    float whjgU2 = UIZMtGUH.whjgU((H2ruV) next2, h2ruV);
                    if (Float.compare(whjgU, whjgU2) < 0) {
                        next = next2;
                        whjgU = whjgU2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        H2ruV h2ruV6 = (H2ruV) obj;
        if (h2ruV6 == null) {
            h2ruV6 = UIZMtGUH.ul9uLJUM;
        }
        DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
        H2ruV f6rOkeW = UIZMtGUH.f6rOkeW(h2ruV6.ezDzCv6(h2ruV2.l844Z(UIZMtGUH.whjgU(h2ruV6, h2ruV2))));
        return f6rOkeW == null ? h2ruV6 : f6rOkeW;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f9, code lost:
    
        if (r2 > 1.0E-5f) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0298  */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ziZyFV AAWjF6fH(ziZyFV zizyfv) {
        Boolean bool;
        H2ruV f6rOkeW;
        Iterator it;
        H2ruV ul9uLJUM;
        H2ruV f6rOkeW2;
        H2ruV f6rOkeW3;
        H2ruV h2ruV;
        H2ruV QVd7WzeM;
        H2ruV h2ruV2;
        H2ruV f6rOkeW4;
        float floatValue;
        ?? r4;
        xTCUf4aI xtcuf4ai = (xTCUf4aI) this.VqSO4Lt;
        PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.AAWjF6fH;
        List list = zizyfv.ul9uLJUM;
        int ordinal = zizyfv.ezDzCv6.ordinal();
        if (ordinal != 1) {
            if (ordinal != 4) {
                return zizyfv;
            }
            Map UgSSdblux = UgSSdblux();
            if (UgSSdblux == null || (h2ruV = (H2ruV) UgSSdblux.get(list.get(0))) == null) {
                return null;
            }
            String str = (String) list.get(0);
            H2ruV h2ruV3 = zizyfv.VqSO4Lt;
            str.getClass();
            h2ruV3.getClass();
            VyuNBw vyuNBw = (VyuNBw) this.yzolvGg;
            Float f = (Float) this.QVd7WzeM;
            H2ruV QVd7WzeM2 = vyuNBw.QVd7WzeM(guo9vfan, f, str, UIZMtGUH.whjgU);
            if (QVd7WzeM2 == null || (QVd7WzeM = vyuNBw.QVd7WzeM(guo9vfan, f, str, UIZMtGUH.ezDzCv6)) == null) {
                f6rOkeW4 = null;
                h2ruV2 = null;
            } else {
                h2ruV2 = null;
                H2ruV QVd7WzeM3 = vyuNBw.QVd7WzeM(guo9vfan, f, str, UIZMtGUH.ul9uLJUM);
                if (QVd7WzeM3 == null) {
                    f6rOkeW4 = null;
                } else {
                    DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                    float whjgU = UIZMtGUH.whjgU(QVd7WzeM2, h2ruV3);
                    float whjgU2 = UIZMtGUH.whjgU(QVd7WzeM, h2ruV3);
                    float whjgU3 = UIZMtGUH.whjgU(QVd7WzeM3, h2ruV3);
                    if (Math.abs(whjgU) > Float.MAX_VALUE || Math.abs(whjgU2) > Float.MAX_VALUE || Math.abs(whjgU3) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return null;
                    }
                    float floatValue2 = ((Number) ((xTCUf4aI) this.qLct9R1Ik).getValue()).floatValue();
                    f6rOkeW4 = UIZMtGUH.f6rOkeW(new H2ruV(whjgU * floatValue2, whjgU2 * floatValue2, whjgU3 * floatValue2));
                }
            }
            if (f6rOkeW4 == null) {
                f6rOkeW4 = (H2ruV) xtcuf4ai.getValue();
            }
            H2ruV h2ruV4 = (H2ruV) UgSSdblux.get(list.get(0));
            String str2 = (String) BVWVeKmIb.rhcemTaC(list, 1);
            H2ruV h2ruV5 = str2 != null ? (H2ruV) UgSSdblux.get(str2) : h2ruV2;
            if (h2ruV4 != null && h2ruV5 != null) {
                DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                H2ruV ezDzCv6 = h2ruV4.ezDzCv6(h2ruV5);
                float sqrt = ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv6, ezDzCv6))) * 3.0f;
                Float valueOf = Float.valueOf(sqrt);
                if (Math.abs(sqrt) <= Float.MAX_VALUE) {
                    r4 = valueOf;
                }
                r4 = h2ruV2;
                if (r4 != 0) {
                    floatValue = r4.floatValue();
                    return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, h2ruV.ul9uLJUM(f6rOkeW4.l844Z(floatValue)), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262015);
                }
            }
            DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
            x2H0KUDb1 x2h0kudb1 = guo9vfan.ul9uLJUM;
            H2ruV ezDzCv62 = x2h0kudb1.whjgU.ezDzCv6(x2h0kudb1.f6rOkeW);
            float sqrt2 = ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv62, ezDzCv62))) * 0.15f;
            ?? valueOf2 = (Math.abs(sqrt2) > Float.MAX_VALUE || sqrt2 <= 1.0E-5f) ? h2ruV2 : Float.valueOf(sqrt2);
            floatValue = valueOf2 != 0 ? valueOf2.floatValue() : 1.0f;
            return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, h2ruV.ul9uLJUM(f6rOkeW4.l844Z(floatValue)), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262015);
        }
        Map UgSSdblux2 = UgSSdblux();
        if (UgSSdblux2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            H2ruV h2ruV6 = (H2ruV) UgSSdblux2.get((String) it2.next());
            if (h2ruV6 == null) {
                return null;
            }
            arrayList.add(h2ruV6);
        }
        H2ruV h2ruV7 = (H2ruV) arrayList.get(0);
        H2ruV h2ruV8 = (H2ruV) arrayList.get(1);
        H2ruV h2ruV9 = (H2ruV) arrayList.get(2);
        String str3 = (String) list.get(2);
        str3.getClass();
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.LyrUgTu;
        if (x6fMYNBX != null) {
            QYVbb qYVbb = x6fMYNBX.UgSSdblux;
            QYVbb qYVbb2 = x6fMYNBX.l844Z;
            if (str3.equals(qYVbb2.ul9uLJUM) || str3.equals(qYVbb.ul9uLJUM)) {
                bool = Boolean.TRUE;
            } else if (str3.equals(qYVbb2.HFMOOd6dn) || str3.equals(qYVbb.HFMOOd6dn)) {
                bool = Boolean.FALSE;
            }
            h2ruV7.getClass();
            h2ruV8.getClass();
            h2ruV9.getClass();
            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
            H2ruV ezDzCv63 = h2ruV8.ezDzCv6(h2ruV7);
            float sqrt3 = (float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv63, ezDzCv63));
            H2ruV ezDzCv64 = h2ruV9.ezDzCv6(h2ruV8);
            float sqrt4 = ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv64, ezDzCv64))) + sqrt3;
            Float valueOf3 = sqrt4 > 1.0E-6f ? Float.valueOf(sqrt4) : null;
            float floatValue3 = valueOf3 == null ? valueOf3.floatValue() : 1.0f;
            f6rOkeW = UIZMtGUH.f6rOkeW(h2ruV9.ezDzCv6(h2ruV7));
            if (f6rOkeW != null) {
                H2ruV ezDzCv65 = h2ruV8.ezDzCv6(h2ruV7);
                H2ruV ezDzCv66 = ezDzCv65.ezDzCv6(f6rOkeW.l844Z(UIZMtGUH.whjgU(ezDzCv65, f6rOkeW)));
                if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv66, ezDzCv66))) > 0.02f * floatValue3 && (f6rOkeW3 = UIZMtGUH.f6rOkeW(ezDzCv66)) != null) {
                    ul9uLJUM = h2ruV8.ul9uLJUM(f6rOkeW3.l844Z(floatValue3));
                    return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, h2ruV9, ul9uLJUM, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261759);
                }
            }
            float f2 = !EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE) ? -1.0f : 1.0f;
            it = oq9Xze3p.w1oFEcp8(((H2ruV) xtcuf4ai.getValue()).l844Z(f2), ((H2ruV) ((xTCUf4aI) this.K9OlLG).getValue()).l844Z(f2)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    H2ruV h2ruV10 = (H2ruV) it.next();
                    if (f6rOkeW != null) {
                        DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                        h2ruV10 = h2ruV10.ezDzCv6(f6rOkeW.l844Z(UIZMtGUH.whjgU(h2ruV10, f6rOkeW)));
                    }
                    DataModel_eQlr9C eqlr9c6 = UIZMtGUH.f6rOkeW;
                    if (((float) Math.sqrt(UIZMtGUH.whjgU(h2ruV10, h2ruV10))) > 0.1f && (f6rOkeW2 = UIZMtGUH.f6rOkeW(h2ruV10)) != null) {
                        ul9uLJUM = h2ruV8.ul9uLJUM(f6rOkeW2.l844Z(floatValue3));
                        break;
                    }
                } else {
                    ul9uLJUM = h2ruV8.ul9uLJUM(((H2ruV) xtcuf4ai.getValue()).l844Z(f2 * floatValue3));
                    break;
                }
            }
            return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, h2ruV9, ul9uLJUM, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261759);
        }
        bool = null;
        h2ruV7.getClass();
        h2ruV8.getClass();
        h2ruV9.getClass();
        DataModel_eQlr9C eqlr9c42 = UIZMtGUH.f6rOkeW;
        H2ruV ezDzCv632 = h2ruV8.ezDzCv6(h2ruV7);
        float sqrt32 = (float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv632, ezDzCv632));
        H2ruV ezDzCv642 = h2ruV9.ezDzCv6(h2ruV8);
        float sqrt42 = ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv642, ezDzCv642))) + sqrt32;
        if (sqrt42 > 1.0E-6f) {
        }
        if (valueOf3 == null) {
        }
        f6rOkeW = UIZMtGUH.f6rOkeW(h2ruV9.ezDzCv6(h2ruV7));
        if (f6rOkeW != null) {
        }
        if (!EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE)) {
        }
        it = oq9Xze3p.w1oFEcp8(((H2ruV) xtcuf4ai.getValue()).l844Z(f2), ((H2ruV) ((xTCUf4aI) this.K9OlLG).getValue()).l844Z(f2)).iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, h2ruV9, ul9uLJUM, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261759);
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0028 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x041e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ADIKda(final nq7dCf nq7dcf, int i) {
        byte[] bArr;
        KOOxifL3 kOOxifL3;
        long j;
        Iterable iterable;
        c4z6B6DGJ c4z6b6dgj;
        String str;
        c4z6B6DGJ c4z6b6dgj2;
        int i2;
        Graphics_dVNAZ1rfE pCMOplmOO;
        String str2;
        Integer num;
        Iterable iterable2;
        MLInfer_uJAF4F ujaf4f;
        byte[] bArr2;
        int i3;
        final MLInfer_uJAF4F ujaf4f2 = this;
        byte[] bArr3 = nq7dcf.whjgU;
        pcD6QGD1 pcd6qgd1 = (pcD6QGD1) ujaf4f2.wZgCypW;
        KOOxifL3 f6rOkeW = ((ryEePtx) ujaf4f2.QVd7WzeM).f6rOkeW(nq7dcf.f6rOkeW);
        long j2 = 0;
        while (((Boolean) pcd6qgd1.HFMOOd6dn(new JMynTU3J(ujaf4f2) { // from class: Y3NQLaW
            public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

            {
                this.AAWjF6fH = ujaf4f2;
            }

            @Override // defpackage.JMynTU3J
            public final Object l844Z() {
                Boolean bool;
                int i4 = r3;
                nq7dCf nq7dcf2 = nq7dcf;
                MLInfer_uJAF4F ujaf4f3 = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        pcD6QGD1 pcd6qgd12 = (pcD6QGD1) ujaf4f3.ETXmI;
                        SQLiteDatabase f6rOkeW2 = pcd6qgd12.f6rOkeW();
                        f6rOkeW2.beginTransaction();
                        try {
                            Long whjgU = pcD6QGD1.whjgU(f6rOkeW2, nq7dcf2);
                            if (whjgU == null) {
                                bool = Boolean.FALSE;
                            } else {
                                Cursor rawQuery = pcd6qgd12.f6rOkeW().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{whjgU.toString()});
                                try {
                                    Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                    rawQuery.close();
                                    bool = valueOf;
                                } catch (Throwable th) {
                                    rawQuery.close();
                                    throw th;
                                }
                            }
                            f6rOkeW2.setTransactionSuccessful();
                            return bool;
                        } finally {
                            f6rOkeW2.endTransaction();
                        }
                    default:
                        pcD6QGD1 pcd6qgd13 = (pcD6QGD1) ujaf4f3.ETXmI;
                        pcd6qgd13.getClass();
                        return (Iterable) pcd6qgd13.ezDzCv6(new MLInfer_ZNhSUO(pcd6qgd13, 8, nq7dcf2));
                }
            }
        })).booleanValue()) {
            final int i4 = 1;
            Iterable iterable3 = (Iterable) pcd6qgd1.HFMOOd6dn(new JMynTU3J(ujaf4f2) { // from class: Y3NQLaW
                public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

                {
                    this.AAWjF6fH = ujaf4f2;
                }

                @Override // defpackage.JMynTU3J
                public final Object l844Z() {
                    Boolean bool;
                    int i42 = i4;
                    nq7dCf nq7dcf2 = nq7dcf;
                    MLInfer_uJAF4F ujaf4f3 = this.AAWjF6fH;
                    switch (i42) {
                        case 0:
                            pcD6QGD1 pcd6qgd12 = (pcD6QGD1) ujaf4f3.ETXmI;
                            SQLiteDatabase f6rOkeW2 = pcd6qgd12.f6rOkeW();
                            f6rOkeW2.beginTransaction();
                            try {
                                Long whjgU = pcD6QGD1.whjgU(f6rOkeW2, nq7dcf2);
                                if (whjgU == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = pcd6qgd12.f6rOkeW().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{whjgU.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                f6rOkeW2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                f6rOkeW2.endTransaction();
                            }
                        default:
                            pcD6QGD1 pcd6qgd13 = (pcD6QGD1) ujaf4f3.ETXmI;
                            pcd6qgd13.getClass();
                            return (Iterable) pcd6qgd13.ezDzCv6(new MLInfer_ZNhSUO(pcd6qgd13, 8, nq7dcf2));
                    }
                }
            });
            if (!iterable3.iterator().hasNext()) {
                return;
            }
            if (f6rOkeW == null) {
                EffectDef_Vc02bE4.yzolvGg("Uploader", "Unknown backend for %s, deleting event batch for it...", nq7dcf);
                c4z6b6dgj2 = new c4z6B6DGJ(3, -1L);
                bArr = bArr3;
                kOOxifL3 = f6rOkeW;
                j = j2;
                iterable = iterable3;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Hcyt6H) it.next()).ezDzCv6);
                }
                if (bArr3 != null) {
                    pcD6QGD1 pcd6qgd12 = (pcD6QGD1) ujaf4f2.qLct9R1Ik;
                    Objects.requireNonNull(pcd6qgd12);
                    TinHsmT tinHsmT = (TinHsmT) pcd6qgd1.HFMOOd6dn(new cLD1B(pcd6qgd12, i4));
                    wCoRN wcorn = new wCoRN();
                    wcorn.VqSO4Lt = new HashMap();
                    wcorn.wZgCypW = Long.valueOf(((Lavgh) ujaf4f2.K9OlLG).QVd7WzeM());
                    wcorn.K9OlLG = Long.valueOf(((Lavgh) ujaf4f2.VqSO4Lt).QVd7WzeM());
                    wcorn.AAWjF6fH = "GDT_CLIENT_METRICS";
                    kXHpHa kxhpha = new kXHpHa("proto");
                    tinHsmT.getClass();
                    GLRender_lv1 lv1Var = q4MEx2.f6rOkeW;
                    lv1Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        lv1Var.K9OlLG(tinHsmT, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    wcorn.LyrUgTu = new ArnLv(kxhpha, byteArrayOutputStream.toByteArray());
                    arrayList.add(((QWwQGN) f6rOkeW).f6rOkeW(wcorn.l844Z()));
                }
                QWwQGN qWwQGN = (QWwQGN) f6rOkeW;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    kaS2GEz kas2gez = (kaS2GEz) obj;
                    String str3 = kas2gez.f6rOkeW;
                    if (hashMap.containsKey(str3)) {
                        bArr2 = bArr3;
                        ((List) hashMap.get(str3)).add(kas2gez);
                    } else {
                        bArr2 = bArr3;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(kas2gez);
                        hashMap.put(str3, arrayList2);
                    }
                    bArr3 = bArr2;
                }
                bArr = bArr3;
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    kaS2GEz kas2gez2 = (kaS2GEz) ((List) entry.getValue()).get(0);
                    Pckcv pckcv = Pckcv.ADIKda;
                    long QVd7WzeM = qWwQGN.UgSSdblux.QVd7WzeM();
                    long QVd7WzeM2 = qWwQGN.l844Z.QVd7WzeM();
                    quPEnPcJn qupenpcjn = new quPEnPcJn(new nj08KjS(Integer.valueOf(kas2gez2.whjgU("sdk-version")), kas2gez2.f6rOkeW("model"), kas2gez2.f6rOkeW("hardware"), kas2gez2.f6rOkeW("device"), kas2gez2.f6rOkeW("product"), kas2gez2.f6rOkeW("os-uild"), kas2gez2.f6rOkeW("manufacturer"), kas2gez2.f6rOkeW("fingerprint"), kas2gez2.f6rOkeW("locale"), kas2gez2.f6rOkeW("country"), kas2gez2.f6rOkeW("mcc_mnc"), kas2gez2.f6rOkeW("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (kaS2GEz kas2gez3 : (List) entry.getValue()) {
                        KOOxifL3 kOOxifL32 = f6rOkeW;
                        long j3 = j2;
                        ArnLv arnLv = kas2gez3.ezDzCv6;
                        byte[] bArr4 = kas2gez3.AAWjF6fH;
                        kXHpHa kxhpha2 = arnLv.f6rOkeW;
                        byte[] bArr5 = arnLv.whjgU;
                        if (kxhpha2.equals(new kXHpHa("proto"))) {
                            ujaf4f = new MLInfer_uJAF4F(1);
                            ujaf4f.LyrUgTu = bArr5;
                            iterable2 = iterable3;
                        } else {
                            iterable2 = iterable3;
                            if (kxhpha2.equals(new kXHpHa("json"))) {
                                String str4 = new String(bArr5, Charset.forName("UTF-8"));
                                MLInfer_uJAF4F ujaf4f3 = new MLInfer_uJAF4F(1);
                                ujaf4f3.wZgCypW = str4;
                                ujaf4f = ujaf4f3;
                            } else {
                                if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 5)) {
                                    kxhpha2.toString();
                                }
                                f6rOkeW = kOOxifL32;
                                j2 = j3;
                                iterable3 = iterable2;
                            }
                        }
                        ujaf4f.AAWjF6fH = Long.valueOf(kas2gez3.ul9uLJUM);
                        ujaf4f.yzolvGg = Long.valueOf(kas2gez3.l844Z);
                        String str5 = (String) kas2gez3.UgSSdblux.get("tz-offset");
                        ujaf4f.K9OlLG = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        ujaf4f.VqSO4Lt = new ZXbwcl2((IbUSLwg) IbUSLwg.ADIKda.get(kas2gez3.whjgU("net-type")), (j7hEA) j7hEA.ADIKda.get(kas2gez3.whjgU("mobile-subtype")));
                        Integer num2 = kas2gez3.whjgU;
                        if (num2 != null) {
                            ujaf4f.QVd7WzeM = num2;
                        }
                        Integer num3 = kas2gez3.HFMOOd6dn;
                        if (num3 != null) {
                            xWF2F xwf2f = new xWF2F(new dsYFH(num3));
                            zceOkXYzK zceokxyzk = zceOkXYzK.ADIKda;
                            ujaf4f.ETXmI = new RKdSrAPkp(xwf2f);
                        }
                        byte[] bArr6 = kas2gez3.ADIKda;
                        if (bArr6 != null || bArr4 != null) {
                            if (bArr6 == null) {
                                bArr6 = null;
                            }
                            ujaf4f.qLct9R1Ik = new ZlDME(bArr6, bArr4 != null ? bArr4 : null);
                        }
                        String str6 = ((Long) ujaf4f.AAWjF6fH) == null ? " eventTimeMs" : "";
                        if (((Long) ujaf4f.yzolvGg) == null) {
                            str6 = str6.concat(" eventUptimeMs");
                        }
                        if (((Long) ujaf4f.K9OlLG) == null) {
                            str6 = str6.concat(" timezoneOffsetSeconds");
                        }
                        if (!str6.isEmpty()) {
                            Analytics_xd5R7wH.UgSSdblux("Missing required properties:".concat(str6));
                            return;
                        }
                        arrayList4.add(new OSqczYR(((Long) ujaf4f.AAWjF6fH).longValue(), (Integer) ujaf4f.QVd7WzeM, (RKdSrAPkp) ujaf4f.ETXmI, ((Long) ujaf4f.yzolvGg).longValue(), (byte[]) ujaf4f.LyrUgTu, (String) ujaf4f.wZgCypW, ((Long) ujaf4f.K9OlLG).longValue(), (ZXbwcl2) ujaf4f.VqSO4Lt, (ZlDME) ujaf4f.qLct9R1Ik));
                        f6rOkeW = kOOxifL32;
                        j2 = j3;
                        iterable3 = iterable2;
                    }
                    arrayList3.add(new H4w0zFX(QVd7WzeM, QVd7WzeM2, qupenpcjn, num, str2, arrayList4));
                    f6rOkeW = f6rOkeW;
                }
                kOOxifL3 = f6rOkeW;
                j = j2;
                iterable = iterable3;
                Vzlkr vzlkr = new Vzlkr(arrayList3);
                URL url = qWwQGN.ul9uLJUM;
                if (bArr != null) {
                    try {
                        XPtua f6rOkeW2 = XPtua.f6rOkeW(bArr);
                        str = f6rOkeW2.whjgU;
                        if (str == null) {
                            str = null;
                        }
                        String str7 = f6rOkeW2.f6rOkeW;
                        if (str7 != null) {
                            url = QWwQGN.whjgU(str7);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c4z6b6dgj = new c4z6B6DGJ(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    GLRender_lv1 lv1Var2 = new GLRender_lv1(5, url, vzlkr, str);
                    Net_UkNN4wF ukNN4wF = new Net_UkNN4wF(1, qWwQGN);
                    int i6 = 5;
                    do {
                        pCMOplmOO = ukNN4wF.pCMOplmOO(lv1Var2);
                        URL url2 = (URL) pCMOplmOO.ETXmI;
                        if (url2 != null) {
                            EffectDef_Vc02bE4.yzolvGg("CctTransportBackend", "Following redirect to: %s", url2);
                            lv1Var2 = new GLRender_lv1(5, url2, (Vzlkr) lv1Var2.QVd7WzeM, (String) lv1Var2.ETXmI);
                        } else {
                            lv1Var2 = null;
                        }
                        if (lv1Var2 == null) {
                            break;
                        } else {
                            i6--;
                        }
                    } while (i6 >= 1);
                    int i7 = pCMOplmOO.QVd7WzeM;
                    if (i7 == 200) {
                        c4z6b6dgj2 = new c4z6B6DGJ(1, pCMOplmOO.AAWjF6fH);
                    } else {
                        if (i7 >= 500 || i7 == 404) {
                            c4z6b6dgj = new c4z6B6DGJ(2, -1L);
                        } else if (i7 == 400) {
                            try {
                                c4z6b6dgj = new c4z6B6DGJ(4, -1L);
                            } catch (IOException unused4) {
                                Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
                                i2 = 2;
                                c4z6b6dgj2 = new c4z6B6DGJ(2, -1L);
                                i3 = c4z6b6dgj2.f6rOkeW;
                                if (i3 != i2) {
                                }
                            }
                        } else {
                            c4z6b6dgj = new c4z6B6DGJ(3, -1L);
                        }
                        c4z6b6dgj2 = c4z6b6dgj;
                    }
                } catch (IOException unused5) {
                }
            }
            i2 = 2;
            i3 = c4z6b6dgj2.f6rOkeW;
            if (i3 != i2) {
                pcd6qgd1.HFMOOd6dn(new u4a1Hk(3, j, this, iterable, nq7dcf));
                ((UI_un0) this.yzolvGg).wG8XtF(nq7dcf, i + 1, true);
                return;
            }
            ujaf4f2 = this;
            j2 = j;
            Iterable iterable4 = iterable;
            pcd6qgd1.HFMOOd6dn(new MLInfer_ZNhSUO(ujaf4f2, 11, iterable4));
            if (i3 == 1) {
                j2 = Math.max(j2, c4z6b6dgj2.whjgU);
                if (bArr != null) {
                    pcd6qgd1.HFMOOd6dn(new Net_UkNN4wF(13, ujaf4f2));
                }
            } else if (i3 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable4.iterator();
                while (it2.hasNext()) {
                    String str8 = ((Hcyt6H) it2.next()).ezDzCv6.f6rOkeW;
                    if (hashMap2.containsKey(str8)) {
                        hashMap2.put(str8, Integer.valueOf(((Integer) hashMap2.get(str8)).intValue() + 1));
                    } else {
                        hashMap2.put(str8, 1);
                    }
                }
                pcd6qgd1.HFMOOd6dn(new MLInfer_ZNhSUO(ujaf4f2, 12, hashMap2));
            }
            bArr3 = bArr;
            f6rOkeW = kOOxifL3;
        }
        pcd6qgd1.HFMOOd6dn(new C8L3r(ujaf4f2, nq7dcf, j2));
    }

    public y8Gazsl HFMOOd6dn() {
        return (y8Gazsl) ((AtomicReference) this.VqSO4Lt).get();
    }

    public UI_lv K9OlLG() {
        Graphics_ucfY3hUbt.BeCsUfuE((Context) this.ETXmI, Context.class);
        Graphics_ucfY3hUbt.BeCsUfuE((HashMap) this.K9OlLG, Map.class);
        Graphics_ucfY3hUbt.BeCsUfuE((p3) this.VqSO4Lt, p3.class);
        Graphics_ucfY3hUbt.BeCsUfuE((iw0) this.qLct9R1Ik, iw0.class);
        return new UI_lv((k30) this.AAWjF6fH, (UI_ktUO5n5xH) this.QVd7WzeM, (Context) this.ETXmI, (View) this.yzolvGg, (Activity) this.LyrUgTu, (String) this.wZgCypW, (HashMap) this.K9OlLG, (p3) this.VqSO4Lt, (iw0) this.qLct9R1Ik);
    }

    public synchronized void LyrUgTu(int i) {
        ((W5H5um5N) this.VqSO4Lt).getClass();
        Date date = new Date(new Date(System.currentTimeMillis()).getTime() + (i * 1000));
        bCaxHSD bcaxhsd = (bCaxHSD) this.qLct9R1Ik;
        synchronized (bcaxhsd.ul9uLJUM) {
            bcaxhsd.f6rOkeW.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public synchronized void QVd7WzeM(B0iq3dAE b0iq3dAE) {
        Iterator it = ((LinkedHashSet) this.AAWjF6fH).iterator();
        while (it.hasNext()) {
            ((q2XPLm) it.next()).f6rOkeW(b0iq3dAE);
        }
    }

    public Map UgSSdblux() {
        return (Map) ((xTCUf4aI) this.wZgCypW).getValue();
    }

    public LinkedHashMap VqSO4Lt(LinkedHashMap linkedHashMap, Map map) {
        LinkedHashMap linkedHashMap2;
        synchronized (linkedHashMap) {
            linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) linkedHashMap2.get(str);
            vc vcVar = (vc) ((HashMap) this.ETXmI).get(str);
            if (vcVar == null) {
                vcVar = vc.whjgU;
            }
            linkedHashMap2.put(str, vcVar.f6rOkeW(str3, str2));
        }
        return linkedHashMap2;
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        int i = 18;
        switch (this.ADIKda) {
            case 7:
                Context context = ((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH;
                Object ezDzCv6 = ((VEpzW) this.QVd7WzeM).ezDzCv6();
                Object ezDzCv62 = ((VEpzW) this.ETXmI).ezDzCv6();
                VEpzW vEpzW = new VEpzW(new Ads_rg0(i, (N8df0) this.yzolvGg));
                Object ezDzCv63 = ((VEpzW) this.LyrUgTu).ezDzCv6();
                Object ezDzCv64 = ((VEpzW) this.wZgCypW).ezDzCv6();
                return new gqQv0(context, (nhEnV) ezDzCv6, (za5AagO1W) ezDzCv62, vEpzW, (SKWcI1I) ezDzCv63, (a9bhO7Wg) ezDzCv64, new VEpzW(new Ads_rg0(i, (VEpzW) this.K9OlLG)), new VEpzW(new Ads_rg0(i, (VEpzW) this.VqSO4Lt)), (NmlOR8) ((VEpzW) this.qLct9R1Ik).ezDzCv6());
            default:
                Object ezDzCv65 = ((VEpzW) this.AAWjF6fH).ezDzCv6();
                return new za5AagO1W((nhEnV) ezDzCv65, new VEpzW(new Ads_rg0(i, (N8df0) this.QVd7WzeM)), (wP7BB) ((VEpzW) this.ETXmI).ezDzCv6(), (GabkmoP) ((VEpzW) this.yzolvGg).ezDzCv6(), (fJvUSwX) ((VEpzW) this.LyrUgTu).ezDzCv6(), (iI3NQF0NA) ((VEpzW) this.wZgCypW).ezDzCv6(), (uMYi5kesC) ((VEpzW) this.K9OlLG).ezDzCv6(), (IGrrIq) ((VEpzW) this.VqSO4Lt).ezDzCv6(), (uR55rKslV) ((VEpzW) this.qLct9R1Ik).ezDzCv6());
        }
    }

    public void f6rOkeW(int i, long j) {
        if (i == 0) {
            QVd7WzeM(new qWG4ljV("Unable to fetch the latest version Ads_of the template.", 4));
        } else {
            ((ScheduledExecutorService) this.wZgCypW).schedule(new ieazIlAfS(i, 0, j, this), ((Random) this.K9OlLG).nextInt(4), TimeUnit.SECONDS);
        }
    }

    public y8Gazsl l844Z(int i) {
        try {
            if (v9PYFr2V.f6rOkeW(2, i)) {
                return null;
            }
            JSONObject qLct9R1Ik = ((GLRender_qv0) this.LyrUgTu).qLct9R1Ik();
            if (qLct9R1Ik == null) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                return null;
            }
            gUgBW1mY gugbw1my = (gUgBW1mY) this.ETXmI;
            gugbw1my.getClass();
            y8Gazsl whjgU = (qLct9R1Ik.getInt("settings_version") != 3 ? new as1(19) : new PoseTrack_SidGeT8(9)).whjgU((QU1NFV) gugbw1my.AAWjF6fH, qLct9R1Ik);
            qLct9R1Ik.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            ((QU1NFV) this.yzolvGg).getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (!v9PYFr2V.f6rOkeW(3, i) && whjgU.ezDzCv6 < currentTimeMillis) {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return null;
            }
            try {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return whjgU;
            } catch (Exception unused) {
                return whjgU;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public void pCMOplmOO(InputStream inputStream) {
        JSONObject jSONObject;
        boolean isEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String str = "";
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            str = str.concat(readLine);
            if (readLine.contains("}")) {
                int indexOf = str.indexOf(Token.FOR);
                int lastIndexOf = str.lastIndexOf(Token.CONTINUE);
                str = (indexOf < 0 || lastIndexOf < 0 || indexOf >= lastIndexOf) ? "" : str.substring(indexOf, lastIndexOf + 1);
                if (!str.isEmpty()) {
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (JSONException e) {
                        QVd7WzeM(new NuDET4P(e.getCause()));
                    }
                    if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                        ((q2XPLm) this.LyrUgTu).f6rOkeW(new qWG4ljV("The server Net_is temporarily unavailable. Try again in a few minutes.", 5));
                        break;
                    }
                    synchronized (this) {
                        isEmpty = ((LinkedHashSet) this.AAWjF6fH).isEmpty();
                    }
                    if (isEmpty) {
                        break;
                    }
                    if (jSONObject.has("latestTemplateVersionNumber")) {
                        long j = ((bCaxHSD) ((Net_bTOPMZH) this.ETXmI).wZgCypW).f6rOkeW.getLong("last_template_version", 0L);
                        long j2 = jSONObject.getLong("latestTemplateVersionNumber");
                        if (j2 > j) {
                            f6rOkeW(3, j2);
                        }
                    }
                    if (jSONObject.has("retryIntervalSeconds")) {
                        LyrUgTu(jSONObject.getInt("retryIntervalSeconds"));
                    }
                    str = "";
                } else {
                    continue;
                }
            }
        }
        bufferedReader.close();
    }

    public pt qLct9R1Ik(MLInfer_uJAF4F ujaf4f) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent((Application) this.AAWjF6fH));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                try {
                    jsonWriter.beginObject();
                    String str = (String) ujaf4f.AAWjF6fH;
                    if (str != null) {
                        jsonWriter.name("admob_app_id");
                        jsonWriter.value(str);
                    }
                    WorkMgr_w0 w0Var = (WorkMgr_w0) ujaf4f.QVd7WzeM;
                    if (w0Var != null) {
                        jsonWriter.name("device_info");
                        jsonWriter.beginObject();
                        int i = w0Var.AAWjF6fH;
                        if (i != 1) {
                            jsonWriter.name("os_type");
                            int i2 = i - 1;
                            if (i2 == 0) {
                                jsonWriter.value("UNKNOWN");
                            } else if (i2 == 1) {
                                jsonWriter.value("ANDROID");
                            }
                        }
                        String str2 = (String) w0Var.QVd7WzeM;
                        if (str2 != null) {
                            jsonWriter.name("model");
                            jsonWriter.value(str2);
                        }
                        Integer num = (Integer) w0Var.ETXmI;
                        if (num != null) {
                            jsonWriter.name("android_api_level");
                            jsonWriter.value(num);
                        }
                        jsonWriter.endObject();
                    }
                    String str3 = (String) ujaf4f.ETXmI;
                    if (str3 != null) {
                        jsonWriter.name("language_code");
                        jsonWriter.value(str3);
                    }
                    Boolean bool = (Boolean) ujaf4f.yzolvGg;
                    if (bool != null) {
                        jsonWriter.name("tag_for_under_age_of_consent");
                        jsonWriter.value(bool.booleanValue());
                    }
                    Map map = (Map) ujaf4f.LyrUgTu;
                    if (!map.isEmpty()) {
                        jsonWriter.name("stored_infos_map");
                        jsonWriter.beginObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value((String) entry.getValue());
                        }
                        jsonWriter.endObject();
                    }
                    UI_ktUO5n5xH ktuo5n5xh = (UI_ktUO5n5xH) ujaf4f.wZgCypW;
                    if (ktuo5n5xh != null) {
                        jsonWriter.name("screen_info");
                        jsonWriter.beginObject();
                        Integer num2 = (Integer) ktuo5n5xh.AAWjF6fH;
                        if (num2 != null) {
                            jsonWriter.name("width");
                            jsonWriter.value(num2);
                        }
                        Integer num3 = (Integer) ktuo5n5xh.QVd7WzeM;
                        if (num3 != null) {
                            jsonWriter.name("height");
                            jsonWriter.value(num3);
                        }
                        Double d = (Double) ktuo5n5xh.ETXmI;
                        if (d != null) {
                            jsonWriter.name("density");
                            jsonWriter.value(d);
                        }
                        List<zq> list = (List) ktuo5n5xh.yzolvGg;
                        if (!list.isEmpty()) {
                            jsonWriter.name("screen_insets");
                            jsonWriter.beginArray();
                            for (zq zqVar : list) {
                                jsonWriter.beginObject();
                                Integer num4 = zqVar.f6rOkeW;
                                if (num4 != null) {
                                    jsonWriter.name("top");
                                    jsonWriter.value(num4);
                                }
                                Integer num5 = zqVar.whjgU;
                                if (num5 != null) {
                                    jsonWriter.name("left");
                                    jsonWriter.value(num5);
                                }
                                Integer num6 = zqVar.ezDzCv6;
                                if (num6 != null) {
                                    jsonWriter.name("right");
                                    jsonWriter.value(num6);
                                }
                                Integer num7 = zqVar.ul9uLJUM;
                                if (num7 != null) {
                                    jsonWriter.name("bottom");
                                    jsonWriter.value(num7);
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                        }
                        jsonWriter.endObject();
                    }
                    Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) ujaf4f.K9OlLG;
                    if (m1A8Hm7 != null) {
                        jsonWriter.name("app_info");
                        jsonWriter.beginObject();
                        String str4 = (String) m1A8Hm7.AAWjF6fH;
                        if (str4 != null) {
                            jsonWriter.name("package_name");
                            jsonWriter.value(str4);
                        }
                        String str5 = (String) m1A8Hm7.QVd7WzeM;
                        if (str5 != null) {
                            jsonWriter.name("publisher_display_name");
                            jsonWriter.value(str5);
                        }
                        String str6 = (String) m1A8Hm7.ETXmI;
                        if (str6 != null) {
                            jsonWriter.name(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
                            jsonWriter.value(str6);
                        }
                        jsonWriter.endObject();
                    }
                    if (((to) ujaf4f.VqSO4Lt) != null) {
                        jsonWriter.name("sdk_info");
                        jsonWriter.beginObject();
                        jsonWriter.name(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
                        jsonWriter.value("4.0.0");
                        jsonWriter.endObject();
                    }
                    List list2 = (List) ujaf4f.qLct9R1Ik;
                    if (!list2.isEmpty()) {
                        jsonWriter.name("debug_params");
                        jsonWriter.beginArray();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            switch (((yp) it.next()).ordinal()) {
                                case 0:
                                    jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                                    break;
                                case 1:
                                    jsonWriter.value("ALWAYS_SHOW");
                                    break;
                                case 2:
                                    jsonWriter.value("GEO_OVERRIDE_EEA");
                                    break;
                                case 3:
                                    jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                                    break;
                                case 4:
                                    jsonWriter.value("GEO_OVERRIDE_OTHER");
                                    break;
                                case 5:
                                    jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                                    break;
                                case 6:
                                    jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                                    break;
                                case 7:
                                    jsonWriter.value("GEO_OVERRIDE_USFL");
                                    break;
                            }
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                    jsonWriter.close();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
                    }
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        pt f6rOkeW = pt.f6rOkeW(new JsonReader(new StringReader(headerField)));
                        f6rOkeW.ezDzCv6 = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return f6rOkeW;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader.readLine();
                        JsonReader jsonReader = new JsonReader(bufferedReader);
                        try {
                            pt f6rOkeW2 = pt.f6rOkeW(jsonReader);
                            jsonReader.close();
                            bufferedReader.close();
                            return f6rOkeW2;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (SocketTimeoutException e) {
            throw new ft0(4, "The server timed out.", e);
        } catch (IOException e2) {
            throw new ft0(2, "Error making request.", e2);
        }
    }

    public void rj2oTU(LinkedHashMap linkedHashMap, ad adVar) {
        FileOutputStream fileOutputStream;
        Uri.Builder buildUpon = Uri.parse((String) this.yzolvGg).buildUpon();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String uri = buildUpon.build().toString();
        if (adVar != null) {
            String str = adVar.AAWjF6fH;
            String str2 = adVar.ADIKda;
            StringBuilder sb = new StringBuilder(uri);
            if (!TextUtils.isEmpty(str2)) {
                sb.append("&it=");
                sb.append(str2);
            }
            if (!TextUtils.isEmpty(str)) {
                sb.append("&blat=");
                sb.append(str);
            }
            uri = sb.toString();
        }
        FileOutputStream fileOutputStream2 = null;
        if (!((AtomicBoolean) this.VqSO4Lt).get()) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            new zh((Context) this.LyrUgTu, (String) this.wZgCypW, uri, null).UJwlhs();
            return;
        }
        File file = (File) this.qLct9R1Ik;
        if (file == null) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
            return;
        }
        try {
            try {
                fileOutputStream = new FileOutputStream(file, true);
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(uri.getBytes());
            fileOutputStream.write(10);
            try {
                fileOutputStream.close();
            } catch (IOException unused2) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        } catch (IOException unused3) {
            fileOutputStream2 = fileOutputStream;
            int i3 = s90.whjgU;
            s90.AAWjF6fH(5);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                    s90.AAWjF6fH(5);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused5) {
                    int i4 = s90.whjgU;
                    s90.AAWjF6fH(5);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x018f, code lost:
    
        if (r0 == null) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ziZyFV ul9uLJUM(WewPgth wewPgth, String str, String str2) {
        List list;
        ?? w1oFEcp8;
        Ary37 ary37;
        List<String> w1oFEcp82;
        List LjzdkTaiR;
        Object qTFpCLH;
        tCN3uD tcn3ud;
        H2ruV h2ruV;
        H2ruV f6rOkeW;
        H2ruV f6rOkeW2;
        H2ruV ETXmI;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.LyrUgTu;
        wewPgth.getClass();
        str.getClass();
        str2.getClass();
        AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.ETXmI;
        if (aQxJ86p36.whjgU.containsKey(str) && str.length() > 0) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str2).toString());
                    if (FrFCZD.M2b6zB(DVehOvVpO)) {
                        DVehOvVpO = wewPgth.name();
                    }
                    String str3 = DVehOvVpO;
                    int ordinal = wewPgth.ordinal();
                    if (ordinal == 0) {
                        DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                        if (UIZMtGUH.ezDzCv6(aQxJ86p36, str)) {
                            return new ziZyFV("h0", str3, wewPgth, Timeline_xc1.LjzdkTaiR(str), null, 262128);
                        }
                    } else {
                        if (ordinal != 1) {
                            if (ordinal == 2 || ordinal == 3) {
                                return new ziZyFV("h0", str3, wewPgth, Timeline_xc1.LjzdkTaiR(str), null, 262128);
                            }
                            if (ordinal != 4) {
                                Analytics_hLre3N.ADIKda();
                                return null;
                            }
                            if (x6fMYNBX == null || !str.equals(x6fMYNBX.ul9uLJUM)) {
                                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str);
                            } else {
                                String str4 = (String) BVWVeKmIb.NrZbcH(x6fMYNBX.ezDzCv6);
                                if (str4 == null || str4.equals(str)) {
                                    str4 = null;
                                }
                                LjzdkTaiR = vgE25n5N.krCyMP(new String[]{str, str4});
                            }
                            List list2 = LjzdkTaiR;
                            MLInfer_uJAF4F whjgU = whjgU(list2);
                            if (x6fMYNBX != null) {
                                try {
                                    qTFpCLH = ((VyuNBw) this.yzolvGg).AAWjF6fH((PoseTrack_gUo9vfan) this.AAWjF6fH);
                                } catch (Throwable th) {
                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    qTFpCLH = null;
                                }
                                Map map = (Map) qTFpCLH;
                                if (map != null && (tcn3ud = (tCN3uD) map.get(str)) != null) {
                                    H2ruV h2ruV2 = UIZMtGUH.ezDzCv6;
                                    H2ruV ETXmI2 = ETXmI(x6fMYNBX.ul9uLJUM, map);
                                    if (ETXmI2 == null || (ETXmI = ETXmI(x6fMYNBX.f6rOkeW, map)) == null) {
                                        h2ruV = null;
                                    } else {
                                        DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                                        h2ruV = UIZMtGUH.f6rOkeW(ETXmI2.ezDzCv6(ETXmI));
                                    }
                                    if (h2ruV != null) {
                                        DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                                        if (UIZMtGUH.whjgU(h2ruV, h2ruV2) < 0.5f) {
                                            h2ruV2 = h2ruV;
                                        }
                                    }
                                    QYVbb qYVbb = x6fMYNBX.l844Z;
                                    String str5 = qYVbb.whjgU;
                                    if (str5 == null && (str5 = qYVbb.f6rOkeW) == null) {
                                        str5 = qYVbb.ul9uLJUM;
                                    }
                                    H2ruV ETXmI3 = ETXmI(str5, map);
                                    if (ETXmI3 != null) {
                                        QYVbb qYVbb2 = x6fMYNBX.UgSSdblux;
                                        String str6 = qYVbb2.whjgU;
                                        if (str6 == null && (str6 = qYVbb2.f6rOkeW) == null) {
                                            str6 = qYVbb2.ul9uLJUM;
                                        }
                                        H2ruV ETXmI4 = ETXmI(str6, map);
                                        if (ETXmI4 != null) {
                                            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
                                            H2ruV ezDzCv6 = ETXmI3.ezDzCv6(ETXmI4);
                                            H2ruV f6rOkeW3 = UIZMtGUH.f6rOkeW(ezDzCv6.ezDzCv6(h2ruV2.l844Z(UIZMtGUH.whjgU(ezDzCv6, h2ruV2))));
                                            if (f6rOkeW3 != null && (f6rOkeW = UIZMtGUH.f6rOkeW(f6rOkeW3.whjgU(h2ruV2))) != null) {
                                                f6rOkeW2 = UIZMtGUH.f6rOkeW(new H2ruV(UIZMtGUH.whjgU(tcn3ud.whjgU, f6rOkeW), UIZMtGUH.whjgU(tcn3ud.ezDzCv6, f6rOkeW), UIZMtGUH.whjgU(tcn3ud.ul9uLJUM, f6rOkeW)));
                                                if (f6rOkeW2 == null) {
                                                    H2ruV QVd7WzeM = ((VyuNBw) whjgU.yzolvGg).QVd7WzeM((PoseTrack_gUo9vfan) whjgU.AAWjF6fH, (Float) this.QVd7WzeM, str, (H2ruV) ((xTCUf4aI) whjgU.VqSO4Lt).getValue());
                                                    if (QVd7WzeM != null) {
                                                        DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                                                        f6rOkeW2 = UIZMtGUH.f6rOkeW(QVd7WzeM.l844Z(((Number) ((xTCUf4aI) whjgU.qLct9R1Ik).getValue()).floatValue()));
                                                    } else {
                                                        f6rOkeW2 = null;
                                                    }
                                                }
                                                return whjgU.AAWjF6fH(new ziZyFV("h0", str3, wewPgth, list2, f6rOkeW2, 196592));
                                            }
                                        }
                                    }
                                }
                            }
                            f6rOkeW2 = null;
                            if (f6rOkeW2 == null) {
                            }
                            return whjgU.AAWjF6fH(new ziZyFV("h0", str3, wewPgth, list2, f6rOkeW2, 196592));
                        }
                        DataModel_eQlr9C eqlr9c6 = UIZMtGUH.f6rOkeW;
                        LinkedHashMap linkedHashMap = aQxJ86p36.whjgU;
                        X6fMYNBX whjgU2 = aQxJ86p36.whjgU();
                        if (whjgU2 != null) {
                            for (QYVbb qYVbb3 : oq9Xze3p.w1oFEcp8(whjgU2.l844Z, whjgU2.UgSSdblux)) {
                                if (str.equals(qYVbb3.ul9uLJUM)) {
                                    w1oFEcp82 = oq9Xze3p.w1oFEcp8(qYVbb3.whjgU, qYVbb3.ezDzCv6, str);
                                } else if (str.equals(qYVbb3.HFMOOd6dn)) {
                                    w1oFEcp82 = oq9Xze3p.w1oFEcp8(qYVbb3.l844Z, qYVbb3.UgSSdblux, str);
                                } else {
                                    continue;
                                }
                                if (!w1oFEcp82.isEmpty()) {
                                    Iterator it = w1oFEcp82.iterator();
                                    while (it.hasNext()) {
                                        if (((String) it.next()) != null) {
                                        }
                                    }
                                }
                                if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(w1oFEcp82)).size() == 3) {
                                    w1oFEcp8 = new ArrayList(vughN.nRQYckxJL(w1oFEcp82, 10));
                                    for (String str7 : w1oFEcp82) {
                                        str7.getClass();
                                        w1oFEcp8.add(str7);
                                    }
                                    list = w1oFEcp8;
                                    if (list != null) {
                                        return AAWjF6fH(new ziZyFV("h0", str3, wewPgth, list, null, 262128));
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = new ArrayList(2);
                        Ary37 ary372 = (Ary37) linkedHashMap.get(str);
                        String str8 = ary372 != null ? ary372.ezDzCv6 : null;
                        int i2 = 0;
                        while (str8 != null && arrayList.size() < 2) {
                            int i3 = i2 + 1;
                            if (i2 > aQxJ86p36.f6rOkeW.size() || (ary37 = (Ary37) linkedHashMap.get(str8)) == null) {
                                break;
                            }
                            DataModel_eQlr9C eqlr9c7 = UIZMtGUH.f6rOkeW;
                            DataModel_eQlr9C eqlr9c8 = NVHKIx9A.f6rOkeW;
                            if (!eqlr9c7.f6rOkeW(NVHKIx9A.whjgU(ary37.whjgU))) {
                                arrayList.add(str8);
                            }
                            str8 = ary37.ezDzCv6;
                            i2 = i3;
                        }
                        if (arrayList.size() == 2) {
                            Object obj = arrayList.get(1);
                            obj.getClass();
                            Object obj2 = arrayList.get(0);
                            obj2.getClass();
                            w1oFEcp8 = oq9Xze3p.w1oFEcp8(new String[]{obj, obj2, str});
                            list = w1oFEcp8;
                            if (list != null) {
                            }
                        } else {
                            list = null;
                            if (list != null) {
                            }
                        }
                    }
                } else {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        return null;
    }

    public MLInfer_uJAF4F whjgU(List list) {
        Iterable LjzdkTaiR;
        PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.AAWjF6fH;
        list.getClass();
        DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
        AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.ETXmI;
        aQxJ86p36.getClass();
        LinkedHashMap linkedHashMap = aQxJ86p36.whjgU;
        String str = (String) BVWVeKmIb.Jtx7w0m(list);
        if (str == null) {
            LjzdkTaiR = iSrlW8ZYG.ADIKda;
        } else {
            String str2 = (String) BVWVeKmIb.rhcemTaC(list, 1);
            if (str2 == null) {
                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str);
            } else {
                ArrayList EdgpIq = oq9Xze3p.EdgpIq(str);
                Ary37 ary37 = (Ary37) linkedHashMap.get(str);
                String str3 = ary37 != null ? ary37.ezDzCv6 : null;
                int i = 0;
                while (str3 != null) {
                    int i2 = i + 1;
                    if (i > aQxJ86p36.f6rOkeW.size()) {
                        break;
                    }
                    EdgpIq.add(str3);
                    if (str3.equals(str2)) {
                        LjzdkTaiR = EdgpIq;
                        break;
                    }
                    Ary37 ary372 = (Ary37) linkedHashMap.get(str3);
                    str3 = ary372 != null ? ary372.ezDzCv6 : null;
                    i = i2;
                }
                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str);
            }
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(LjzdkTaiR);
        if (!(veVFw0SX instanceof Collection) || !veVFw0SX.isEmpty()) {
            Iterator it = veVFw0SX.iterator();
            while (it.hasNext()) {
                if (guo9vfan.rGxYDgGQl.containsKey((String) it.next())) {
                    return new MLInfer_uJAF4F(PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, P70L5.nRQYckxJL(guo9vfan.rGxYDgGQl, veVFw0SX), null, null, null, null, null, null, null, 133693439), (Float) this.QVd7WzeM, aQxJ86p36, (VyuNBw) this.yzolvGg);
                }
            }
        }
        return this;
    }

    public /* synthetic */ MLInfer_uJAF4F(int i) {
        this.ADIKda = i;
    }

    public /* synthetic */ MLInfer_uJAF4F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
        this.wZgCypW = obj6;
        this.K9OlLG = obj7;
        this.VqSO4Lt = obj8;
        this.qLct9R1Ik = obj9;
    }

    public /* synthetic */ MLInfer_uJAF4F(k30 k30Var, UI_ktUO5n5xH ktuo5n5xh) {
        this.ADIKda = 12;
        this.AAWjF6fH = k30Var;
        this.QVd7WzeM = ktuo5n5xh;
    }

    public MLInfer_uJAF4F() {
        this.ADIKda = 9;
        this.AAWjF6fH = new ArrayBlockingQueue(100);
        this.QVd7WzeM = new LinkedHashMap();
        this.ETXmI = new HashMap();
        this.K9OlLG = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));
    }

    public MLInfer_uJAF4F(MLInfer_gw1 gw1Var, su1 su1Var, Timeline_t78RT t78rt, int i, int i2, int i3, int i4) {
        this.ADIKda = 11;
        this.AAWjF6fH = gw1Var;
        this.ETXmI = su1Var;
        this.yzolvGg = new a7();
        this.LyrUgTu = t78rt.nATouEU(gw1Var.nccOKIk2y, new ac0(1, this));
        this.wZgCypW = new MLInfer_ck0(this, i);
        this.K9OlLG = new MLInfer_sk0(this, i2);
        this.VqSO4Lt = new MLInfer_dl0(this, i3);
        this.qLct9R1Ik = new MLInfer_jl0(this, i4);
        sj0 sj0Var = new sj0(this);
        this.QVd7WzeM = sj0Var;
        gw1Var.O6GpiiET.f6rOkeW(sj0Var);
    }

    public MLInfer_uJAF4F(Context context, zMijNvmXN zmijnvmxn, QU1NFV qu1nfv, gUgBW1mY gugbw1my, GLRender_qv0 qv0Var, z81 z81Var, Graphics_VfGLH9F vfGLH9F) {
        this.ADIKda = 5;
        AtomicReference atomicReference = new AtomicReference();
        this.VqSO4Lt = atomicReference;
        this.qLct9R1Ik = new AtomicReference(new pvwaZB());
        this.AAWjF6fH = context;
        this.QVd7WzeM = zmijnvmxn;
        this.yzolvGg = qu1nfv;
        this.ETXmI = gugbw1my;
        this.LyrUgTu = qv0Var;
        this.wZgCypW = z81Var;
        this.K9OlLG = vfGLH9F;
        atomicReference.set(as1.ADIKda(qu1nfv));
    }

    public MLInfer_uJAF4F(HttpURLConnection httpURLConnection, Net_bTOPMZH btopmzh, Ynvd67L ynvd67L, LinkedHashSet linkedHashSet, q2XPLm q2xplm, ScheduledExecutorService scheduledExecutorService, bCaxHSD bcaxhsd) {
        this.ADIKda = 2;
        this.QVd7WzeM = httpURLConnection;
        this.ETXmI = btopmzh;
        this.yzolvGg = ynvd67L;
        this.AAWjF6fH = linkedHashSet;
        this.LyrUgTu = q2xplm;
        this.wZgCypW = scheduledExecutorService;
        this.K9OlLG = new Random();
        this.qLct9R1Ik = bcaxhsd;
        this.VqSO4Lt = W5H5um5N.f6rOkeW;
    }

    public MLInfer_uJAF4F(DataModel_ku1nCC8J ku1ncc8j, t5tKsKVF0 t5tkskvf0, BiWD0 biWD0, N1fObMQ n1fObMQ, LeA3oG leA3oG, Map map, Map map2, Map map3, Map map4) {
        this.ADIKda = 4;
        ku1ncc8j.getClass();
        n1fObMQ.getClass();
        leA3oG.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        this.AAWjF6fH = ku1ncc8j;
        this.QVd7WzeM = t5tkskvf0;
        this.ETXmI = biWD0;
        this.yzolvGg = n1fObMQ;
        this.LyrUgTu = leA3oG;
        this.wZgCypW = map;
        this.K9OlLG = map2;
        this.VqSO4Lt = map3;
        this.qLct9R1Ik = map4;
    }

    public MLInfer_uJAF4F(PoseTrack_gUo9vfan guo9vfan, Float f, AQxJ86p36 aQxJ86p36, VyuNBw vyuNBw) {
        final int i = 3;
        this.ADIKda = 3;
        guo9vfan.getClass();
        aQxJ86p36.getClass();
        vyuNBw.getClass();
        this.AAWjF6fH = guo9vfan;
        this.QVd7WzeM = f;
        this.ETXmI = aQxJ86p36;
        this.yzolvGg = vyuNBw;
        this.LyrUgTu = aQxJ86p36.whjgU();
        final int i2 = 0;
        this.wZgCypW = new xTCUf4aI(new OeH2scV0n(this) { // from class: whoqfdk
            public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
            @Override // defpackage.OeH2scV0n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object f6rOkeW() {
                H2ruV h2ruV;
                H2ruV h2ruV2;
                H2ruV f6rOkeW;
                Object obj;
                Object qTFpCLH;
                float f2;
                int i3;
                tCN3uD tcn3ud;
                H2ruV h2ruV3;
                H2ruV h2ruV4;
                H2ruV QVd7WzeM;
                H2ruV f6rOkeW2;
                int i4 = i2;
                int i5 = 0;
                MLInfer_uJAF4F ujaf4f = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        return ((VyuNBw) ujaf4f.yzolvGg).ETXmI((PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH, (Float) ujaf4f.QVd7WzeM);
                    case 1:
                        X6fMYNBX x6fMYNBX = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux = ujaf4f.UgSSdblux();
                        if (x6fMYNBX != null && UgSSdblux != null) {
                            H2ruV h2ruV5 = (H2ruV) UgSSdblux.get(x6fMYNBX.f6rOkeW);
                            H2ruV h2ruV6 = (H2ruV) UgSSdblux.get(x6fMYNBX.ul9uLJUM);
                            if (h2ruV5 != null && h2ruV6 != null) {
                                DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                                H2ruV f6rOkeW3 = UIZMtGUH.f6rOkeW(h2ruV6.ezDzCv6(h2ruV5));
                                if (f6rOkeW3 != null) {
                                    return f6rOkeW3;
                                }
                            }
                        }
                        return UIZMtGUH.l844Z;
                    case 2:
                        H2ruV h2ruV7 = (H2ruV) ((xTCUf4aI) ujaf4f.K9OlLG).getValue();
                        X6fMYNBX x6fMYNBX2 = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux2 = ujaf4f.UgSSdblux();
                        if (x6fMYNBX2 == null || UgSSdblux2 == null) {
                            return MLInfer_uJAF4F.yzolvGg(UIZMtGUH.ul9uLJUM, h2ruV7);
                        }
                        H2ruV h2ruV8 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        ArrayList arrayList = new ArrayList();
                        int i6 = 0;
                        for (QYVbb qYVbb : oq9Xze3p.w1oFEcp8(x6fMYNBX2.l844Z, x6fMYNBX2.UgSSdblux)) {
                            H2ruV h2ruV9 = (H2ruV) UgSSdblux2.get(qYVbb.HFMOOd6dn);
                            if (h2ruV9 != null) {
                                String str = qYVbb.pCMOplmOO;
                                if (str == null) {
                                    ArrayList f6rOkeW4 = ((AQxJ86p36) ujaf4f.ETXmI).f6rOkeW(qYVbb.HFMOOd6dn);
                                    int size = f6rOkeW4.size();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < size) {
                                            obj = f6rOkeW4.get(i7);
                                            i7++;
                                            if (UgSSdblux2.containsKey(((Ary37) obj).f6rOkeW)) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    Ary37 ary37 = (Ary37) obj;
                                    str = ary37 != null ? ary37.f6rOkeW : null;
                                }
                                if (str != null && (h2ruV2 = (H2ruV) UgSSdblux2.get(str)) != null) {
                                    arrayList.add(h2ruV2);
                                    H2ruV ezDzCv6 = h2ruV2.ezDzCv6(h2ruV9);
                                    DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                                    H2ruV ezDzCv62 = ezDzCv6.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv6, h2ruV7)));
                                    if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv62, ezDzCv62))) > ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv6, ezDzCv6))) * 0.25f && (f6rOkeW = UIZMtGUH.f6rOkeW(ezDzCv62)) != null) {
                                        h2ruV8 = h2ruV8.ul9uLJUM(f6rOkeW);
                                        i6++;
                                    }
                                }
                            }
                        }
                        if (i6 > 0) {
                            DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                            H2ruV f6rOkeW5 = UIZMtGUH.f6rOkeW(h2ruV8);
                            if (f6rOkeW5 != null) {
                                return f6rOkeW5;
                            }
                        }
                        H2ruV h2ruV10 = (H2ruV) UgSSdblux2.get(x6fMYNBX2.f6rOkeW);
                        if (h2ruV10 == null || arrayList.isEmpty()) {
                            h2ruV = null;
                        } else {
                            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
                            H2ruV h2ruV11 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            int size2 = arrayList.size();
                            while (i5 < size2) {
                                Object obj2 = arrayList.get(i5);
                                i5++;
                                h2ruV11 = h2ruV11.ul9uLJUM((H2ruV) obj2);
                            }
                            H2ruV ezDzCv63 = h2ruV11.l844Z(1.0f / arrayList.size()).ezDzCv6(h2ruV10);
                            h2ruV = UIZMtGUH.f6rOkeW(ezDzCv63.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv63, h2ruV7))));
                        }
                        if (h2ruV == null) {
                            h2ruV = UIZMtGUH.ul9uLJUM;
                        }
                        return MLInfer_uJAF4F.yzolvGg(h2ruV, h2ruV7);
                    default:
                        PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH;
                        VyuNBw vyuNBw2 = (VyuNBw) ujaf4f.yzolvGg;
                        try {
                            qTFpCLH = vyuNBw2.AAWjF6fH(guo9vfan2);
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        Map map = (Map) qTFpCLH;
                        if (map != null) {
                            Map UgSSdblux3 = ujaf4f.UgSSdblux();
                            AQxJ86p36 aQxJ86p362 = (AQxJ86p36) ujaf4f.ETXmI;
                            if (UgSSdblux3 != null) {
                                List list = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : list) {
                                    if (((Ary37) obj3).ul9uLJUM) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                List list2 = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!((Ary37) obj4).ul9uLJUM) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                                int size3 = UwABhz.size();
                                int Ads_i8 = 0;
                                float f3 = TimelineKeyframeEngine.ezDzCv6;
                                while (Ads_i8 < size3) {
                                    Object obj5 = UwABhz.get(Ads_i8);
                                    Ads_i8++;
                                    Ary37 ary372 = (Ary37) obj5;
                                    if (i5 >= 5) {
                                        f2 = f3 >= TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                                        return Float.valueOf(f2);
                                    }
                                    String str2 = ary372.ezDzCv6;
                                    String str3 = ary372.f6rOkeW;
                                    if (str2 != null) {
                                        X6fMYNBX x6fMYNBX3 = (X6fMYNBX) ujaf4f.LyrUgTu;
                                        if (!EffectDef_kpF3wsvz.efpUr(str3, x6fMYNBX3 != null ? x6fMYNBX3.f6rOkeW : null) && (tcn3ud = (tCN3uD) map.get(str2)) != null) {
                                            tCN3uD tcn3ud2 = (tCN3uD) map.get(str3);
                                            if (tcn3ud2 == null || (h2ruV3 = (H2ruV) UgSSdblux3.get(str3)) == null || (h2ruV4 = (H2ruV) UgSSdblux3.get(str2)) == null) {
                                                i3 = i5;
                                            } else {
                                                H2ruV ezDzCv64 = h2ruV3.ezDzCv6(h2ruV4);
                                                DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                                                i3 = i5;
                                                if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv64, ezDzCv64))) >= 1.0E-6f) {
                                                    H2ruV ezDzCv65 = tcn3ud2.f6rOkeW.ezDzCv6(tcn3ud.f6rOkeW);
                                                    H2ruV f6rOkeW6 = UIZMtGUH.f6rOkeW(new H2ruV(UIZMtGUH.whjgU(tcn3ud.whjgU, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ezDzCv6, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ul9uLJUM, ezDzCv65)));
                                                    if (f6rOkeW6 != null && (QVd7WzeM = vyuNBw2.QVd7WzeM(guo9vfan2, (Float) ujaf4f.QVd7WzeM, str2, ezDzCv64)) != null && (f6rOkeW2 = UIZMtGUH.f6rOkeW(QVd7WzeM)) != null) {
                                                        f3 += UIZMtGUH.whjgU(f6rOkeW2, f6rOkeW6);
                                                        i5 = i3 + 1;
                                                    }
                                                }
                                            }
                                            i5 = i3;
                                        }
                                    }
                                    i3 = i5;
                                    i5 = i3;
                                }
                                if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                                }
                                return Float.valueOf(f2);
                            }
                        }
                        f2 = 1.0f;
                        return Float.valueOf(f2);
                }
            }
        });
        final int i3 = 1;
        this.K9OlLG = new xTCUf4aI(new OeH2scV0n(this) { // from class: whoqfdk
            public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
            @Override // defpackage.OeH2scV0n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object f6rOkeW() {
                H2ruV h2ruV;
                H2ruV h2ruV2;
                H2ruV f6rOkeW;
                Object obj;
                Object qTFpCLH;
                float f2;
                int i32;
                tCN3uD tcn3ud;
                H2ruV h2ruV3;
                H2ruV h2ruV4;
                H2ruV QVd7WzeM;
                H2ruV f6rOkeW2;
                int i4 = i3;
                int i5 = 0;
                MLInfer_uJAF4F ujaf4f = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        return ((VyuNBw) ujaf4f.yzolvGg).ETXmI((PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH, (Float) ujaf4f.QVd7WzeM);
                    case 1:
                        X6fMYNBX x6fMYNBX = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux = ujaf4f.UgSSdblux();
                        if (x6fMYNBX != null && UgSSdblux != null) {
                            H2ruV h2ruV5 = (H2ruV) UgSSdblux.get(x6fMYNBX.f6rOkeW);
                            H2ruV h2ruV6 = (H2ruV) UgSSdblux.get(x6fMYNBX.ul9uLJUM);
                            if (h2ruV5 != null && h2ruV6 != null) {
                                DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                                H2ruV f6rOkeW3 = UIZMtGUH.f6rOkeW(h2ruV6.ezDzCv6(h2ruV5));
                                if (f6rOkeW3 != null) {
                                    return f6rOkeW3;
                                }
                            }
                        }
                        return UIZMtGUH.l844Z;
                    case 2:
                        H2ruV h2ruV7 = (H2ruV) ((xTCUf4aI) ujaf4f.K9OlLG).getValue();
                        X6fMYNBX x6fMYNBX2 = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux2 = ujaf4f.UgSSdblux();
                        if (x6fMYNBX2 == null || UgSSdblux2 == null) {
                            return MLInfer_uJAF4F.yzolvGg(UIZMtGUH.ul9uLJUM, h2ruV7);
                        }
                        H2ruV h2ruV8 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        ArrayList arrayList = new ArrayList();
                        int i6 = 0;
                        for (QYVbb qYVbb : oq9Xze3p.w1oFEcp8(x6fMYNBX2.l844Z, x6fMYNBX2.UgSSdblux)) {
                            H2ruV h2ruV9 = (H2ruV) UgSSdblux2.get(qYVbb.HFMOOd6dn);
                            if (h2ruV9 != null) {
                                String str = qYVbb.pCMOplmOO;
                                if (str == null) {
                                    ArrayList f6rOkeW4 = ((AQxJ86p36) ujaf4f.ETXmI).f6rOkeW(qYVbb.HFMOOd6dn);
                                    int size = f6rOkeW4.size();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < size) {
                                            obj = f6rOkeW4.get(i7);
                                            i7++;
                                            if (UgSSdblux2.containsKey(((Ary37) obj).f6rOkeW)) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    Ary37 ary37 = (Ary37) obj;
                                    str = ary37 != null ? ary37.f6rOkeW : null;
                                }
                                if (str != null && (h2ruV2 = (H2ruV) UgSSdblux2.get(str)) != null) {
                                    arrayList.add(h2ruV2);
                                    H2ruV ezDzCv6 = h2ruV2.ezDzCv6(h2ruV9);
                                    DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                                    H2ruV ezDzCv62 = ezDzCv6.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv6, h2ruV7)));
                                    if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv62, ezDzCv62))) > ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv6, ezDzCv6))) * 0.25f && (f6rOkeW = UIZMtGUH.f6rOkeW(ezDzCv62)) != null) {
                                        h2ruV8 = h2ruV8.ul9uLJUM(f6rOkeW);
                                        i6++;
                                    }
                                }
                            }
                        }
                        if (i6 > 0) {
                            DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                            H2ruV f6rOkeW5 = UIZMtGUH.f6rOkeW(h2ruV8);
                            if (f6rOkeW5 != null) {
                                return f6rOkeW5;
                            }
                        }
                        H2ruV h2ruV10 = (H2ruV) UgSSdblux2.get(x6fMYNBX2.f6rOkeW);
                        if (h2ruV10 == null || arrayList.isEmpty()) {
                            h2ruV = null;
                        } else {
                            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
                            H2ruV h2ruV11 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            int size2 = arrayList.size();
                            while (i5 < size2) {
                                Object obj2 = arrayList.get(i5);
                                i5++;
                                h2ruV11 = h2ruV11.ul9uLJUM((H2ruV) obj2);
                            }
                            H2ruV ezDzCv63 = h2ruV11.l844Z(1.0f / arrayList.size()).ezDzCv6(h2ruV10);
                            h2ruV = UIZMtGUH.f6rOkeW(ezDzCv63.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv63, h2ruV7))));
                        }
                        if (h2ruV == null) {
                            h2ruV = UIZMtGUH.ul9uLJUM;
                        }
                        return MLInfer_uJAF4F.yzolvGg(h2ruV, h2ruV7);
                    default:
                        PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH;
                        VyuNBw vyuNBw2 = (VyuNBw) ujaf4f.yzolvGg;
                        try {
                            qTFpCLH = vyuNBw2.AAWjF6fH(guo9vfan2);
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        Map map = (Map) qTFpCLH;
                        if (map != null) {
                            Map UgSSdblux3 = ujaf4f.UgSSdblux();
                            AQxJ86p36 aQxJ86p362 = (AQxJ86p36) ujaf4f.ETXmI;
                            if (UgSSdblux3 != null) {
                                List list = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : list) {
                                    if (((Ary37) obj3).ul9uLJUM) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                List list2 = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!((Ary37) obj4).ul9uLJUM) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                                int size3 = UwABhz.size();
                                int Ads_i8 = 0;
                                float f3 = TimelineKeyframeEngine.ezDzCv6;
                                while (Ads_i8 < size3) {
                                    Object obj5 = UwABhz.get(Ads_i8);
                                    Ads_i8++;
                                    Ary37 ary372 = (Ary37) obj5;
                                    if (i5 >= 5) {
                                        f2 = f3 >= TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                                        return Float.valueOf(f2);
                                    }
                                    String str2 = ary372.ezDzCv6;
                                    String str3 = ary372.f6rOkeW;
                                    if (str2 != null) {
                                        X6fMYNBX x6fMYNBX3 = (X6fMYNBX) ujaf4f.LyrUgTu;
                                        if (!EffectDef_kpF3wsvz.efpUr(str3, x6fMYNBX3 != null ? x6fMYNBX3.f6rOkeW : null) && (tcn3ud = (tCN3uD) map.get(str2)) != null) {
                                            tCN3uD tcn3ud2 = (tCN3uD) map.get(str3);
                                            if (tcn3ud2 == null || (h2ruV3 = (H2ruV) UgSSdblux3.get(str3)) == null || (h2ruV4 = (H2ruV) UgSSdblux3.get(str2)) == null) {
                                                i32 = i5;
                                            } else {
                                                H2ruV ezDzCv64 = h2ruV3.ezDzCv6(h2ruV4);
                                                DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                                                i32 = i5;
                                                if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv64, ezDzCv64))) >= 1.0E-6f) {
                                                    H2ruV ezDzCv65 = tcn3ud2.f6rOkeW.ezDzCv6(tcn3ud.f6rOkeW);
                                                    H2ruV f6rOkeW6 = UIZMtGUH.f6rOkeW(new H2ruV(UIZMtGUH.whjgU(tcn3ud.whjgU, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ezDzCv6, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ul9uLJUM, ezDzCv65)));
                                                    if (f6rOkeW6 != null && (QVd7WzeM = vyuNBw2.QVd7WzeM(guo9vfan2, (Float) ujaf4f.QVd7WzeM, str2, ezDzCv64)) != null && (f6rOkeW2 = UIZMtGUH.f6rOkeW(QVd7WzeM)) != null) {
                                                        f3 += UIZMtGUH.whjgU(f6rOkeW2, f6rOkeW6);
                                                        i5 = i32 + 1;
                                                    }
                                                }
                                            }
                                            i5 = i32;
                                        }
                                    }
                                    i32 = i5;
                                    i5 = i32;
                                }
                                if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                                }
                                return Float.valueOf(f2);
                            }
                        }
                        f2 = 1.0f;
                        return Float.valueOf(f2);
                }
            }
        });
        final int i4 = 2;
        this.VqSO4Lt = new xTCUf4aI(new OeH2scV0n(this) { // from class: whoqfdk
            public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
            @Override // defpackage.OeH2scV0n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object f6rOkeW() {
                H2ruV h2ruV;
                H2ruV h2ruV2;
                H2ruV f6rOkeW;
                Object obj;
                Object qTFpCLH;
                float f2;
                int i32;
                tCN3uD tcn3ud;
                H2ruV h2ruV3;
                H2ruV h2ruV4;
                H2ruV QVd7WzeM;
                H2ruV f6rOkeW2;
                int i42 = i4;
                int i5 = 0;
                MLInfer_uJAF4F ujaf4f = this.AAWjF6fH;
                switch (i42) {
                    case 0:
                        return ((VyuNBw) ujaf4f.yzolvGg).ETXmI((PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH, (Float) ujaf4f.QVd7WzeM);
                    case 1:
                        X6fMYNBX x6fMYNBX = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux = ujaf4f.UgSSdblux();
                        if (x6fMYNBX != null && UgSSdblux != null) {
                            H2ruV h2ruV5 = (H2ruV) UgSSdblux.get(x6fMYNBX.f6rOkeW);
                            H2ruV h2ruV6 = (H2ruV) UgSSdblux.get(x6fMYNBX.ul9uLJUM);
                            if (h2ruV5 != null && h2ruV6 != null) {
                                DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                                H2ruV f6rOkeW3 = UIZMtGUH.f6rOkeW(h2ruV6.ezDzCv6(h2ruV5));
                                if (f6rOkeW3 != null) {
                                    return f6rOkeW3;
                                }
                            }
                        }
                        return UIZMtGUH.l844Z;
                    case 2:
                        H2ruV h2ruV7 = (H2ruV) ((xTCUf4aI) ujaf4f.K9OlLG).getValue();
                        X6fMYNBX x6fMYNBX2 = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux2 = ujaf4f.UgSSdblux();
                        if (x6fMYNBX2 == null || UgSSdblux2 == null) {
                            return MLInfer_uJAF4F.yzolvGg(UIZMtGUH.ul9uLJUM, h2ruV7);
                        }
                        H2ruV h2ruV8 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        ArrayList arrayList = new ArrayList();
                        int i6 = 0;
                        for (QYVbb qYVbb : oq9Xze3p.w1oFEcp8(x6fMYNBX2.l844Z, x6fMYNBX2.UgSSdblux)) {
                            H2ruV h2ruV9 = (H2ruV) UgSSdblux2.get(qYVbb.HFMOOd6dn);
                            if (h2ruV9 != null) {
                                String str = qYVbb.pCMOplmOO;
                                if (str == null) {
                                    ArrayList f6rOkeW4 = ((AQxJ86p36) ujaf4f.ETXmI).f6rOkeW(qYVbb.HFMOOd6dn);
                                    int size = f6rOkeW4.size();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < size) {
                                            obj = f6rOkeW4.get(i7);
                                            i7++;
                                            if (UgSSdblux2.containsKey(((Ary37) obj).f6rOkeW)) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    Ary37 ary37 = (Ary37) obj;
                                    str = ary37 != null ? ary37.f6rOkeW : null;
                                }
                                if (str != null && (h2ruV2 = (H2ruV) UgSSdblux2.get(str)) != null) {
                                    arrayList.add(h2ruV2);
                                    H2ruV ezDzCv6 = h2ruV2.ezDzCv6(h2ruV9);
                                    DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                                    H2ruV ezDzCv62 = ezDzCv6.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv6, h2ruV7)));
                                    if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv62, ezDzCv62))) > ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv6, ezDzCv6))) * 0.25f && (f6rOkeW = UIZMtGUH.f6rOkeW(ezDzCv62)) != null) {
                                        h2ruV8 = h2ruV8.ul9uLJUM(f6rOkeW);
                                        i6++;
                                    }
                                }
                            }
                        }
                        if (i6 > 0) {
                            DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                            H2ruV f6rOkeW5 = UIZMtGUH.f6rOkeW(h2ruV8);
                            if (f6rOkeW5 != null) {
                                return f6rOkeW5;
                            }
                        }
                        H2ruV h2ruV10 = (H2ruV) UgSSdblux2.get(x6fMYNBX2.f6rOkeW);
                        if (h2ruV10 == null || arrayList.isEmpty()) {
                            h2ruV = null;
                        } else {
                            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
                            H2ruV h2ruV11 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            int size2 = arrayList.size();
                            while (i5 < size2) {
                                Object obj2 = arrayList.get(i5);
                                i5++;
                                h2ruV11 = h2ruV11.ul9uLJUM((H2ruV) obj2);
                            }
                            H2ruV ezDzCv63 = h2ruV11.l844Z(1.0f / arrayList.size()).ezDzCv6(h2ruV10);
                            h2ruV = UIZMtGUH.f6rOkeW(ezDzCv63.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv63, h2ruV7))));
                        }
                        if (h2ruV == null) {
                            h2ruV = UIZMtGUH.ul9uLJUM;
                        }
                        return MLInfer_uJAF4F.yzolvGg(h2ruV, h2ruV7);
                    default:
                        PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH;
                        VyuNBw vyuNBw2 = (VyuNBw) ujaf4f.yzolvGg;
                        try {
                            qTFpCLH = vyuNBw2.AAWjF6fH(guo9vfan2);
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        Map map = (Map) qTFpCLH;
                        if (map != null) {
                            Map UgSSdblux3 = ujaf4f.UgSSdblux();
                            AQxJ86p36 aQxJ86p362 = (AQxJ86p36) ujaf4f.ETXmI;
                            if (UgSSdblux3 != null) {
                                List list = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : list) {
                                    if (((Ary37) obj3).ul9uLJUM) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                List list2 = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!((Ary37) obj4).ul9uLJUM) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                                int size3 = UwABhz.size();
                                int Ads_i8 = 0;
                                float f3 = TimelineKeyframeEngine.ezDzCv6;
                                while (Ads_i8 < size3) {
                                    Object obj5 = UwABhz.get(Ads_i8);
                                    Ads_i8++;
                                    Ary37 ary372 = (Ary37) obj5;
                                    if (i5 >= 5) {
                                        f2 = f3 >= TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                                        return Float.valueOf(f2);
                                    }
                                    String str2 = ary372.ezDzCv6;
                                    String str3 = ary372.f6rOkeW;
                                    if (str2 != null) {
                                        X6fMYNBX x6fMYNBX3 = (X6fMYNBX) ujaf4f.LyrUgTu;
                                        if (!EffectDef_kpF3wsvz.efpUr(str3, x6fMYNBX3 != null ? x6fMYNBX3.f6rOkeW : null) && (tcn3ud = (tCN3uD) map.get(str2)) != null) {
                                            tCN3uD tcn3ud2 = (tCN3uD) map.get(str3);
                                            if (tcn3ud2 == null || (h2ruV3 = (H2ruV) UgSSdblux3.get(str3)) == null || (h2ruV4 = (H2ruV) UgSSdblux3.get(str2)) == null) {
                                                i32 = i5;
                                            } else {
                                                H2ruV ezDzCv64 = h2ruV3.ezDzCv6(h2ruV4);
                                                DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                                                i32 = i5;
                                                if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv64, ezDzCv64))) >= 1.0E-6f) {
                                                    H2ruV ezDzCv65 = tcn3ud2.f6rOkeW.ezDzCv6(tcn3ud.f6rOkeW);
                                                    H2ruV f6rOkeW6 = UIZMtGUH.f6rOkeW(new H2ruV(UIZMtGUH.whjgU(tcn3ud.whjgU, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ezDzCv6, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ul9uLJUM, ezDzCv65)));
                                                    if (f6rOkeW6 != null && (QVd7WzeM = vyuNBw2.QVd7WzeM(guo9vfan2, (Float) ujaf4f.QVd7WzeM, str2, ezDzCv64)) != null && (f6rOkeW2 = UIZMtGUH.f6rOkeW(QVd7WzeM)) != null) {
                                                        f3 += UIZMtGUH.whjgU(f6rOkeW2, f6rOkeW6);
                                                        i5 = i32 + 1;
                                                    }
                                                }
                                            }
                                            i5 = i32;
                                        }
                                    }
                                    i32 = i5;
                                    i5 = i32;
                                }
                                if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                                }
                                return Float.valueOf(f2);
                            }
                        }
                        f2 = 1.0f;
                        return Float.valueOf(f2);
                }
            }
        });
        this.qLct9R1Ik = new xTCUf4aI(new OeH2scV0n(this) { // from class: whoqfdk
            public final /* synthetic */ MLInfer_uJAF4F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
            @Override // defpackage.OeH2scV0n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object f6rOkeW() {
                H2ruV h2ruV;
                H2ruV h2ruV2;
                H2ruV f6rOkeW;
                Object obj;
                Object qTFpCLH;
                float f2;
                int i32;
                tCN3uD tcn3ud;
                H2ruV h2ruV3;
                H2ruV h2ruV4;
                H2ruV QVd7WzeM;
                H2ruV f6rOkeW2;
                int i42 = i;
                int i5 = 0;
                MLInfer_uJAF4F ujaf4f = this.AAWjF6fH;
                switch (i42) {
                    case 0:
                        return ((VyuNBw) ujaf4f.yzolvGg).ETXmI((PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH, (Float) ujaf4f.QVd7WzeM);
                    case 1:
                        X6fMYNBX x6fMYNBX = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux = ujaf4f.UgSSdblux();
                        if (x6fMYNBX != null && UgSSdblux != null) {
                            H2ruV h2ruV5 = (H2ruV) UgSSdblux.get(x6fMYNBX.f6rOkeW);
                            H2ruV h2ruV6 = (H2ruV) UgSSdblux.get(x6fMYNBX.ul9uLJUM);
                            if (h2ruV5 != null && h2ruV6 != null) {
                                DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                                H2ruV f6rOkeW3 = UIZMtGUH.f6rOkeW(h2ruV6.ezDzCv6(h2ruV5));
                                if (f6rOkeW3 != null) {
                                    return f6rOkeW3;
                                }
                            }
                        }
                        return UIZMtGUH.l844Z;
                    case 2:
                        H2ruV h2ruV7 = (H2ruV) ((xTCUf4aI) ujaf4f.K9OlLG).getValue();
                        X6fMYNBX x6fMYNBX2 = (X6fMYNBX) ujaf4f.LyrUgTu;
                        Map UgSSdblux2 = ujaf4f.UgSSdblux();
                        if (x6fMYNBX2 == null || UgSSdblux2 == null) {
                            return MLInfer_uJAF4F.yzolvGg(UIZMtGUH.ul9uLJUM, h2ruV7);
                        }
                        H2ruV h2ruV8 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        ArrayList arrayList = new ArrayList();
                        int i6 = 0;
                        for (QYVbb qYVbb : oq9Xze3p.w1oFEcp8(x6fMYNBX2.l844Z, x6fMYNBX2.UgSSdblux)) {
                            H2ruV h2ruV9 = (H2ruV) UgSSdblux2.get(qYVbb.HFMOOd6dn);
                            if (h2ruV9 != null) {
                                String str = qYVbb.pCMOplmOO;
                                if (str == null) {
                                    ArrayList f6rOkeW4 = ((AQxJ86p36) ujaf4f.ETXmI).f6rOkeW(qYVbb.HFMOOd6dn);
                                    int size = f6rOkeW4.size();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < size) {
                                            obj = f6rOkeW4.get(i7);
                                            i7++;
                                            if (UgSSdblux2.containsKey(((Ary37) obj).f6rOkeW)) {
                                            }
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    Ary37 ary37 = (Ary37) obj;
                                    str = ary37 != null ? ary37.f6rOkeW : null;
                                }
                                if (str != null && (h2ruV2 = (H2ruV) UgSSdblux2.get(str)) != null) {
                                    arrayList.add(h2ruV2);
                                    H2ruV ezDzCv6 = h2ruV2.ezDzCv6(h2ruV9);
                                    DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                                    H2ruV ezDzCv62 = ezDzCv6.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv6, h2ruV7)));
                                    if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv62, ezDzCv62))) > ((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv6, ezDzCv6))) * 0.25f && (f6rOkeW = UIZMtGUH.f6rOkeW(ezDzCv62)) != null) {
                                        h2ruV8 = h2ruV8.ul9uLJUM(f6rOkeW);
                                        i6++;
                                    }
                                }
                            }
                        }
                        if (i6 > 0) {
                            DataModel_eQlr9C eqlr9c3 = UIZMtGUH.f6rOkeW;
                            H2ruV f6rOkeW5 = UIZMtGUH.f6rOkeW(h2ruV8);
                            if (f6rOkeW5 != null) {
                                return f6rOkeW5;
                            }
                        }
                        H2ruV h2ruV10 = (H2ruV) UgSSdblux2.get(x6fMYNBX2.f6rOkeW);
                        if (h2ruV10 == null || arrayList.isEmpty()) {
                            h2ruV = null;
                        } else {
                            DataModel_eQlr9C eqlr9c4 = UIZMtGUH.f6rOkeW;
                            H2ruV h2ruV11 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            int size2 = arrayList.size();
                            while (i5 < size2) {
                                Object obj2 = arrayList.get(i5);
                                i5++;
                                h2ruV11 = h2ruV11.ul9uLJUM((H2ruV) obj2);
                            }
                            H2ruV ezDzCv63 = h2ruV11.l844Z(1.0f / arrayList.size()).ezDzCv6(h2ruV10);
                            h2ruV = UIZMtGUH.f6rOkeW(ezDzCv63.ezDzCv6(h2ruV7.l844Z(UIZMtGUH.whjgU(ezDzCv63, h2ruV7))));
                        }
                        if (h2ruV == null) {
                            h2ruV = UIZMtGUH.ul9uLJUM;
                        }
                        return MLInfer_uJAF4F.yzolvGg(h2ruV, h2ruV7);
                    default:
                        PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) ujaf4f.AAWjF6fH;
                        VyuNBw vyuNBw2 = (VyuNBw) ujaf4f.yzolvGg;
                        try {
                            qTFpCLH = vyuNBw2.AAWjF6fH(guo9vfan2);
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        Map map = (Map) qTFpCLH;
                        if (map != null) {
                            Map UgSSdblux3 = ujaf4f.UgSSdblux();
                            AQxJ86p36 aQxJ86p362 = (AQxJ86p36) ujaf4f.ETXmI;
                            if (UgSSdblux3 != null) {
                                List list = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : list) {
                                    if (((Ary37) obj3).ul9uLJUM) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                List list2 = aQxJ86p362.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!((Ary37) obj4).ul9uLJUM) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                                int size3 = UwABhz.size();
                                int Ads_i8 = 0;
                                float f3 = TimelineKeyframeEngine.ezDzCv6;
                                while (Ads_i8 < size3) {
                                    Object obj5 = UwABhz.get(Ads_i8);
                                    Ads_i8++;
                                    Ary37 ary372 = (Ary37) obj5;
                                    if (i5 >= 5) {
                                        f2 = f3 >= TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                                        return Float.valueOf(f2);
                                    }
                                    String str2 = ary372.ezDzCv6;
                                    String str3 = ary372.f6rOkeW;
                                    if (str2 != null) {
                                        X6fMYNBX x6fMYNBX3 = (X6fMYNBX) ujaf4f.LyrUgTu;
                                        if (!EffectDef_kpF3wsvz.efpUr(str3, x6fMYNBX3 != null ? x6fMYNBX3.f6rOkeW : null) && (tcn3ud = (tCN3uD) map.get(str2)) != null) {
                                            tCN3uD tcn3ud2 = (tCN3uD) map.get(str3);
                                            if (tcn3ud2 == null || (h2ruV3 = (H2ruV) UgSSdblux3.get(str3)) == null || (h2ruV4 = (H2ruV) UgSSdblux3.get(str2)) == null) {
                                                i32 = i5;
                                            } else {
                                                H2ruV ezDzCv64 = h2ruV3.ezDzCv6(h2ruV4);
                                                DataModel_eQlr9C eqlr9c5 = UIZMtGUH.f6rOkeW;
                                                i32 = i5;
                                                if (((float) Math.sqrt(UIZMtGUH.whjgU(ezDzCv64, ezDzCv64))) >= 1.0E-6f) {
                                                    H2ruV ezDzCv65 = tcn3ud2.f6rOkeW.ezDzCv6(tcn3ud.f6rOkeW);
                                                    H2ruV f6rOkeW6 = UIZMtGUH.f6rOkeW(new H2ruV(UIZMtGUH.whjgU(tcn3ud.whjgU, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ezDzCv6, ezDzCv65), UIZMtGUH.whjgU(tcn3ud.ul9uLJUM, ezDzCv65)));
                                                    if (f6rOkeW6 != null && (QVd7WzeM = vyuNBw2.QVd7WzeM(guo9vfan2, (Float) ujaf4f.QVd7WzeM, str2, ezDzCv64)) != null && (f6rOkeW2 = UIZMtGUH.f6rOkeW(QVd7WzeM)) != null) {
                                                        f3 += UIZMtGUH.whjgU(f6rOkeW2, f6rOkeW6);
                                                        i5 = i32 + 1;
                                                    }
                                                }
                                            }
                                            i5 = i32;
                                        }
                                    }
                                    i32 = i5;
                                    i5 = i32;
                                }
                                if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                                }
                                return Float.valueOf(f2);
                            }
                        }
                        f2 = 1.0f;
                        return Float.valueOf(f2);
                }
            }
        });
    }
}
