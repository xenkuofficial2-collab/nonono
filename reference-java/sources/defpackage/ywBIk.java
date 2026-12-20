package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ywBIk implements OeH2scV0n {
    public final /* synthetic */ WorkMgr_xPpWBp AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ ywBIk(WorkMgr_xPpWBp xppwbp, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = xppwbp;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        float f = TimelineKeyframeEngine.ezDzCv6;
        WorkMgr_xPpWBp xppwbp = this.AAWjF6fH;
        switch (i) {
            case 0:
                Object value = ((DataModel_V5wTnZ) xppwbp.ETXmI).getValue();
                if (value != null) {
                    return value;
                }
                float HFMOOd6dn = ((DataModel_j7erPF) xppwbp.AAWjF6fH).HFMOOd6dn();
                boolean isNaN = Float.isNaN(HFMOOd6dn);
                DataModel_V5wTnZ v5wTnZ = (DataModel_V5wTnZ) xppwbp.HFMOOd6dn;
                return !isNaN ? xppwbp.ezDzCv6(HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, v5wTnZ.getValue()) : v5wTnZ.getValue();
            case 1:
                Object value2 = ((DataModel_V5wTnZ) xppwbp.ETXmI).getValue();
                if (value2 != null) {
                    return value2;
                }
                float HFMOOd6dn2 = ((DataModel_j7erPF) xppwbp.AAWjF6fH).HFMOOd6dn();
                boolean isNaN2 = Float.isNaN(HFMOOd6dn2);
                DataModel_V5wTnZ v5wTnZ2 = (DataModel_V5wTnZ) xppwbp.HFMOOd6dn;
                if (isNaN2) {
                    return v5wTnZ2.getValue();
                }
                Object value3 = v5wTnZ2.getValue();
                jwwjB UgSSdblux = xppwbp.UgSSdblux();
                float ul9uLJUM = UgSSdblux.ul9uLJUM(value3);
                if (ul9uLJUM != HFMOOd6dn2 && !Float.isNaN(ul9uLJUM)) {
                    if (ul9uLJUM < HFMOOd6dn2) {
                        Object whjgU = UgSSdblux.whjgU(HFMOOd6dn2, true);
                        if (whjgU != null) {
                            return whjgU;
                        }
                    } else {
                        Object whjgU2 = UgSSdblux.whjgU(HFMOOd6dn2, false);
                        if (whjgU2 != null) {
                            return whjgU2;
                        }
                    }
                }
                return value3;
            case 2:
                float ul9uLJUM2 = xppwbp.UgSSdblux().ul9uLJUM(((DataModel_V5wTnZ) xppwbp.HFMOOd6dn).getValue());
                float ul9uLJUM3 = xppwbp.UgSSdblux().ul9uLJUM(((RYpepIW) xppwbp.ADIKda).getValue()) - ul9uLJUM2;
                float abs = Math.abs(ul9uLJUM3);
                if (!Float.isNaN(abs) && abs > 1.0E-6f) {
                    float VqSO4Lt = (xppwbp.VqSO4Lt() - ul9uLJUM2) / ul9uLJUM3;
                    if (VqSO4Lt >= 1.0E-6f) {
                        if (VqSO4Lt <= 0.999999f) {
                            f = VqSO4Lt;
                        }
                    }
                    return Float.valueOf(f);
                }
                f = 1.0f;
                return Float.valueOf(f);
            case 3:
                return xppwbp.UgSSdblux();
            default:
                return new DataModel_yluye(xppwbp.UgSSdblux(), ((RYpepIW) xppwbp.pCMOplmOO).getValue());
        }
    }
}
