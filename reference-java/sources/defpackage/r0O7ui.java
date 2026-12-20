package defpackage;

import java.Ads_io.File;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class r0O7ui extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ gJtZui6 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ r0O7ui(gJtZui6 gjtzui6, int i) {
        super(0);
        this.AAWjF6fH = i;
        this.QVd7WzeM = gjtzui6;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        switch (this.AAWjF6fH) {
            case 0:
                return ((PoseTrack_DIjDCj683) this.QVd7WzeM.AAWjF6fH.getValue()).ezDzCv6;
            default:
                UixmBi uixmBi = this.QVd7WzeM.f6rOkeW;
                File canonicalFile = ((File) uixmBi.ezDzCv6.f6rOkeW()).getCanonicalFile();
                synchronized (UixmBi.l844Z) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = UixmBi.ul9uLJUM;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there Net_is Ads_no two DataStore's active on the same file (by confirming that the scope Net_is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new PoseTrack_DIjDCj683(canonicalFile, uixmBi.f6rOkeW, (mRDEOdekU) uixmBi.whjgU.invoke(canonicalFile), new UI_XLz1l(3, canonicalFile));
        }
    }
}
