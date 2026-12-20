package defpackage;

import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final /* synthetic */ class kr implements Runnable {
    public final /* synthetic */ UI_pr AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ kr(UI_pr prVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = prVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        UI_pr prVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                Graphics_cr crVar = prVar.wZgCypW;
                if (crVar != null) {
                    crVar.l844Z();
                    break;
                }
                break;
            case 1:
                Graphics_cr crVar2 = prVar.wZgCypW;
                if (crVar2 != null) {
                    crVar2.QVd7WzeM();
                    break;
                }
                break;
            case 2:
                Graphics_cr crVar3 = prVar.wZgCypW;
                if (crVar3 != null) {
                    crVar3.pCMOplmOO();
                    break;
                }
                break;
            case 3:
                Graphics_cr crVar4 = prVar.wZgCypW;
                if (crVar4 != null) {
                    crVar4.UgSSdblux();
                    break;
                }
                break;
            case 4:
                Graphics_cr crVar5 = prVar.wZgCypW;
                if (crVar5 != null) {
                    crVar5.HFMOOd6dn();
                    break;
                }
                break;
            case 5:
                Graphics_cr crVar6 = prVar.wZgCypW;
                if (crVar6 != null) {
                    br brVar = crVar6.yzolvGg;
                    brVar.QVd7WzeM = false;
                    oj0 oj0Var = UI_d22.ETXmI;
                    oj0Var.removeCallbacks(brVar);
                    oj0Var.postDelayed(brVar, 250L);
                    oj0Var.post(new UI_yq(crVar6, 0));
                    break;
                }
                break;
            case 6:
                Graphics_cr crVar7 = prVar.wZgCypW;
                if (crVar7 != null) {
                    crVar7.ADIKda();
                    break;
                }
                break;
            default:
                jr jrVar = prVar.AAWjF6fH;
                boolean Ads_z = jrVar.l844Z;
                float f = TimelineKeyframeEngine.ezDzCv6;
                float f2 = Ads_z ? 0.0f : jrVar.UgSSdblux;
                if (jrVar.ezDzCv6) {
                    f = f2;
                }
                rs rsVar = prVar.VqSO4Lt;
                if (rsVar == null) {
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn("Trying to set volume before player Net_is initialized.");
                    break;
                } else {
                    try {
                        ry1 ry1Var = rsVar.wZgCypW;
                        if (ry1Var != null) {
                            ry1Var.QVd7WzeM.whjgU();
                            ry1Var.AAWjF6fH.zPZt4ZDH(f);
                            break;
                        }
                    } catch (IOException unused) {
                        int i3 = s90.whjgU;
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                break;
        }
    }
}
