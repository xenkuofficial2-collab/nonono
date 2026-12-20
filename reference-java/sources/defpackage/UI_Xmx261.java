package defpackage;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_Xmx261 implements Runnable {
    public static final /* synthetic */ UI_Xmx261 AAWjF6fH = new UI_Xmx261(8);
    public final /* synthetic */ int ADIKda;

    public UI_Xmx261(WorkMgr_ODfsaj oDfsaj, int i) {
        this.ADIKda = 0;
    }

    private final void UgSSdblux() {
    }

    private final /* synthetic */ void ezDzCv6() {
    }

    private final void f6rOkeW() {
    }

    private final /* synthetic */ void l844Z() {
    }

    private final /* synthetic */ void ul9uLJUM() {
    }

    private final /* synthetic */ void whjgU() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0109  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CountDownLatch countDownLatch;
        Point point;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        KeyguardManager keyguardManager;
        MediaCodec_khwFzL khwfzl;
        HashSet hashSet4;
        Iterator it;
        Activity activity;
        Boolean bool;
        View view;
        String str;
        switch (this.ADIKda) {
            case 0:
                return;
            case 1:
                try {
                    int i = BeQCw1DZC.f6rOkeW;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (nJkLoz.ul9uLJUM()) {
                        nJkLoz.f6rOkeW().l844Z();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = BeQCw1DZC.f6rOkeW;
                    Trace.endSection();
                    throw th;
                }
            case 2:
                try {
                    o5.ezDzCv6 = MessageDigest.getInstance("MD5");
                    countDownLatch = o5.UgSSdblux;
                } catch (NoSuchAlgorithmException unused) {
                    countDownLatch = o5.UgSSdblux;
                } catch (Throwable th2) {
                    o5.UgSSdblux.countDown();
                    throw th2;
                }
                countDownLatch.countDown();
                return;
            case 3:
                new ft0(1, "No consentInformation.").f6rOkeW();
                return;
            case 4:
                new ft0(3, "No valid response received yet.").f6rOkeW();
                return;
            case 5:
                new ft0(3, "Privacy options form Net_is not required.").f6rOkeW();
                return;
            case 6:
                new ft0(3, "Privacy options form Net_is being loading. Please try again later.").f6rOkeW();
                return;
            case 7:
                return;
            case 8:
                List list = zo.ETXmI;
                EffectDef_bapWYK.rGxYDgGQl("Pinged SB successfully.");
                return;
            case 9:
                Looper.myLooper().quit();
                return;
            case 10:
            case 11:
            case 12:
                return;
            case 13:
                if (vs0.whjgU != null) {
                    point = new Point(0, 0);
                    vs0.whjgU.getDefaultDisplay().getRealSize(point);
                } else {
                    point = null;
                }
                if (point != null) {
                    vs0.ezDzCv6 = point;
                    return;
                }
                return;
            case 14:
                PoseTrack_ys0 ys0Var = PoseTrack_ys0.UgSSdblux;
                Ads_zlwsdO zlwsdo = ys0Var.ul9uLJUM;
                MediaCodec_khwFzL khwfzl2 = ys0Var.l844Z;
                ys0Var.whjgU.clear();
                for (MLInfer_pr0 pr0Var : Collections.unmodifiableCollection(es0.ezDzCv6.whjgU)) {
                }
                System.nanoTime();
                HashMap hashMap = (HashMap) zlwsdo.K9OlLG;
                HashSet hashSet5 = (HashSet) zlwsdo.yzolvGg;
                HashMap hashMap2 = (HashMap) zlwsdo.AAWjF6fH;
                HashMap hashMap3 = (HashMap) zlwsdo.wZgCypW;
                HashSet hashSet6 = (HashSet) zlwsdo.ETXmI;
                HashSet hashSet7 = (HashSet) zlwsdo.VqSO4Lt;
                HashSet hashSet8 = (HashSet) zlwsdo.LyrUgTu;
                HashMap hashMap4 = (HashMap) zlwsdo.QVd7WzeM;
                es0 es0Var = es0.ezDzCv6;
                if (es0Var != null) {
                    Iterator it2 = Collections.unmodifiableCollection(es0Var.whjgU).iterator();
                    while (it2.hasNext()) {
                        MLInfer_pr0 pr0Var2 = (MLInfer_pr0) it2.next();
                        View view2 = (View) pr0Var2.ezDzCv6.get();
                        String str2 = pr0Var2.HFMOOd6dn;
                        if (!pr0Var2.l844Z || pr0Var2.UgSSdblux) {
                            khwfzl = khwfzl2;
                            hashSet4 = hashSet7;
                            it = it2;
                        } else if (view2 != null) {
                            Context context = view2.getContext();
                            khwfzl = khwfzl2;
                            while (true) {
                                if (!(context instanceof ContextWrapper)) {
                                    activity = null;
                                } else if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            boolean isInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                            if (isInPictureInPictureMode) {
                                hashSet7.add(str2);
                            }
                            boolean Ads_z = isInPictureInPictureMode;
                            if (view2.isAttachedToWindow()) {
                                boolean hasWindowFocus = view2.hasWindowFocus();
                                WeakHashMap weakHashMap = (WeakHashMap) zlwsdo.qLct9R1Ik;
                                if (hasWindowFocus) {
                                    weakHashMap.remove(view2);
                                    bool = Boolean.FALSE;
                                } else if (weakHashMap.containsKey(view2)) {
                                    bool = (Boolean) weakHashMap.get(view2);
                                } else {
                                    hashSet4 = hashSet7;
                                    Boolean bool2 = Boolean.FALSE;
                                    weakHashMap.put(view2, bool2);
                                    bool = bool2;
                                    if (bool.booleanValue() || Ads_z) {
                                        HashSet hashSet9 = new HashSet();
                                        view = view2;
                                        while (view != null) {
                                            String kYyJL6z = UI_s6jImW7A.kYyJL6z(view);
                                            if (kYyJL6z != null) {
                                                str = kYyJL6z;
                                            } else {
                                                hashSet9.add(view);
                                                Object parent = view.getParent();
                                                Iterator it3 = it2;
                                                if (parent instanceof View) {
                                                    view = (View) parent;
                                                    it2 = it3;
                                                } else {
                                                    it2 = it3;
                                                    view = null;
                                                }
                                            }
                                        }
                                        it = it2;
                                        hashSet6.addAll(hashSet9);
                                        str = null;
                                        if (str == null) {
                                            hashSet5.add(str2);
                                            hashMap3.put(view2, str2);
                                            ArrayList arrayList = pr0Var2.whjgU.f6rOkeW;
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                UI_hs0 hs0Var = (UI_hs0) obj;
                                                View view3 = (View) hs0Var.f6rOkeW.get();
                                                if (view3 != null) {
                                                    xs0 xs0Var = (xs0) hashMap2.get(view3);
                                                    if (xs0Var != null) {
                                                        xs0Var.whjgU.add(str2);
                                                    } else {
                                                        hashMap2.put(view3, new xs0(hs0Var, str2));
                                                    }
                                                }
                                            }
                                        } else if (str != "noWindowFocus") {
                                            hashSet8.add(str2);
                                            hashMap4.put(str2, view2);
                                            hashMap.put(str2, str);
                                        }
                                    } else {
                                        str = "noWindowFocus";
                                    }
                                }
                                hashSet4 = hashSet7;
                                if (bool.booleanValue()) {
                                }
                                HashSet hashSet92 = new HashSet();
                                view = view2;
                                while (view != null) {
                                }
                                it = it2;
                                hashSet6.addAll(hashSet92);
                                str = null;
                                if (str == null) {
                                }
                            } else {
                                str = "notAttached";
                                hashSet4 = hashSet7;
                            }
                            it = it2;
                            if (str == null) {
                            }
                        } else {
                            hashSet8.add(str2);
                            hashMap.put(str2, "noAdView");
                        }
                        khwfzl2 = khwfzl;
                        it2 = it;
                        hashSet7 = hashSet4;
                    }
                }
                MediaCodec_khwFzL khwfzl3 = khwfzl2;
                HashSet hashSet10 = hashSet7;
                WorkMgr_kKz4q kkz4q = ys0Var.ezDzCv6;
                long nanoTime = System.nanoTime();
                UI_kt ktVar = (UI_kt) kkz4q.QVd7WzeM;
                if (hashSet8.size() > 0) {
                    Iterator it4 = hashSet8.iterator();
                    while (it4.hasNext()) {
                        String str3 = (String) it4.next();
                        HashSet hashSet11 = hashSet8;
                        JSONObject ezDzCv6 = ktVar.ezDzCv6(null);
                        View view4 = (View) hashMap4.get(str3);
                        long j = nanoTime;
                        UI_pgcbZE pgcbze = (UI_pgcbZE) kkz4q.AAWjF6fH;
                        String str4 = (String) hashMap.get(str3);
                        if (str4 != null) {
                            JSONObject f6rOkeW = pgcbze.f6rOkeW(view4);
                            try {
                                f6rOkeW.put("adSessionId", str3);
                            } catch (JSONException unused2) {
                            }
                            try {
                                f6rOkeW.put("notVisibleReason", str4);
                            } catch (JSONException unused3) {
                            }
                            try {
                                JSONArray optJSONArray = ezDzCv6.optJSONArray("childViews");
                                if (optJSONArray == null) {
                                    optJSONArray = new JSONArray();
                                    ezDzCv6.put("childViews", optJSONArray);
                                }
                                optJSONArray.put(f6rOkeW);
                            } catch (JSONException unused4) {
                            }
                        }
                        vs0.ezDzCv6(ezDzCv6);
                        HashSet hashSet12 = new HashSet();
                        hashSet12.add(str3);
                        khwfzl3.getClass();
                        HashSet hashSet13 = hashSet6;
                        WorkMgr_kKz4q kkz4q2 = kkz4q;
                        UI_kt ktVar2 = ktVar;
                        MediaCodec_khwFzL khwfzl4 = khwfzl3;
                        HashMap hashMap5 = hashMap4;
                        bt0 bt0Var = new bt0(khwfzl4, hashSet12, ezDzCv6, j, 0);
                        Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) khwfzl4.QVd7WzeM;
                        bt0Var.f6rOkeW = m1A8Hm7;
                        ArrayDeque arrayDeque = (ArrayDeque) m1A8Hm7.QVd7WzeM;
                        arrayDeque.add(bt0Var);
                        if (((zs0) m1A8Hm7.ETXmI) == null) {
                            zs0 zs0Var = (zs0) arrayDeque.poll();
                            m1A8Hm7.ETXmI = zs0Var;
                            if (zs0Var != null) {
                                zs0Var.executeOnExecutor((ThreadPoolExecutor) m1A8Hm7.AAWjF6fH, new Object[0]);
                            }
                        }
                        hashSet8 = hashSet11;
                        hashSet6 = hashSet13;
                        nanoTime = j;
                        hashMap4 = hashMap5;
                        khwfzl3 = khwfzl4;
                        ktVar = ktVar2;
                        kkz4q = kkz4q2;
                    }
                }
                UI_kt ktVar3 = ktVar;
                MediaCodec_khwFzL khwfzl5 = khwfzl3;
                HashMap hashMap6 = hashMap4;
                long j2 = nanoTime;
                HashSet hashSet14 = hashSet6;
                HashSet hashSet15 = hashSet8;
                if (hashSet5.size() > 0) {
                    JSONObject ezDzCv62 = ktVar3.ezDzCv6(null);
                    ArrayList arrayList2 = new ArrayList();
                    es0 es0Var2 = es0.ezDzCv6;
                    if (es0Var2 != null) {
                        Collection unmodifiableCollection = Collections.unmodifiableCollection(es0Var2.whjgU);
                        int size2 = unmodifiableCollection.size();
                        hashSet = hashSet15;
                        IdentityHashMap identityHashMap = new IdentityHashMap(size2 + size2 + 3);
                        Iterator it5 = unmodifiableCollection.iterator();
                        while (it5.hasNext()) {
                            View view5 = (View) ((MLInfer_pr0) it5.next()).ezDzCv6.get();
                            if (view5 != null && view5.isAttachedToWindow() && view5.isShown()) {
                                View view6 = view5;
                                while (true) {
                                    if (view6 == null) {
                                        Iterator it6 = it5;
                                        HashSet hashSet16 = hashSet14;
                                        View rootView = view5.getRootView();
                                        if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                            identityHashMap.put(rootView, rootView);
                                            float z2 = rootView.getZ();
                                            int size3 = arrayList2.size();
                                            while (size3 > 0) {
                                                float f = z2;
                                                int i4 = size3 - 1;
                                                if (((View) arrayList2.get(i4)).getZ() > f) {
                                                    size3 = i4;
                                                    z2 = f;
                                                } else {
                                                    arrayList2.add(size3, rootView);
                                                }
                                            }
                                            arrayList2.add(size3, rootView);
                                        }
                                        it5 = it6;
                                        hashSet14 = hashSet16;
                                    } else {
                                        if (view6.getAlpha() == TimelineKeyframeEngine.ezDzCv6) {
                                            break;
                                        }
                                        Iterator it7 = it5;
                                        Object parent2 = view6.getParent();
                                        HashSet hashSet17 = hashSet14;
                                        if (parent2 instanceof View) {
                                            hashSet14 = hashSet17;
                                            view6 = (View) parent2;
                                            it5 = it7;
                                        } else {
                                            it5 = it7;
                                            hashSet14 = hashSet17;
                                            view6 = null;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        hashSet = hashSet15;
                    }
                    hashSet2 = hashSet14;
                    int size4 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        ys0Var.f6rOkeW((View) arrayList2.get(i5), (UI_pgcbZE) ktVar3.AAWjF6fH, ezDzCv62, false);
                        i5++;
                        ktVar3 = ktVar3;
                    }
                    vs0.ezDzCv6(ezDzCv62);
                    khwfzl5.getClass();
                    hashSet3 = hashSet5;
                    bt0 bt0Var2 = new bt0(khwfzl5, hashSet3, ezDzCv62, j2, 1);
                    Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) khwfzl5.QVd7WzeM;
                    bt0Var2.f6rOkeW = m1A8Hm72;
                    ArrayDeque arrayDeque2 = (ArrayDeque) m1A8Hm72.QVd7WzeM;
                    arrayDeque2.add(bt0Var2);
                    if (((zs0) m1A8Hm72.ETXmI) == null) {
                        zs0 zs0Var2 = (zs0) arrayDeque2.poll();
                        m1A8Hm72.ETXmI = zs0Var2;
                        if (zs0Var2 != null) {
                            zs0Var2.executeOnExecutor((ThreadPoolExecutor) m1A8Hm72.AAWjF6fH, new Object[0]);
                        }
                    }
                } else {
                    hashSet = hashSet15;
                    hashSet2 = hashSet14;
                    hashSet3 = hashSet5;
                    khwfzl5.getClass();
                    at0 at0Var = new at0(khwfzl5);
                    Net_M1A8Hm7 m1A8Hm73 = (Net_M1A8Hm7) khwfzl5.QVd7WzeM;
                    at0Var.f6rOkeW = m1A8Hm73;
                    ArrayDeque arrayDeque3 = (ArrayDeque) m1A8Hm73.QVd7WzeM;
                    arrayDeque3.add(at0Var);
                    if (((zs0) m1A8Hm73.ETXmI) == null) {
                        zs0 zs0Var3 = (zs0) arrayDeque3.poll();
                        m1A8Hm73.ETXmI = zs0Var3;
                        if (zs0Var3 != null) {
                            zs0Var3.executeOnExecutor((ThreadPoolExecutor) m1A8Hm73.AAWjF6fH, new Object[0]);
                        }
                    }
                }
                hashMap3.clear();
                hashMap2.clear();
                hashMap6.clear();
                hashSet2.clear();
                hashSet3.clear();
                hashSet.clear();
                hashMap.clear();
                zlwsdo.ADIKda = false;
                hashSet10.clear();
                System.nanoTime();
                ArrayList arrayList3 = ys0Var.f6rOkeW;
                if (arrayList3.size() > 0) {
                    Iterator it8 = arrayList3.iterator();
                    if (it8.hasNext()) {
                        it8.next().getClass();
                        Analytics_hLre3N.K9OlLG();
                        return;
                    }
                }
                ms0 ms0Var = ms0.ul9uLJUM;
                Context context2 = (Context) ms0Var.f6rOkeW.get();
                if (context2 == null || (keyguardManager = (KeyguardManager) context2.getSystemService("keyguard")) == null) {
                    return;
                }
                boolean isDeviceLocked = keyguardManager.isDeviceLocked();
                ms0Var.f6rOkeW(ms0Var.whjgU, isDeviceLocked);
                ms0Var.ezDzCv6 = isDeviceLocked;
                return;
            case 15:
                Handler handler = PoseTrack_ys0.pCMOplmOO;
                if (handler != null) {
                    handler.post(PoseTrack_ys0.ADIKda);
                    PoseTrack_ys0.pCMOplmOO.postDelayed(PoseTrack_ys0.AAWjF6fH, 200L);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ UI_Xmx261(int i) {
        this.ADIKda = i;
    }
}
