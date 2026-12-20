package defpackage;

/* loaded from: classes.dex */
public final class KAP3mS extends z8QOJ {
    public final /* synthetic */ int AAWjF6fH;
    public final Object QVd7WzeM;

    public /* synthetic */ KAP3mS(int i, Object obj) {
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        int i = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                return ((v9ecn1GaI) obj).QsFrG();
            default:
                return ((Graphics_x1Yof7A) obj).getDensity().QsFrG();
        }
    }

    @Override // defpackage.z8QOJ
    public final int UgSSdblux() {
        int i = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                return ((v9ecn1GaI) obj).WfEYtijf();
            default:
                return ((Graphics_x1Yof7A) obj).getRoot().DeqBrqJkz.K9OlLG.ADIKda;
        }
    }

    @Override // defpackage.z8QOJ
    public float ezDzCv6(BlRTkdT blRTkdT) {
        float intBitsToFloat;
        int fOimT;
        switch (this.AAWjF6fH) {
            case 0:
                HZG6iE9 hZG6iE9 = blRTkdT.f6rOkeW;
                if (hZG6iE9 != null) {
                    return ((Number) hZG6iE9.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                v9ecn1GaI v9ecn1gai = (v9ecn1GaI) this.QVd7WzeM;
                if (v9ecn1gai.rj2oTU) {
                    return Float.NaN;
                }
                v9ecn1GaI v9ecn1gai2 = v9ecn1gai;
                while (true) {
                    Graphics_YAHK1u yAHK1u = v9ecn1gai2.O6GpiiET;
                    if (!Float.isNaN((yAHK1u == null || (fOimT = vgE25n5N.fOimT(blRTkdT, (BlRTkdT[]) yAHK1u.whjgU)) < 0) ? Float.NaN : ((float[]) yAHK1u.ezDzCv6)[fOimT])) {
                        v9ecn1gai2.vMWSEP5G(v9ecn1gai.jaf6vzc1U(), blRTkdT);
                        HCC68jVF DVehOvVpO = v9ecn1gai2.DVehOvVpO();
                        HCC68jVF DVehOvVpO2 = v9ecn1gai.DVehOvVpO();
                        switch (blRTkdT.whjgU) {
                            case 0:
                                intBitsToFloat = Float.intBitsToFloat((int) (DVehOvVpO2.HyZdy(DVehOvVpO, (Float.floatToRawIntBits(r2) & 4294967295L) | (Float.floatToRawIntBits(((int) (DVehOvVpO.K9OlLG() >> 32)) / 2.0f) << 32)) & 4294967295L));
                                break;
                            default:
                                intBitsToFloat = Float.intBitsToFloat((int) (DVehOvVpO2.HyZdy(DVehOvVpO, (Float.floatToRawIntBits(r2) << 32) | (4294967295L & Float.floatToRawIntBits(((int) (DVehOvVpO.K9OlLG() & 4294967295L)) / 2.0f))) >> 32));
                                break;
                        }
                        return intBitsToFloat;
                    }
                    v9ecn1GaI f8UnRI8 = v9ecn1gai2.f8UnRI8();
                    if (f8UnRI8 == null) {
                        v9ecn1gai2.vMWSEP5G(v9ecn1gai.jaf6vzc1U(), blRTkdT);
                        return Float.NaN;
                    }
                    v9ecn1gai2 = f8UnRI8;
                }
                break;
            default:
                return super.ezDzCv6(blRTkdT);
        }
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        int i = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                return ((v9ecn1GaI) obj).f6rOkeW();
            default:
                return ((Graphics_x1Yof7A) obj).getDensity().f6rOkeW();
        }
    }

    @Override // defpackage.z8QOJ
    public final bf7HG ul9uLJUM() {
        int i = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                return ((v9ecn1GaI) obj).getLayoutDirection();
            default:
                return ((Graphics_x1Yof7A) obj).getLayoutDirection();
        }
    }
}
