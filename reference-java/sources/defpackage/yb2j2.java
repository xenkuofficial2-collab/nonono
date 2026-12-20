package defpackage;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final class yb2j2 extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ z76AP QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ yb2j2(z76AP z76ap, int i) {
        super(0);
        this.AAWjF6fH = i;
        this.QVd7WzeM = z76ap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        wDQQLPb wdqqlpb;
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        z76AP z76ap = this.QVd7WzeM;
        switch (i) {
            case 0:
                z76ap.whjgU();
                break;
            case 1:
                wDQQLPb wdqqlpb2 = z76ap.ezDzCv6;
                if (wdqqlpb2 == null) {
                    JAvXTOIr7 jAvXTOIr7 = z76ap.whjgU;
                    ListIterator listIterator = jAvXTOIr7.listIterator(jAvXTOIr7.l844Z());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            wdqqlpb = listIterator.previous();
                            if (((wDQQLPb) wdqqlpb).f6rOkeW) {
                            }
                        } else {
                            wdqqlpb = 0;
                        }
                    }
                    wdqqlpb2 = wdqqlpb;
                }
                z76ap.ezDzCv6 = null;
                if (wdqqlpb2 != null) {
                    wdqqlpb2.f6rOkeW();
                    break;
                }
                break;
            default:
                z76ap.whjgU();
                break;
        }
        return rHta768t;
    }
}
