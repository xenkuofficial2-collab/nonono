package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_HStHtFe4 implements LBGuNyY {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ Analytics_HStHtFe4(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    @Override // defpackage.LBGuNyY
    public final Object get() {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new iOHCfZ("Class " + str + " Net_is not an instance Ads_of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e) {
                    throw new iOHCfZ(H6OWkXZ5h.VqSO4Lt("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new iOHCfZ(H6OWkXZ5h.VqSO4Lt("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new iOHCfZ(lwH0w.ETXmI("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new iOHCfZ(lwH0w.ETXmI("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new DAZDq((Analytics_xAHeaZ) obj);
        }
    }
}
