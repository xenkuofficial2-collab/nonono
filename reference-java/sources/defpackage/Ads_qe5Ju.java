package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Ads_qe5Ju {
    public final TopicsManager f6rOkeW;

    public Ads_qe5Ju(TopicsManager topicsManager) {
        topicsManager.getClass();
        this.f6rOkeW = topicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007b A[LOOP:0: B:11:0x0075->B:13:0x007b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object ezDzCv6(Ads_qe5Ju qe5ju, Ads_BbVaFAT7z bbVaFAT7z, Skjdi skjdi) {
        LUwJSlx3I lUwJSlx3I;
        int i;
        List topics;
        Iterator it;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        if (skjdi instanceof LUwJSlx3I) {
            lUwJSlx3I = (LUwJSlx3I) skjdi;
            int i2 = lUwJSlx3I.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lUwJSlx3I.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = lUwJSlx3I.AAWjF6fH;
                i = lUwJSlx3I.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GetTopicsRequest f6rOkeW = qe5ju.f6rOkeW(bbVaFAT7z);
                    lUwJSlx3I.ADIKda = qe5ju;
                    lUwJSlx3I.ETXmI = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(lUwJSlx3I));
                    fphcpxco.rj2oTU();
                    qe5ju.f6rOkeW.getTopics(f6rOkeW, new dSta2FfV2(0), new ZUTvJer9(fphcpxco));
                    obj = fphcpxco.VqSO4Lt();
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qe5ju = lUwJSlx3I.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                GetTopicsResponse wZgCypW = Axs8n.wZgCypW(obj);
                qe5ju.getClass();
                wZgCypW.getClass();
                ArrayList arrayList = new ArrayList();
                topics = wZgCypW.getTopics();
                it = topics.iterator();
                while (it.hasNext()) {
                    Topic K9OlLG = Axs8n.K9OlLG(it.next());
                    taxonomyVersion = K9OlLG.getTaxonomyVersion();
                    modelVersion = K9OlLG.getModelVersion();
                    topicId = K9OlLG.getTopicId();
                    arrayList.add(new AdX6gYaVb(taxonomyVersion, modelVersion, topicId));
                }
                return new skEnbBKLI(arrayList);
            }
        }
        lUwJSlx3I = new LUwJSlx3I(qe5ju, skjdi);
        Object obj2 = lUwJSlx3I.AAWjF6fH;
        i = lUwJSlx3I.ETXmI;
        if (i != 0) {
        }
        GetTopicsResponse wZgCypW2 = Axs8n.wZgCypW(obj2);
        qe5ju.getClass();
        wZgCypW2.getClass();
        ArrayList arrayList2 = new ArrayList();
        topics = wZgCypW2.getTopics();
        it = topics.iterator();
        while (it.hasNext()) {
        }
        return new skEnbBKLI(arrayList2);
    }

    public GetTopicsRequest f6rOkeW(Ads_BbVaFAT7z bbVaFAT7z) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest build;
        bbVaFAT7z.getClass();
        adsSdkName = Axs8n.QVd7WzeM().setAdsSdkName("com.google.android.gms.ads");
        build = adsSdkName.build();
        build.getClass();
        return build;
    }

    public Object whjgU(Ads_BbVaFAT7z bbVaFAT7z, Skjdi skjdi) {
        return ezDzCv6(this, bbVaFAT7z, skjdi);
    }
}
