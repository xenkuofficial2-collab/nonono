package defpackage;

/* loaded from: classes.dex */
public final class uVTyZFHP extends VpuE4n implements HZG6iE9 {
    public static final uVTyZFHP ETXmI;
    public static final uVTyZFHP K9OlLG;
    public static final uVTyZFHP LyrUgTu;
    public static final uVTyZFHP QVd7WzeM;
    public static final uVTyZFHP wZgCypW;
    public static final uVTyZFHP yzolvGg;
    public final /* synthetic */ int AAWjF6fH;

    static {
        int i = 2;
        QVd7WzeM = new uVTyZFHP(i, 0);
        ETXmI = new uVTyZFHP(i, 1);
        yzolvGg = new uVTyZFHP(i, 2);
        LyrUgTu = new uVTyZFHP(i, 3);
        wZgCypW = new uVTyZFHP(i, 4);
        K9OlLG = new uVTyZFHP(i, 5);
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ uVTyZFHP(int i, int i2) {
        super(i);
        this.AAWjF6fH = i2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        String str;
        EevsR eevsR;
        switch (this.AAWjF6fH) {
            case 0:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case 1:
                return (String) obj;
            case 2:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 3:
                mVN6m5 mvn6m5 = (mVN6m5) obj;
                mVN6m5 mvn6m52 = (mVN6m5) obj2;
                if (mvn6m5 == null || (str = mvn6m5.f6rOkeW) == null) {
                    str = mvn6m52.f6rOkeW;
                }
                if (mvn6m5 == null || (eevsR = mvn6m5.whjgU) == null) {
                    eevsR = mvn6m52.whjgU;
                }
                return new mVN6m5(str, eevsR);
            case 4:
                return obj == null ? obj2 : obj;
            default:
                fREUByvd freubyvd = (fREUByvd) obj2;
                Object valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                ve0l8Zy8R ve0l8zy8r = ((fREUByvd) obj).ul9uLJUM;
                y2rNGlqb y2rnglqb = bY4lO.rj2oTU;
                Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(y2rnglqb);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = valueOf;
                }
                float floatValue = ((Number) HFMOOd6dn).floatValue();
                Object HFMOOd6dn2 = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(y2rnglqb);
                if (HFMOOd6dn2 != null) {
                    valueOf = HFMOOd6dn2;
                }
                return Integer.valueOf(Float.compare(floatValue, ((Number) valueOf).floatValue()));
        }
    }
}
