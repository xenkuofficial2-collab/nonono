package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class UI_y8 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final long LjzdkTaiR = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.vzmVbI)).longValue();
    public final Application AAWjF6fH;
    public final Context ADIKda;
    public final KeyguardManager ETXmI;
    public final o6 K9OlLG;
    public WeakReference LyrUgTu;
    public final DisplayMetrics O6GpiiET;
    public final PowerManager QVd7WzeM;
    public final Rpx5juwcg VqSO4Lt;
    public boolean qLct9R1Ik;
    public final HashSet rGxYDgGQl;
    public int rj2oTU;
    public final Rect v1apS;
    public final WeakReference wZgCypW;
    public YBWyI1m yzolvGg;

    public UI_y8(Context context, View view) {
        Rpx5juwcg rpx5juwcg = new Rpx5juwcg();
        rpx5juwcg.AAWjF6fH = Long.MIN_VALUE;
        rpx5juwcg.QVd7WzeM = new Object();
        rpx5juwcg.ADIKda = LjzdkTaiR;
        this.VqSO4Lt = rpx5juwcg;
        this.qLct9R1Ik = false;
        this.rj2oTU = -1;
        this.rGxYDgGQl = new HashSet();
        Context applicationContext = context.getApplicationContext();
        this.ADIKda = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.QVd7WzeM = (PowerManager) applicationContext.getSystemService("power");
        this.ETXmI = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.AAWjF6fH = (Application) applicationContext;
            this.K9OlLG = new o6((Application) applicationContext, this);
        }
        this.O6GpiiET = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.v1apS = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.wZgCypW;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            UgSSdblux(view2);
        }
        this.wZgCypW = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                l844Z(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final void UgSSdblux(View view) {
        try {
            WeakReference weakReference = this.LyrUgTu;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.LyrUgTu = null;
            }
        } catch (Exception unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
            int i2 = s90.whjgU;
            s90.l844Z();
        }
        YBWyI1m yBWyI1m = this.yzolvGg;
        if (yBWyI1m != null) {
            try {
                h32.YjE2wtb2.nccOKIk2y.ul9uLJUM(this.ADIKda, yBWyI1m);
            } catch (IllegalStateException unused3) {
                int i3 = s90.whjgU;
                s90.l844Z();
            } catch (Exception e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ActiveViewUnit.stopScreenStatusMonitoring", e);
            }
            this.yzolvGg = null;
        }
        Application application = this.AAWjF6fH;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.K9OlLG);
            } catch (Exception unused4) {
                int i4 = s90.whjgU;
                s90.l844Z();
            }
        }
    }

    public final void ezDzCv6(Activity activity, int i) {
        Window window;
        WeakReference weakReference = this.wZgCypW;
        if (weakReference == null || (window = activity.getWindow()) == null) {
            return;
        }
        View peekDecorView = window.peekDecorView();
        View view = (View) weakReference.get();
        if (view == null || peekDecorView == null || view.getRootView() != peekDecorView.getRootView()) {
            return;
        }
        this.rj2oTU = i;
    }

    public final Rect f6rOkeW(Rect rect) {
        float f = rect.left;
        float f2 = this.O6GpiiET.density;
        return new Rect((int) (f / f2), (int) (rect.top / f2), (int) (rect.right / f2), (int) (rect.bottom / f2));
    }

    public final void l844Z(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.LyrUgTu = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.yzolvGg == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            YBWyI1m yBWyI1m = new YBWyI1m(3, this);
            this.yzolvGg = yBWyI1m;
            Context context = this.ADIKda;
            ss89Nh ss89nh = h32.YjE2wtb2.nccOKIk2y;
            synchronized (ss89nh) {
                if (ss89nh.ETXmI) {
                    ((WeakHashMap) ss89nh.yzolvGg).put(yBWyI1m, intentFilter);
                } else {
                    PoseTrack_tc.f6rOkeW(context);
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WYmajH)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                        context.registerReceiver(yBWyI1m, intentFilter);
                    } else {
                        context.registerReceiver(yBWyI1m, intentFilter, 4);
                    }
                }
            }
        }
        Application application = this.AAWjF6fH;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.K9OlLG);
            } catch (Exception unused) {
                int i = s90.whjgU;
                s90.l844Z();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ezDzCv6(activity, 0);
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ezDzCv6(activity, 4);
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ezDzCv6(activity, 0);
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ezDzCv6(activity, 0);
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ul9uLJUM(3);
        whjgU();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ul9uLJUM(2);
        whjgU();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ul9uLJUM(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.rj2oTU = -1;
        l844Z(view);
        ul9uLJUM(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.rj2oTU = -1;
        ul9uLJUM(3);
        whjgU();
        UgSSdblux(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x016a, code lost:
    
        if (r22 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0140, code lost:
    
        if (r22 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0142, code lost:
    
        r5 = r16;
        UI_r6 = r17;
        r14 = UI_r6;
        r15 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025a A[LOOP:1: B:93:0x0254->B:95:0x025a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(int i) {
        WeakReference weakReference;
        int i2;
        boolean Ads_z;
        View view;
        boolean z2;
        boolean z3;
        HashSet hashSet;
        List list;
        int i3;
        qc qcVar;
        g5 g5Var;
        int i4;
        int i5;
        PowerManager powerManager;
        boolean Ads_z4;
        boolean z5;
        Iterator it;
        KeyguardManager keyguardManager = this.ETXmI;
        PowerManager powerManager2 = this.QVd7WzeM;
        HashSet hashSet2 = this.rGxYDgGQl;
        if (hashSet2.isEmpty() || (weakReference = this.wZgCypW) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            z2 = view2.getGlobalVisibleRect(rect2);
            z3 = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
            } catch (Exception unused) {
                int i6 = s90.whjgU;
                s90.l844Z();
            }
            i2 = 0;
            Ads_z = true;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hWrXkf)).booleanValue()) {
                rect.left = iArr2[0];
                rect.top = iArr2[1];
            } else {
                rect.left = iArr[0];
                rect.top = iArr[1];
            }
            rect.right = view2.getWidth() + rect.left;
            rect.bottom = view2.getHeight() + rect.top;
            view = view2;
        } else {
            i2 = 0;
            Ads_z = true;
            view = null;
            z2 = false;
            z3 = false;
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rryIyb)).booleanValue() || view == null) {
            hashSet = hashSet2;
            list = Collections.EMPTY_LIST;
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    View view3 = (View) parent;
                    hashSet = hashSet2;
                    try {
                        Rect rect5 = new Rect();
                        if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                            arrayList.add(f6rOkeW(rect5));
                        }
                        parent = parent.getParent();
                        hashSet2 = hashSet;
                    } catch (Exception e) {
                        e = e;
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PositionWatcher.getParentScrollViewRects", e);
                        list = Collections.EMPTY_LIST;
                        List list2 = list;
                        if (view == null) {
                        }
                        i3 = this.rj2oTU;
                        if (i3 != -1) {
                        }
                        h32 h32Var = h32.YjE2wtb2;
                        UI_d22 d22Var = h32Var.ezDzCv6;
                        long vnhhF08tq = UI_d22.vnhhF08tq(view);
                        qcVar = PoseTrack_tc.siPoiO5Oc;
                        g5Var = g5.l844Z;
                        int i7 = r5;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        }
                        int Ads_i8 = i5;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.k3arClo)).booleanValue()) {
                        }
                        if (i != 1) {
                        }
                        if (i4 == 0) {
                        }
                        z5 = true;
                        h32Var.QVd7WzeM.getClass();
                        SystemClock.elapsedRealtime();
                        powerManager.isScreenOn();
                        if (view == null) {
                        }
                        if (view == null) {
                        }
                        Rect f6rOkeW = f6rOkeW(this.v1apS);
                        Rect f6rOkeW2 = f6rOkeW(rect);
                        Rect f6rOkeW3 = f6rOkeW(rect2);
                        Rect f6rOkeW4 = f6rOkeW(rect3);
                        Rect f6rOkeW5 = f6rOkeW(rect4);
                        float f = this.O6GpiiET.density;
                        boolean z6 = i4;
                        w8 w8Var = new w8(EffectDef_r20, r21, f6rOkeW, f6rOkeW2, f6rOkeW3, Ads_z4, f6rOkeW4, z3, f6rOkeW5, z6, list2);
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                        }
                        this.qLct9R1Ik = z6;
                    }
                }
                hashSet = hashSet2;
                list = arrayList;
            } catch (Exception e2) {
                e = e2;
                hashSet = hashSet2;
            }
        }
        List list22 = list;
        int windowVisibility = view == null ? view.getWindowVisibility() : 8;
        i3 = this.rj2oTU;
        if (i3 != -1) {
            windowVisibility = i3;
        }
        h32 h32Var2 = h32.YjE2wtb2;
        UI_d22 d22Var2 = h32Var2.ezDzCv6;
        long vnhhF08tq2 = UI_d22.vnhhF08tq(view);
        qcVar = PoseTrack_tc.siPoiO5Oc;
        g5Var = g5.l844Z;
        int i72 = windowVisibility;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            if (view2 != null && UI_d22.qLct9R1Ik(view, powerManager2, keyguardManager)) {
                if (z2) {
                    if (z3) {
                    }
                    i4 = i2;
                    z3 = i4;
                    z2 = Ads_z;
                    i5 = i72;
                }
                i4 = i2;
                z2 = i4;
                i5 = i72;
            }
            i4 = i2;
            i5 = i72;
        } else {
            if (view2 != null && UI_d22.qLct9R1Ik(view, powerManager2, keyguardManager)) {
                if (z2) {
                    if (z3) {
                        if (vnhhF08tq2 >= ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mYDcoeFTo)).intValue()) {
                        }
                        i4 = i2;
                        z2 = Ads_z;
                        z3 = z2;
                        i5 = i72;
                    }
                    i4 = i2;
                    z3 = i4;
                    z2 = Ads_z;
                    i5 = i72;
                }
                i4 = i2;
                z2 = i4;
                i5 = i72;
            }
            i4 = i2;
            i5 = i72;
        }
        int i82 = i5;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.k3arClo)).booleanValue()) {
            powerManager = powerManager2;
        } else {
            boolean z7 = Ads_z;
            int UI_i9 = z7 != UI_d22.qLct9R1Ik(view, powerManager2, keyguardManager) ? i2 : 64;
            int i10 = z7 != z2 ? i2 : 8;
            powerManager = powerManager2;
            UI_d22.AAWjF6fH(view, (vnhhF08tq2 >= ((long) ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mYDcoeFTo)).intValue()) ? 32 : i2) | UI_i9 | i10 | (z7 != z3 ? i2 : 16) | (i82 == 0 ? Token.CATCH : i2) | i4);
        }
        if (i != 1) {
            Rpx5juwcg rpx5juwcg = this.VqSO4Lt;
            synchronized (rpx5juwcg.QVd7WzeM) {
                h32Var2.QVd7WzeM.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Ads_z4 = z2;
                if (rpx5juwcg.AAWjF6fH + rpx5juwcg.ADIKda <= elapsedRealtime) {
                    rpx5juwcg.AAWjF6fH = elapsedRealtime;
                } else if (i4 == this.qLct9R1Ik) {
                    return;
                }
            }
        } else {
            Ads_z4 = z2;
        }
        if (i4 == 0 || this.qLct9R1Ik) {
            z5 = true;
        } else {
            z5 = true;
            if (i == 1) {
                return;
            }
        }
        h32Var2.QVd7WzeM.getClass();
        SystemClock.elapsedRealtime();
        powerManager.isScreenOn();
        boolean z8 = (view == null && view.isAttachedToWindow()) ? z5 : i2;
        int windowVisibility2 = view == null ? view.getWindowVisibility() : 8;
        Rect f6rOkeW6 = f6rOkeW(this.v1apS);
        Rect f6rOkeW22 = f6rOkeW(rect);
        Rect f6rOkeW32 = f6rOkeW(rect2);
        Rect f6rOkeW42 = f6rOkeW(rect3);
        Rect f6rOkeW52 = f6rOkeW(rect4);
        float f2 = this.O6GpiiET.density;
        boolean z62 = i4;
        w8 w8Var2 = new w8(z8, windowVisibility2, f6rOkeW6, f6rOkeW22, f6rOkeW32, Ads_z4, f6rOkeW42, z3, f6rOkeW52, z62, list22);
        it = hashSet.iterator();
        while (it.hasNext()) {
            ((x8) it.next()).xBmcM(w8Var2);
        }
        this.qLct9R1Ik = z62;
    }

    public final void whjgU() {
        UI_d22.ETXmI.post(new UI_Q0IZm(26, this));
    }
}
