package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class Ads_ze extends GHzvEz1v implements bf {
    public Ads_ze(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo", 4);
    }

    @Override // defpackage.bf
    public final String f6rOkeW() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }

    @Override // defpackage.bf
    public final ArrayList ul9uLJUM() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 3);
        ArrayList readArrayList = ofb4fG.readArrayList(o8.f6rOkeW);
        ofb4fG.recycle();
        return readArrayList;
    }
}
