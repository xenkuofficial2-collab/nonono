package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class Graphics_pwKfuf extends HFpdsL3qz {
    public long AAWjF6fH;
    public final DataModel_V5wTnZ ADIKda;
    public float ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public float QVd7WzeM;
    public OeH2scV0n UgSSdblux;
    public String ezDzCv6;
    public final EGmKs l844Z;
    public Graphics_AWCbWhO pCMOplmOO;
    public boolean ul9uLJUM;
    public final ejyIx whjgU;
    public final IJwTWa yzolvGg;

    public Graphics_pwKfuf(ejyIx ejyix) {
        this.whjgU = ejyix;
        ejyix.ADIKda = new IJwTWa(this, 0);
        this.ezDzCv6 = "";
        this.ul9uLJUM = true;
        EGmKs eGmKs = new EGmKs();
        eGmKs.f6rOkeW = 0L;
        eGmKs.whjgU = 0;
        eGmKs.l844Z = new IPZeZUvD1();
        this.l844Z = eGmKs;
        this.UgSSdblux = KJ6awnFR5.wG8XtF;
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(new gGXc3OEx(0L));
        this.AAWjF6fH = 9205357640488583168L;
        this.QVd7WzeM = 1.0f;
        this.ETXmI = 1.0f;
        this.yzolvGg = new IJwTWa(this, 1);
    }

    @Override // defpackage.HFpdsL3qz
    public final void f6rOkeW(GH189hEdB gH189hEdB) {
        l844Z(gH189hEdB, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r3 != (r8 == null ? r8.f6rOkeW() : 0)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0113, code lost:
    
        if (r9.whjgU == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l844Z(GH189hEdB gH189hEdB, float f, pI9VjHN pi9vjhn) {
        int i;
        boolean Ads_z;
        EGmKs eGmKs;
        Graphics_AWCbWhO aWCbWhO;
        Graphics_d1CbL d1cbl;
        char c;
        long j;
        pI9VjHN pi9vjhn2;
        Graphics_d1CbL d1cbl2;
        int i2;
        int i3;
        ejyIx ejyix = this.whjgU;
        boolean z2 = ejyix.ul9uLJUM;
        DataModel_V5wTnZ v5wTnZ = this.HFMOOd6dn;
        if (z2 && ejyix.l844Z != 16) {
            pI9VjHN pi9vjhn3 = (pI9VjHN) v5wTnZ.getValue();
            int i4 = eYdkT.f6rOkeW;
            if (!(pi9vjhn3 instanceof Graphics_AWCbWhO) ? pi9vjhn3 == null : !((i3 = ((Graphics_AWCbWhO) pi9vjhn3).ezDzCv6) != 5 && i3 != 3)) {
                if (!(pi9vjhn instanceof Graphics_AWCbWhO) ? pi9vjhn == null : !((i2 = ((Graphics_AWCbWhO) pi9vjhn).ezDzCv6) != 5 && i2 != 3)) {
                    i = 1;
                    Ads_z = this.ul9uLJUM;
                    eGmKs = this.l844Z;
                    if (!Ads_z && gGXc3OEx.f6rOkeW(this.AAWjF6fH, gH189hEdB.l844Z())) {
                        Graphics_d1CbL d1cbl3 = (Graphics_d1CbL) eGmKs.ezDzCv6;
                    }
                    if (i != 1) {
                        long j2 = ejyix.l844Z;
                        int i5 = eYdkT.f6rOkeW;
                        if (FLGa5.l844Z(j2) != 1.0f) {
                            j2 = FLGa5.ezDzCv6(j2, 1.0f);
                        }
                        aWCbWhO = new Graphics_AWCbWhO(j2, 5);
                    } else {
                        aWCbWhO = null;
                    }
                    this.pCMOplmOO = aWCbWhO;
                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                    DataModel_V5wTnZ v5wTnZ2 = this.ADIKda;
                    this.QVd7WzeM = intBitsToFloat / Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ2.getValue()).f6rOkeW >> 32));
                    this.ETXmI = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ2.getValue()).f6rOkeW & 4294967295L));
                    long ceil = (((int) Math.ceil(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) << 32) | (((int) Math.ceil(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L);
                    bf7HG layoutDirection = gH189hEdB.getLayoutDirection();
                    d1cbl = (Graphics_d1CbL) eGmKs.ezDzCv6;
                    Graphics_YU2hfiI yU2hfiI = (Graphics_YU2hfiI) eGmKs.ul9uLJUM;
                    if (d1cbl != null || yU2hfiI == null) {
                        c = ' ';
                        j = 4294967295L;
                    } else {
                        int i6 = (int) (ceil >> 32);
                        Bitmap bitmap = d1cbl.f6rOkeW;
                        c = ' ';
                        j = 4294967295L;
                        if (i6 <= bitmap.getWidth()) {
                            if (((int) (ceil & 4294967295L)) <= bitmap.getHeight()) {
                            }
                        }
                    }
                    d1cbl = EffectDef_a21.ETXmI((int) (ceil >> c), (int) (ceil & j), i);
                    yU2hfiI = EffectDef_b22.ezDzCv6(d1cbl);
                    eGmKs.ezDzCv6 = d1cbl;
                    eGmKs.ul9uLJUM = yU2hfiI;
                    eGmKs.whjgU = i;
                    eGmKs.f6rOkeW = ceil;
                    IPZeZUvD1 iPZeZUvD1 = (IPZeZUvD1) eGmKs.l844Z;
                    long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(ceil);
                    pUn1Sv9b pun1sv9b = iPZeZUvD1.ADIKda;
                    RIs4oPKOG rIs4oPKOG = pun1sv9b.f6rOkeW;
                    bf7HG bf7hg = pun1sv9b.whjgU;
                    aj7olK aj7olk = pun1sv9b.ezDzCv6;
                    Graphics_YU2hfiI yU2hfiI2 = yU2hfiI;
                    long j3 = pun1sv9b.ul9uLJUM;
                    pun1sv9b.f6rOkeW = gH189hEdB;
                    pun1sv9b.whjgU = layoutDirection;
                    pun1sv9b.ezDzCv6 = yU2hfiI2;
                    pun1sv9b.ul9uLJUM = w1oFEcp8;
                    yU2hfiI2.HFMOOd6dn();
                    GH189hEdB.IexGxNR(iPZeZUvD1, FLGa5.whjgU, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, 62);
                    this.yzolvGg.invoke(iPZeZUvD1);
                    yU2hfiI2.VqSO4Lt();
                    pUn1Sv9b pun1sv9b2 = iPZeZUvD1.ADIKda;
                    pun1sv9b2.f6rOkeW = rIs4oPKOG;
                    pun1sv9b2.whjgU = bf7hg;
                    pun1sv9b2.ezDzCv6 = aj7olk;
                    pun1sv9b2.ul9uLJUM = j3;
                    d1cbl.f6rOkeW.prepareToDraw();
                    this.ul9uLJUM = false;
                    this.AAWjF6fH = gH189hEdB.l844Z();
                    if (pi9vjhn == null) {
                        pi9vjhn2 = pi9vjhn;
                    } else {
                        pi9vjhn2 = ((pI9VjHN) v5wTnZ.getValue()) != null ? (pI9VjHN) v5wTnZ.getValue() : this.pCMOplmOO;
                    }
                    d1cbl2 = (Graphics_d1CbL) eGmKs.ezDzCv6;
                    if (d1cbl2 == null) {
                        C7CkTP.whjgU("drawCachedImage must be invoked first before attempting to draw the result into another destination");
                    }
                    GH189hEdB.rinpGNjq6(gH189hEdB, d1cbl2, 0L, eGmKs.f6rOkeW, 0L, 0L, f, pi9vjhn2, 0, 858);
                }
            }
        }
        i = 0;
        Ads_z = this.ul9uLJUM;
        eGmKs = this.l844Z;
        if (!Ads_z) {
            Graphics_d1CbL d1cbl32 = (Graphics_d1CbL) eGmKs.ezDzCv6;
        }
        if (i != 1) {
        }
        this.pCMOplmOO = aWCbWhO;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
        DataModel_V5wTnZ v5wTnZ22 = this.ADIKda;
        this.QVd7WzeM = intBitsToFloat2 / Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ22.getValue()).f6rOkeW >> 32));
        this.ETXmI = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ22.getValue()).f6rOkeW & 4294967295L));
        long ceil2 = (((int) Math.ceil(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) << 32) | (((int) Math.ceil(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L);
        bf7HG layoutDirection2 = gH189hEdB.getLayoutDirection();
        d1cbl = (Graphics_d1CbL) eGmKs.ezDzCv6;
        Graphics_YU2hfiI yU2hfiI3 = (Graphics_YU2hfiI) eGmKs.ul9uLJUM;
        if (d1cbl != null) {
        }
        c = ' ';
        j = 4294967295L;
        d1cbl = EffectDef_a21.ETXmI((int) (ceil2 >> c), (int) (ceil2 & j), i);
        yU2hfiI3 = EffectDef_b22.ezDzCv6(d1cbl);
        eGmKs.ezDzCv6 = d1cbl;
        eGmKs.ul9uLJUM = yU2hfiI3;
        eGmKs.whjgU = i;
        eGmKs.f6rOkeW = ceil2;
        IPZeZUvD1 iPZeZUvD12 = (IPZeZUvD1) eGmKs.l844Z;
        long w1oFEcp82 = EffectDef_VVuLd.w1oFEcp8(ceil2);
        pUn1Sv9b pun1sv9b3 = iPZeZUvD12.ADIKda;
        RIs4oPKOG rIs4oPKOG2 = pun1sv9b3.f6rOkeW;
        bf7HG bf7hg2 = pun1sv9b3.whjgU;
        aj7olK aj7olk2 = pun1sv9b3.ezDzCv6;
        Graphics_YU2hfiI yU2hfiI22 = yU2hfiI3;
        long j32 = pun1sv9b3.ul9uLJUM;
        pun1sv9b3.f6rOkeW = gH189hEdB;
        pun1sv9b3.whjgU = layoutDirection2;
        pun1sv9b3.ezDzCv6 = yU2hfiI22;
        pun1sv9b3.ul9uLJUM = w1oFEcp82;
        yU2hfiI22.HFMOOd6dn();
        GH189hEdB.IexGxNR(iPZeZUvD12, FLGa5.whjgU, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, 62);
        this.yzolvGg.invoke(iPZeZUvD12);
        yU2hfiI22.VqSO4Lt();
        pUn1Sv9b pun1sv9b22 = iPZeZUvD12.ADIKda;
        pun1sv9b22.f6rOkeW = rIs4oPKOG2;
        pun1sv9b22.whjgU = bf7hg2;
        pun1sv9b22.ezDzCv6 = aj7olk2;
        pun1sv9b22.ul9uLJUM = j32;
        d1cbl.f6rOkeW.prepareToDraw();
        this.ul9uLJUM = false;
        this.AAWjF6fH = gH189hEdB.l844Z();
        if (pi9vjhn == null) {
        }
        d1cbl2 = (Graphics_d1CbL) eGmKs.ezDzCv6;
        if (d1cbl2 == null) {
        }
        GH189hEdB.rinpGNjq6(gH189hEdB, d1cbl2, 0L, eGmKs.f6rOkeW, 0L, 0L, f, pi9vjhn2, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.ezDzCv6);
        sb.append("\n\tviewportWidth: ");
        DataModel_V5wTnZ v5wTnZ = this.ADIKda;
        sb.append(Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ.getValue()).f6rOkeW >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((gGXc3OEx) v5wTnZ.getValue()).f6rOkeW & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
