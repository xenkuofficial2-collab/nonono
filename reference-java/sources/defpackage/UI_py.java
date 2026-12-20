package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_py extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public View AAWjF6fH;
    public final Context ADIKda;

    public UI_py(Context context) {
        super(context);
        this.ADIKda = context;
    }

    public static UI_py f6rOkeW(Context context, View view, zm0 zm0Var) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        DisplayMetrics displayMetrics;
        UI_py pyVar = new UI_py(context);
        List list = zm0Var.O6GpiiET;
        boolean isEmpty = list.isEmpty();
        Context context2 = pyVar.ADIKda;
        if (!isEmpty && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f = ((an0) list.get(0)).f6rOkeW;
            float f2 = displayMetrics.density;
            pyVar.setLayoutParams(new FrameLayout.LayoutParams((int) (f * f2), (int) (r5.whjgU * f2)));
        }
        pyVar.AAWjF6fH = view;
        pyVar.addView(view);
        UI_ap apVar = h32.YjE2wtb2.wG8XtF;
        UI_tq tqVar = new UI_tq(pyVar, pyVar);
        View view2 = (View) ((WeakReference) tqVar.ADIKda).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            tqVar.zPZt4ZDH(viewTreeObserver);
        }
        UI_sq sqVar = new UI_sq(pyVar, pyVar);
        View view3 = (View) ((WeakReference) sqVar.ADIKda).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            sqVar.zPZt4ZDH(viewTreeObserver3);
        }
        JSONObject jSONObject = zm0Var.WfEYtijf;
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        if (optJSONObject != null) {
            pyVar.whjgU(optJSONObject, relativeLayout, 10);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("footer");
        if (optJSONObject2 != null) {
            pyVar.whjgU(optJSONObject2, relativeLayout, 12);
        }
        pyVar.addView(relativeLayout);
        return pyVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        getLocationInWindow(new int[2]);
        this.AAWjF6fH.setY(-r0[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        getLocationInWindow(new int[2]);
        this.AAWjF6fH.setY(-r0[1]);
    }

    public final void whjgU(JSONObject jSONObject, RelativeLayout relativeLayout, int i) {
        Context context = this.ADIKda;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double optDouble = jSONObject.optDouble("padding", 0.0d);
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        pj0 pj0Var = k3Var.f6rOkeW;
        int whjgU = pj0.whjgU(context, (int) optDouble);
        textView.setPadding(0, whjgU, 0, whjgU);
        double optDouble2 = jSONObject.optDouble("height", 15.0d);
        pj0 pj0Var2 = k3Var.f6rOkeW;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, pj0.whjgU(context, (int) optDouble2));
        layoutParams.addRule(i);
        relativeLayout.addView(textView, layoutParams);
    }
}
