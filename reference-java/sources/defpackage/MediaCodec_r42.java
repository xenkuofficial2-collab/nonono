package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public interface MediaCodec_r42 {
    void AAWjF6fH(int i);

    void ADIKda();

    int ETXmI(MediaCodec.BufferInfo bufferInfo);

    void HFMOOd6dn(Surface surface);

    default void K9OlLG(c51 c51Var) {
        c51Var.run();
    }

    void LyrUgTu(int i);

    void QVd7WzeM();

    void UgSSdblux(Bundle bundle);

    void VqSO4Lt(int i, long j);

    ByteBuffer YjE2wtb2(int i);

    ByteBuffer ezDzCv6(int i);

    void f6rOkeW(ArrayList arrayList);

    MediaFormat l844Z();

    void pCMOplmOO(int i, MediaCodec_ks1 ks1Var, long j, int i2);

    void qLct9R1Ik();

    void wZgCypW(int i, int i2, int i3, long j);

    int whjgU();

    default boolean yzolvGg(UI_kt ktVar) {
        return false;
    }
}
