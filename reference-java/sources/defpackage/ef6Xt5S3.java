package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class ef6Xt5S3 implements pY2wlgm, bhAGZAh5t {
    public static final TreeMap VqSO4Lt = new TreeMap();
    public volatile String AAWjF6fH;
    public final int ADIKda;
    public final double[] ETXmI;
    public int K9OlLG;
    public final byte[][] LyrUgTu;
    public final long[] QVd7WzeM;
    public final int[] wZgCypW;
    public final String[] yzolvGg;

    public ef6Xt5S3(int i) {
        this.ADIKda = i;
        int i2 = i + 1;
        this.wZgCypW = new int[i2];
        this.QVd7WzeM = new long[i2];
        this.ETXmI = new double[i2];
        this.yzolvGg = new String[i2];
        this.LyrUgTu = new byte[i2][];
    }

    public static final ef6Xt5S3 ezDzCv6(int i, String str) {
        TreeMap treeMap = VqSO4Lt;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry == null) {
                ef6Xt5S3 ef6xt5s3 = new ef6Xt5S3(i);
                ef6xt5s3.AAWjF6fH = str;
                ef6xt5s3.K9OlLG = i;
                return ef6xt5s3;
            }
            treeMap.remove(ceilingEntry.getKey());
            ef6Xt5S3 ef6xt5s32 = (ef6Xt5S3) ceilingEntry.getValue();
            ef6xt5s32.getClass();
            ef6xt5s32.AAWjF6fH = str;
            ef6xt5s32.K9OlLG = i;
            return ef6xt5s32;
        }
    }

    @Override // defpackage.bhAGZAh5t
    public final void VqSO4Lt(double d, int i) {
        this.wZgCypW[i] = 3;
        this.ETXmI[i] = d;
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.pY2wlgm
    public final String f6rOkeW() {
        String str = this.AAWjF6fH;
        if (str != null) {
            return str;
        }
        Analytics_xd5R7wH.UgSSdblux("Required value was null.");
        return null;
    }

    @Override // defpackage.bhAGZAh5t
    public final void l844Z(int i, String str) {
        str.getClass();
        this.wZgCypW[i] = 4;
        this.yzolvGg[i] = str;
    }

    @Override // defpackage.bhAGZAh5t
    public final void pCMOplmOO(int i, long j) {
        this.wZgCypW[i] = 2;
        this.QVd7WzeM[i] = j;
    }

    @Override // defpackage.bhAGZAh5t
    public final void rj2oTU(int i) {
        this.wZgCypW[i] = 1;
    }

    public final void ul9uLJUM() {
        TreeMap treeMap = VqSO4Lt;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.ADIKda), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.bhAGZAh5t
    public final void wZgCypW(int i, byte[] bArr) {
        this.wZgCypW[i] = 5;
        this.LyrUgTu[i] = bArr;
    }

    @Override // defpackage.pY2wlgm
    public final void whjgU(bhAGZAh5t bhagzah5t) {
        int i = this.K9OlLG;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.wZgCypW[i2];
            if (i3 == 1) {
                bhagzah5t.rj2oTU(i2);
            } else if (i3 == 2) {
                bhagzah5t.pCMOplmOO(i2, this.QVd7WzeM[i2]);
            } else if (i3 == 3) {
                bhagzah5t.VqSO4Lt(this.ETXmI[i2], i2);
            } else if (i3 == 4) {
                String str = this.yzolvGg[i2];
                if (str == null) {
                    Analytics_hLre3N.wZgCypW("Required value was null.");
                    return;
                }
                bhagzah5t.l844Z(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.LyrUgTu[i2];
                if (bArr == null) {
                    Analytics_hLre3N.wZgCypW("Required value was null.");
                    return;
                }
                bhagzah5t.wZgCypW(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }
}
