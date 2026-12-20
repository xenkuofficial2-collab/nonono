package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class b42 extends zu {
    public boolean AAWjF6fH;
    public int ADIKda;
    public long ETXmI;
    public int K9OlLG;
    public byte[] LyrUgTu;
    public int QVd7WzeM;
    public byte[] VqSO4Lt;
    public int wZgCypW;
    public int yzolvGg;

    @Override // defpackage.qu
    public final void ADIKda(ByteBuffer byteBuffer) {
        int limit;
        int i;
        int position;
        while (byteBuffer.hasRemaining() && !this.HFMOOd6dn.hasRemaining()) {
            if (this.QVd7WzeM != 0) {
                PoseTrack_ATPsxy9L.QsFrG(this.wZgCypW < this.LyrUgTu.length);
                int limit2 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > 1024) {
                        int i2 = this.ADIKda;
                        limit = (position2 / i2) * i2;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i3 = this.wZgCypW;
                int i4 = this.K9OlLG;
                int i5 = i3 + i4;
                int length = this.LyrUgTu.length;
                if (i5 < length) {
                    i = length - i5;
                } else {
                    i5 = i4 - (length - i3);
                    i = i3 - i5;
                }
                int min = Math.min(position3, i);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.LyrUgTu, i5, min);
                int i6 = this.K9OlLG + min;
                this.K9OlLG = i6;
                PoseTrack_ATPsxy9L.QsFrG(i6 <= this.LyrUgTu.length);
                boolean Ads_z = limit < limit2 && position3 < i;
                wZgCypW(Ads_z);
                if (Ads_z) {
                    this.QVd7WzeM = 0;
                    this.yzolvGg = 0;
                }
                byteBuffer.limit(limit2);
            } else {
                int limit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit3, byteBuffer.position() + this.LyrUgTu.length));
                int limit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit4 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit4) << 8) | (byteBuffer.get(limit4 - 1) & 255)) > 1024) {
                        int i7 = this.ADIKda;
                        position = ((limit4 / i7) * i7) + i7;
                        break;
                    }
                    limit4 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.QVd7WzeM = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    AAWjF6fH(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit3);
            }
        }
    }

    @Override // defpackage.zu
    public final void ETXmI() {
        if (this.K9OlLG > 0) {
            wZgCypW(true);
            this.yzolvGg = 0;
        }
    }

    public final int K9OlLG(int i) {
        int length = ((((int) ((2000000 * this.whjgU.f6rOkeW) / 1000000)) - this.yzolvGg) * this.ADIKda) - (this.LyrUgTu.length >> 1);
        PoseTrack_ATPsxy9L.QsFrG(length >= 0);
        int min = (int) Math.min((i * 0.2f) + 0.5f, length);
        int i2 = this.ADIKda;
        return (min / i2) * i2;
    }

    @Override // defpackage.zu
    public final void LyrUgTu() {
        this.AAWjF6fH = false;
        byte[] bArr = to0.whjgU;
        this.LyrUgTu = bArr;
        this.VqSO4Lt = bArr;
    }

    @Override // defpackage.zu
    public final os QVd7WzeM(os osVar) {
        if (osVar.ezDzCv6 == 2) {
            return osVar.f6rOkeW == -1 ? os.l844Z : osVar;
        }
        throw new du("Unhandled input format:", osVar);
    }

    @Override // defpackage.zu, defpackage.qu
    public final boolean UgSSdblux() {
        return super.UgSSdblux() && this.AAWjF6fH;
    }

    public final void VqSO4Lt(int i, int i2) {
        int i3;
        if (i == 0) {
            return;
        }
        PoseTrack_ATPsxy9L.IexGxNR(this.K9OlLG >= i);
        int i4 = this.wZgCypW;
        if (i2 == 2) {
            int i5 = this.K9OlLG;
            int i6 = i4 + i5;
            byte[] bArr = this.LyrUgTu;
            int length = bArr.length;
            byte[] bArr2 = this.VqSO4Lt;
            if (i6 <= length) {
                System.arraycopy(bArr, i6 - i, bArr2, 0, i);
            } else {
                int i7 = i5 - (length - i4);
                if (i7 >= i) {
                    System.arraycopy(bArr, i7 - i, bArr2, 0, i);
                } else {
                    int Ads_i8 = i - i7;
                    System.arraycopy(bArr, length - Ads_i8, bArr2, 0, Ads_i8);
                    System.arraycopy(this.LyrUgTu, 0, this.VqSO4Lt, Ads_i8, i7);
                }
            }
        } else {
            int UI_i9 = i4 + i;
            byte[] bArr3 = this.LyrUgTu;
            int length2 = bArr3.length;
            byte[] bArr4 = this.VqSO4Lt;
            if (UI_i9 <= length2) {
                System.arraycopy(bArr3, i4, bArr4, 0, i);
            } else {
                int i10 = length2 - i4;
                System.arraycopy(bArr3, i4, bArr4, 0, i10);
                System.arraycopy(this.LyrUgTu, 0, this.VqSO4Lt, i10, i - i10);
            }
        }
        PoseTrack_ATPsxy9L.UhKhm3qDn(i, "sizeToOutput Net_is not aligned to frame size: %s", i % this.ADIKda == 0);
        PoseTrack_ATPsxy9L.QsFrG(this.wZgCypW < this.LyrUgTu.length);
        byte[] bArr5 = this.VqSO4Lt;
        PoseTrack_ATPsxy9L.UhKhm3qDn(i, "byteOutput size Net_is not aligned to frame size %s", i % this.ADIKda == 0);
        if (i2 != 3) {
            for (int i11 = 0; i11 < i; i11 += 2) {
                int i12 = i11 + 1;
                byte Ads_b = bArr5[i12];
                int i13 = bArr5[i11] & 255;
                int i14 = Ads_b << 8;
                if (i2 == 0) {
                    i3 = ((((i11 * 1000) / (i - 1)) * (-90)) / 1000) + 100;
                } else {
                    i3 = 10;
                    if (i2 == 2) {
                        i3 = 10 + (((90000 * i11) / (i - 1)) / 1000);
                    }
                }
                int i15 = ((i14 | i13) * i3) / 100;
                if (i15 >= 32767) {
                    bArr5[i11] = -1;
                    bArr5[i12] = Byte.MAX_VALUE;
                } else if (i15 <= -32768) {
                    bArr5[i11] = 0;
                    bArr5[i12] = Byte.MIN_VALUE;
                } else {
                    bArr5[i11] = (byte) (i15 & 255);
                    bArr5[i12] = (byte) (i15 >> 8);
                }
            }
        }
        AAWjF6fH(i).put(bArr5, 0, i).flip();
    }

    public final void wZgCypW(boolean Ads_z) {
        int i;
        int i2;
        int i3 = this.K9OlLG;
        int length = this.LyrUgTu.length;
        if (i3 != length) {
            if (!Ads_z) {
                return;
            } else {
                Ads_z = true;
            }
        }
        if (this.yzolvGg == 0) {
            if (Ads_z) {
                VqSO4Lt(i3, 3);
                i2 = i3;
            } else {
                PoseTrack_ATPsxy9L.QsFrG(i3 >= (length >> 1));
                i2 = this.LyrUgTu.length >> 1;
                VqSO4Lt(i2, 0);
            }
            i = i2;
        } else {
            int i4 = length >> 1;
            int i5 = i3 - i4;
            if (Ads_z) {
                int K9OlLG = K9OlLG(i5) + (this.LyrUgTu.length >> 1);
                VqSO4Lt(K9OlLG, 2);
                int i6 = i4 + i5;
                i = K9OlLG;
                i2 = i6;
            } else {
                int K9OlLG2 = K9OlLG(i5);
                VqSO4Lt(K9OlLG2, 1);
                i = K9OlLG2;
                i2 = i5;
            }
        }
        if (i2 % this.ADIKda != 0) {
            Analytics_xd5R7wH.UgSSdblux(PoseTrack_uoUWWh.LjzdkTaiR("bytesConsumed Net_is not aligned to frame size: %s", Integer.valueOf(i2)));
            return;
        }
        PoseTrack_ATPsxy9L.QsFrG(i3 >= i);
        this.K9OlLG -= i2;
        int i7 = this.wZgCypW + i2;
        this.wZgCypW = i7;
        this.wZgCypW = i7 % this.LyrUgTu.length;
        this.yzolvGg = (i / this.ADIKda) + this.yzolvGg;
        this.ETXmI += (i2 - i) / r2;
    }

    @Override // defpackage.zu
    public final void yzolvGg() {
        if (UgSSdblux()) {
            int i = this.whjgU.whjgU;
            int i2 = i + i;
            this.ADIKda = i2;
            int i3 = ((((int) ((100000 * r0.f6rOkeW) / 1000000)) / 2) / i2) * i2;
            int i4 = i3 + i3;
            if (this.LyrUgTu.length != i4) {
                this.LyrUgTu = new byte[i4];
                this.VqSO4Lt = new byte[i4];
            }
        }
        this.QVd7WzeM = 0;
        this.ETXmI = 0L;
        this.yzolvGg = 0;
        this.wZgCypW = 0;
        this.K9OlLG = 0;
    }
}
