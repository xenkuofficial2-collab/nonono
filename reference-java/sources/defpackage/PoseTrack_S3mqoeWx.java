package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_S3mqoeWx implements HZG6iE9 {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ List ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public PoseTrack_S3mqoeWx(List list, bcOBOeMNL bcoboemnl, int i, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.ADIKda = list;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = i;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = bcoboemnl3;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
            List list = this.ADIKda;
            Iterator it = oq9Xze3p.udFZ2CUi(list).iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                int nextInt = vga4y9fVar.nextInt();
                String str = (String) list.get(nextInt);
                String LjzdkTaiR = EffectDef_ts0.LjzdkTaiR(this.ETXmI, this.yzolvGg, nextInt);
                bcOBOeMNL bcoboemnl = this.AAWjF6fH;
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl);
                int i = this.QVd7WzeM;
                boolean l844Z = HFMOOd6dn | a9wpCYS.l844Z(i) | a9wpCYS.l844Z(nextInt);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (l844Z || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new bQT71(i, nextInt, bcoboemnl);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_ts0.ezDzCv6(str, LjzdkTaiR, (dLG4I) NypfFTf, K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), a9wpCYS, 3072);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
