package com.alluka.keyflawx.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class CreditsBridge implements Runnable, View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static WeakReference sActiveDialog;
    private final int a;
    private final Object b;
    private final Object c;

    static {
        System.loadLibrary("keyflaw_guard");
    }

    public CreditsBridge(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public static boolean isDialogShowing() {
        Dialog dialog;
        WeakReference weakReference = sActiveDialog;
        return (weakReference == null || (dialog = (Dialog) weakReference.get()) == null || !dialog.isShowing()) ? false : true;
    }

    public static native boolean launch(Activity activity, Object obj, Object obj2);

    public static native boolean resumeGate(Activity activity);

    public static native void setBlur(Activity activity, boolean z);

    public static native void setHide(Context context, boolean z);

    public static native void syncGate(Context context, boolean z, String str, String str2);

    public static native long tickHide(Context context, Object obj);

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.a == 4) {
            try {
                Activity activity = (Activity) this.b;
                if (activity == null || compoundButton == null) {
                    return;
                }
                setHide(activity, z);
                compoundButton.removeCallbacks(this);
                run();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        int i = this.a;
        try {
            if (i == 1) {
                try {
                    Activity activity = (Activity) this.b;
                    String str = (String) this.c;
                    if (activity == null || str == null) {
                        return;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(268435456);
                    activity.startActivity(intent);
                    return;
                } catch (Throwable unused) {
                    Activity activity2 = (Activity) this.b;
                    if (activity2 != null) {
                        Toast.makeText(activity2, "Unable to open link", 0).show();
                        return;
                    }
                    return;
                }
            }
            if (i == 2) {
                Activity activity3 = (Activity) this.c;
                if (activity3 != null) {
                    setBlur(activity3, false);
                }
                sActiveDialog = null;
                Dialog dialog = (Dialog) this.b;
                if (dialog == null || !dialog.isShowing()) {
                    return;
                }
                dialog.dismiss();
                return;
            }
            if (i != 3) {
                if (i != 6 || (view2 = (View) this.b) == null) {
                    return;
                }
                view2.performClick();
                return;
            }
            Activity activity4 = (Activity) this.b;
            if (activity4 != null) {
                Toast.makeText(activity4, "Coming Soon", 0).show();
            }
            Dialog dialog2 = (Dialog) this.c;
            if (dialog2 == null || !dialog2.isShowing()) {
                return;
            }
            dialog2.dismiss();
        } catch (Throwable unused2) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        try {
            if (i == 0) {
                Activity activity = (Activity) this.b;
                Dialog dialog = (Dialog) this.c;
                if (activity == null || dialog == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                setBlur(activity, true);
                sActiveDialog = new WeakReference(dialog);
                dialog.show();
                return;
            }
            if (i == 5) {
                Activity activity2 = (Activity) this.b;
                Dialog dialog2 = (Dialog) this.c;
                if (activity2 == null || dialog2 == null || !dialog2.isShowing()) {
                    return;
                }
                setBlur(activity2, true);
                return;
            }
            if (i == 4) {
                Activity activity3 = (Activity) this.b;
                View view = (View) this.c;
                if (activity3 == null || view == null || activity3.isFinishing() || activity3.isDestroyed() || !view.isAttachedToWindow()) {
                    return;
                }
                long tickHide = tickHide(activity3, view);
                if (tickHide > 0) {
                    view.postDelayed(this, tickHide);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
