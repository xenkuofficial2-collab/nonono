package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Ads_m70 extends GHzvEz1v implements l80 {
    public Ads_m70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo", 4);
    }

    @Override // defpackage.l80
    public final Bundle AAWjF6fH() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 5);
        Bundle bundle = (Bundle) o8.whjgU(ofb4fG, Bundle.CREATOR);
        ofb4fG.recycle();
        return bundle;
    }

    @Override // defpackage.l80
    public final k42 HFMOOd6dn() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 4);
        k42 k42Var = (k42) o8.whjgU(ofb4fG, k42.CREATOR);
        ofb4fG.recycle();
        return k42Var;
    }

    @Override // defpackage.l80
    public final String ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.l80
    public final List l844Z() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 3);
        ArrayList createTypedArrayList = ofb4fG.createTypedArrayList(k42.CREATOR);
        ofb4fG.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.l80
    public final String pCMOplmOO() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 6);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.l80
    public final String whjgU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 1);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }
}
