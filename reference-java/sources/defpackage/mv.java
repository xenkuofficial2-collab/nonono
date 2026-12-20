package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class mv implements zv {
    public double HFMOOd6dn;
    public double UgSSdblux;
    public float[] ezDzCv6;
    public final float[] f6rOkeW;
    public double l844Z;
    public final /* synthetic */ ow pCMOplmOO;
    public float[] ul9uLJUM;
    public float[] whjgU;

    public mv(ow owVar) {
        this.pCMOplmOO = owVar;
        int i = owVar.pCMOplmOO;
        this.f6rOkeW = new float[i];
        int i2 = i * owVar.whjgU;
        this.whjgU = new float[i2];
        this.ezDzCv6 = new float[i2];
        this.ul9uLJUM = new float[i2];
    }

    @Override // defpackage.zv
    public final void AAWjF6fH() {
        this.HFMOOd6dn = this.l844Z;
    }

    @Override // defpackage.zv
    public final void ADIKda(ByteBuffer byteBuffer, int i) {
        ow owVar = this.pCMOplmOO;
        byteBuffer.asFloatBuffer().get(this.whjgU, owVar.AAWjF6fH * owVar.whjgU, i / 4);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.zv
    public final void ETXmI(int i, int i2) {
        int i3;
        int i4 = 0;
        while (true) {
            ow owVar = this.pCMOplmOO;
            if (i4 >= owVar.pCMOplmOO / i2) {
                return;
            }
            double d = 0.0d;
            int i5 = 0;
            while (true) {
                i3 = owVar.whjgU * i2;
                if (i5 < i3) {
                    d += this.whjgU[H6OWkXZ5h.l844Z(i4, i3, UI_r6 * i, i5)];
                    i5++;
                }
            }
            this.f6rOkeW[i4] = (float) (d / i3);
            i4++;
        }
    }

    @Override // defpackage.zv
    public final void HFMOOd6dn(int i) {
        this.ul9uLJUM = qLct9R1Ik(this.pCMOplmOO.ETXmI, i, this.ul9uLJUM);
    }

    @Override // defpackage.zv
    public final int K9OlLG(int i, int i2) {
        return whjgU(0, i, i2, this.f6rOkeW);
    }

    @Override // defpackage.zv
    public final /* synthetic */ Object LjzdkTaiR() {
        return this.whjgU;
    }

    @Override // defpackage.zv
    public final /* synthetic */ Object LyrUgTu() {
        return this.ezDzCv6;
    }

    @Override // defpackage.zv
    public final void QVd7WzeM(int i, int i2, int i3, int i4, int i5) {
        float[] fArr = this.ezDzCv6;
        float[] fArr2 = this.whjgU;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int Ads_i8 = (i5 * i2) + i6;
            int UI_i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                fArr[UI_i9] = ((fArr2[Ads_i8] * i10) + (fArr2[i7] * (i - i10))) / i;
                UI_i9 += i2;
                i7 += i2;
                Ads_i8 += i2;
            }
        }
    }

    @Override // defpackage.zv
    public final boolean UgSSdblux() {
        double d = this.l844Z;
        return d != 0.0d && this.pCMOplmOO.K9OlLG != 0 && this.UgSSdblux <= d * 3.0d && d + d > this.HFMOOd6dn * 3.0d;
    }

    @Override // defpackage.zv
    public final /* synthetic */ Object VqSO4Lt() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.zv
    public final void ezDzCv6(int i) {
        this.whjgU = qLct9R1Ik(this.pCMOplmOO.AAWjF6fH, i, this.whjgU);
    }

    @Override // defpackage.zv
    public final int f6rOkeW() {
        return 4;
    }

    @Override // defpackage.zv
    public final void l844Z() {
        this.HFMOOd6dn = 0.0d;
        this.l844Z = 0.0d;
        this.UgSSdblux = 0.0d;
    }

    @Override // defpackage.zv
    public final void pCMOplmOO(ByteBuffer byteBuffer, int i) {
        ow owVar = this.pCMOplmOO;
        byteBuffer.asFloatBuffer().put(this.ezDzCv6, 0, owVar.whjgU * i);
        byteBuffer.position((i * 4 * owVar.whjgU) + byteBuffer.position());
    }

    public final float[] qLct9R1Ik(int i, int i2, float[] fArr) {
        int length = fArr.length;
        int i3 = this.pCMOplmOO.whjgU;
        int i4 = length / i3;
        return i + i2 <= i4 ? fArr : Arrays.copyOf(fArr, (((i4 * 3) / 2) + i2) * i3);
    }

    @Override // defpackage.zv
    public final void rj2oTU(int i) {
        this.ezDzCv6 = qLct9R1Ik(this.pCMOplmOO.QVd7WzeM, i, this.ezDzCv6);
    }

    @Override // defpackage.zv
    public final int ul9uLJUM(int i, int i2, int i3) {
        return whjgU(i, i2, i3, this.whjgU);
    }

    @Override // defpackage.zv
    public final void wZgCypW(long j, long j2, int i) {
        int i2 = 0;
        while (true) {
            ow owVar = this.pCMOplmOO;
            int i3 = owVar.whjgU;
            if (i2 >= i3) {
                return;
            }
            float[] fArr = this.ezDzCv6;
            int i4 = owVar.QVd7WzeM;
            float[] fArr2 = this.ul9uLJUM;
            int i5 = (i * i3) + i2;
            float f = fArr2[i5];
            float f2 = fArr2[i5 + i3];
            long j3 = owVar.LyrUgTu * j;
            long j4 = (r1 + 1) * j2;
            long j5 = j4 - j3;
            fArr[(i4 * i3) + i2] = ((j5 * f) + ((r12 - j5) * f2)) / (j4 - (owVar.yzolvGg * j2));
            i2++;
        }
    }

    public final int whjgU(int i, int i2, int i3, float[] fArr) {
        int i4 = 255;
        int i5 = 0;
        double d = 0.0d;
        double d2 = 1.0d;
        int i6 = i2;
        while (true) {
            double d3 = i4;
            double d4 = i5;
            if (i6 > i3) {
                this.l844Z = d2 / d4;
                this.UgSSdblux = d / d3;
                return i5;
            }
            int i7 = 0;
            double d5 = 0.0d;
            while (i7 < i6) {
                int Ads_i8 = this.pCMOplmOO.whjgU * i;
                d5 += Math.abs(fArr[Ads_i8 + i7] - fArr[(Ads_i8 + i6) + i7]);
                i7++;
                i4 = i4;
            }
            int UI_i9 = i4;
            double d6 = d4 * d5;
            double d7 = i6;
            double d8 = d2 * d7;
            if (d6 < d8) {
                d2 = d5;
            }
            if (d6 < d8) {
                i5 = i6;
            }
            double Ads_d9 = d3 * d5;
            double Graphics_d10 = d7 * d;
            if (Ads_d9 > Graphics_d10) {
                d = d5;
            }
            i4 = Ads_d9 > Graphics_d10 ? i6 : UI_i9;
            i6++;
        }
    }

    @Override // defpackage.zv
    public final void yzolvGg(int i, int i2) {
        for (int i3 = 0; i3 < this.pCMOplmOO.whjgU * i2; i3++) {
            this.whjgU[i + i3] = 0.0f;
        }
    }
}
