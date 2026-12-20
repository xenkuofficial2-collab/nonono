package defpackage;

import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.LambdaFunction;
import org.mozilla.javascript.NativePromise;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

/* loaded from: classes2.dex */
public final /* synthetic */ class HzFP3pXk implements Callable {
    public final /* synthetic */ Scriptable AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Callable QVd7WzeM;

    public /* synthetic */ HzFP3pXk(Scriptable scriptable, Callable callable, Object obj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = scriptable;
        this.QVd7WzeM = callable;
        this.ETXmI = obj;
    }

    @Override // org.mozilla.javascript.Callable
    public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object call;
        Object call2;
        switch (this.ADIKda) {
            case 0:
                call = ScriptRuntime.getPropFunctionAndThis(NativePromise.resolveInternal(context, r0, this.ETXmI, this.QVd7WzeM.call(context, scriptable, Undefined.SCRIPTABLE_UNDEFINED, ScriptRuntime.emptyArgs)), "then", context, r0).call(context, r0, ScriptRuntime.lastStoredScriptable(context), new Object[]{new LambdaFunction(this.AAWjF6fH, 0, new BmBS3(0, r8.length > 0 ? objArr[0] : Undefined.instance))});
                return call;
            default:
                call2 = ScriptRuntime.getPropFunctionAndThis(NativePromise.resolveInternal(context, r1, this.ETXmI, this.QVd7WzeM.call(context, scriptable, Undefined.SCRIPTABLE_UNDEFINED, ScriptRuntime.emptyArgs)), "then", context, r1).call(context, r1, ScriptRuntime.lastStoredScriptable(context), new Object[]{new LambdaFunction(this.AAWjF6fH, 0, new BmBS3(1, r9.length > 0 ? objArr[0] : Undefined.instance))});
                return call2;
        }
    }
}
