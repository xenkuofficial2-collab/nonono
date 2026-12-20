package defpackage;

import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class NcSTs2 extends PoseTrack_uuDgVx {
    public final Jj0Ta0fwS ABtCvv;
    public final Jj0Ta0fwS EdgpIq;
    public boolean UhKhm3qDn;
    public OeH2scV0n w1oFEcp8;

    public NcSTs2(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, fz3a4 fz3a4Var, boolean Ads_z) {
        super(fz3a4Var, null, Ads_z, true, null, null, oeH2scV0n);
        this.w1oFEcp8 = oeH2scV0n2;
        this.UhKhm3qDn = true;
        int i = SCvPocCo.f6rOkeW;
        this.EdgpIq = new Jj0Ta0fwS(6);
        this.ABtCvv = new Jj0Ta0fwS(6);
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final void ChGta() {
        f14kZkD();
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final void Dvw0y(KeyEvent keyEvent) {
        long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
        Jj0Ta0fwS jj0Ta0fwS = this.EdgpIq;
        boolean Ads_z = false;
        if (jj0Ta0fwS.ul9uLJUM(rDKpR1) != null) {
            lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) jj0Ta0fwS.ul9uLJUM(rDKpR1);
            if (lbpc7rgt0 != null) {
                if (lbpc7rgt0.whjgU()) {
                    lbpc7rgt0.f6rOkeW(null);
                } else {
                    Ads_z = true;
                }
            }
            jj0Ta0fwS.UgSSdblux(rDKpR1);
        }
        if (Ads_z) {
            return;
        }
        this.JDp16.f6rOkeW();
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final void GzHHoVv(ve0l8Zy8R ve0l8zy8r) {
        if (this.w1oFEcp8 != null) {
            GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(7, this);
            VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
            ve0l8zy8r.ETXmI(cSlMYE7u.ezDzCv6, new mVN6m5(null, bf9bOH));
        }
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final PoseTrack_QktTpJUK VyNX2() {
        PoseTrack_ZCUPcB58w zCUPcB58w = new PoseTrack_ZCUPcB58w(2, this);
        X2nRp x2nRp = PoseTrack_xSvDYbMr.f6rOkeW;
        return new PoseTrack_QktTpJUK(null, null, null, zCUPcB58w);
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final boolean eV98xC0(KeyEvent keyEvent) {
        long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
        Skjdi skjdi = null;
        boolean Ads_z = false;
        Ads_z = false;
        if (this.w1oFEcp8 != null) {
            Jj0Ta0fwS jj0Ta0fwS = this.EdgpIq;
            if (jj0Ta0fwS.ul9uLJUM(rDKpR1) == null) {
                jj0Ta0fwS.HFMOOd6dn(rDKpR1, EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new WorkMgr_EZX81a(this, skjdi, Ads_z ? 1 : 0), 3));
                Ads_z = true;
            }
        }
        return Ads_z;
    }

    public final void f14kZkD() {
        char c;
        long j;
        long j2;
        char c2;
        Jj0Ta0fwS jj0Ta0fwS = this.EdgpIq;
        Object[] objArr = jj0Ta0fwS.ezDzCv6;
        long[] jArr = jj0Ta0fwS.f6rOkeW;
        int length = jArr.length - 2;
        char c3 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            c2 = c3;
                            ((lbPc7RGt0) objArr[(i << 3) + i3]).f6rOkeW(null);
                        } else {
                            c2 = c3;
                        }
                        j3 >>= 8;
                        i3++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c3;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        jj0Ta0fwS.f6rOkeW();
        Jj0Ta0fwS jj0Ta0fwS2 = this.ABtCvv;
        Object[] objArr2 = jj0Ta0fwS2.ezDzCv6;
        long[] jArr2 = jj0Ta0fwS2.f6rOkeW;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((EhaHd) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                }
                if (i4 == length2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        jj0Ta0fwS2.f6rOkeW();
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        f14kZkD();
    }
}
