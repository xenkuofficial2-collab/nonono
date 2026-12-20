package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;

/* loaded from: classes.dex */
public final class Ads_cTnnq4Sr extends Ads_qe5Ju {
    public final /* synthetic */ int whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ads_cTnnq4Sr(TopicsManager topicsManager, int i) {
        super(topicsManager);
        this.whjgU = i;
    }

    @Override // defpackage.Ads_qe5Ju
    public GetTopicsRequest f6rOkeW(Ads_BbVaFAT7z bbVaFAT7z) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest.Builder shouldRecordObservation;
        GetTopicsRequest build;
        switch (this.whjgU) {
            case 1:
                bbVaFAT7z.getClass();
                adsSdkName = Axs8n.QVd7WzeM().setAdsSdkName("com.google.android.gms.ads");
                shouldRecordObservation = adsSdkName.setShouldRecordObservation(bbVaFAT7z.f6rOkeW);
                build = shouldRecordObservation.build();
                build.getClass();
                return build;
            default:
                return super.f6rOkeW(bbVaFAT7z);
        }
    }
}
