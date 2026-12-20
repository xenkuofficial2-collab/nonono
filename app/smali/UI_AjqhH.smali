.class public final LUI_AjqhH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic ezDzCv6:LUI_IvJGt;

.field public f6rOkeW:LUI_E9psu;

.field public final synthetic whjgU:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;LUI_IvJGt;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, LUI_AjqhH;->whjgU:Landroid/view/View;

    iput-object p2, p0, LUI_AjqhH;->ezDzCv6:LUI_IvJGt;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, LUI_AjqhH;->f6rOkeW:LUI_E9psu;

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 5

    invoke-static {p2, p1}, LUI_E9psu;->ezDzCv6(Landroid/view/WindowInsets;Landroid/view/View;)LUI_E9psu;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v2, p0, LUI_AjqhH;->ezDzCv6:LUI_IvJGt;

    const/16 v3, 0x1e

    if-ge v1, v3, :cond_0

    iget-object v4, p0, LUI_AjqhH;->whjgU:Landroid/view/View;

    invoke-static {p2, v4}, LGraphics_fW5TN4;->f6rOkeW(Landroid/view/WindowInsets;Landroid/view/View;)V

    iget-object p2, p0, LUI_AjqhH;->f6rOkeW:LUI_E9psu;

    invoke-virtual {v0, p2}, LUI_E9psu;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {v2, p1, v0}, LUI_IvJGt;->pCMOplmOO(Landroid/view/View;LUI_E9psu;)LUI_E9psu;

    move-result-object p0

    invoke-virtual {p0}, LUI_E9psu;->whjgU()Landroid/view/WindowInsets;

    move-result-object p0

    return-object p0

    :cond_0
    iput-object v0, p0, LUI_AjqhH;->f6rOkeW:LUI_E9psu;

    invoke-interface {v2, p1, v0}, LUI_IvJGt;->pCMOplmOO(Landroid/view/View;LUI_E9psu;)LUI_E9psu;

    move-result-object p0

    if-lt v1, v3, :cond_1

    invoke-virtual {p0}, LUI_E9psu;->whjgU()Landroid/view/WindowInsets;

    move-result-object p0

    return-object p0

    :cond_1
    sget-object p2, LUI_YLklNBk9A;->f6rOkeW:Ljava/lang/reflect/Field;

    invoke-static {p1}, LUI_ygXxFg;->f6rOkeW(Landroid/view/View;)V

    invoke-virtual {p0}, LUI_E9psu;->whjgU()Landroid/view/WindowInsets;

    move-result-object p0

    return-object p0
.end method
