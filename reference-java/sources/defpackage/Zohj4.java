package defpackage;

import android.graphics.Rect;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class Zohj4 {
    public Rect ADIKda;
    public int HFMOOd6dn;
    public int[] UgSSdblux;
    public boolean l844Z;
    public int pCMOplmOO;
    public boolean ul9uLJUM;
    public long whjgU = -9223372036854775807L;
    public long ezDzCv6 = -9223372036854775807L;
    public final int[] f6rOkeW = new int[4];
    public int AAWjF6fH = -1;
    public int QVd7WzeM = -1;

    public final void f6rOkeW(tg0 tg0Var, boolean Ads_z, Rect rect, int[] iArr) {
        int i;
        int i2;
        int i3 = !Ads_z ? 1 : 0;
        int width = rect.width();
        int i4 = i3 * width;
        int height = rect.height();
        while (true) {
            int i5 = 0;
            do {
                int i6 = 0;
                for (int i7 = 1; i6 < i7 && i7 <= 64; i7 <<= 2) {
                    if (tg0Var.whjgU() < 4) {
                        i = -1;
                        i2 = 0;
                        break;
                    }
                    i6 = (i6 << 4) | tg0Var.pCMOplmOO(4);
                }
                i = i6 & 3;
                i2 = i6 < 4 ? width : i6 >> 2;
                int min = Math.min(i2, width - i5);
                if (min > 0) {
                    int Ads_i8 = i4 + min;
                    Arrays.fill(iArr, i4, Ads_i8, this.f6rOkeW[i]);
                    i5 += min;
                    i4 = Ads_i8;
                }
            } while (i5 < width);
            i3 += 2;
            if (i3 >= height) {
                return;
            }
            i4 = i3 * width;
            tg0Var.QVd7WzeM();
        }
    }
}
