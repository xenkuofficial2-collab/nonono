package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class UI_y6 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final Handler O6GpiiET = new Handler(Looper.getMainLooper());
    public final Application AAWjF6fH;
    public final Context ADIKda;
    public final KeyguardManager ETXmI;
    public WeakReference K9OlLG;
    public final q6 LyrUgTu;
    public final PowerManager QVd7WzeM;
    public final o6 VqSO4Lt;
    public WeakReference wZgCypW;
    public YBWyI1m yzolvGg;
    public byte qLct9R1Ik = -1;
    public int rj2oTU = -1;
    public long rGxYDgGQl = -3;

    public UI_y6(Context context, q6 q6Var) {
        Context applicationContext = context.getApplicationContext();
        this.ADIKda = applicationContext;
        this.LyrUgTu = q6Var;
        this.QVd7WzeM = (PowerManager) applicationContext.getSystemService("power");
        this.ETXmI = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.AAWjF6fH = (Application) applicationContext;
            this.VqSO4Lt = new o6((Application) applicationContext, this);
        }
        f6rOkeW(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0082, code lost:
    
        if ((r1.flags & 524288) != 0) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6() {
        Activity activity;
        WeakReference weakReference = this.K9OlLG;
        if (weakReference == null) {
            return;
        }
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null) {
            this.rGxYDgGQl = -3L;
            this.qLct9R1Ik = (byte) -1;
            return;
        }
        int i = view.getVisibility() != 0 ? 1 : 0;
        if (!view.isShown()) {
            i |= 2;
        }
        PowerManager powerManager = this.QVd7WzeM;
        if (powerManager != null && !powerManager.isScreenOn()) {
            i |= 4;
        }
        if (!this.LyrUgTu.f6rOkeW) {
            KeyguardManager keyguardManager = this.ETXmI;
            if (keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode()) {
                View rootView = view.getRootView();
                if (rootView == null) {
                    rootView = view;
                }
                Context context = rootView.getContext();
                for (int i2 = 0; (context instanceof ContextWrapper) && i2 < 10; i2++) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
                activity = null;
                if (activity != null) {
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
                    if (attributes != null) {
                    }
                }
            }
            i |= 8;
        }
        if (!view.getGlobalVisibleRect(new Rect())) {
            i |= 16;
        }
        if (!view.getLocalVisibleRect(new Rect())) {
            i |= 32;
        }
        int windowVisibility = view.getWindowVisibility();
        int i3 = this.rj2oTU;
        if (i3 != -1) {
            windowVisibility = i3;
        }
        if (windowVisibility != 0) {
            i |= 64;
        }
        if (this.qLct9R1Ik != i) {
            this.qLct9R1Ik = (byte) i;
            this.rGxYDgGQl = i == 0 ? SystemClock.elapsedRealtime() : (-3) - i;
        }
    }

    public final void f6rOkeW(View view) {
        long j;
        WeakReference weakReference = this.K9OlLG;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            l844Z(view2);
        }
        this.K9OlLG = new WeakReference(view);
        if (view != null) {
            if (view.getWindowToken() != null || view.getWindowVisibility() != 8) {
                ul9uLJUM(view);
            }
            view.addOnAttachStateChangeListener(this);
            j = -2;
        } else {
            j = -3;
        }
        this.rGxYDgGQl = j;
    }

    public final void l844Z(View view) {
        try {
            WeakReference weakReference = this.wZgCypW;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.wZgCypW = null;
            }
        } catch (Exception unused) {
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
        }
        YBWyI1m yBWyI1m = this.yzolvGg;
        if (yBWyI1m != null) {
            try {
                this.ADIKda.unregisterReceiver(yBWyI1m);
            } catch (Exception unused3) {
            }
            this.yzolvGg = null;
        }
        Application application = this.AAWjF6fH;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.VqSO4Lt);
            } catch (Exception unused4) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        whjgU(activity, 0);
        ezDzCv6();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ezDzCv6();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        whjgU(activity, 4);
        ezDzCv6();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        whjgU(activity, 0);
        ezDzCv6();
        O6GpiiET.post(new UI_Q0IZm(24, this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ezDzCv6();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        whjgU(activity, 0);
        ezDzCv6();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ezDzCv6();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ezDzCv6();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ezDzCv6();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.rj2oTU = -1;
        ul9uLJUM(view);
        ezDzCv6();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.rj2oTU = -1;
        ezDzCv6();
        O6GpiiET.post(new UI_Q0IZm(24, this));
        l844Z(view);
    }

    public final void ul9uLJUM(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.wZgCypW = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.yzolvGg == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            YBWyI1m yBWyI1m = new YBWyI1m(2, this);
            this.yzolvGg = yBWyI1m;
            this.ADIKda.registerReceiver(yBWyI1m, intentFilter);
        }
        Application application = this.AAWjF6fH;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.VqSO4Lt);
            } catch (Exception unused) {
            }
        }
    }

    public final void whjgU(Activity activity, int i) {
        Window window;
        if (this.K9OlLG == null || (window = activity.getWindow()) == null) {
            return;
        }
        View peekDecorView = window.peekDecorView();
        WeakReference weakReference = this.K9OlLG;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || peekDecorView == null || view.getRootView() != peekDecorView.getRootView()) {
            return;
        }
        this.rj2oTU = i;
    }
}
