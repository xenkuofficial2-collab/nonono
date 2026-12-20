package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s41 implements Iterator {
    public static final /* synthetic */ s41[] AAWjF6fH;
    public static final s41 ADIKda;

    static {
        s41 s41Var = new s41("INSTANCE", 0);
        ADIKda = s41Var;
        AAWjF6fH = new s41[]{s41Var};
    }

    public static s41[] values() {
        return (s41[]) AAWjF6fH.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        PoseTrack_ATPsxy9L.rinpGNjq6("Ads_no calls to next() since the last call to remove()", false);
    }
}
