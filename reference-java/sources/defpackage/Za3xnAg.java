package defpackage;

import android.net.Uri;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class Za3xnAg implements o71 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Ads_gRs0vE whjgU;

    public /* synthetic */ Za3xnAg(Ads_gRs0vE grs0ve, int i) {
        this.f6rOkeW = i;
        this.whjgU = grs0ve;
    }

    @Override // defpackage.o71
    public final /* synthetic */ h2YQEP wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        int i2 = 0;
        Ads_gRs0vE grs0ve = this.whjgU;
        switch (i) {
            case 0:
                return PoseTrack_fr1.vnhhF08tq(grs0ve.ufnX8BM("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new qRkRQ(grs0ve, i2, (ArrayList) obj), grs0ve.wZgCypW);
            default:
                return PoseTrack_fr1.vnhhF08tq(grs0ve.ufnX8BM("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new N8jPnP9z(i2, (Uri) obj), grs0ve.wZgCypW);
        }
    }
}
