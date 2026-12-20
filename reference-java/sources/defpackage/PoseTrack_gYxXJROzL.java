package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public abstract class PoseTrack_gYxXJROzL {
    public static final float ezDzCv6;
    public static final Avma1e f6rOkeW;
    public static final float ul9uLJUM;
    public static final Avma1e whjgU;

    static {
        float f = GLRender_Nah0nt.AAWjF6fH;
        float f2 = GLRender_Nah0nt.QVd7WzeM;
        f6rOkeW = new Avma1e(f, 8.0f, f2, 8.0f);
        MediaCodec_X5PRUel.whjgU(16.0f, 8.0f, f2, 8.0f);
        whjgU = new Avma1e(12.0f, 8.0f, 12.0f, 8.0f);
        MediaCodec_X5PRUel.whjgU(12.0f, 8.0f, 16.0f, 8.0f);
        ezDzCv6 = 58.0f;
        ul9uLJUM = 40.0f;
    }

    public static PoseTrack_ZG7Yauy ezDzCv6(long j, PoseTrack_A9wpCYS a9wpCYS) {
        long j2 = FLGa5.yzolvGg;
        return whjgU((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW)).f6rOkeW(j2, j, j2, j2);
    }

    public static PoseTrack_ZG7Yauy f6rOkeW(long j, long j2, PoseTrack_A9wpCYS a9wpCYS) {
        PoseTrack_ZG7Yauy zG7Yauy;
        long j3 = FLGa5.yzolvGg;
        AuZolZg1 auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
        PoseTrack_ZG7Yauy zG7Yauy2 = auZolZg1.A05T2PMh;
        if (zG7Yauy2 == null) {
            PoseTrack_ZG7Yauy zG7Yauy3 = new PoseTrack_ZG7Yauy(frhJOs.ezDzCv6(auZolZg1, EffectDef_merbN6e.UgSSdblux), frhJOs.ezDzCv6(auZolZg1, EffectDef_merbN6e.ETXmI), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_merbN6e.HFMOOd6dn), EffectDef_merbN6e.pCMOplmOO), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_merbN6e.ADIKda), EffectDef_merbN6e.AAWjF6fH));
            auZolZg1.A05T2PMh = zG7Yauy3;
            zG7Yauy = zG7Yauy3;
        } else {
            zG7Yauy = zG7Yauy2;
        }
        return zG7Yauy.f6rOkeW(j, j2, j3, j3);
    }

    public static PoseTrack_ZG7Yauy whjgU(AuZolZg1 auZolZg1) {
        PoseTrack_ZG7Yauy zG7Yauy = auZolZg1.VIhQS3;
        if (zG7Yauy != null) {
            return zG7Yauy;
        }
        long j = FLGa5.ETXmI;
        PoseTrack_ZG7Yauy zG7Yauy2 = new PoseTrack_ZG7Yauy(j, frhJOs.ezDzCv6(auZolZg1, EffectDef_ahYTF0COw.UgSSdblux), j, FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, EffectDef_ahYTF0COw.ul9uLJUM), EffectDef_ahYTF0COw.l844Z));
        auZolZg1.VIhQS3 = zG7Yauy2;
        return zG7Yauy2;
    }
}
