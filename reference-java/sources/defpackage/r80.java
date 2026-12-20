package defpackage;

import android.content.Context;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* loaded from: classes2.dex */
public final class r80 {
    public final da0 AAWjF6fH;
    public final UI_nn0 ADIKda;
    public final m20 HFMOOd6dn;
    public final bu QVd7WzeM;
    public final ja UgSSdblux;
    public final jd ezDzCv6;
    public final Context f6rOkeW;
    public final MediaCodec_y40 l844Z;
    public final Graphics_he0 pCMOplmOO;
    public final vQk05GH ul9uLJUM;
    public final UI_c6 whjgU;

    public r80(Context context, UI_c6 c6Var, jd jdVar, vQk05GH vqk05gh, MediaCodec_y40 y40Var, ja jaVar, m20 m20Var, Graphics_he0 he0Var, UI_nn0 nn0Var, da0 da0Var, bu buVar) {
        this.f6rOkeW = context;
        this.whjgU = c6Var;
        this.ezDzCv6 = jdVar;
        this.ul9uLJUM = vqk05gh;
        this.l844Z = y40Var;
        this.UgSSdblux = jaVar;
        this.HFMOOd6dn = m20Var;
        this.pCMOplmOO = he0Var;
        this.ADIKda = nn0Var;
        this.AAWjF6fH = da0Var;
        this.QVd7WzeM = buVar;
    }

    public final UI_zs f6rOkeW(c12 c12Var, zm0 zm0Var, bn0 bn0Var) {
        UI_zs pCMOplmOO = un.pCMOplmOO(this.f6rOkeW, C9ZOf8Kr8.f6rOkeW(c12Var), c12Var.ADIKda, false, false, this.whjgU, this.ezDzCv6, this.ul9uLJUM, new gUgBW1mY(28, this), this.l844Z, this.UgSSdblux, zm0Var, bn0Var, this.pCMOplmOO, this.ADIKda, this.AAWjF6fH);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zvF04kB3)).booleanValue()) {
            WebView f6rOkeW = pCMOplmOO.f6rOkeW();
            if (this.QVd7WzeM.f6rOkeW != null) {
                try {
                    int i = cC10bBuk2.f6rOkeW;
                    if (!so0X0XY.UgSSdblux.whjgU()) {
                        throw so0X0XY.f6rOkeW();
                    }
                    ((WebViewProviderBoundaryInterface) cC10bBuk2.f6rOkeW(f6rOkeW).AAWjF6fH).setProfile("GMA_WEBVIEW_PROFILE");
                    s90.f6rOkeW("WebViewCompat Profile Net_is defined");
                    return pCMOplmOO;
                } catch (IllegalStateException e) {
                    String concat = "WebViewCompat error: ".concat(e.toString());
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn(concat);
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.d0dAe4g27)).booleanValue()) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("WebViewCompat.setProfile", e);
                    }
                }
            }
        }
        return pCMOplmOO;
    }
}
