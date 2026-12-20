package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.util.Map;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_l60 implements yg {
    public final /* synthetic */ View ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final /* synthetic */ WindowManager ul9uLJUM;
    public final /* synthetic */ UI_n60 whjgU;

    public /* synthetic */ UI_l60(UI_n60 n60Var, View view, WindowManager windowManager) {
        this.whjgU = n60Var;
        this.ezDzCv6 = view;
        this.ul9uLJUM = windowManager;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [m60] */
    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        int i = this.f6rOkeW;
        UI_n60 n60Var = this.whjgU;
        switch (i) {
            case 0:
                UI_zs zsVar = (UI_zs) obj;
                int i2 = s90.whjgU;
                s90.ezDzCv6("Hide native ad policy validator overlay.");
                zsVar.EdgpIq().setVisibility(8);
                if (zsVar.EdgpIq().getWindowToken() != null) {
                    this.ul9uLJUM.removeView(zsVar.EdgpIq());
                }
                zsVar.destroy();
                ViewTreeObserver viewTreeObserver = this.ezDzCv6.getViewTreeObserver();
                if (n60Var.ezDzCv6 != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(n60Var.ezDzCv6);
                    break;
                }
                break;
            default:
                final UI_zs zsVar2 = (UI_zs) obj;
                zsVar2.WfEYtijf().wZgCypW = new WorkMgr_kKz4q(n60Var, 21, map);
                if (map != null) {
                    final View view = this.ezDzCv6;
                    Context context = view.getContext();
                    String str = (String) map.get("validator_width");
                    qc qcVar = PoseTrack_tc.xRu4xy;
                    Ads_sc scVar = g5.l844Z.ezDzCv6;
                    int whjgU = UI_n60.whjgU(((Integer) scVar.f6rOkeW(qcVar)).intValue(), context, str);
                    int whjgU2 = UI_n60.whjgU(((Integer) scVar.f6rOkeW(PoseTrack_tc.EEWyZ1C)).intValue(), context, (String) map.get("validator_height"));
                    int whjgU3 = UI_n60.whjgU(0, context, (String) map.get("validator_x"));
                    int whjgU4 = UI_n60.whjgU(0, context, (String) map.get("validator_y"));
                    zsVar2.OOSfM96gc(new C9ZOf8Kr8(1, whjgU, whjgU2));
                    try {
                        zsVar2.f6rOkeW().getSettings().setUseWideViewPort(((Boolean) scVar.f6rOkeW(PoseTrack_tc.zicgL77)).booleanValue());
                        zsVar2.f6rOkeW().getSettings().setLoadWithOverviewMode(((Boolean) scVar.f6rOkeW(PoseTrack_tc.Quy33)).booleanValue());
                    } catch (NullPointerException unused) {
                    }
                    final WindowManager.LayoutParams IexGxNR = EffectDef_sZJ9jWcP.IexGxNR();
                    IexGxNR.x = whjgU3;
                    IexGxNR.y = whjgU4;
                    View EdgpIq = zsVar2.EdgpIq();
                    final WindowManager windowManager = this.ul9uLJUM;
                    windowManager.updateViewLayout(EdgpIq, IexGxNR);
                    final String str2 = (String) map.get("orientation");
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        final int i3 = (("1".equals(str2) || "2".equals(str2)) ? rect.bottom : rect.top) - whjgU4;
                        n60Var.ezDzCv6 = new ViewTreeObserver.OnScrollChangedListener() { // from class: m60
                            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                            public final /* synthetic */ void onScrollChanged() {
                                Rect rect2 = new Rect();
                                if (view.getGlobalVisibleRect(rect2)) {
                                    UI_zs zsVar3 = zsVar2;
                                    if (zsVar3.EdgpIq().getWindowToken() == null) {
                                        return;
                                    }
                                    String str3 = str2;
                                    boolean equals = "1".equals(str3);
                                    int i4 = i3;
                                    WindowManager.LayoutParams layoutParams = IexGxNR;
                                    if (equals || "2".equals(str3)) {
                                        layoutParams.y = rect2.bottom - i4;
                                    } else {
                                        layoutParams.y = rect2.top - i4;
                                    }
                                    windowManager.updateViewLayout(zsVar3.EdgpIq(), layoutParams);
                                }
                            }
                        };
                        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                        if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                            viewTreeObserver2.addOnScrollChangedListener(n60Var.ezDzCv6);
                        }
                    }
                    String str3 = (String) map.get("overlay_url");
                    if (!TextUtils.isEmpty(str3)) {
                        zsVar2.loadUrl(str3);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ UI_l60(UI_n60 n60Var, WindowManager windowManager, View view) {
        this.whjgU = n60Var;
        this.ul9uLJUM = windowManager;
        this.ezDzCv6 = view;
    }
}
