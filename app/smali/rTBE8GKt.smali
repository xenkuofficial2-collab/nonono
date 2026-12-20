.class public final LrTBE8GKt;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final HFMOOd6dn:LDataModel_rDGEZzxE;

.field public UgSSdblux:Z

.field public final ezDzCv6:LDataModel_j7erPF;

.field public final f6rOkeW:LDataModel_V5wTnZ;

.field public final l844Z:LDataModel_V5wTnZ;

.field public pCMOplmOO:I

.field public final ul9uLJUM:LDataModel_rDGEZzxE;

.field public final whjgU:LDataModel_V5wTnZ;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    iput-object v1, p0, LrTBE8GKt;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LrTBE8GKt;->whjgU:LDataModel_V5wTnZ;

    new-instance v0, LDataModel_j7erPF;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDataModel_j7erPF;-><init>(F)V

    iput-object v0, p0, LrTBE8GKt;->ezDzCv6:LDataModel_j7erPF;

    new-instance v0, LDataModel_rDGEZzxE;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object v0, p0, LrTBE8GKt;->ul9uLJUM:LDataModel_rDGEZzxE;

    const/4 v0, 0x0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LrTBE8GKt;->l844Z:LDataModel_V5wTnZ;

    new-instance v0, LDataModel_rDGEZzxE;

    const/16 v1, 0x1e

    invoke-direct {v0, v1}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object v0, p0, LrTBE8GKt;->HFMOOd6dn:LDataModel_rDGEZzxE;

    return-void
.end method


# virtual methods
.method public final ezDzCv6()Z
    .locals 0

    iget-object p0, p0, LrTBE8GKt;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public final f6rOkeW()V
    .locals 3

    invoke-virtual {p0}, LrTBE8GKt;->ul9uLJUM()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, LrTBE8GKt;->pCMOplmOO:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LrTBE8GKt;->pCMOplmOO:I

    iget-object p0, p0, LrTBE8GKt;->whjgU:LDataModel_V5wTnZ;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    sget-object p0, LYsU7tp;->f6rOkeW:LGLRender_qcMlACWN;

    sget-object p0, LYsU7tp;->ul9uLJUM:LRpx5juwcg;

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    sput-object v0, LYsU7tp;->ul9uLJUM:LRpx5juwcg;

    sget-object v1, LYsU7tp;->f6rOkeW:LGLRender_qcMlACWN;

    if-eqz v1, :cond_3

    iget-object v1, v1, LGLRender_qcMlACWN;->wZgCypW:LGLRender_Yh9SB1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, LGLRender_Yh9SB1;->w1oFEcp8:LRpx5juwcg;

    if-ne v2, p0, :cond_2

    iput-object v0, v1, LGLRender_Yh9SB1;->w1oFEcp8:LRpx5juwcg;

    :cond_2
    iget-object p0, v1, LGLRender_Yh9SB1;->ezDzCv6:Ltw5kSC8X;

    invoke-virtual {p0}, Ltw5kSC8X;->ul9uLJUM()V

    :cond_3
    :goto_0
    return-void
.end method

.method public final l844Z()V
    .locals 4

    invoke-virtual {p0}, LrTBE8GKt;->f6rOkeW()V

    sget-object v0, LYsU7tp;->f6rOkeW:LGLRender_qcMlACWN;

    const/4 v0, 0x0

    sput-object v0, LYsU7tp;->l844Z:LwGMl1V;

    sget-object v1, LYsU7tp;->f6rOkeW:LGLRender_qcMlACWN;

    if-eqz v1, :cond_0

    iget-object v1, v1, LGLRender_qcMlACWN;->wZgCypW:LGLRender_Yh9SB1;

    iput-object v0, v1, LGLRender_Yh9SB1;->UhKhm3qDn:LwGMl1V;

    :cond_0
    sput-object v0, LYsU7tp;->UgSSdblux:LwGMl1V;

    const/4 v1, 0x0

    sput-boolean v1, LYsU7tp;->HFMOOd6dn:Z

    sget-object v2, LYsU7tp;->f6rOkeW:LGLRender_qcMlACWN;

    if-eqz v2, :cond_1

    iget-object v3, v2, LGLRender_qcMlACWN;->wZgCypW:LGLRender_Yh9SB1;

    iput-object v0, v3, LGLRender_Yh9SB1;->kYyJL6z:LwGMl1V;

    iget-object v2, v2, LGLRender_qcMlACWN;->wZgCypW:LGLRender_Yh9SB1;

    iput-boolean v1, v2, LGLRender_Yh9SB1;->u7AVZt5:Z

    :cond_1
    iget-object p0, p0, LrTBE8GKt;->l844Z:LDataModel_V5wTnZ;

    invoke-virtual {p0, v0}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final ul9uLJUM()Z
    .locals 0

    iget-object p0, p0, LrTBE8GKt;->whjgU:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public final whjgU(J)Ljava/lang/Long;
    .locals 4

    iget-object v0, p0, LrTBE8GKt;->ul9uLJUM:LDataModel_rDGEZzxE;

    invoke-virtual {v0}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    int-to-long v0, v0

    const-wide/16 v2, 0x3e8

    mul-long/2addr v0, v2

    iget-object p0, p0, LrTBE8GKt;->HFMOOd6dn:LDataModel_rDGEZzxE;

    invoke-virtual {p0}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result p0

    const/4 v2, 0x1

    if-ge p0, v2, :cond_1

    move p0, v2

    :cond_1
    int-to-long v2, p0

    div-long/2addr v0, v2

    add-long/2addr v0, p1

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method
