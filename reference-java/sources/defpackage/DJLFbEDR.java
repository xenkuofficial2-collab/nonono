package defpackage;

/* loaded from: classes.dex */
public final class DJLFbEDR {
    public boolean[] AAWjF6fH;
    public int[] ADIKda;
    public int[] ETXmI;
    public int[] HFMOOd6dn;
    public int K9OlLG;
    public int[] LyrUgTu;
    public int[] QVd7WzeM;
    public boolean[] UgSSdblux;
    public int[] VqSO4Lt;
    public int ezDzCv6;
    public int f6rOkeW;
    public int[] l844Z;
    public int[] pCMOplmOO;
    public int qLct9R1Ik;
    public int rj2oTU;
    public int[] ul9uLJUM;
    public int wZgCypW;
    public int whjgU;
    public int[] yzolvGg;

    public final void ezDzCv6(int i) {
        this.l844Z[i] = -3;
        int[] iArr = this.VqSO4Lt;
        int i2 = this.rj2oTU;
        iArr[i2] = i;
        this.rj2oTU = (i2 + 1) % iArr.length;
    }

    public final void f6rOkeW(int i) {
        boolean[] zArr = this.AAWjF6fH;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        int[] iArr = this.LyrUgTu;
        int i2 = this.K9OlLG;
        iArr[i2] = i;
        this.K9OlLG = (i2 + 1) % iArr.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        r2 = UI_r6.pCMOplmOO;
        r3 = r2[r7];
        r4 = UI_r6.ezDzCv6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (r3 == r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        r2[r7] = r4;
        UI_r6.ADIKda[r7] = r1;
        r7 = UI_r6.QVd7WzeM[UI_r6.l844Z[r7]];
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(int i) {
        int i2 = 0;
        int i3 = i;
        while (true) {
            int[] iArr = this.pCMOplmOO;
            int i4 = iArr[i3];
            int i5 = this.ezDzCv6;
            if (i4 == i5) {
                i2 += this.ADIKda[i3];
                break;
            }
            int i6 = this.l844Z[i3];
            i2++;
            if (i6 == -2) {
                iArr[i3] = i5;
                this.ADIKda[i3] = 1;
                break;
            }
            if (i6 == -3) {
                return Integer.MAX_VALUE;
            }
            i3 = this.QVd7WzeM[i6];
        }
    }
}
