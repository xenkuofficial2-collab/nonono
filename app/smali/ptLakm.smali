.class public final LptLakm;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:LDataModel_V5wTnZ;

.field public final ADIKda:LDataModel_V5wTnZ;

.field public final HFMOOd6dn:LDataModel_V5wTnZ;

.field public QVd7WzeM:Z

.field public final UgSSdblux:LDataModel_j7erPF;

.field public final ezDzCv6:LDataModel_V5wTnZ;

.field public final f6rOkeW:LDataModel_V5wTnZ;

.field public final l844Z:LDataModel_V5wTnZ;

.field public final pCMOplmOO:LDataModel_V5wTnZ;

.field public final ul9uLJUM:LDataModel_V5wTnZ;

.field public final whjgU:LDataModel_V5wTnZ;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lojrs38;->ADIKda:Lojrs38;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->f6rOkeW:LDataModel_V5wTnZ;

    sget-object v0, Lc65denh;->ADIKda:Lc65denh;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->whjgU:LDataModel_V5wTnZ;

    new-instance v0, LGXIrryl0;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LGXIrryl0;-><init>(J)V

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->ezDzCv6:LDataModel_V5wTnZ;

    new-instance v0, LGXIrryl0;

    invoke-direct {v0, v1, v2}, LGXIrryl0;-><init>(J)V

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->ul9uLJUM:LDataModel_V5wTnZ;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    new-instance v3, LDataModel_yluye;

    invoke-direct {v3, v0, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->l844Z:LDataModel_V5wTnZ;

    new-instance v0, LDataModel_j7erPF;

    const/4 v3, 0x0

    invoke-direct {v0, v3}, LDataModel_j7erPF;-><init>(F)V

    iput-object v0, p0, LptLakm;->UgSSdblux:LDataModel_j7erPF;

    const/4 v0, 0x0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v3

    iput-object v3, p0, LptLakm;->HFMOOd6dn:LDataModel_V5wTnZ;

    new-instance v3, LGXIrryl0;

    invoke-direct {v3, v1, v2}, LGXIrryl0;-><init>(J)V

    invoke-static {v3}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    iput-object v1, p0, LptLakm;->pCMOplmOO:LDataModel_V5wTnZ;

    sget-object v1, LLQieKsISC;->ADIKda:LLQieKsISC;

    invoke-static {v1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    iput-object v1, p0, LptLakm;->ADIKda:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LptLakm;->AAWjF6fH:LDataModel_V5wTnZ;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(J)V
    .locals 1

    new-instance v0, LGXIrryl0;

    invoke-direct {v0, p1, p2}, LGXIrryl0;-><init>(J)V

    iget-object p0, p0, LptLakm;->pCMOplmOO:LDataModel_V5wTnZ;

    invoke-virtual {p0, v0}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method
