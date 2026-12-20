package defpackage;

/* loaded from: classes2.dex */
public final class neDjS {
    public static String f6rOkeW(Dnch79Iri dnch79Iri) {
        String obj = dnch79Iri.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
