package defpackage;

import android.graphics.Rect;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class i70 implements x8 {
    public final /* synthetic */ UI_zs AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ i70(UI_zs zsVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = zsVar;
    }

    @Override // defpackage.x8
    public final /* synthetic */ void xBmcM(w8 w8Var) {
        int i = this.ADIKda;
        UI_zs zsVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("isVisible", true != w8Var.AAWjF6fH ? "0" : "1");
                zsVar.ezDzCv6("onAdVisibilityChanged", hashMap);
                break;
            case 1:
                Rect rect = w8Var.ul9uLJUM;
                zsVar.WfEYtijf().rj2oTU(rect.left, rect.top);
                break;
            default:
                Rect rect2 = w8Var.ul9uLJUM;
                zsVar.WfEYtijf().rj2oTU(rect2.left, rect2.top);
                break;
        }
    }
}
