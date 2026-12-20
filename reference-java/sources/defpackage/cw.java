package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class cw extends GHzvEz1v implements gx {
    @Override // defpackage.gx
    public final pj getAdapterCreator() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        pj kwUGX = Ads_nj.kwUGX(ofb4fG.readStrongBinder());
        ofb4fG.recycle();
        return kwUGX;
    }

    @Override // defpackage.gx
    public final hj0 getLiteSdkVersion() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 1);
        hj0 hj0Var = (hj0) o8.whjgU(ofb4fG, hj0.CREATOR);
        ofb4fG.recycle();
        return hj0Var;
    }
}
