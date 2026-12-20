package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes2.dex */
public final class UI_k60 {
    public final qx ezDzCv6;
    public final r80 f6rOkeW;
    public final UI_d50 ul9uLJUM;
    public final b80 whjgU;

    public UI_k60(r80 r80Var, b80 b80Var, qx qxVar, UI_d50 d50Var) {
        this.f6rOkeW = r80Var;
        this.whjgU = b80Var;
        this.ezDzCv6 = qxVar;
        this.ul9uLJUM = d50Var;
    }

    public final View f6rOkeW() {
        UI_zs f6rOkeW = this.f6rOkeW.f6rOkeW(c12.f6rOkeW(), null, null);
        f6rOkeW.EdgpIq().setVisibility(8);
        final int i = 4;
        f6rOkeW.f14kZkD("/sendMessageToSdk", new yg(this) { // from class: j60
            public final /* synthetic */ UI_k60 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.yg
            public final void f6rOkeW(Object obj, Map map) {
                int i2 = i;
                UI_k60 k60Var = this.whjgU;
                switch (i2) {
                    case 0:
                        k60Var.ul9uLJUM.YjE2wtb2();
                        break;
                    case 1:
                        UI_zs zsVar = (UI_zs) obj;
                        zsVar.WfEYtijf().wZgCypW = new v01(k60Var, 22, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            zsVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            break;
                        } else {
                            zsVar.loadData(str, "text/html", "UTF-8");
                            break;
                        }
                    case 2:
                        int i3 = s90.whjgU;
                        s90.UgSSdblux("Showing native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(0);
                        k60Var.ezDzCv6.LyrUgTu = true;
                        break;
                    case 3:
                        int i4 = s90.whjgU;
                        s90.UgSSdblux("Hiding native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(8);
                        k60Var.ezDzCv6.LyrUgTu = false;
                        break;
                    default:
                        k60Var.whjgU.ul9uLJUM(map);
                        break;
                }
            }
        });
        final int i2 = 0;
        f6rOkeW.f14kZkD("/adMuted", new yg(this) { // from class: j60
            public final /* synthetic */ UI_k60 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.yg
            public final void f6rOkeW(Object obj, Map map) {
                int i22 = i2;
                UI_k60 k60Var = this.whjgU;
                switch (i22) {
                    case 0:
                        k60Var.ul9uLJUM.YjE2wtb2();
                        break;
                    case 1:
                        UI_zs zsVar = (UI_zs) obj;
                        zsVar.WfEYtijf().wZgCypW = new v01(k60Var, 22, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            zsVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            break;
                        } else {
                            zsVar.loadData(str, "text/html", "UTF-8");
                            break;
                        }
                    case 2:
                        int i3 = s90.whjgU;
                        s90.UgSSdblux("Showing native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(0);
                        k60Var.ezDzCv6.LyrUgTu = true;
                        break;
                    case 3:
                        int i4 = s90.whjgU;
                        s90.UgSSdblux("Hiding native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(8);
                        k60Var.ezDzCv6.LyrUgTu = false;
                        break;
                    default:
                        k60Var.whjgU.ul9uLJUM(map);
                        break;
                }
            }
        });
        WeakReference weakReference = new WeakReference(f6rOkeW);
        final int i3 = 1;
        yg ygVar = new yg(this) { // from class: j60
            public final /* synthetic */ UI_k60 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.yg
            public final void f6rOkeW(Object obj, Map map) {
                int i22 = i3;
                UI_k60 k60Var = this.whjgU;
                switch (i22) {
                    case 0:
                        k60Var.ul9uLJUM.YjE2wtb2();
                        break;
                    case 1:
                        UI_zs zsVar = (UI_zs) obj;
                        zsVar.WfEYtijf().wZgCypW = new v01(k60Var, 22, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            zsVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            break;
                        } else {
                            zsVar.loadData(str, "text/html", "UTF-8");
                            break;
                        }
                    case 2:
                        int i32 = s90.whjgU;
                        s90.UgSSdblux("Showing native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(0);
                        k60Var.ezDzCv6.LyrUgTu = true;
                        break;
                    case 3:
                        int i4 = s90.whjgU;
                        s90.UgSSdblux("Hiding native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(8);
                        k60Var.ezDzCv6.LyrUgTu = false;
                        break;
                    default:
                        k60Var.whjgU.ul9uLJUM(map);
                        break;
                }
            }
        };
        b80 b80Var = this.whjgU;
        b80Var.whjgU("/loadHtml", new c50(b80Var, weakReference, "/loadHtml", ygVar));
        final int i4 = 2;
        b80Var.whjgU("/showOverlay", new c50(b80Var, new WeakReference(f6rOkeW), "/showOverlay", new yg(this) { // from class: j60
            public final /* synthetic */ UI_k60 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.yg
            public final void f6rOkeW(Object obj, Map map) {
                int i22 = i4;
                UI_k60 k60Var = this.whjgU;
                switch (i22) {
                    case 0:
                        k60Var.ul9uLJUM.YjE2wtb2();
                        break;
                    case 1:
                        UI_zs zsVar = (UI_zs) obj;
                        zsVar.WfEYtijf().wZgCypW = new v01(k60Var, 22, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            zsVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            break;
                        } else {
                            zsVar.loadData(str, "text/html", "UTF-8");
                            break;
                        }
                    case 2:
                        int i32 = s90.whjgU;
                        s90.UgSSdblux("Showing native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(0);
                        k60Var.ezDzCv6.LyrUgTu = true;
                        break;
                    case 3:
                        int i42 = s90.whjgU;
                        s90.UgSSdblux("Hiding native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(8);
                        k60Var.ezDzCv6.LyrUgTu = false;
                        break;
                    default:
                        k60Var.whjgU.ul9uLJUM(map);
                        break;
                }
            }
        }));
        final int i5 = 3;
        b80Var.whjgU("/hideOverlay", new c50(b80Var, new WeakReference(f6rOkeW), "/hideOverlay", new yg(this) { // from class: j60
            public final /* synthetic */ UI_k60 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.yg
            public final void f6rOkeW(Object obj, Map map) {
                int i22 = i5;
                UI_k60 k60Var = this.whjgU;
                switch (i22) {
                    case 0:
                        k60Var.ul9uLJUM.YjE2wtb2();
                        break;
                    case 1:
                        UI_zs zsVar = (UI_zs) obj;
                        zsVar.WfEYtijf().wZgCypW = new v01(k60Var, 22, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            zsVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            break;
                        } else {
                            zsVar.loadData(str, "text/html", "UTF-8");
                            break;
                        }
                    case 2:
                        int i32 = s90.whjgU;
                        s90.UgSSdblux("Showing native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(0);
                        k60Var.ezDzCv6.LyrUgTu = true;
                        break;
                    case 3:
                        int i42 = s90.whjgU;
                        s90.UgSSdblux("Hiding native ads overlay.");
                        ((UI_zs) obj).EdgpIq().setVisibility(8);
                        k60Var.ezDzCv6.LyrUgTu = false;
                        break;
                    default:
                        k60Var.whjgU.ul9uLJUM(map);
                        break;
                }
            }
        }));
        return f6rOkeW.EdgpIq();
    }
}
