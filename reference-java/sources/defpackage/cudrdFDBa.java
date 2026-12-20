package defpackage;

import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativeJSON;
import org.mozilla.javascript.NativeJavaMap;
import org.mozilla.javascript.NativeJavaObject;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;

/* loaded from: classes2.dex */
public final /* synthetic */ class cudrdFDBa implements Callable {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ cudrdFDBa(int i) {
        this.ADIKda = i;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object parse;
        Object stringify;
        Object doCatch;
        Object resolve;
        Object reject;
        Object all;
        Object allSettled;
        Object race;
        switch (this.ADIKda) {
            case 0:
                parse = NativeJSON.parse(context, scriptable, scriptable2, objArr);
                return parse;
            case 1:
                stringify = NativeJSON.stringify(context, scriptable, scriptable2, objArr);
                return stringify;
            case 2:
                return NativeJavaMap.lambda$static$0(context, scriptable, scriptable2, objArr);
            case 3:
                return NativeJavaObject.lambda$static$0(context, scriptable, scriptable2, objArr);
            case 4:
                doCatch = NativePromise.doCatch(context, scriptable, scriptable2, objArr);
                return doCatch;
            case 5:
                resolve = NativePromise.resolve(context, scriptable, scriptable2, objArr);
                return resolve;
            case 6:
                reject = NativePromise.reject(context, scriptable, scriptable2, objArr);
                return reject;
            case 7:
                all = NativePromise.all(context, scriptable, scriptable2, objArr);
                return all;
            case 8:
                allSettled = NativePromise.allSettled(context, scriptable, scriptable2, objArr);
                return allSettled;
            case 9:
                race = NativePromise.race(context, scriptable, scriptable2, objArr);
                return race;
            default:
                return ScriptRuntimeES6.lambda$addSymbolSpecies$0(context, scriptable, scriptable2, objArr);
        }
    }
}
