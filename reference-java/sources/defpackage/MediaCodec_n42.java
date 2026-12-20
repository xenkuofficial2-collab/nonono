package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MediaCodec_n42 implements s42 {
    public final HandlerThread AAWjF6fH;
    public final MediaCodec ADIKda;
    public final AtomicReference ETXmI = new AtomicReference();
    public boolean LyrUgTu;
    public MediaCodec_l42 QVd7WzeM;
    public final p60 yzolvGg;
    public static final ArrayDeque wZgCypW = new ArrayDeque();
    public static final Object K9OlLG = new Object();

    public MediaCodec_n42(MediaCodec mediaCodec, HandlerThread handlerThread, p60 p60Var) {
        this.ADIKda = mediaCodec;
        this.AAWjF6fH = handlerThread;
        this.yzolvGg = p60Var;
    }

    public static MediaCodec_m42 ul9uLJUM() {
        ArrayDeque arrayDeque = wZgCypW;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new MediaCodec_m42();
                }
                return (MediaCodec_m42) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s42
    public final void ADIKda(Bundle bundle) {
        l844Z();
        MediaCodec_l42 l42Var = this.QVd7WzeM;
        String str = to0.f6rOkeW;
        l42Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.s42
    public final void ETXmI(int i, int i2, int i3, long j) {
        l844Z();
        MediaCodec_m42 ul9uLJUM = ul9uLJUM();
        ul9uLJUM.f6rOkeW = i;
        ul9uLJUM.whjgU = i2;
        ul9uLJUM.ul9uLJUM = j;
        ul9uLJUM.l844Z = i3;
        MediaCodec_l42 l42Var = this.QVd7WzeM;
        String str = to0.f6rOkeW;
        l42Var.obtainMessage(1, ul9uLJUM).sendToTarget();
    }

    @Override // defpackage.s42
    public final void LyrUgTu(int i, MediaCodec_ks1 ks1Var, long j, int i2) {
        int length;
        int length2;
        int length3;
        int length4;
        l844Z();
        MediaCodec_m42 ul9uLJUM = ul9uLJUM();
        ul9uLJUM.f6rOkeW = i;
        ul9uLJUM.whjgU = 0;
        ul9uLJUM.ul9uLJUM = j;
        ul9uLJUM.l844Z = i2;
        MediaCodec.CryptoInfo cryptoInfo = ul9uLJUM.ezDzCv6;
        cryptoInfo.numSubSamples = ks1Var.UgSSdblux;
        int[] iArr = ks1Var.ul9uLJUM;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < (length4 = iArr.length)) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, length4);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = ks1Var.l844Z;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < (length3 = iArr3.length)) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, length3);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = ks1Var.whjgU;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < (length2 = bArr.length)) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, length2);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = ks1Var.f6rOkeW;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < (length = bArr3.length)) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = ks1Var.ezDzCv6;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(ks1Var.HFMOOd6dn, ks1Var.pCMOplmOO));
        MediaCodec_l42 l42Var = this.QVd7WzeM;
        String str = to0.f6rOkeW;
        l42Var.obtainMessage(2, ul9uLJUM).sendToTarget();
    }

    @Override // defpackage.s42
    public final void ezDzCv6() {
        if (this.LyrUgTu) {
            whjgU();
            this.AAWjF6fH.quit();
        }
        this.LyrUgTu = false;
    }

    @Override // defpackage.s42
    public final void f6rOkeW() {
        if (this.LyrUgTu) {
            return;
        }
        HandlerThread handlerThread = this.AAWjF6fH;
        handlerThread.start();
        this.QVd7WzeM = new MediaCodec_l42(this, handlerThread.getLooper());
        this.LyrUgTu = true;
    }

    @Override // defpackage.s42
    public final void l844Z() {
        RuntimeException runtimeException = (RuntimeException) this.ETXmI.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.s42
    public final void whjgU() {
        if (this.LyrUgTu) {
            try {
                MediaCodec_l42 l42Var = this.QVd7WzeM;
                if (l42Var == null) {
                    throw null;
                }
                l42Var.removeCallbacksAndMessages(null);
                p60 p60Var = this.yzolvGg;
                synchronized (p60Var) {
                    p60Var.f6rOkeW = false;
                }
                MediaCodec_l42 l42Var2 = this.QVd7WzeM;
                if (l42Var2 == null) {
                    throw null;
                }
                l42Var2.obtainMessage(3).sendToTarget();
                synchronized (p60Var) {
                    while (!p60Var.f6rOkeW) {
                        p60Var.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                Analytics_BvM6dqV.ADIKda(e);
            }
        }
    }
}
