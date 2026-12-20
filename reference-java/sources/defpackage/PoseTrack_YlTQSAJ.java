package defpackage;

import androidx.compose.foundation.lazy.layout.BJ6if9D7;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_YlTQSAJ implements djDXJgNn {
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public int ETXmI;
    public final int HFMOOd6dn;
    public boolean K9OlLG;
    public final int LyrUgTu;
    public final BJ6if9D7 QVd7WzeM;
    public final bf7HG UgSSdblux;
    public int VqSO4Lt = Integer.MIN_VALUE;
    public final boolean ezDzCv6;
    public final int f6rOkeW;
    public final Rn7KVJ l844Z;
    public final long pCMOplmOO;
    public final int[] qLct9R1Ik;
    public final Z0dd3U1Ur ul9uLJUM;
    public final int wZgCypW;
    public final List whjgU;
    public final int yzolvGg;

    public PoseTrack_YlTQSAJ(int i, List list, boolean Ads_z, Z0dd3U1Ur z0dd3U1Ur, Rn7KVJ rn7KVJ, bf7HG bf7hg, int i2, int i3, int i4, long j, Object obj, Object obj2, BJ6if9D7 bJ6if9D7, long j2) {
        this.f6rOkeW = i;
        this.whjgU = list;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = z0dd3U1Ur;
        this.l844Z = rn7KVJ;
        this.UgSSdblux = bf7hg;
        this.HFMOOd6dn = i4;
        this.pCMOplmOO = j;
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = bJ6if9D7;
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            uOT3x3828 uot3x3828 = (uOT3x3828) list.get(i7);
            boolean z2 = this.ezDzCv6;
            i5 += z2 ? uot3x3828.AAWjF6fH : uot3x3828.ADIKda;
            i6 = Math.max(i6, !z2 ? uot3x3828.AAWjF6fH : uot3x3828.ADIKda);
        }
        this.yzolvGg = i5;
        int Ads_i8 = i5 + this.HFMOOd6dn;
        this.LyrUgTu = Ads_i8 >= 0 ? Ads_i8 : 0;
        this.wZgCypW = i6;
        this.qLct9R1Ik = new int[this.whjgU.size() * 2];
    }

    @Override // defpackage.djDXJgNn
    public final int AAWjF6fH() {
        return 0;
    }

    @Override // defpackage.djDXJgNn
    public final long ADIKda(int i) {
        if (i == 0 && this.whjgU.size() == 0) {
            int i2 = this.ETXmI;
            return this.ezDzCv6 ? i2 & 4294967295L : i2 << 32;
        }
        int i3 = i * 2;
        int[] iArr = this.qLct9R1Ik;
        return (iArr[i3 + 1] & 4294967295L) | (iArr[i3] << 32);
    }

    @Override // defpackage.djDXJgNn
    public final void HFMOOd6dn() {
        this.K9OlLG = true;
    }

    public final void QVd7WzeM(int i, int i2, int i3) {
        int i4;
        this.ETXmI = i;
        boolean Ads_z = this.ezDzCv6;
        this.VqSO4Lt = Ads_z ? i3 : i2;
        List list = this.whjgU;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            uOT3x3828 uot3x3828 = (uOT3x3828) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.qLct9R1Ik;
            if (Ads_z) {
                Z0dd3U1Ur z0dd3U1Ur = this.ul9uLJUM;
                if (z0dd3U1Ur == null) {
                    DpV6Uo.whjgU("null horizontalAlignment when isVertical == true");
                    Analytics_xd5R7wH.AAWjF6fH();
                    return;
                } else {
                    iArr[i6] = z0dd3U1Ur.f6rOkeW(uot3x3828.ADIKda, i2, this.UgSSdblux);
                    iArr[i6 + 1] = i;
                    i4 = uot3x3828.AAWjF6fH;
                }
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                Rn7KVJ rn7KVJ = this.l844Z;
                if (rn7KVJ == null) {
                    DpV6Uo.whjgU("null verticalAlignment when isVertical == false");
                    Analytics_xd5R7wH.AAWjF6fH();
                    return;
                } else {
                    iArr[i7] = rn7KVJ.f6rOkeW(uot3x3828.AAWjF6fH, i3);
                    i4 = uot3x3828.ADIKda;
                }
            }
            i += i4;
        }
    }

    @Override // defpackage.djDXJgNn
    public final boolean UgSSdblux() {
        return this.ezDzCv6;
    }

    @Override // defpackage.djDXJgNn
    public final int ezDzCv6() {
        return this.LyrUgTu;
    }

    public final void f6rOkeW(z8QOJ z8qoj) {
        if (this.VqSO4Lt == Integer.MIN_VALUE) {
            DpV6Uo.f6rOkeW("position() should be called first");
        }
        List list = this.whjgU;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            uOT3x3828 uot3x3828 = (uOT3x3828) list.get(i);
            boolean Ads_z = this.ezDzCv6;
            if (Ads_z) {
                int i2 = uot3x3828.AAWjF6fH;
            } else {
                int i3 = uot3x3828.ADIKda;
            }
            long ADIKda = ADIKda(i);
            this.QVd7WzeM.f6rOkeW(i, this.ADIKda);
            long ezDzCv6 = Lk9JHt1hY.ezDzCv6(ADIKda, this.pCMOplmOO);
            if (Ads_z) {
                z8QOJ.qLct9R1Ik(z8qoj, uot3x3828, ezDzCv6);
            } else {
                z8QOJ.K9OlLG(z8qoj, uot3x3828, ezDzCv6);
            }
        }
    }

    @Override // defpackage.djDXJgNn
    public final int getIndex() {
        return this.f6rOkeW;
    }

    @Override // defpackage.djDXJgNn
    public final Object getKey() {
        return this.ADIKda;
    }

    @Override // defpackage.djDXJgNn
    public final Object l844Z(int i) {
        return ((uOT3x3828) this.whjgU.get(i)).wDcZsq();
    }

    @Override // defpackage.djDXJgNn
    public final void pCMOplmOO(int i, int i2, int i3) {
        QVd7WzeM(i, i2, i3);
    }

    @Override // defpackage.djDXJgNn
    public final int ul9uLJUM() {
        return 1;
    }

    @Override // defpackage.djDXJgNn
    public final int whjgU() {
        return this.whjgU.size();
    }
}
