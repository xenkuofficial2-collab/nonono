package defpackage;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Ads_hf extends GHzvEz1v implements jf {
    public Ads_hf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage", 4);
    }

    @Override // defpackage.jf
    public final int ETXmI() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 4);
        int readInt = ofb4fG.readInt();
        ofb4fG.recycle();
        return readInt;
    }

    @Override // defpackage.jf
    public final double UgSSdblux() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 3);
        double readDouble = ofb4fG.readDouble();
        ofb4fG.recycle();
        return readDouble;
    }

    @Override // defpackage.jf
    public final Map ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 6);
        HashMap readHashMap = ofb4fG.readHashMap(o8.f6rOkeW);
        ofb4fG.recycle();
        return readHashMap;
    }

    @Override // defpackage.jf
    public final PXDHu f6rOkeW() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 1));
    }

    @Override // defpackage.jf
    public final Uri ul9uLJUM() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        Uri uri = (Uri) o8.whjgU(ofb4fG, Uri.CREATOR);
        ofb4fG.recycle();
        return uri;
    }

    @Override // defpackage.jf
    public final int whjgU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 5);
        int readInt = ofb4fG.readInt();
        ofb4fG.recycle();
        return readInt;
    }
}
