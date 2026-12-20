.class public final LUI_RyPEO;
.super LIkXwYNXjC;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements LUI_IvJGt;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public ETXmI:Z

.field public LyrUgTu:LUI_E9psu;

.field public final QVd7WzeM:LUI_DVH0zZ;

.field public yzolvGg:Z


# direct methods
.method public constructor <init>(LUI_DVH0zZ;)V
    .locals 1

    iget-boolean v0, p1, LUI_DVH0zZ;->rj2oTU:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-direct {p0, v0}, LIkXwYNXjC;-><init>(I)V

    iput-object p1, p0, LUI_RyPEO;->QVd7WzeM:LUI_DVH0zZ;

    return-void
.end method


# virtual methods
.method public final ADIKda(LoYz3mvg60;LWorkMgr_UtE8I3HR0;)LWorkMgr_UtE8I3HR0;
    .locals 0

    const/4 p1, 0x0

    iput-boolean p1, p0, LUI_RyPEO;->ETXmI:Z

    return-object p2
.end method

.method public final HFMOOd6dn(LUI_E9psu;Ljava/util/List;)LUI_E9psu;
    .locals 0

    iget-object p0, p0, LUI_RyPEO;->QVd7WzeM:LUI_DVH0zZ;

    invoke-static {p0, p1}, LUI_DVH0zZ;->f6rOkeW(LUI_DVH0zZ;LUI_E9psu;)V

    iget-boolean p0, p0, LUI_DVH0zZ;->rj2oTU:Z

    if-eqz p0, :cond_0

    sget-object p0, LUI_E9psu;->whjgU:LUI_E9psu;

    return-object p0

    :cond_0
    return-object p1
.end method

.method public final UgSSdblux()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LUI_RyPEO;->ETXmI:Z

    iput-boolean v0, p0, LUI_RyPEO;->yzolvGg:Z

    return-void
.end method

.method public final l844Z(LoYz3mvg60;)V
    .locals 5

    const/4 v0, 0x0

    iput-boolean v0, p0, LUI_RyPEO;->ETXmI:Z

    iput-boolean v0, p0, LUI_RyPEO;->yzolvGg:Z

    iget-object v0, p0, LUI_RyPEO;->LyrUgTu:LUI_E9psu;

    iget-object p1, p1, LoYz3mvg60;->f6rOkeW:Li5UjmW;

    invoke-virtual {p1}, Li5UjmW;->f6rOkeW()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long p1, v1, v3

    if-lez p1, :cond_0

    if-eqz v0, :cond_0

    iget-object p1, v0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    iget-object v1, p0, LUI_RyPEO;->QVd7WzeM:LUI_DVH0zZ;

    iget-object v2, v1, LUI_DVH0zZ;->qLct9R1Ik:LdcU7yW;

    const/16 v3, 0x8

    invoke-virtual {p1, v3}, LUI_egEfn;->HFMOOd6dn(I)LSZfC1kKe;

    move-result-object v4

    invoke-static {v4}, LEffectDef_SzY3wFc;->JDp16(LSZfC1kKe;)LtyxIXOtqM;

    move-result-object v4

    invoke-virtual {v2, v4}, LdcU7yW;->UgSSdblux(LtyxIXOtqM;)V

    iget-object v2, v1, LUI_DVH0zZ;->VqSO4Lt:LdcU7yW;

    invoke-virtual {p1, v3}, LUI_egEfn;->HFMOOd6dn(I)LSZfC1kKe;

    move-result-object p1

    invoke-static {p1}, LEffectDef_SzY3wFc;->JDp16(LSZfC1kKe;)LtyxIXOtqM;

    move-result-object p1

    invoke-virtual {v2, p1}, LdcU7yW;->UgSSdblux(LtyxIXOtqM;)V

    invoke-static {v1, v0}, LUI_DVH0zZ;->f6rOkeW(LUI_DVH0zZ;LUI_E9psu;)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LUI_RyPEO;->LyrUgTu:LUI_E9psu;

    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final pCMOplmOO(Landroid/view/View;LUI_E9psu;)LUI_E9psu;
    .locals 5

    iput-object p2, p0, LUI_RyPEO;->LyrUgTu:LUI_E9psu;

    iget-object v0, p0, LUI_RyPEO;->QVd7WzeM:LUI_DVH0zZ;

    iget-object v1, v0, LUI_DVH0zZ;->VqSO4Lt:LdcU7yW;

    iget-object v2, p2, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, LUI_egEfn;->HFMOOd6dn(I)LSZfC1kKe;

    move-result-object v4

    invoke-static {v4}, LEffectDef_SzY3wFc;->JDp16(LSZfC1kKe;)LtyxIXOtqM;

    move-result-object v4

    invoke-virtual {v1, v4}, LdcU7yW;->UgSSdblux(LtyxIXOtqM;)V

    iget-boolean v1, p0, LUI_RyPEO;->ETXmI:Z

    if-eqz v1, :cond_0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-ne v1, v2, :cond_1

    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    iget-boolean p0, p0, LUI_RyPEO;->yzolvGg:Z

    if-nez p0, :cond_1

    iget-object p0, v0, LUI_DVH0zZ;->qLct9R1Ik:LdcU7yW;

    invoke-virtual {v2, v3}, LUI_egEfn;->HFMOOd6dn(I)LSZfC1kKe;

    move-result-object p1

    invoke-static {p1}, LEffectDef_SzY3wFc;->JDp16(LSZfC1kKe;)LtyxIXOtqM;

    move-result-object p1

    invoke-virtual {p0, p1}, LdcU7yW;->UgSSdblux(LtyxIXOtqM;)V

    invoke-static {v0, p2}, LUI_DVH0zZ;->f6rOkeW(LUI_DVH0zZ;LUI_E9psu;)V

    :cond_1
    :goto_0
    iget-boolean p0, v0, LUI_DVH0zZ;->rj2oTU:Z

    if-eqz p0, :cond_2

    sget-object p0, LUI_E9psu;->whjgU:LUI_E9psu;

    return-object p0

    :cond_2
    return-object p2
.end method

.method public final run()V
    .locals 5

    iget-boolean v0, p0, LUI_RyPEO;->ETXmI:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LUI_RyPEO;->ETXmI:Z

    iput-boolean v0, p0, LUI_RyPEO;->yzolvGg:Z

    iget-object v0, p0, LUI_RyPEO;->LyrUgTu:LUI_E9psu;

    if-eqz v0, :cond_0

    iget-object v1, p0, LUI_RyPEO;->QVd7WzeM:LUI_DVH0zZ;

    iget-object v2, v1, LUI_DVH0zZ;->qLct9R1Ik:LdcU7yW;

    const/16 v3, 0x8

    iget-object v4, v0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    invoke-virtual {v4, v3}, LUI_egEfn;->HFMOOd6dn(I)LSZfC1kKe;

    move-result-object v3

    invoke-static {v3}, LEffectDef_SzY3wFc;->JDp16(LSZfC1kKe;)LtyxIXOtqM;

    move-result-object v3

    invoke-virtual {v2, v3}, LdcU7yW;->UgSSdblux(LtyxIXOtqM;)V

    invoke-static {v1, v0}, LUI_DVH0zZ;->f6rOkeW(LUI_DVH0zZ;LUI_E9psu;)V

    const/4 v0, 0x0

    iput-object v0, p0, LUI_RyPEO;->LyrUgTu:LUI_E9psu;

    :cond_0
    return-void
.end method
