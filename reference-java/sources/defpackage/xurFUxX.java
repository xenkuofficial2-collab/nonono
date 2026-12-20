package defpackage;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;

/* loaded from: classes2.dex */
public final class xurFUxX extends ContextFactory {
    public static final /* synthetic */ int f6rOkeW = 0;

    @Override // org.mozilla.javascript.ContextFactory
    public final boolean hasFeature(Context context, int i) {
        context.getClass();
        if (i == 6) {
            return false;
        }
        return super.hasFeature(context, i);
    }

    @Override // org.mozilla.javascript.ContextFactory
    public final Context makeContext() {
        Context makeContext = super.makeContext();
        makeContext.setOptimizationLevel(-1);
        makeContext.setLanguageVersion(Context.VERSION_ES6);
        makeContext.setInstructionObserverThreshold(2000);
        makeContext.setClassShutter(new MLInfer_w0AmcI(14));
        return makeContext;
    }

    @Override // org.mozilla.javascript.ContextFactory
    public final void observeInstructionCount(Context context, int i) {
        context.getClass();
        Object threadLocal = context.getThreadLocal("keyflow.expression.budget");
        B8oAV b8oAV = threadLocal instanceof B8oAV ? (B8oAV) threadLocal : null;
        if (b8oAV == null) {
            return;
        }
        long j = b8oAV.whjgU;
        if (j > 0) {
            long j2 = b8oAV.ezDzCv6 + i;
            b8oAV.ezDzCv6 = j2;
            if (j2 > j) {
                throw new eIfBHj("expression ran too long");
            }
            return;
        }
        if (i > 2000000) {
            throw new eIfBHj("expression ran too long (over 2000000 steps)");
        }
        if (System.nanoTime() > b8oAV.f6rOkeW) {
            throw new eIfBHj("expression timed out");
        }
    }
}
