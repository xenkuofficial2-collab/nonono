package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class DvIf1cV implements SEyNH {
    public boolean AAWjF6fH;
    public hFtGNN ADIKda;
    public boolean ETXmI;
    public String HFMOOd6dn;
    public final Net_M1A8Hm7 f6rOkeW;
    public long l844Z;
    public Y9v3dfF5 pCMOplmOO;
    public final boolean[] UgSSdblux = new boolean[3];
    public final f whjgU = new f(7);
    public final f ezDzCv6 = new f(8);
    public final f ul9uLJUM = new f(6);
    public long QVd7WzeM = -9223372036854775807L;
    public final xi0 yzolvGg = new xi0();

    public DvIf1cV(Net_M1A8Hm7 m1A8Hm7) {
        this.f6rOkeW = m1A8Hm7;
    }

    public final void HFMOOd6dn(int i, int i2, long j, long j2) {
        Graphics_YAHK1u yAHK1u = (Graphics_YAHK1u) this.f6rOkeW.ETXmI;
        boolean Ads_z = true;
        if (!this.AAWjF6fH) {
            f fVar = this.whjgU;
            fVar.l844Z(i2);
            f fVar2 = this.ezDzCv6;
            fVar2.l844Z(i2);
            boolean z2 = this.AAWjF6fH;
            boolean z3 = fVar.ezDzCv6;
            if (z2) {
                if (z3) {
                    t11 nATouEU = Timeline_vOY1MgJ.nATouEU((byte[]) fVar.l844Z, 4, fVar.ul9uLJUM);
                    yAHK1u.rDKpR1(nATouEU.yzolvGg);
                    this.ADIKda.whjgU.append(nATouEU.ul9uLJUM, nATouEU);
                    fVar.f6rOkeW();
                } else if (fVar2.ezDzCv6) {
                    MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S((byte[]) fVar2.l844Z, 4, fVar2.ul9uLJUM);
                    int u7AVZt5 = cMVPZf8S.u7AVZt5();
                    cMVPZf8S.u7AVZt5();
                    cMVPZf8S.qLct9R1Ik();
                    cMVPZf8S.v1apS();
                    this.ADIKda.ezDzCv6.append(u7AVZt5, new MLInfer_cn(u7AVZt5));
                    fVar2.f6rOkeW();
                }
            } else if (z3 && fVar2.ezDzCv6) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) fVar.l844Z, fVar.ul9uLJUM));
                arrayList.add(Arrays.copyOf((byte[]) fVar2.l844Z, fVar2.ul9uLJUM));
                t11 nATouEU2 = Timeline_vOY1MgJ.nATouEU((byte[]) fVar.l844Z, 4, fVar.ul9uLJUM);
                MediaCodec_CMVPZf8S cMVPZf8S2 = new MediaCodec_CMVPZf8S((byte[]) fVar2.l844Z, 4, fVar2.ul9uLJUM);
                int u7AVZt52 = cMVPZf8S2.u7AVZt5();
                cMVPZf8S2.u7AVZt5();
                cMVPZf8S2.qLct9R1Ik();
                cMVPZf8S2.v1apS();
                MLInfer_cn cnVar = new MLInfer_cn(u7AVZt52);
                int i3 = nATouEU2.f6rOkeW;
                int i4 = nATouEU2.whjgU;
                int i5 = nATouEU2.ezDzCv6;
                byte[] bArr = q50.f6rOkeW;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
                Y9v3dfF5 y9v3dfF5 = this.pCMOplmOO;
                f32 f32Var = new f32();
                f32Var.f6rOkeW = this.HFMOOd6dn;
                f32Var.ul9uLJUM("video/mp2t");
                f32Var.l844Z("video/avc");
                f32Var.AAWjF6fH = format;
                f32Var.O6GpiiET = nATouEU2.l844Z;
                f32Var.v1apS = nATouEU2.UgSSdblux;
                f32Var.JDp16 = new ak1(nATouEU2.AAWjF6fH, nATouEU2.QVd7WzeM, nATouEU2.ETXmI, null, nATouEU2.pCMOplmOO + 8, nATouEU2.ADIKda + 8);
                f32Var.wG8XtF = nATouEU2.HFMOOd6dn;
                f32Var.VqSO4Lt = arrayList;
                int i6 = nATouEU2.yzolvGg;
                f32Var.K9OlLG = i6;
                y9v3dfF5.l844Z(new i42(f32Var));
                this.AAWjF6fH = true;
                yAHK1u.rDKpR1(i6);
                this.ADIKda.whjgU.append(nATouEU2.ul9uLJUM, nATouEU2);
                this.ADIKda.ezDzCv6.append(u7AVZt52, cnVar);
                fVar.f6rOkeW();
                fVar2.f6rOkeW();
            }
        }
        f fVar3 = this.ul9uLJUM;
        if (fVar3.l844Z(i2)) {
            int tGbU5au = Timeline_vOY1MgJ.tGbU5au(fVar3.ul9uLJUM, (byte[]) fVar3.l844Z);
            byte[] bArr2 = (byte[]) fVar3.l844Z;
            xi0 xi0Var = this.yzolvGg;
            xi0Var.nccOKIk2y(tGbU5au, bArr2);
            xi0Var.JDp16(4);
            yAHK1u.lfEweIeJ(j2, xi0Var);
        }
        hFtGNN hftgnn = this.ADIKda;
        boolean Ads_z4 = this.AAWjF6fH;
        if (hftgnn.ul9uLJUM == 9) {
            if (Ads_z4 && hftgnn.HFMOOd6dn) {
                long j3 = hftgnn.l844Z;
                int i7 = i + ((int) (j - j3));
                long j4 = hftgnn.ADIKda;
                if (j4 != -9223372036854775807L) {
                    long j5 = hftgnn.pCMOplmOO;
                    if (j3 != j5) {
                        hftgnn.f6rOkeW.ul9uLJUM(j4, hftgnn.AAWjF6fH ? 1 : 0, (int) (j3 - j5), i7, null);
                    }
                }
            }
            hftgnn.pCMOplmOO = hftgnn.l844Z;
            hftgnn.ADIKda = hftgnn.UgSSdblux;
            hftgnn.AAWjF6fH = false;
            hftgnn.HFMOOd6dn = true;
        }
        boolean z5 = hftgnn.QVd7WzeM;
        boolean z6 = hftgnn.AAWjF6fH;
        int Ads_i8 = hftgnn.ul9uLJUM;
        if (Ads_i8 != 5 && (!z5 || Ads_i8 != 1)) {
            Ads_z = false;
        }
        boolean z7 = z6 | Ads_z;
        hftgnn.AAWjF6fH = z7;
        hftgnn.ul9uLJUM = 24;
        if (z7) {
            this.ETXmI = false;
        }
    }

    public final void UgSSdblux(long j, long j2, int i) {
        if (!this.AAWjF6fH) {
            this.whjgU.ezDzCv6(i);
            this.ezDzCv6.ezDzCv6(i);
        }
        this.ul9uLJUM.ezDzCv6(i);
        hFtGNN hftgnn = this.ADIKda;
        boolean Ads_z = this.ETXmI;
        hftgnn.ul9uLJUM = i;
        hftgnn.UgSSdblux = j2;
        hftgnn.l844Z = j;
        hftgnn.QVd7WzeM = Ads_z;
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.l844Z = 0L;
        this.ETXmI = false;
        this.QVd7WzeM = -9223372036854775807L;
        Timeline_vOY1MgJ.krCyMP(this.UgSSdblux);
        this.whjgU.f6rOkeW();
        this.ezDzCv6.f6rOkeW();
        this.ul9uLJUM.f6rOkeW();
        ((Graphics_YAHK1u) this.f6rOkeW.ETXmI).j8bBm6Bc(0);
        hFtGNN hftgnn = this.ADIKda;
        if (hftgnn != null) {
            hftgnn.HFMOOd6dn = false;
        }
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.HFMOOd6dn = (String) skK71T.l844Z;
        skK71T.whjgU();
        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 2);
        this.pCMOplmOO = l844Z;
        this.ADIKda = new hFtGNN(l844Z);
        this.f6rOkeW.QVd7WzeM(edfwaj, skK71T);
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.QVd7WzeM = j;
        int i2 = i & 2;
        this.ETXmI = (i2 != 0) | this.ETXmI;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        f fVar;
        f fVar2;
        f fVar3;
        int i;
        int i2;
        this.pCMOplmOO.getClass();
        String str = to0.f6rOkeW;
        int i3 = xi0Var.whjgU;
        int i4 = xi0Var.ezDzCv6;
        byte[] bArr = xi0Var.f6rOkeW;
        this.l844Z += xi0Var.wG8XtF();
        this.pCMOplmOO.whjgU(xi0Var.wG8XtF(), xi0Var);
        while (true) {
            int RJNeFuOXC = Timeline_vOY1MgJ.RJNeFuOXC(bArr, i3, i4, this.UgSSdblux);
            fVar = this.ul9uLJUM;
            fVar2 = this.ezDzCv6;
            fVar3 = this.whjgU;
            if (RJNeFuOXC == i4) {
                break;
            }
            int i5 = bArr[RJNeFuOXC + 3] & 31;
            int i6 = 3;
            if (RJNeFuOXC > 0) {
                i = RJNeFuOXC - 1;
                if (bArr[i] == 0) {
                    i6 = 4;
                    int i7 = i6;
                    i2 = i - i3;
                    if (i2 > 0) {
                        if (!this.AAWjF6fH) {
                            fVar3.ul9uLJUM(bArr, i3, i);
                            fVar2.ul9uLJUM(bArr, i3, i);
                        }
                        fVar.ul9uLJUM(bArr, i3, i);
                    }
                    int Ads_i8 = i4 - i;
                    long j = this.l844Z - Ads_i8;
                    HFMOOd6dn(Ads_i8, i2 >= 0 ? -i2 : 0, j, this.QVd7WzeM);
                    UgSSdblux(j, this.QVd7WzeM, i5);
                    i3 = i + i7;
                }
            }
            i = RJNeFuOXC;
            int i72 = i6;
            i2 = i - i3;
            if (i2 > 0) {
            }
            int i82 = i4 - i;
            long j2 = this.l844Z - i82;
            HFMOOd6dn(i82, i2 >= 0 ? -i2 : 0, j2, this.QVd7WzeM);
            UgSSdblux(j2, this.QVd7WzeM, i5);
            i3 = i + i72;
        }
        if (!this.AAWjF6fH) {
            fVar3.ul9uLJUM(bArr, i3, i4);
            fVar2.ul9uLJUM(bArr, i3, i4);
        }
        fVar.ul9uLJUM(bArr, i3, i4);
    }

    @Override // defpackage.SEyNH
    public final void yzolvGg() {
        this.pCMOplmOO.getClass();
        String str = to0.f6rOkeW;
        ((Graphics_YAHK1u) this.f6rOkeW.ETXmI).j8bBm6Bc(0);
        HFMOOd6dn(0, 0, this.l844Z, this.QVd7WzeM);
        UgSSdblux(this.l844Z, this.QVd7WzeM, 9);
        HFMOOd6dn(0, 0, this.l844Z, this.QVd7WzeM);
    }
}
