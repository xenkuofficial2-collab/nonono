package defpackage;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final class FUeLGtWk extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ z76AP QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ FUeLGtWk(z76AP z76ap, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = z76ap;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = null;
        z76AP z76ap = this.QVd7WzeM;
        switch (i) {
            case 0:
                eVkqRTI evkqrti = (eVkqRTI) obj;
                evkqrti.getClass();
                JAvXTOIr7 jAvXTOIr7 = z76ap.whjgU;
                ListIterator listIterator = jAvXTOIr7.listIterator(jAvXTOIr7.l844Z());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((wDQQLPb) previous).f6rOkeW) {
                            obj2 = previous;
                        }
                    }
                }
                wDQQLPb wdqqlpb = (wDQQLPb) obj2;
                z76ap.ezDzCv6 = wdqqlpb;
                if (wdqqlpb != null) {
                    wdqqlpb.ul9uLJUM(evkqrti);
                    break;
                }
                break;
            default:
                eVkqRTI evkqrti2 = (eVkqRTI) obj;
                evkqrti2.getClass();
                wDQQLPb wdqqlpb2 = z76ap.ezDzCv6;
                if (wdqqlpb2 == null) {
                    JAvXTOIr7 jAvXTOIr72 = z76ap.whjgU;
                    ListIterator listIterator2 = jAvXTOIr72.listIterator(jAvXTOIr72.l844Z());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            Object previous2 = listIterator2.previous();
                            if (((wDQQLPb) previous2).f6rOkeW) {
                                obj2 = previous2;
                            }
                        }
                    }
                    wdqqlpb2 = (wDQQLPb) obj2;
                }
                if (wdqqlpb2 != null) {
                    wdqqlpb2.ezDzCv6(evkqrti2);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
