package defpackage;

/* loaded from: classes.dex */
public abstract class bX7eL {
    public static final IuXBIv8 f6rOkeW = new IuXBIv8(null, 0, false, TimelineKeyframeEngine.ezDzCv6, new fDk5fL(1), TimelineKeyframeEngine.ezDzCv6, false, EffectDef_VVuLd.whjgU(eNIMli.ADIKda), EffectDef_b22.ul9uLJUM(), WbezOwy.whjgU(0, 0, 0, 15), iSrlW8ZYG.ADIKda, 0, 0, 0, m2OfPOg7.ADIKda, 0, 0);

    public static final PoseTrack_PGGFC5a1 f6rOkeW(int i, int i2, PoseTrack_A9wpCYS a9wpCYS) {
        int i3 = 0;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        WorkMgr_kKz4q kkz4q = PoseTrack_PGGFC5a1.kYyJL6z;
        boolean l844Z = a9wpCYS.l844Z(i) | a9wpCYS.l844Z(0);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (l844Z || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new GLRender_s0O4PQGs(i, i3);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (PoseTrack_PGGFC5a1) MediaCodec_L8WylxF6.VqSO4Lt(objArr, kkz4q, (OeH2scV0n) NypfFTf, a9wpCYS, 0);
    }
}
