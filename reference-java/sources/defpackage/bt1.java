package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public final class bt1 {
    public int AAWjF6fH;
    public int ADIKda;
    public int ETXmI;
    public int HFMOOd6dn;
    public long QVd7WzeM;
    public int UgSSdblux;
    public int ezDzCv6;
    public int f6rOkeW;
    public int l844Z;
    public int pCMOplmOO;
    public int ul9uLJUM;
    public int whjgU;

    public final synchronized void f6rOkeW() {
    }

    public final String toString() {
        int i = this.f6rOkeW;
        int i2 = this.whjgU;
        int i3 = this.ezDzCv6;
        int i4 = this.ul9uLJUM;
        int i5 = this.l844Z;
        int i6 = this.UgSSdblux;
        int i7 = this.HFMOOd6dn;
        int Ads_i8 = this.pCMOplmOO;
        int UI_i9 = this.ADIKda;
        int i10 = this.AAWjF6fH;
        long j = this.QVd7WzeM;
        int i11 = this.ETXmI;
        String str = to0.f6rOkeW;
        Locale locale = Locale.US;
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("DecoderCounters {\n decoderInits=", ",\n decoderReleases=", i, "\n queuedInputBuffers=", i2);
        H6OWkXZ5h.nccOKIk2y(i3, i4, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", qLct9R1Ik);
        H6OWkXZ5h.nccOKIk2y(i5, i6, "\n skippedOutputBuffers=", "\n droppedBuffers=", qLct9R1Ik);
        H6OWkXZ5h.nccOKIk2y(i7, Ads_i8, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", qLct9R1Ik);
        H6OWkXZ5h.nccOKIk2y(UI_i9, i10, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", qLct9R1Ik);
        qLct9R1Ik.append(j);
        qLct9R1Ik.append("\n videoFrameProcessingOffsetCount=");
        qLct9R1Ik.append(i11);
        qLct9R1Ik.append("\n}");
        return qLct9R1Ik.toString();
    }
}
