package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class Ads_gg extends GHzvEz1v implements hg {
    @Override // defpackage.hg
    public final String AAWjF6fH() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 6);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.hg
    public final double ADIKda() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 8);
        double readDouble = ofb4fG.readDouble();
        ofb4fG.recycle();
        return readDouble;
    }

    @Override // defpackage.hg
    public final jf HFMOOd6dn() {
        jf hfVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 5);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            hfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            hfVar = queryLocalInterface instanceof jf ? (jf) queryLocalInterface : new Ads_hf(readStrongBinder);
        }
        ofb4fG.recycle();
        return hfVar;
    }

    @Override // defpackage.hg
    public final x90 K9OlLG() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 11);
        x90 kwUGX = Ads_f90.kwUGX(ofb4fG.readStrongBinder());
        ofb4fG.recycle();
        return kwUGX;
    }

    @Override // defpackage.hg
    public final bf LyrUgTu() {
        bf zeVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 14);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            zeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zeVar = queryLocalInterface instanceof bf ? (bf) queryLocalInterface : new Ads_ze(readStrongBinder);
        }
        ofb4fG.recycle();
        return zeVar;
    }

    @Override // defpackage.hg
    public final PXDHu Nz1TwXGk() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 19));
    }

    @Override // defpackage.hg
    public final List O6GpiiET() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 23);
        ArrayList readArrayList = ofb4fG.readArrayList(o8.f6rOkeW);
        ofb4fG.recycle();
        return readArrayList;
    }

    @Override // defpackage.hg
    public final String QVd7WzeM() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 9);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.hg
    public final List ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 3);
        ArrayList readArrayList = ofb4fG.readArrayList(o8.f6rOkeW);
        ofb4fG.recycle();
        return readArrayList;
    }

    @Override // defpackage.hg
    public final void g3Qmkc9(Bundle bundle) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, bundle);
        WAs82OgJ(ZcicS, 33);
    }

    @Override // defpackage.hg
    public final String l844Z() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 4);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.hg
    public final l80 nATouEU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 31);
        l80 kwUGX = Ads_c10.kwUGX(ofb4fG.readStrongBinder());
        ofb4fG.recycle();
        return kwUGX;
    }

    @Override // defpackage.hg
    public final String pCMOplmOO() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 7);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.hg
    public final PXDHu u7AVZt5() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 18));
    }

    @Override // defpackage.hg
    public final String whjgU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.hg
    public final String yzolvGg() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 10);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }
}
