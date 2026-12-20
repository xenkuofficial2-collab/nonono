package defpackage;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbyy;

/* loaded from: classes2.dex */
public final class cl implements d12 {
    public final /* synthetic */ zzbyy ADIKda;

    public cl(zzbyy zzbyyVar) {
        this.ADIKda = zzbyyVar;
    }

    @Override // defpackage.d12
    public final void HFMOOd6dn() {
        s90.ezDzCv6("Opening AdMobCustomTabsAdapter overlay.");
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda.whjgU;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdOpened.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).AAWjF6fH();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.d12
    public final void LJVHr() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is created.");
    }

    @Override // defpackage.d12
    public final void WAs82OgJ() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is restarted.");
    }

    @Override // defpackage.d12
    public final void ZcicS() {
        s90.ezDzCv6("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is stopped.");
    }

    @Override // defpackage.d12
    public final void nEZWLFa(int i) {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is closed.");
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ADIKda.whjgU;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdClosed.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).ezDzCv6();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.d12
    public final void njk9p() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is destroyed.");
    }

    @Override // defpackage.d12
    public final void ofb4fG() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is resumed.");
    }

    @Override // defpackage.d12
    public final void oi1me3gJ() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is started.");
    }

    @Override // defpackage.d12
    public final void owLafKR() {
        s90.ezDzCv6("AdMobCustomTabsAdapter overlay Net_is paused.");
    }

    @Override // defpackage.d12
    public final void ubMtR() {
    }
}
