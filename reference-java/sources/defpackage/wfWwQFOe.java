package defpackage;

import org.mozilla.javascript.Constructable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.Scriptable;

/* loaded from: classes2.dex */
public final /* synthetic */ class wfWwQFOe implements Constructable {
    @Override // org.mozilla.javascript.Constructable
    public final Scriptable construct(Context context, Scriptable scriptable, Object[] objArr) {
        Scriptable constructor;
        constructor = NativePromise.constructor(context, scriptable, objArr);
        return constructor;
    }
}
