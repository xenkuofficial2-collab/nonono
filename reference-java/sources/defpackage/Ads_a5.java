package defpackage;

import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;

/* loaded from: classes2.dex */
public final class Ads_a5 extends XG8Hc3yZ9 implements epYvk, HgJy4y4c {
    public final e0gonnJC ADIKda;

    public Ads_a5(AbstractAdViewAdapter abstractAdViewAdapter, e0gonnJC e0gonnjc) {
        this.ADIKda = e0gonnjc;
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void UgSSdblux() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda;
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
        ((UI_SfPYoFu) this.ADIKda).ezDzCv6(o2U4fKawy);
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void l844Z() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdLoaded.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.XG8Hc3yZ9, defpackage.HgJy4y4c
    public final void qKXwb9() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdClicked.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).whjgU();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.epYvk
    public final void wDcZsq(String str, String str2) {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAppEvent.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).bvXUS(str, str2);
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void whjgU() {
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda;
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
