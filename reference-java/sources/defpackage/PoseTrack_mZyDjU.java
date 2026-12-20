package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_mZyDjU implements GDlMcAC {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ PoseTrack_mZyDjU(xVEesW2p7 xveesw2p7, Object obj, dLG4I dlg4i, long j, long j2) {
        this.yzolvGg = xveesw2p7;
        this.ETXmI = obj;
        this.LyrUgTu = dlg4i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        PoseTrack_A9wpCYS a9wpCYS;
        Object obj4;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        switch (i) {
            case 0:
                xVEesW2p7 xveesw2p7 = (xVEesW2p7) obj6;
                dLG4I dlg4i = (dLG4I) obj5;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                ((Integer) obj3).getClass();
                ((TLID7F) obj).getClass();
                xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(Ag92vGOx1.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                uTZMx f6rOkeW = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                EffectDef_rFNUJbAal.ul9uLJUM(xveesw2p7.ul9uLJUM, this.ETXmI, dlg4i, this.AAWjF6fH, this.QVd7WzeM, null, 0, null, a9wpCYS2, 0, 224);
                a9wpCYS2.VqSO4Lt(true);
                break;
            default:
                List list = (List) obj6;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj5;
                PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                jmuqrVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS3.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                }
                if (!a9wpCYS3.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    if (rdgezzxe.HFMOOd6dn() == 0) {
                        a9wpCYS3.rinpGNjq6(572825920);
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj4 = it.next();
                                if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj4).getKey(), this.ETXmI)) {
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, (DzgBfVgY) obj4, this.AAWjF6fH, this.QVd7WzeM, null, null, null, null, a9wpCYS3, intValue & 14, 120);
                        a9wpCYS = a9wpCYS3;
                    } else {
                        a9wpCYS = a9wpCYS3;
                        a9wpCYS.rinpGNjq6(567005670);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_mZyDjU(List list, long j, long j2, DataModel_rDGEZzxE rdgezzxe, Object obj) {
        this.yzolvGg = list;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.LyrUgTu = rdgezzxe;
        this.ETXmI = obj;
    }
}
