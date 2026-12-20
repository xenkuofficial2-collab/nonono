package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class I8J7CW implements SEyNH {
    public long ETXmI;
    public Y9v3dfF5 ezDzCv6;
    public final Net_M1A8Hm7 f6rOkeW;
    public boolean l844Z;
    public AvF8OGqr ul9uLJUM;
    public String whjgU;
    public final boolean[] UgSSdblux = new boolean[3];
    public final f HFMOOd6dn = new f(32);
    public final f pCMOplmOO = new f(33);
    public final f ADIKda = new f(34);
    public final f AAWjF6fH = new f(39);
    public final f QVd7WzeM = new f(40);
    public long yzolvGg = -9223372036854775807L;
    public final xi0 LyrUgTu = new xi0();

    public I8J7CW(Net_M1A8Hm7 m1A8Hm7) {
        this.f6rOkeW = m1A8Hm7;
    }

    public final void HFMOOd6dn(byte[] bArr, int i, int i2) {
        AvF8OGqr avF8OGqr = this.ul9uLJUM;
        if (avF8OGqr.UgSSdblux) {
            int i3 = avF8OGqr.ul9uLJUM;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                avF8OGqr.HFMOOd6dn = (bArr[i4] & 128) != 0;
                avF8OGqr.UgSSdblux = false;
            } else {
                avF8OGqr.ul9uLJUM = (i2 - i) + i3;
            }
        }
        if (!this.l844Z) {
            this.HFMOOd6dn.ul9uLJUM(bArr, i, i2);
            this.pCMOplmOO.ul9uLJUM(bArr, i, i2);
            this.ADIKda.ul9uLJUM(bArr, i, i2);
        }
        this.AAWjF6fH.ul9uLJUM(bArr, i, i2);
        this.QVd7WzeM.ul9uLJUM(bArr, i, i2);
    }

    public final void UgSSdblux(int i, int i2, long j, long j2) {
        AvF8OGqr avF8OGqr = this.ul9uLJUM;
        boolean Ads_z = this.l844Z;
        avF8OGqr.HFMOOd6dn = false;
        avF8OGqr.pCMOplmOO = false;
        avF8OGqr.l844Z = j2;
        avF8OGqr.ul9uLJUM = 0;
        avF8OGqr.whjgU = j;
        if (i2 >= 32 && i2 != 40) {
            if (avF8OGqr.ADIKda && !avF8OGqr.AAWjF6fH) {
                if (Ads_z) {
                    avF8OGqr.f6rOkeW(i);
                }
                avF8OGqr.ADIKda = false;
            }
            if (i2 <= 35 || i2 == 39) {
                avF8OGqr.pCMOplmOO = !avF8OGqr.AAWjF6fH;
                avF8OGqr.AAWjF6fH = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        avF8OGqr.ezDzCv6 = z2;
        avF8OGqr.UgSSdblux = z2 || i2 <= 9;
        if (!this.l844Z) {
            this.HFMOOd6dn.ezDzCv6(i2);
            this.pCMOplmOO.ezDzCv6(i2);
            this.ADIKda.ezDzCv6(i2);
        }
        this.AAWjF6fH.ezDzCv6(i2);
        this.QVd7WzeM.ezDzCv6(i2);
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.ETXmI = 0L;
        this.yzolvGg = -9223372036854775807L;
        Timeline_vOY1MgJ.krCyMP(this.UgSSdblux);
        this.HFMOOd6dn.f6rOkeW();
        this.pCMOplmOO.f6rOkeW();
        this.ADIKda.f6rOkeW();
        this.AAWjF6fH.f6rOkeW();
        this.QVd7WzeM.f6rOkeW();
        ((Graphics_YAHK1u) this.f6rOkeW.ETXmI).j8bBm6Bc(0);
        AvF8OGqr avF8OGqr = this.ul9uLJUM;
        if (avF8OGqr != null) {
            avF8OGqr.UgSSdblux = false;
            avF8OGqr.HFMOOd6dn = false;
            avF8OGqr.pCMOplmOO = false;
            avF8OGqr.ADIKda = false;
            avF8OGqr.AAWjF6fH = false;
        }
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.whjgU = (String) skK71T.l844Z;
        skK71T.whjgU();
        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 2);
        this.ezDzCv6 = l844Z;
        this.ul9uLJUM = new AvF8OGqr(l844Z);
        this.f6rOkeW.QVd7WzeM(edfwaj, skK71T);
    }

    public final void pCMOplmOO(int i, int i2, long j, long j2) {
        Graphics_YAHK1u yAHK1u = (Graphics_YAHK1u) this.f6rOkeW.ETXmI;
        AvF8OGqr avF8OGqr = this.ul9uLJUM;
        boolean Ads_z = this.l844Z;
        if (avF8OGqr.AAWjF6fH && avF8OGqr.HFMOOd6dn) {
            avF8OGqr.yzolvGg = avF8OGqr.ezDzCv6;
            avF8OGqr.AAWjF6fH = false;
        } else if (avF8OGqr.pCMOplmOO || avF8OGqr.HFMOOd6dn) {
            if (Ads_z && avF8OGqr.ADIKda) {
                avF8OGqr.f6rOkeW(i + ((int) (j - avF8OGqr.whjgU)));
            }
            avF8OGqr.QVd7WzeM = avF8OGqr.whjgU;
            avF8OGqr.ETXmI = avF8OGqr.l844Z;
            avF8OGqr.yzolvGg = avF8OGqr.ezDzCv6;
            avF8OGqr.ADIKda = true;
        }
        if (!this.l844Z) {
            f fVar = this.HFMOOd6dn;
            fVar.l844Z(i2);
            f fVar2 = this.pCMOplmOO;
            fVar2.l844Z(i2);
            f fVar3 = this.ADIKda;
            fVar3.l844Z(i2);
            if (fVar.ezDzCv6 && fVar2.ezDzCv6 && fVar3.ezDzCv6) {
                String str = this.whjgU;
                int i3 = fVar.ul9uLJUM;
                byte[] bArr = new byte[fVar2.ul9uLJUM + i3 + fVar3.ul9uLJUM];
                System.arraycopy((byte[]) fVar.l844Z, 0, bArr, 0, i3);
                System.arraycopy((byte[]) fVar2.l844Z, 0, bArr, fVar.ul9uLJUM, fVar2.ul9uLJUM);
                System.arraycopy((byte[]) fVar3.l844Z, 0, bArr, fVar.ul9uLJUM + fVar2.ul9uLJUM, fVar3.ul9uLJUM);
                String str2 = null;
                tz0 JYycKj = Timeline_vOY1MgJ.JYycKj((byte[]) fVar2.l844Z, 3, fVar2.ul9uLJUM, null);
                xx0 xx0Var = JYycKj.whjgU;
                if (xx0Var != null) {
                    int i4 = xx0Var.UgSSdblux;
                    int[] iArr = xx0Var.l844Z;
                    int i5 = xx0Var.ul9uLJUM;
                    str2 = q50.f6rOkeW(xx0Var.f6rOkeW, xx0Var.whjgU, xx0Var.ezDzCv6, i5, iArr, i4);
                }
                f32 f32Var = new f32();
                f32Var.f6rOkeW = str;
                f32Var.ul9uLJUM("video/mp2t");
                f32Var.l844Z("video/hevc");
                f32Var.AAWjF6fH = str2;
                f32Var.O6GpiiET = JYycKj.l844Z;
                f32Var.v1apS = JYycKj.UgSSdblux;
                f32Var.LjzdkTaiR = JYycKj.HFMOOd6dn;
                f32Var.kYyJL6z = JYycKj.pCMOplmOO;
                f32Var.JDp16 = new ak1(JYycKj.QVd7WzeM, JYycKj.ETXmI, JYycKj.yzolvGg, null, JYycKj.ezDzCv6 + 8, JYycKj.ul9uLJUM + 8);
                f32Var.wG8XtF = JYycKj.ADIKda;
                f32Var.K9OlLG = JYycKj.AAWjF6fH;
                f32Var.rDKpR1 = JYycKj.f6rOkeW + 1;
                f32Var.VqSO4Lt = Collections.singletonList(bArr);
                i42 i42Var = new i42(f32Var);
                this.ezDzCv6.l844Z(i42Var);
                int i6 = i42Var.VqSO4Lt;
                PoseTrack_ATPsxy9L.QsFrG(i6 != -1);
                yAHK1u.rDKpR1(i6);
                this.l844Z = true;
            }
        }
        f fVar4 = this.AAWjF6fH;
        boolean l844Z = fVar4.l844Z(i2);
        xi0 xi0Var = this.LyrUgTu;
        if (l844Z) {
            xi0Var.nccOKIk2y(Timeline_vOY1MgJ.tGbU5au(fVar4.ul9uLJUM, (byte[]) fVar4.l844Z), (byte[]) fVar4.l844Z);
            xi0Var.lfEweIeJ(5);
            yAHK1u.lfEweIeJ(j2, xi0Var);
        }
        f fVar5 = this.QVd7WzeM;
        if (fVar5.l844Z(i2)) {
            xi0Var.nccOKIk2y(Timeline_vOY1MgJ.tGbU5au(fVar5.ul9uLJUM, (byte[]) fVar5.l844Z), (byte[]) fVar5.l844Z);
            xi0Var.lfEweIeJ(5);
            yAHK1u.lfEweIeJ(j2, xi0Var);
        }
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.yzolvGg = j;
    }

    @Override // defpackage.SEyNH
    public final void whjgU(xi0 xi0Var) {
        this.ezDzCv6.getClass();
        String str = to0.f6rOkeW;
        while (xi0Var.wG8XtF() > 0) {
            int i = xi0Var.whjgU;
            int i2 = xi0Var.ezDzCv6;
            byte[] bArr = xi0Var.f6rOkeW;
            this.ETXmI += xi0Var.wG8XtF();
            this.ezDzCv6.whjgU(xi0Var.wG8XtF(), xi0Var);
            while (i < i2) {
                int RJNeFuOXC = Timeline_vOY1MgJ.RJNeFuOXC(bArr, i, i2, this.UgSSdblux);
                if (RJNeFuOXC == i2) {
                    HFMOOd6dn(bArr, i, i2);
                    return;
                }
                int i3 = bArr[RJNeFuOXC + 3] & 126;
                int i4 = 3;
                if (RJNeFuOXC > 0) {
                    int i5 = RJNeFuOXC - 1;
                    if (bArr[i5] == 0) {
                        i4 = 4;
                        RJNeFuOXC = i5;
                    }
                }
                int i6 = RJNeFuOXC - i;
                if (i6 > 0) {
                    HFMOOd6dn(bArr, i, RJNeFuOXC);
                }
                int i7 = i2 - RJNeFuOXC;
                long j = this.ETXmI - i7;
                pCMOplmOO(i7, i6 < 0 ? -i6 : 0, j, this.yzolvGg);
                UgSSdblux(i7, i3 >> 1, j, this.yzolvGg);
                i = RJNeFuOXC + i4;
            }
        }
    }

    @Override // defpackage.SEyNH
    public final void yzolvGg() {
        this.ezDzCv6.getClass();
        String str = to0.f6rOkeW;
        ((Graphics_YAHK1u) this.f6rOkeW.ETXmI).j8bBm6Bc(0);
        pCMOplmOO(0, 0, this.ETXmI, this.yzolvGg);
        UgSSdblux(0, 48, this.ETXmI, this.yzolvGg);
    }
}
