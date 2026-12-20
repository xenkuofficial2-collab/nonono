package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class d42 extends zu {
    public int AAWjF6fH;
    public int ADIKda;
    public int ETXmI;
    public int LyrUgTu;
    public boolean QVd7WzeM;
    public long wZgCypW;
    public byte[] yzolvGg;

    @Override // defpackage.qu
    public final void ADIKda(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.ETXmI);
        this.wZgCypW += min / this.whjgU.ul9uLJUM;
        this.ETXmI -= min;
        byteBuffer.position(position + min);
        if (this.ETXmI <= 0) {
            int i2 = i - min;
            int length = (this.LyrUgTu + i2) - this.yzolvGg.length;
            ByteBuffer AAWjF6fH = AAWjF6fH(length);
            int i3 = this.LyrUgTu;
            String str = to0.f6rOkeW;
            int max = Math.max(0, Math.min(length, i3));
            AAWjF6fH.put(this.yzolvGg, 0, max);
            int max2 = Math.max(0, Math.min(length - max, i2));
            byteBuffer.limit(byteBuffer.position() + max2);
            AAWjF6fH.put(byteBuffer);
            byteBuffer.limit(limit);
            int i4 = i2 - max2;
            int i5 = this.LyrUgTu - max;
            this.LyrUgTu = i5;
            byte[] bArr = this.yzolvGg;
            System.arraycopy(bArr, max, bArr, 0, i5);
            byteBuffer.get(this.yzolvGg, this.LyrUgTu, i4);
            this.LyrUgTu += i4;
            AAWjF6fH.flip();
        }
    }

    @Override // defpackage.zu
    public final void ETXmI() {
        if (this.QVd7WzeM) {
            if (this.LyrUgTu > 0) {
                this.wZgCypW += r0 / this.whjgU.ul9uLJUM;
            }
            this.LyrUgTu = 0;
        }
    }

    @Override // defpackage.qu
    public final long HFMOOd6dn(long j) {
        return Math.max(0L, j - to0.v1apS(this.whjgU.f6rOkeW, this.AAWjF6fH + this.ADIKda));
    }

    @Override // defpackage.zu
    public final void LyrUgTu() {
        this.yzolvGg = to0.whjgU;
    }

    @Override // defpackage.zu
    public final os QVd7WzeM(os osVar) {
        if (!to0.ul9uLJUM(osVar.ezDzCv6)) {
            throw new du("Unhandled input format:", osVar);
        }
        this.QVd7WzeM = true;
        return (this.ADIKda == 0 && this.AAWjF6fH == 0) ? os.l844Z : osVar;
    }

    @Override // defpackage.zu, defpackage.qu
    public final ByteBuffer ezDzCv6() {
        int i;
        if (super.l844Z() && (i = this.LyrUgTu) > 0) {
            AAWjF6fH(i).put(this.yzolvGg, 0, this.LyrUgTu).flip();
            this.LyrUgTu = 0;
        }
        return super.ezDzCv6();
    }

    @Override // defpackage.zu, defpackage.qu
    public final boolean l844Z() {
        return super.l844Z() && this.LyrUgTu == 0;
    }

    @Override // defpackage.zu
    public final void yzolvGg() {
        if (this.QVd7WzeM) {
            this.QVd7WzeM = false;
            int i = this.AAWjF6fH;
            int i2 = this.whjgU.ul9uLJUM;
            this.yzolvGg = new byte[i * i2];
            this.ETXmI = this.ADIKda * i2;
        }
        this.LyrUgTu = 0;
    }
}
