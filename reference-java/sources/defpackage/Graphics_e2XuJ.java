package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_e2XuJ implements dLG4I {
    public final /* synthetic */ OeH2scV0n AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_e2XuJ(int i, OeH2scV0n oeH2scV0n) {
        this.ADIKda = i;
        this.AAWjF6fH = oeH2scV0n;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        OeH2scV0n oeH2scV0n = this.AAWjF6fH;
        switch (i) {
            case 0:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float floatValue = ((Number) oeH2scV0n.f6rOkeW()).floatValue();
                if (floatValue > 0.01f) {
                    float JYycKj = gH189hEdB.JYycKj(PoseTrack_nUSbh9Ev.UgSSdblux);
                    long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(JYycKj) & 4294967295L);
                    float JYycKj2 = gH189hEdB.JYycKj(1.0f);
                    GH189hEdB.u7AVZt5(gH189hEdB, XcKdE5p6S.EdgpIq, (Float.floatToRawIntBits(gH189hEdB.JYycKj(PoseTrack_nUSbh9Ev.wZgCypW)) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32), gH189hEdB.l844Z(), floatToRawIntBits, null, floatValue, 208);
                    GH189hEdB.u7AVZt5(gH189hEdB, XcKdE5p6S.rj2oTU, 0L, 0L, floatToRawIntBits, null, floatValue, 214);
                    GH189hEdB.u7AVZt5(gH189hEdB, XcKdE5p6S.K9OlLG, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - JYycKj2) & 4294967295L), floatToRawIntBits, null, floatValue, 208);
                }
                return rHta768t;
            case 1:
                EuNWYEeI euNWYEeI = (EuNWYEeI) obj;
                euNWYEeI.getClass();
                if (euNWYEeI.whjgU()) {
                    oeH2scV0n.f6rOkeW();
                }
                return rHta768t;
            case 2:
                ((qSOxjOR2) obj).whjgU(((Number) oeH2scV0n.f6rOkeW()).floatValue());
                return rHta768t;
            case 3:
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 4:
                String str = (String) obj;
                str.getClass();
                o9bWH9am f6rOkeW = ((S0HUl) oeH2scV0n.f6rOkeW()).f6rOkeW(str);
                return Integer.valueOf(f6rOkeW != null ? f6rOkeW.ezDzCv6 : 1);
            case 5:
                ((Bitmap) obj).getClass();
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 6:
                ((Bitmap) obj).getClass();
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 7:
                ((Boolean) obj).booleanValue();
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 8:
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 9:
                oeH2scV0n.f6rOkeW();
                return rHta768t;
            case 10:
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                Object f6rOkeW2 = oeH2scV0n.f6rOkeW();
                Float f = (Float) (Float.isNaN(((Number) f6rOkeW2).floatValue()) ? null : f6rOkeW2);
                PoseTrack_OftZSR.ul9uLJUM(ve0l8zy8r, new wmLvcBAm(f != null ? f.floatValue() : 0.0f, new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 1.0f), 0));
                return rHta768t;
            case 11:
                ve0l8Zy8R ve0l8zy8r2 = (ve0l8Zy8R) obj;
                Object f6rOkeW3 = oeH2scV0n.f6rOkeW();
                Float f2 = (Float) (Float.isNaN(((Number) f6rOkeW3).floatValue()) ? null : f6rOkeW3);
                PoseTrack_OftZSR.ul9uLJUM(ve0l8zy8r2, new wmLvcBAm(f2 != null ? f2.floatValue() : 0.0f, new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 1.0f), 0));
                return rHta768t;
            case 12:
                ((Object[]) obj).getClass();
                return oeH2scV0n.f6rOkeW();
            case 13:
                ((Float) obj).floatValue();
                return Float.valueOf(((Number) oeH2scV0n.f6rOkeW()).floatValue());
            default:
                return (GXIrryl0) oeH2scV0n.f6rOkeW();
        }
    }
}
