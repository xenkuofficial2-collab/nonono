package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class AHL7HeK implements KxXy8CJtq {
    public final /* synthetic */ PoseTrack_U0mTbV ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ KxXy8CJtq l844Z;
    public final /* synthetic */ int ul9uLJUM;
    public final /* synthetic */ KxXy8CJtq whjgU;

    public /* synthetic */ AHL7HeK(KxXy8CJtq kxXy8CJtq, PoseTrack_U0mTbV u0mTbV, int i, KxXy8CJtq kxXy8CJtq2, int i2) {
        this.f6rOkeW = i2;
        this.ezDzCv6 = u0mTbV;
        this.ul9uLJUM = i;
        this.l844Z = kxXy8CJtq2;
        this.whjgU = kxXy8CJtq;
    }

    @Override // defpackage.KxXy8CJtq
    public final dLG4I ezDzCv6() {
        switch (this.f6rOkeW) {
        }
        return this.whjgU.ezDzCv6();
    }

    @Override // defpackage.KxXy8CJtq
    public final void f6rOkeW() {
        int i = this.f6rOkeW;
        KxXy8CJtq kxXy8CJtq = this.l844Z;
        int i2 = this.ul9uLJUM;
        PoseTrack_U0mTbV u0mTbV = this.ezDzCv6;
        switch (i) {
            case 0:
                u0mTbV.yzolvGg = i2;
                kxXy8CJtq.f6rOkeW();
                J0ipPBO j0ipPBO = u0mTbV.rGxYDgGQl;
                long[] jArr = j0ipPBO.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    int i6 = (i3 << 3) + i5;
                                    Object obj = j0ipPBO.whjgU[i6];
                                    WsgP9 wsgP9 = (WsgP9) j0ipPBO.ezDzCv6[i6];
                                    int QVd7WzeM = u0mTbV.O6GpiiET.QVd7WzeM(obj);
                                    if (QVd7WzeM < 0 || QVd7WzeM >= u0mTbV.yzolvGg) {
                                        wsgP9.f6rOkeW();
                                        j0ipPBO.ETXmI(i6);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                        }
                        if (i3 == length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                break;
            default:
                u0mTbV.ETXmI = i2;
                kxXy8CJtq.f6rOkeW();
                u0mTbV.ul9uLJUM(u0mTbV.ETXmI);
                break;
        }
    }

    @Override // defpackage.KxXy8CJtq
    public final int getHeight() {
        switch (this.f6rOkeW) {
        }
        return this.whjgU.getHeight();
    }

    @Override // defpackage.KxXy8CJtq
    public final int getWidth() {
        switch (this.f6rOkeW) {
        }
        return this.whjgU.getWidth();
    }

    @Override // defpackage.KxXy8CJtq
    public final Map whjgU() {
        switch (this.f6rOkeW) {
        }
        return this.whjgU.whjgU();
    }
}
