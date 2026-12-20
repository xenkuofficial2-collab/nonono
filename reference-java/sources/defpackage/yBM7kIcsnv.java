package defpackage;

import android.content.Context;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class yBM7kIcsnv implements OeH2scV0n {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ boolean GNJJJSAf;
    public final /* synthetic */ Object UHRdfFZU;
    public final /* synthetic */ Object VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public yBM7kIcsnv(Object obj, boolean Ads_z, Object obj2, Object obj3, Object obj4) {
        this.VjuiSz15 = obj;
        this.GNJJJSAf = Ads_z;
        this.CGCJaHsiIM = obj2;
        this.gF9zmS4 = obj3;
        this.UHRdfFZU = obj4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        String str;
        WeakReference weakReference = KeyflawPresetEffectsHelper.VjuiSz15;
        Context bt1LRXd93 = KeyflawPresetEffectsHelper.bt1LRXd93((Context) KeyflawPresetEffectsHelper.wZxlcMa(KeyflawPresetEffectsHelper.ZpsnwqfzIQ));
        HashSet TmbWSdE = KeyflawPresetEffectsHelper.TmbWSdE(this.VjuiSz15);
        if (TmbWSdE.isEmpty()) {
            KeyflawPresetEffectsHelper.qjRIv9HEUI(bt1LRXd93, KeyflawUiKit.GKq38MfC(null) ? "Pilih minimal 1 properti terlebih dahulu" : "Select at least 1 property first");
            return RHta768t.f6rOkeW;
        }
        if (!this.GNJJJSAf) {
            KeyflawPresetEffectsHelper.qjRIv9HEUI(bt1LRXd93, KeyflawUiKit.GKq38MfC(null) ? "Nama preset tidak boleh kosong" : "Preset name cannot be empty");
            return RHta768t.f6rOkeW;
        }
        if ((this.CGCJaHsiIM instanceof GDlMcAC) && (this.VjuiSz15 instanceof ArrayList) && (this.gF9zmS4 instanceof bcOBOeMNL) && (this.UHRdfFZU instanceof bcOBOeMNL)) {
            ArrayList OoSFfuaRsz = KeyflawPresetEffectsHelper.OoSFfuaRsz();
            if (OoSFfuaRsz.size() > 1) {
                boolean be1UVu8 = KeyflawPresetEffectsHelper.be1UVu8(this.UHRdfFZU, true);
                String hwGIq43 = KeyflawPresetEffectsHelper.hwGIq43(this.gF9zmS4, (wrznDVW) OoSFfuaRsz.get(0));
                try {
                    int size = OoSFfuaRsz.size();
                    for (int i = 0; i < size; i++) {
                        wrznDVW wrzndvw = (wrznDVW) OoSFfuaRsz.get(i);
                        WeakReference weakReference2 = KeyflawPresetEffectsHelper.VjuiSz15;
                        KeyflawPresetEffectsHelper.GKxeFnE = wrzndvw;
                        String ul9uLJUM = pE6DD.ul9uLJUM(wrzndvw);
                        if (i == 0) {
                            str = hwGIq43;
                        } else {
                            if (ul9uLJUM != null && ul9uLJUM.length() != 0) {
                                str = hwGIq43 + " (" + ul9uLJUM + ')';
                            }
                            str = hwGIq43 + " (" + (i + 1) + ')';
                        }
                        ((GDlMcAC) this.CGCJaHsiIM).whjgU(str, TmbWSdE, Boolean.valueOf(be1UVu8));
                    }
                    WeakReference weakReference3 = KeyflawPresetEffectsHelper.VjuiSz15;
                    KeyflawPresetEffectsHelper.GKxeFnE = null;
                } catch (Throwable th) {
                    WeakReference weakReference4 = KeyflawPresetEffectsHelper.VjuiSz15;
                    KeyflawPresetEffectsHelper.GKxeFnE = null;
                    throw th;
                }
            } else {
                new tvhOt(this.CGCJaHsiIM, this.VjuiSz15, this.gF9zmS4, this.UHRdfFZU, 9).f6rOkeW();
            }
        }
        return RHta768t.f6rOkeW;
    }
}
