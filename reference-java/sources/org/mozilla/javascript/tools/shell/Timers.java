package org.mozilla.javascript.tools.shell;

import java.util.HashMap;
import java.util.PriorityQueue;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.LambdaFunction;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.tools.shell.Timers;

/* loaded from: classes2.dex */
public class Timers {
    private int lastId = 0;
    private final HashMap<Integer, Timeout> timers = new HashMap<>();
    private final PriorityQueue<Timeout> timerQueue = new PriorityQueue<>();

    public static final class Timeout implements Comparable<Timeout> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        long expiration;
        Function func;
        Object[] funcArgs;
        int id;

        private Timeout() {
            this.funcArgs = ScriptRuntime.emptyArgs;
        }

        @Override // java.lang.Comparable
        public int compareTo(Timeout timeout) {
            return Long.compare(this.expiration, timeout.expiration);
        }

        public boolean equals(Object obj) {
            return this.expiration == ((Timeout) obj).expiration;
        }

        public int hashCode() {
            return (int) this.expiration;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: clearTimeout, reason: merged with bridge method [inline-methods] */
    public Object whjgU(Object[] objArr) {
        if (objArr.length == 0) {
            throw ScriptRuntime.typeError("Expected function parameter");
        }
        Timeout remove = this.timers.remove(Integer.valueOf(ScriptRuntime.toInt32(objArr[0])));
        if (remove != null) {
            this.timerQueue.remove(remove);
        }
        return Undefined.instance;
    }

    private boolean executeNext(final Context context, final Scriptable scriptable) {
        final Timeout peek = this.timerQueue.peek();
        if (peek == null) {
            return false;
        }
        long currentTimeMillis = peek.expiration - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            Thread.sleep(currentTimeMillis);
        }
        this.timerQueue.remove();
        this.timers.remove(Integer.valueOf(peek.id));
        context.enqueueMicrotask(new Runnable() { // from class: org.mozilla.javascript.tools.shell.X5PRUel
            @Override // java.lang.Runnable
            public final void run() {
                r2.func.call(context, scriptable, r1, Timers.Timeout.this.funcArgs);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setTimeout, reason: merged with bridge method [inline-methods] */
    public Object f6rOkeW(Object[] objArr) {
        if (objArr.length == 0) {
            throw ScriptRuntime.typeError("Expected function parameter");
        }
        if (!(objArr[0] instanceof Function)) {
            throw ScriptRuntime.typeError("Expected first argument to be a function");
        }
        int i = this.lastId + 1;
        this.lastId = i;
        Timeout timeout = new Timeout();
        timeout.id = i;
        timeout.func = (Function) objArr[0];
        timeout.expiration = System.currentTimeMillis() + (objArr.length > 1 ? ScriptRuntime.toInt32(objArr[1]) : 0);
        if (objArr.length > 2) {
            int length = objArr.length - 2;
            Object[] objArr2 = new Object[length];
            timeout.funcArgs = objArr2;
            System.arraycopy(objArr, 2, objArr2, 0, length);
        }
        this.timers.put(Integer.valueOf(i), timeout);
        this.timerQueue.add(timeout);
        return Integer.valueOf(i);
    }

    public void install(Scriptable scriptable) {
        final int i = 0;
        ScriptableObject.defineProperty(scriptable, "setTimeout", new LambdaFunction(scriptable, "setTimeout", 1, new Callable(this) { // from class: UVkYK8wb
            public final /* synthetic */ Timers AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                int i2 = i;
                Timers timers = this.AAWjF6fH;
                switch (i2) {
                    case 0:
                        return timers.f6rOkeW(objArr);
                    default:
                        return timers.whjgU(objArr);
                }
            }
        }), 2);
        final int i2 = 1;
        ScriptableObject.defineProperty(scriptable, "clearTimeout", new LambdaFunction(scriptable, "clearTimeout", 1, new Callable(this) { // from class: UVkYK8wb
            public final /* synthetic */ Timers AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                int i22 = i2;
                Timers timers = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        return timers.f6rOkeW(objArr);
                    default:
                        return timers.whjgU(objArr);
                }
            }
        }), 2);
    }

    public void runAllTimers(Context context, Scriptable scriptable) {
        do {
            context.processMicrotasks();
        } while (executeNext(context, scriptable));
        context.processMicrotasks();
    }
}
