package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Graphics_eUIIUBuip implements wYaBjj, TLzcRwqY, e5Ajv, hZLQl867K, Ia6ML, BGai3, INDktqpx, m32, eDfWaj, RqQtPn, vCWrI7s, rqIh4a2, cj, dj, pTbK94Zjq {
    public final /* synthetic */ int ADIKda;

    public Graphics_eUIIUBuip(UI_XLz1l xLz1l) {
        this.ADIKda = 12;
    }

    public static final void ETXmI(Graphics_gYOzq72AO gyozq72ao) {
        bW8tfPp bw8tfpp;
        KHgslc kHgslc;
        KHgslc kHgslc2;
        bW8tfPp bw8tfpp2 = PoseTrack_FyL4l.u7AVZt5;
        do {
            bw8tfpp = PoseTrack_FyL4l.u7AVZt5;
            kHgslc = (KHgslc) bw8tfpp.getValue();
            XlxuYhds9 xlxuYhds9 = kHgslc.QVd7WzeM;
            FkuvdoA fkuvdoA = (FkuvdoA) xlxuYhds9.get(gyozq72ao);
            if (fkuvdoA == null) {
                kHgslc2 = kHgslc;
            } else {
                Object obj = fkuvdoA.f6rOkeW;
                Object obj2 = fkuvdoA.whjgU;
                QP2v47NP8 qP2v47NP8 = xlxuYhds9.QVd7WzeM;
                QP2v47NP8 v1apS = qP2v47NP8.v1apS(gyozq72ao != null ? gyozq72ao.hashCode() : 0, 0, gyozq72ao);
                if (qP2v47NP8 != v1apS) {
                    xlxuYhds9 = v1apS == null ? XlxuYhds9.yzolvGg : new XlxuYhds9(v1apS, xlxuYhds9.ETXmI - 1);
                }
                DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.wG8XtF;
                if (obj != mxOrvpb7) {
                    Object obj3 = xlxuYhds9.get(obj);
                    obj3.getClass();
                    xlxuYhds9 = xlxuYhds9.HFMOOd6dn(obj, new FkuvdoA(((FkuvdoA) obj3).f6rOkeW, obj2));
                }
                if (obj2 != mxOrvpb7) {
                    Object obj4 = xlxuYhds9.get(obj2);
                    obj4.getClass();
                    xlxuYhds9 = xlxuYhds9.HFMOOd6dn(obj2, new FkuvdoA(obj, ((FkuvdoA) obj4).whjgU));
                }
                Object obj5 = obj != mxOrvpb7 ? kHgslc.ADIKda : obj2;
                if (obj2 != mxOrvpb7) {
                    obj = kHgslc.AAWjF6fH;
                }
                kHgslc2 = new KHgslc(obj5, obj, xlxuYhds9);
            }
            if (kHgslc == kHgslc2) {
                return;
            }
        } while (!bw8tfpp.AAWjF6fH(kHgslc, kHgslc2));
    }

    public static MediaCodec_khwFzL LjzdkTaiR(long[] jArr, long[] jArr2) {
        if (jArr.length == 0) {
            return null;
        }
        int length = jArr.length;
        long[] jArr3 = new long[length];
        for (int i = 0; i < length; i++) {
            long j = -jArr[i];
            long j2 = j / 1000;
            if (j % 1000 != 0 && (1000 ^ j) < 0) {
                j2--;
            }
            jArr3[i] = -j2;
        }
        vgE25n5N.ZcicS(jArr3);
        int i2 = 1;
        for (int i3 = 1; i3 < length; i3++) {
            if (jArr3[i3] == jArr3[i3 - 1]) {
                return null;
            }
        }
        int length2 = jArr2.length;
        long[] jArr4 = new long[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            long j3 = -jArr2[i4];
            long j4 = j3 / 1000;
            if (j3 % 1000 != 0 && (j3 ^ 1000) < 0) {
                j4--;
            }
            jArr4[i4] = -j4;
        }
        vgE25n5N.ZcicS(jArr4);
        return new MediaCodec_khwFzL(jArr3, i2, jArr4);
    }

    public static void O6GpiiET(Hgara hgara, int i, Hgara hgara2, int i2) {
        int i3 = i2 * 4;
        int i4 = i * 4;
        int i5 = i4 + 4;
        vgE25n5N.UhKhm3qDn(i3, i4, i5, hgara.f6rOkeW, hgara2.f6rOkeW);
        vgE25n5N.A05T2PMh(hgara.whjgU, hgara2.whjgU, i3, i4, i5);
    }

    public static final Hgara VqSO4Lt(Hgara hgara, int[] iArr) {
        Hgara hgara2 = new Hgara(new byte[iArr.length * 4], new float[iArr.length * 4]);
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            int i4 = i2 * 4;
            int i5 = iArr[i] * 4;
            int i6 = i5 + 4;
            vgE25n5N.UhKhm3qDn(i4, i5, i6, hgara.f6rOkeW, hgara2.f6rOkeW);
            vgE25n5N.A05T2PMh(hgara.whjgU, hgara2.whjgU, i4, i5, i6);
            i++;
            i2 = i3;
        }
        return hgara2;
    }

    public static final void YjE2wtb2(MLInfer_uJAF4F ujaf4f, Graphics_hp hpVar) {
        File externalStorageDirectory;
        Context context = (Context) hpVar.ETXmI;
        String str = (String) hpVar.yzolvGg;
        if (context == null) {
            Analytics_hLre3N.wZgCypW("Context can't be null. Please set Ads_up context in CsiConfiguration.");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Analytics_hLre3N.wZgCypW("AfmaVersion can't be null or empty. Please set Ads_up afmaVersion in CsiConfiguration.");
            return;
        }
        String str2 = (String) hpVar.AAWjF6fH;
        LinkedHashMap linkedHashMap = (LinkedHashMap) hpVar.QVd7WzeM;
        ujaf4f.LyrUgTu = context;
        ujaf4f.wZgCypW = str;
        ujaf4f.yzolvGg = str2;
        int i = 0;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ujaf4f.VqSO4Lt = atomicBoolean;
        atomicBoolean.set(((Boolean) wd.ezDzCv6.udFZ2CUi()).booleanValue());
        if (((AtomicBoolean) ujaf4f.VqSO4Lt).get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            ujaf4f.qLct9R1Ik = new File(new File(externalStorageDirectory, "sdk_csi_data.txt").getPath());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((LinkedHashMap) ujaf4f.QVd7WzeM).put((String) entry.getKey(), (String) entry.getValue());
        }
        kq.f6rOkeW.execute(new Net_uc(i, ujaf4f));
        HashMap hashMap = (HashMap) ujaf4f.ETXmI;
        vc vcVar = vc.ezDzCv6;
        hashMap.put("action", vcVar);
        hashMap.put("ad_format", vcVar);
        hashMap.put("e", vc.ul9uLJUM);
    }

    public static void efpUr(pXEiAqk pxeiaqk, pXEiAqk pxeiaqk2, dLG4I dlg4i) {
        if (pxeiaqk != pxeiaqk2) {
            pxeiaqk2.getClass();
            pXEiAqk.VqSO4Lt(pxeiaqk);
            pxeiaqk2.ezDzCv6();
        } else if (pxeiaqk instanceof maaRXE) {
            ((maaRXE) pxeiaqk).qLct9R1Ik = dlg4i;
        } else if (pxeiaqk instanceof wQffzH) {
            ((wQffzH) pxeiaqk).pCMOplmOO = dlg4i;
        } else {
            Analytics_hLre3N.QVd7WzeM(pxeiaqk, "Non-transparent snapshot was reused: ");
        }
    }

    public static pXEiAqk kYyJL6z() {
        return (pXEiAqk) PoseTrack_ZdhyOTyW9.whjgU.get();
    }

    public static Object nccOKIk2y(OeH2scV0n oeH2scV0n, dLG4I dlg4i) {
        pXEiAqk maarxe;
        if (dlg4i == null) {
            return oeH2scV0n.f6rOkeW();
        }
        pXEiAqk pxeiaqk = (pXEiAqk) PoseTrack_ZdhyOTyW9.whjgU.get();
        if (pxeiaqk instanceof maaRXE) {
            maaRXE maarxe2 = (maaRXE) pxeiaqk;
            if (maarxe2.rGxYDgGQl == PoseTrack_Ws70Ncn.AAWjF6fH()) {
                dLG4I dlg4i2 = maarxe2.qLct9R1Ik;
                dLG4I dlg4i3 = maarxe2.rj2oTU;
                try {
                    ((maaRXE) pxeiaqk).qLct9R1Ik = PoseTrack_ZdhyOTyW9.ETXmI(dlg4i, dlg4i2, true);
                    ((maaRXE) pxeiaqk).rj2oTU = dlg4i3;
                    return oeH2scV0n.f6rOkeW();
                } finally {
                    maarxe2.qLct9R1Ik = dlg4i2;
                    maarxe2.rj2oTU = dlg4i3;
                }
            }
        }
        if (pxeiaqk == null || (pxeiaqk instanceof PoseTrack_aFXv5A)) {
            maarxe = new maaRXE(pxeiaqk instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) pxeiaqk : null, dlg4i, null, true, false);
        } else {
            if (dlg4i == null) {
                return oeH2scV0n.f6rOkeW();
            }
            maarxe = pxeiaqk.O6GpiiET(dlg4i);
        }
        try {
            pXEiAqk AAWjF6fH = maarxe.AAWjF6fH();
            try {
                Object f6rOkeW = oeH2scV0n.f6rOkeW();
                pXEiAqk.VqSO4Lt(AAWjF6fH);
                maarxe.ezDzCv6();
                return f6rOkeW;
            } catch (Throwable th) {
                pXEiAqk.VqSO4Lt(AAWjF6fH);
                throw th;
            }
        } catch (Throwable th2) {
            maarxe.ezDzCv6();
            throw th2;
        }
    }

    public static uPO8W qLct9R1Ik(int i, String str, String str2, String str3, List list) {
        str.getClass();
        list.getClass();
        if (list.size() < 2) {
            MLInfer_w0AmcI.K9OlLG(str.concat(": a choice needs at least two options"));
            return null;
        }
        if (i < 0 || i >= list.size()) {
            MLInfer_w0AmcI.K9OlLG(x81uH1X.QVd7WzeM(str, ": default ", i, " Net_is not an option"));
            return null;
        }
        return new uPO8W(str, str2, i, TimelineKeyframeEngine.ezDzCv6, list.size() - 1, TimelineKeyframeEngine.ezDzCv6, wecL2D87.CHOICE, str3, list, 0, false, null, false, null, null, 32288);
    }

    public static /* synthetic */ uPO8W rj2oTU(String str, String str2, List list, int i, String str3, int i2) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        return qLct9R1Ik(i, str, str2, str3, list);
    }

    public static pXEiAqk u7AVZt5(pXEiAqk pxeiaqk) {
        if (pxeiaqk instanceof maaRXE) {
            maaRXE maarxe = (maaRXE) pxeiaqk;
            if (maarxe.rGxYDgGQl == PoseTrack_Ws70Ncn.AAWjF6fH()) {
                maarxe.qLct9R1Ik = null;
                return pxeiaqk;
            }
        }
        if (pxeiaqk instanceof wQffzH) {
            wQffzH wqffzh = (wQffzH) pxeiaqk;
            if (wqffzh.ADIKda == PoseTrack_Ws70Ncn.AAWjF6fH()) {
                wqffzh.pCMOplmOO = null;
                return pxeiaqk;
            }
        }
        pXEiAqk pCMOplmOO = PoseTrack_ZdhyOTyW9.pCMOplmOO(pxeiaqk, null, false);
        pCMOplmOO.AAWjF6fH();
        return pCMOplmOO;
    }

    public static Typeface v1apS(String str, ZSYDwg6 zSYDwg6, int i) {
        Typeface create;
        if (i == 0 && EffectDef_kpF3wsvz.efpUr(zSYDwg6, ZSYDwg6.yzolvGg) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), zSYDwg6.ADIKda, i == 1);
        return create;
    }

    public static final void wG8XtF(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
            Collections.unmodifiableList(arrayList);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // defpackage.RqQtPn
    public WfVAZebBs AAWjF6fH(i42 i42Var) {
        String str = i42Var.wZgCypW;
        List list = i42Var.qLct9R1Ik;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        Graphics_vIPEtc6 vipetc6 = new Graphics_vIPEtc6();
                        xi0 xi0Var = new xi0((byte[]) list.get(0));
                        int jFnKp = xi0Var.jFnKp();
                        int jFnKp2 = xi0Var.jFnKp();
                        Paint paint = new Paint();
                        vipetc6.ADIKda = paint;
                        paint.setStyle(Paint.Style.FILL_AND_STROKE);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                        paint.setPathEffect(null);
                        Paint paint2 = new Paint();
                        vipetc6.AAWjF6fH = paint2;
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                        paint2.setPathEffect(null);
                        vipetc6.QVd7WzeM = new Canvas();
                        int i = 719;
                        vipetc6.ETXmI = new dsS3s(i, 575, 0, i, 0, 575);
                        vipetc6.yzolvGg = new YROTQaL(0, new int[]{0, -1, -16777216, -8421505}, Graphics_vIPEtc6.efpUr(), Graphics_vIPEtc6.YjE2wtb2());
                        vipetc6.LyrUgTu = new cY0C8Fn(jFnKp, jFnKp2);
                        return vipetc6;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return new Graphics_hp(11);
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return new Ads_rg0(22);
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return new v01(16);
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return new ap9EFi(list);
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return new YDVLxK1bf(list);
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return new Graphics_UoUjtQdR(list);
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return new txnOcFrAq();
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return new yo1n8L7o();
                    }
                    break;
            }
        }
        Analytics_hLre3N.wZgCypW("Unsupported MIME type: ".concat(String.valueOf(str)));
        return null;
    }

    @Override // defpackage.e5Ajv
    public void ADIKda(int i, Object obj) {
        if (i == 6 || i == 7 || i == 8) {
        }
    }

    @Override // defpackage.eDfWaj
    public void EdgpIq(q9tsaq q9tsaqVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hZLQl867K
    public StackTraceElement[] HFMOOd6dn(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // defpackage.vCWrI7s
    public void K9OlLG(w91 w91Var) {
        "Failed to load and cache a form, error=".concat(String.valueOf(w91Var.AAWjF6fH));
    }

    @Override // defpackage.RqQtPn
    public boolean LyrUgTu(i42 i42Var) {
        String str = i42Var.wZgCypW;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.wYaBjj
    public Object QVd7WzeM(PNYoZZd pNYoZZd) {
        throw pNYoZZd;
    }

    @Override // defpackage.TLzcRwqY
    public Typeface UgSSdblux(ZSYDwg6 zSYDwg6, int i) {
        return v1apS(null, zSYDwg6, i);
    }

    @Override // defpackage.eDfWaj
    public void UhKhm3qDn() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        switch (this.ADIKda) {
            case 17:
                return new a9bhO7Wg();
            default:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new fTo5hQ(1));
                EffectDef_L2rF0s4.qLct9R1Ik(newSingleThreadExecutor);
                return newSingleThreadExecutor;
        }
    }

    @Override // defpackage.Ia6ML
    public void f6rOkeW(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // defpackage.eDfWaj
    public Y9v3dfF5 l844Z(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.RqQtPn
    public int pCMOplmOO(i42 i42Var) {
        String str = i42Var.wZgCypW;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        return 2;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return 2;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return 2;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return 1;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return 2;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return 1;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return 2;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return 1;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return 1;
                    }
                    break;
            }
        }
        Analytics_hLre3N.wZgCypW("Unsupported MIME type: ".concat(String.valueOf(str)));
        return 0;
    }

    @Override // defpackage.dj
    public /* bridge */ /* synthetic */ JSONObject rGxYDgGQl(Object obj) {
        return (JSONObject) obj;
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        return new BeLeeV7e5();
    }

    @Override // defpackage.TLzcRwqY
    public Typeface wZgCypW(r5AKkNX r5akknx, ZSYDwg6 zSYDwg6, int i) {
        return v1apS(r5akknx.LyrUgTu, zSYDwg6, i);
    }

    @Override // defpackage.cj
    public /* bridge */ /* synthetic */ Object whjgU(JSONObject jSONObject) {
        return jSONObject;
    }

    @Override // defpackage.BGai3
    public int yzolvGg(int i) {
        return i;
    }

    public /* synthetic */ Graphics_eUIIUBuip(int i) {
        this.ADIKda = i;
    }
}
