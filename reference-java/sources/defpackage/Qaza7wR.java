package defpackage;

/* loaded from: classes.dex */
public final class Qaza7wR extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ BlRTkdT[] QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Qaza7wR(BlRTkdT[] blRTkdTArr, int i) {
        super(2);
        this.AAWjF6fH = i;
        this.QVd7WzeM = blRTkdTArr;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        BlRTkdT[] blRTkdTArr = this.QVd7WzeM;
        switch (i) {
            case 0:
                return Float.valueOf(EffectDef_QiFiuoIc.f6rOkeW((z8QOJ) obj, true, blRTkdTArr, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(EffectDef_QiFiuoIc.f6rOkeW((z8QOJ) obj, false, blRTkdTArr, ((Number) obj2).floatValue()));
        }
    }
}
