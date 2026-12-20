package defpackage;

import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;

/* loaded from: classes2.dex */
public final class Ads_v90 extends XG8Hc3yZ9 {
    public final WwPa3Zt AAWjF6fH;
    public final AbstractAdViewAdapter ADIKda;

    public Ads_v90(AbstractAdViewAdapter abstractAdViewAdapter, WwPa3Zt wwPa3Zt) {
        this.ADIKda = abstractAdViewAdapter;
        this.AAWjF6fH = wwPa3Zt;
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void UgSSdblux() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdOpened.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).AAWjF6fH();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void ezDzCv6(O2U4fKawy o2U4fKawy) {
        ((UI_SfPYoFu) this.AAWjF6fH).HFMOOd6dn(o2U4fKawy);
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void l844Z() {
    }

    @Override // defpackage.XG8Hc3yZ9, defpackage.HgJy4y4c
    public final void qKXwb9() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        LrnHpv lrnHpv = (LrnHpv) sfPYoFu.QVd7WzeM;
        if (((UI_uv0) sfPYoFu.ETXmI) == null) {
            if (lrnHpv == null) {
                s90.ADIKda(null, "#007 Could not call remote method.");
                return;
            } else if (!lrnHpv.LyrUgTu) {
                s90.ezDzCv6("Could not call onAdClicked since setOverrideClickHandling Net_is not set to true");
                return;
            }
        }
        s90.ezDzCv6("Adapter called onAdClicked.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).whjgU();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void ul9uLJUM() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        LrnHpv lrnHpv = (LrnHpv) sfPYoFu.QVd7WzeM;
        if (((UI_uv0) sfPYoFu.ETXmI) == null) {
            if (lrnHpv == null) {
                s90.ADIKda(null, "#007 Could not call remote method.");
                return;
            } else if (!lrnHpv.yzolvGg) {
                s90.ezDzCv6("Could not call onAdImpression since setOverrideImpressionRecording Net_is not set to true");
                return;
            }
        }
        s90.ezDzCv6("Adapter called onAdImpression.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).ADIKda();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void whjgU() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdClosed.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).ezDzCv6();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
