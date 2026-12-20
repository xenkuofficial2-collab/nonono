package defpackage;

import androidx.compose.animation.MediaCodec_X5PRUel;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_ty8u8Er0 implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 2;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ PoseTrack_ty8u8Er0(Model3D_eCfmV ecfmv, Rm7UYhg rm7UYhg, float f, String str, xxxBs8 xxxbs8, int i) {
        this.ETXmI = ecfmv;
        this.yzolvGg = rm7UYhg;
        this.QVd7WzeM = f;
        this.AAWjF6fH = str;
        this.LyrUgTu = xxxbs8;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.ETXmI;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_uz.whjgU((Model3D_eCfmV) obj5, (Rm7UYhg) obj4, this.QVd7WzeM, this.AAWjF6fH, (xxxBs8) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(24577));
                break;
            case 1:
                ((Integer) obj2).getClass();
                Timeline_L4D3H2.HyZdy(this.AAWjF6fH, this.QVd7WzeM, (PZx69Wt) obj5, (String) obj4, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                GrIF41zF grIF41zF = (GrIF41zF) obj5;
                final List list = (List) obj4;
                final OeH2scV0n oeH2scV0n = (OeH2scV0n) obj3;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PLJptS f6rOkeW = Aws96.ul9uLJUM(EffectDef_vg0.JYycKj(120, 6, null), 2).f6rOkeW(new PLJptS(new OyROpxXu((kau4Asvdv) null, (I6KWHTJ1j) null, new tadzWmU(PoseTrack_uoUWWh.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), EffectDef_vg0.JYycKj(120, 6, null)), (LinkedHashMap) null, 55)));
                    FomSV l844Z = Aws96.l844Z(EffectDef_vg0.JYycKj(75, 6, null), 2);
                    final float f = this.QVd7WzeM;
                    final String str = this.AAWjF6fH;
                    MediaCodec_X5PRUel.whjgU(grIF41zF, null, f6rOkeW, l844Z, null, EffectDef_ahYTF0COw.ABtCvv(-1141736336, new GDlMcAC() { // from class: j2oEp
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj6, Object obj7, Object obj8) {
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj7;
                            ((Integer) obj8).getClass();
                            ((TLID7F) obj6).getClass();
                            PoseTrack_FkG7Z0.f6rOkeW(null, kw71SC.whjgU(4.0f), XcKdE5p6S.LyrUgTu, 0L, TimelineKeyframeEngine.ezDzCv6, 3.0f, null, EffectDef_ahYTF0COw.ABtCvv(926480907, new PoseTrack_SR4Tu(f, str, list, oeH2scV0n), a9wpCYS2), a9wpCYS2, 12779904, 89);
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS), a9wpCYS, 199680);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_ty8u8Er0(GrIF41zF grIF41zF, float f, String str, List list, OeH2scV0n oeH2scV0n) {
        this.ETXmI = grIF41zF;
        this.QVd7WzeM = f;
        this.AAWjF6fH = str;
        this.yzolvGg = list;
        this.LyrUgTu = oeH2scV0n;
    }

    public /* synthetic */ PoseTrack_ty8u8Er0(String str, float f, PZx69Wt pZx69Wt, String str2, dLG4I dlg4i, int i) {
        this.AAWjF6fH = str;
        this.QVd7WzeM = f;
        this.ETXmI = pZx69Wt;
        this.yzolvGg = str2;
        this.LyrUgTu = dlg4i;
    }
}
