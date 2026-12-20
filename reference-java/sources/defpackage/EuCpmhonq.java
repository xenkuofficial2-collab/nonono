package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class EuCpmhonq implements OeH2scV0n {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;

    public /* synthetic */ EuCpmhonq(dLG4I dlg4i, Model3D_eCfmV ecfmv, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = ecfmv;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Model3D_eCfmV ecfmv = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                dlg4i.invoke(ecfmv.jdqpC(null));
                break;
            case 1:
                List list = ecfmv.ul9uLJUM.ADIKda;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((kwxop) it.next()).f6rOkeW);
                }
                dlg4i.invoke(ecfmv.oi1me3gJ(arrayList, "metal"));
                break;
            case 2:
                for (String str : ecfmv.ul9uLJUM.LjzdkTaiR.keySet()) {
                    str.getClass();
                    if (ecfmv.ul9uLJUM.LjzdkTaiR.containsKey(str)) {
                        ecfmv = ecfmv.IexGxNR(str, TimelineKeyframeEngine.ezDzCv6);
                    }
                }
                dlg4i.invoke(ecfmv);
                break;
            default:
                for (String str2 : ecfmv.ul9uLJUM.rGxYDgGQl.keySet()) {
                    str2.getClass();
                    ecfmv = ecfmv.rDKpR1(str2, new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6));
                }
                dlg4i.invoke(ecfmv);
                break;
        }
        return rHta768t;
    }
}
