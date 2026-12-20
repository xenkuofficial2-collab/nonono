package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class n30 implements Iterator {
    public String ADIKda;
    public final String QVd7WzeM;
    public int AAWjF6fH = 2;
    public int ETXmI = 0;
    public int yzolvGg = Integer.MAX_VALUE;

    public n30(String str) {
        this.QVd7WzeM = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.AAWjF6fH;
        if (i2 == 4) {
            Analytics_xd5R7wH.ADIKda();
            return false;
        }
        int i3 = i2 - 1;
        String str = null;
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            return true;
        }
        if (i3 != 2) {
            this.AAWjF6fH = 4;
            int i4 = this.ETXmI;
            while (true) {
                int i5 = this.ETXmI;
                if (i5 == -1) {
                    this.AAWjF6fH = 3;
                    break;
                }
                String str2 = this.QVd7WzeM;
                int length = str2.length();
                PoseTrack_ATPsxy9L.jFnKp(i5, length);
                while (true) {
                    if (i5 >= length) {
                        i5 = -1;
                        break;
                    }
                    if (str2.charAt(i5) == ',') {
                        break;
                    }
                    i5++;
                }
                if (i5 == -1) {
                    i5 = str2.length();
                    this.ETXmI = -1;
                    i = -1;
                } else {
                    i = i5 + 1;
                    this.ETXmI = i;
                }
                if (i == i4) {
                    int i6 = i + 1;
                    this.ETXmI = i6;
                    if (i6 > str2.length()) {
                        this.ETXmI = -1;
                    }
                } else {
                    if (i4 < i5) {
                        str2.charAt(i4);
                    }
                    if (i4 < i5) {
                        str2.charAt(i5 - 1);
                    }
                    int i7 = this.yzolvGg;
                    if (i7 == 1) {
                        i5 = str2.length();
                        this.ETXmI = -1;
                        if (i5 > i4) {
                            str2.charAt(i5 - 1);
                        }
                    } else {
                        this.yzolvGg = i7 - 1;
                    }
                    str = str2.subSequence(i4, i5).toString();
                }
            }
            this.ADIKda = str;
            if (this.AAWjF6fH != 3) {
                this.AAWjF6fH = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        this.AAWjF6fH = 2;
        String str = this.ADIKda;
        this.ADIKda = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
