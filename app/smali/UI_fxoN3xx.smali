.class public final synthetic LUI_fxoN3xx;
.super LigZqu;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# static fields
.field public static final VqSO4Lt:LUI_fxoN3xx;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LUI_fxoN3xx;

    const-string v4, "<init>(Landroid/view/View;)V"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, LMediaCodec_khwFzL;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, LigZqu;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LUI_fxoN3xx;->VqSO4Lt:LUI_fxoN3xx;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroid/view/View;

    new-instance p0, LMediaCodec_khwFzL;

    invoke-direct {p0, p1}, LMediaCodec_khwFzL;-><init>(Landroid/view/View;)V

    return-object p0
.end method
