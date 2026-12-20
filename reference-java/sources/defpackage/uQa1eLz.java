package defpackage;

import java.Ads_io.RandomAccessFile;
import java.nio.ShortBuffer;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final /* synthetic */ class uQa1eLz implements WYpAo, zVqhjwE {
    public final /* synthetic */ HfW5n ADIKda;

    public uQa1eLz(HfW5n hfW5n) {
        this.ADIKda = hfW5n;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WYpAo) && (obj instanceof zVqhjwE)) {
            return whjgU().equals(((zVqhjwE) obj).whjgU());
        }
        return false;
    }

    @Override // defpackage.WYpAo
    public final void f6rOkeW(int i, int i2, long j, ShortBuffer shortBuffer) {
        int i3;
        long j2;
        ShortBuffer shortBuffer2 = shortBuffer;
        HfW5n hfW5n = this.ADIKda;
        RandomAccessFile randomAccessFile = hfW5n.ADIKda;
        if (i <= 0 || i2 <= 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        int remaining = shortBuffer2.remaining() / i2;
        if (remaining == 0) {
            return;
        }
        long round = Math.round((48000 * j) / 1000000.0d);
        double d = i;
        long round2 = Math.round(((remaining / d) + (j / 1000000.0d)) * 48000.0d);
        long j3 = hfW5n.AAWjF6fH;
        if (j3 == 0 || Math.abs(round - j3) > 480) {
            j3 = round;
        }
        long j4 = round2 - j3;
        if (j4 < 0) {
            j4 = 0;
        }
        int i4 = (int) j4;
        long j5 = i4;
        long j6 = j3 + j5;
        long j7 = hfW5n.AAWjF6fH;
        if (j6 < j7) {
            j6 = j7;
        }
        if ((j6 * 4) + 16 > 134217728) {
            Analytics_hLre3N.wZgCypW("PCM cache size limit");
            return;
        }
        if (j3 > j7) {
            byte[] bArr = new byte[Parser.ARGC_LIMIT];
            long j8 = (j3 - j7) * 4;
            while (j8 > 0) {
                int i5 = remaining;
                int min = (int) Math.min(j8, 65536L);
                randomAccessFile.write(bArr, 0, min);
                j8 -= min;
                remaining = i5;
                round = round;
            }
            i3 = remaining;
            j2 = round;
            hfW5n.AAWjF6fH = j3;
        } else {
            i3 = remaining;
            j2 = round;
        }
        long j9 = hfW5n.AAWjF6fH - j3;
        if (j9 < 0) {
            j9 = 0;
        }
        if (j9 <= j5) {
            j5 = j9;
        }
        int i6 = (int) j5;
        if (i6 >= i4) {
            return;
        }
        int i7 = i4 - i6;
        byte[] bArr2 = new byte[i7 * 4];
        int position = shortBuffer2.position();
        int Ads_i8 = 0;
        while (i6 < i4) {
            double d2 = (((i6 + j3) - j2) * d) / 48000.0d;
            if (d2 < 0.0d) {
                d2 = 0.0d;
            }
            int UI_i9 = position;
            int i10 = Ads_i8;
            int i11 = i3 - 1;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(d2), 0, i11);
            int i12 = Nz1TwXGk + 1;
            if (i12 <= i11) {
                i11 = i12;
            }
            float floor = (float) (d2 - Math.floor(d2));
            int i13 = i10;
            int i14 = i6;
            int i15 = 0;
            while (i15 < 2) {
                int i16 = i2 - 1;
                if (i15 <= i16) {
                    i16 = i15;
                }
                float f = shortBuffer2.get((Nz1TwXGk * i2) + UI_i9 + i16);
                int i17 = i4;
                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(((shortBuffer2.get(((i11 * i2) + UI_i9) + r27) - f) * floor) + f), -32768, 32767);
                int i18 = i13 + 1;
                bArr2[i13] = (byte) Nz1TwXGk2;
                i13 += 2;
                bArr2[i18] = (byte) (Nz1TwXGk2 >> 8);
                i15++;
                shortBuffer2 = shortBuffer;
                i4 = i17;
            }
            i6 = i14 + 1;
            position = UI_i9;
            shortBuffer2 = shortBuffer;
            Ads_i8 = i13;
        }
        randomAccessFile.write(bArr2);
        hfW5n.AAWjF6fH += i7;
    }

    public final int hashCode() {
        return whjgU().hashCode();
    }

    @Override // defpackage.zVqhjwE
    public final EevsR whjgU() {
        return new igZqu(4, this.ADIKda, HfW5n.class, "accept", "accept(IIJLjava/nio/ShortBuffer;)V", 0, 0);
    }
}
