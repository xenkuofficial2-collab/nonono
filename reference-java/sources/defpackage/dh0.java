package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dh0 extends Ads_jg {
    public final Ads_cv AAWjF6fH;
    public final Context ADIKda;
    public final Graphics_vIPEtc6 ETXmI;
    public final ln0 QVd7WzeM;
    public m9 yzolvGg;

    public dh0(Ads_cv cvVar, Context context, String str) {
        ln0 ln0Var = new ln0();
        this.QVd7WzeM = ln0Var;
        this.ETXmI = new Graphics_vIPEtc6(7);
        this.AAWjF6fH = cvVar;
        ln0Var.ezDzCv6 = str;
        this.ADIKda = context;
    }

    @Override // defpackage.tg
    public final void Ah6rduia(Ads_su suVar) {
        this.QVd7WzeM.kYyJL6z = suVar;
    }

    @Override // defpackage.tg
    public final void ICM9sxe(eg egVar) {
        this.ETXmI.QVd7WzeM = egVar;
    }

    @Override // defpackage.tg
    public final void OgsYTs(String str, ag agVar, yf yfVar) {
        Graphics_vIPEtc6 vipetc6 = this.ETXmI;
        ((ZFJHZ41h) vipetc6.LyrUgTu).put(str, agVar);
        if (yfVar != null) {
            ((ZFJHZ41h) vipetc6.wZgCypW).put(str, yfVar);
        }
    }

    @Override // defpackage.tg
    public final void Rp8Yo(cg cgVar, c12 c12Var) {
        this.ETXmI.ETXmI = cgVar;
        this.QVd7WzeM.whjgU = c12Var;
    }

    @Override // defpackage.tg
    public final void VDagiOUD(tf tfVar) {
        this.ETXmI.AAWjF6fH = tfVar;
    }

    @Override // defpackage.tg
    public final void bIrYQZnc(YRRQLZ yrrqlz) {
        ln0 ln0Var = this.QVd7WzeM;
        ln0Var.AAWjF6fH = yrrqlz;
        if (yrrqlz != null) {
            ln0Var.l844Z = yrrqlz.ADIKda;
        }
    }

    @Override // defpackage.tg
    public final void hnbcH(Ads_hvVuvl2z1 hvvuvl2z1) {
        ln0 ln0Var = this.QVd7WzeM;
        ln0Var.QVd7WzeM = hvvuvl2z1;
        if (hvvuvl2z1 != null) {
            ln0Var.l844Z = hvvuvl2z1.ADIKda;
            ln0Var.ETXmI = hvvuvl2z1.AAWjF6fH;
        }
    }

    @Override // defpackage.tg
    public final void jdqpC(ci ciVar) {
        ln0 ln0Var = this.QVd7WzeM;
        ln0Var.LyrUgTu = ciVar;
        ln0Var.ul9uLJUM = new mr0(false, true, false);
    }

    @Override // defpackage.tg
    public final void jiev3(wf wfVar) {
        this.ETXmI.ADIKda = wfVar;
    }

    @Override // defpackage.tg
    public final void kpJ6UDC(ye yeVar) {
        this.QVd7WzeM.pCMOplmOO = yeVar;
    }

    @Override // defpackage.tg
    public final ef whjgU() {
        Graphics_vIPEtc6 vipetc6 = this.ETXmI;
        vipetc6.getClass();
        y50 y50Var = new y50(vipetc6);
        ArrayList arrayList = new ArrayList();
        if (y50Var.ezDzCv6 != null) {
            arrayList.add(Integer.toString(6));
        }
        if (y50Var.f6rOkeW != null) {
            arrayList.add(Integer.toString(1));
        }
        if (y50Var.whjgU != null) {
            arrayList.add(Integer.toString(2));
        }
        ZFJHZ41h zFJHZ41h = y50Var.UgSSdblux;
        if (!zFJHZ41h.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (y50Var.l844Z != null) {
            arrayList.add(Integer.toString(7));
        }
        ln0 ln0Var = this.QVd7WzeM;
        ln0Var.UgSSdblux = arrayList;
        ArrayList arrayList2 = new ArrayList(zFJHZ41h.QVd7WzeM);
        for (int i = 0; i < zFJHZ41h.QVd7WzeM; i++) {
            arrayList2.add((String) zFJHZ41h.UgSSdblux(i));
        }
        ln0Var.HFMOOd6dn = arrayList2;
        if (ln0Var.whjgU == null) {
            ln0Var.whjgU = c12.f6rOkeW();
        }
        return new eh0(this.ADIKda, this.AAWjF6fH, ln0Var, y50Var, this.yzolvGg);
    }

    @Override // defpackage.tg
    public final void yAWRFT8N(gi giVar) {
        this.ETXmI.yzolvGg = giVar;
    }

    @Override // defpackage.tg
    public final void yNIvh7A(m9 m9Var) {
        this.yzolvGg = m9Var;
    }
}
