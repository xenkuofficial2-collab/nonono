package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class sqsQ7 extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ PoseTrack_T9qRd QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ sqsQ7(PoseTrack_T9qRd t9qRd, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = t9qRd;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_T9qRd t9qRd = this.QVd7WzeM;
        switch (i) {
            case 0:
                HCC68jVF lfEweIeJ = ((HCC68jVF) obj).lfEweIeJ();
                lfEweIeJ.getClass();
                t9qRd.LyrUgTu(lfEweIeJ);
                break;
            case 1:
                t9qRd.m8setPopupContentSizefhxjrPA(new YycEtMW9G(((YycEtMW9G) obj).f6rOkeW));
                t9qRd.wZgCypW();
                break;
            default:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
                Handler handler = t9qRd.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = t9qRd.getHandler();
                    if (handler2 != null) {
                        handler2.post(new yXJDR7(12, oeH2scV0n));
                        break;
                    }
                } else {
                    oeH2scV0n.f6rOkeW();
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
