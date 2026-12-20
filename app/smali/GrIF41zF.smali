.class public final LGrIF41zF;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ezDzCv6:LDataModel_V5wTnZ;

.field public final f6rOkeW:LDataModel_V5wTnZ;

.field public final whjgU:LDataModel_V5wTnZ;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LGrIF41zF;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LGrIF41zF;->whjgU:LDataModel_V5wTnZ;

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p1

    iput-object p1, p0, LGrIF41zF;->ezDzCv6:LDataModel_V5wTnZ;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(Ljava/lang/Boolean;)V
    .locals 0

    iget-object p0, p0, LGrIF41zF;->ezDzCv6:LDataModel_V5wTnZ;

    invoke-virtual {p0, p1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method
