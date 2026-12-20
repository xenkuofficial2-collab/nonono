package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;
import defpackage.Fuew1igY;
import defpackage.v9PYFr2V;
import defpackage.vwHbJsYu;

/* loaded from: classes.dex */
public final class PathIteratorPreApi34Impl extends vwHbJsYu {
    public final long ezDzCv6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathIteratorPreApi34Impl(Path path, int i) {
        super(path, i);
        if (i == 0) {
            throw null;
        }
        this.ezDzCv6 = createInternalPathIterator(path, v9PYFr2V.YjE2wtb2(i), 0.25f);
    }

    private final native long createInternalPathIterator(Path path, int i, float f);

    private final native void destroyInternalPathIterator(long j);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long j);

    @FastNative
    private final native int internalPathIteratorNext(long j, float[] fArr, int i);

    @FastNative
    private final native int internalPathIteratorPeek(long j);

    @FastNative
    private final native int internalPathIteratorRawSize(long j);

    @FastNative
    private final native int internalPathIteratorSize(long j);

    @Override // defpackage.vwHbJsYu
    public final boolean f6rOkeW() {
        return internalPathIteratorHasNext(this.ezDzCv6);
    }

    public final void finalize() {
        destroyInternalPathIterator(this.ezDzCv6);
    }

    @Override // defpackage.vwHbJsYu
    public final int whjgU(float[] fArr) {
        return Fuew1igY.f6rOkeW[internalPathIteratorNext(this.ezDzCv6, fArr, 0)];
    }
}
