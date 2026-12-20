package defpackage;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import java.Ads_io.Serializable;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class dFMsijD implements ZSskfUko, eDfWaj {
    public Object AAWjF6fH;
    public boolean ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public dFMsijD(int i, boolean Ads_z) {
        switch (i) {
            case 4:
                this.AAWjF6fH = new Object();
                this.ETXmI = new ArrayList();
                this.QVd7WzeM = new ArrayList();
                this.ADIKda = true;
                return;
            case 13:
                this.ETXmI = new ArrayList();
                UI_ap apVar = null;
                if (!((AtomicBoolean) dc1.whjgU.AAWjF6fH).get()) {
                    try {
                        apVar = EffectDef_kpF3wsvz.u7AVZt5;
                    } catch (GeneralSecurityException e) {
                        Analytics_BvM6dqV.ADIKda(e);
                        throw null;
                    }
                }
                this.AAWjF6fH = apVar;
                this.QVd7WzeM = new HashMap();
                this.ADIKda = false;
                return;
            default:
                this.AAWjF6fH = new Intent("android.intent.action.VIEW");
                this.QVd7WzeM = new ss1(18);
                this.ADIKda = true;
                return;
        }
    }

    public static final void f6rOkeW(dFMsijD dfmsijd, float f, float f2) {
        ArrayList arrayList = (ArrayList) dfmsijd.ETXmI;
        ArrayList arrayList2 = (ArrayList) dfmsijd.AAWjF6fH;
        Float f3 = (Float) BVWVeKmIb.NrZbcH(arrayList);
        float floatValue = f - (f3 != null ? f3.floatValue() : f);
        Float f4 = (Float) BVWVeKmIb.NrZbcH(arrayList2);
        float floatValue2 = f2 - (f4 != null ? f4.floatValue() : f2);
        float sqrt = (float) Math.sqrt((floatValue2 * floatValue2) + (floatValue * floatValue));
        if (arrayList.isEmpty() || sqrt > 1.0E-5f) {
            ((ArrayList) dfmsijd.QVd7WzeM).add(Float.valueOf(dfmsijd.ul9uLJUM() + sqrt));
            arrayList.add(Float.valueOf(f));
            arrayList2.add(Float.valueOf(f2));
        }
    }

    @Override // defpackage.ZSskfUko
    public l51 ADIKda(int i, b9 b9Var, int[] iArr) {
        nMQlWfB nmqlwfb = (nMQlWfB) this.AAWjF6fH;
        MLInfer_Ov0u16d9 ov0u16d9 = (MLInfer_Ov0u16d9) this.QVd7WzeM;
        gZoDuG gzodug = new gZoDuG(nmqlwfb, ov0u16d9);
        int i2 = ((int[]) this.ETXmI)[i];
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < b9Var.f6rOkeW) {
            int i5 = i;
            b9 b9Var2 = b9Var;
            GPUdk gPUdk = new GPUdk(i5, b9Var2, i3, ov0u16d9, iArr[i3], this.ADIKda, gzodug);
            int length = objArr.length;
            int i6 = i4 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i6);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i4] = gPUdk;
            i3++;
            i4 = i6;
            i = i5;
            b9Var = b9Var2;
        }
        return h41.LjzdkTaiR(i4, objArr);
    }

    @Override // defpackage.eDfWaj
    public void EdgpIq(q9tsaq q9tsaqVar) {
        ((eDfWaj) this.AAWjF6fH).EdgpIq(q9tsaqVar);
    }

    public boolean HFMOOd6dn(Object obj) {
        Graphics_Owk69U7t owk69U7t = (Graphics_Owk69U7t) this.AAWjF6fH;
        gUgBW1mY gugbw1my = (gUgBW1mY) this.ETXmI;
        gugbw1my.DeqBrqJkz();
        try {
            if (this.ADIKda) {
                owk69U7t.invoke(obj);
                gugbw1my.A05T2PMh();
                return false;
            }
            Object obj2 = this.QVd7WzeM;
            if (obj2 != null) {
                owk69U7t.invoke(obj2);
            }
            this.QVd7WzeM = obj;
            gugbw1my.A05T2PMh();
            return true;
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public int[] UgSSdblux() {
        synchronized (this) {
            try {
                if (!this.ADIKda) {
                    return null;
                }
                long[] jArr = (long[]) this.AAWjF6fH;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    boolean Ads_z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.QVd7WzeM;
                    boolean z2 = zArr[i2];
                    int[] iArr = (int[]) this.ETXmI;
                    if (Ads_z != z2) {
                        iArr[i2] = Ads_z ? 1 : 2;
                    } else {
                        iArr[i2] = 0;
                    }
                    zArr[i2] = Ads_z;
                    i++;
                    i2 = i3;
                }
                this.ADIKda = false;
                return (int[]) ((int[]) this.ETXmI).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.eDfWaj
    public void UhKhm3qDn() {
        ((eDfWaj) this.AAWjF6fH).UhKhm3qDn();
        if (!this.ADIKda) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = (SparseArray) this.ETXmI;
            if (i >= sparseArray.size()) {
                return;
            }
            ((lhSkwg5) sparseArray.valueAt(i)).ADIKda = true;
            i++;
        }
    }

    public void ezDzCv6() {
        gUgBW1mY gugbw1my = (gUgBW1mY) this.ETXmI;
        gugbw1my.DeqBrqJkz();
        try {
            this.ADIKda = true;
            Object obj = this.QVd7WzeM;
            if (obj != null) {
                ((Graphics_Owk69U7t) this.AAWjF6fH).invoke(obj);
            }
            this.QVd7WzeM = null;
            gugbw1my.A05T2PMh();
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    @Override // defpackage.eDfWaj
    public Y9v3dfF5 l844Z(int i, int i2) {
        eDfWaj edfwaj = (eDfWaj) this.AAWjF6fH;
        if (i2 != 3 && i2 != 5) {
            this.ADIKda = true;
        }
        if (i2 != 3) {
            return edfwaj.l844Z(i, i2);
        }
        SparseArray sparseArray = (SparseArray) this.ETXmI;
        lhSkwg5 lhskwg5 = (lhSkwg5) sparseArray.get(i);
        if (lhskwg5 != null) {
            return lhskwg5;
        }
        lhSkwg5 lhskwg52 = new lhSkwg5(edfwaj.l844Z(i, 3), (RqQtPn) this.QVd7WzeM);
        sparseArray.put(i, lhskwg52);
        return lhskwg52;
    }

    public boolean pCMOplmOO(String str, String str2) {
        synchronized (this) {
            try {
                if (!((EGfFHTl) ((AtomicMarkableReference) this.AAWjF6fH).getReference()).whjgU(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.AAWjF6fH;
                atomicMarkableReference.set((EGfFHTl) atomicMarkableReference.getReference(), true);
                Graphics_lLZOWzJQI llzowzjqi = new Graphics_lLZOWzJQI(23, this);
                if (lwH0w.u7AVZt5((AtomicReference) this.QVd7WzeM, null, llzowzjqi)) {
                    ((oTeQW) ((UI_un0) ((Ads_VXsn68o) this.ETXmI).QVd7WzeM).QVd7WzeM).f6rOkeW(llzowzjqi);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float ul9uLJUM() {
        Float f = (Float) BVWVeKmIb.NrZbcH((ArrayList) this.QVd7WzeM);
        return f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6;
    }

    public WorkMgr_UtE8I3HR0 whjgU() {
        Intent intent = (Intent) this.AAWjF6fH;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.ADIKda);
        ((ss1) this.QVd7WzeM).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        String f6rOkeW = EwxrFa.f6rOkeW();
        if (!TextUtils.isEmpty(f6rOkeW)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", f6rOkeW);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            if (((ActivityOptions) this.ETXmI) == null) {
                this.ETXmI = gE2D5ss.f6rOkeW();
            }
            yNLfWH.f6rOkeW((ActivityOptions) this.ETXmI, false);
        }
        ActivityOptions activityOptions = (ActivityOptions) this.ETXmI;
        return new WorkMgr_UtE8I3HR0(intent, 3, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public dFMsijD(Object obj, f0 f0Var) {
        this.ADIKda = false;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = f0Var;
        this.ETXmI = null;
    }

    public dFMsijD(s0 s0Var) {
        this.ADIKda = false;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = s0Var;
    }

    public dFMsijD(eDfWaj edfwaj, RqQtPn rqQtPn) {
        this.AAWjF6fH = edfwaj;
        this.QVd7WzeM = rqQtPn;
        this.ETXmI = new SparseArray();
    }

    public dFMsijD(Context context, Runnable runnable, Boolean bool) {
        Spatializer spatializer;
        int immersiveAudioLevel;
        AudioManager vm8bbaTX = context == null ? null : EffectDef_lr.vm8bbaTX(context);
        if (vm8bbaTX != null && (bool == null || !bool.booleanValue())) {
            spatializer = vm8bbaTX.getSpatializer();
            this.AAWjF6fH = spatializer;
            immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
            this.ADIKda = immersiveAudioLevel != 0;
            Looper myLooper = Looper.myLooper();
            myLooper.getClass();
            Handler handler = new Handler(myLooper);
            this.QVd7WzeM = handler;
            toFKcDWS9 tofkcdws9 = new toFKcDWS9(this, runnable);
            this.ETXmI = tofkcdws9;
            spatializer.addOnSpatializerStateChangedListener(new wQbYB0Rfh(handler, 2), tofkcdws9);
            return;
        }
        this.AAWjF6fH = null;
        this.ADIKda = false;
        this.QVd7WzeM = null;
        this.ETXmI = null;
    }

    public dFMsijD(Ads_VXsn68o vXsn68o, boolean Ads_z) {
        this.ETXmI = vXsn68o;
        this.QVd7WzeM = new AtomicReference(null);
        this.ADIKda = Ads_z;
        this.AAWjF6fH = new AtomicMarkableReference(new EGfFHTl(Ads_z ? 8192 : 1024), false);
    }

    public /* synthetic */ dFMsijD(Object obj, Object obj2, boolean Ads_z, Serializable serializable) {
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ADIKda = Ads_z;
        this.ETXmI = serializable;
    }

    public dFMsijD(PoseTrack_BwRocq bwRocq) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.AAWjF6fH = intent;
        this.QVd7WzeM = new ss1(18);
        this.ADIKda = true;
        if (bwRocq != null) {
            intent.setPackage(((ComponentName) bwRocq.ETXmI).getPackageName());
            n3M2wu n3m2wu = (n3M2wu) bwRocq.QVd7WzeM;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", n3m2wu);
            intent.putExtras(bundle);
        }
    }
}
