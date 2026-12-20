.class public final LKBPp3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LluC5pdV;


# instance fields
.field public final AAWjF6fH:I

.field public final ADIKda:I

.field public final ETXmI:I

.field public final QVd7WzeM:I

.field public final yzolvGg:LGraphics_LOUczobE;


# direct methods
.method public constructor <init>(IIIILGraphics_LOUczobE;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LKBPp3;->ADIKda:I

    iput p2, p0, LKBPp3;->AAWjF6fH:I

    iput p3, p0, LKBPp3;->QVd7WzeM:I

    iput p4, p0, LKBPp3;->ETXmI:I

    iput-object p5, p0, LKBPp3;->yzolvGg:LGraphics_LOUczobE;

    return-void
.end method


# virtual methods
.method public final UgSSdblux(LulLZ5hwB;JLbf7HG;J)J
    .locals 5

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p4, 0x20

    shr-long v0, p2, p4

    long-to-int v0, v0

    shr-long/2addr p5, p4

    long-to-int p5, p5

    sub-int/2addr v0, p5

    iget p6, p0, LKBPp3;->AAWjF6fH:I

    sub-int v1, v0, p6

    const/4 v2, 0x0

    if-ge v1, p6, :cond_0

    div-int/lit8 v0, v0, 0x2

    if-gez v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LulLZ5hwB;->f6rOkeW()J

    move-result-wide v3

    shr-long/2addr v3, p4

    long-to-int v0, v3

    div-int/lit8 v3, p5, 0x2

    sub-int/2addr v0, v3

    invoke-static {v0, p6, v1}, LEffectDef_p54LN8d;->Nz1TwXGk(III)I

    move-result v0

    :cond_1
    :goto_0
    iget v1, p1, LulLZ5hwB;->ul9uLJUM:I

    iget v3, p0, LKBPp3;->ADIKda:I

    add-int/2addr v1, v3

    invoke-virtual {p1}, LulLZ5hwB;->f6rOkeW()J

    move-result-wide v3

    shr-long/2addr v3, p4

    long-to-int p1, v3

    sub-int/2addr p1, v0

    iget v3, p0, LKBPp3;->QVd7WzeM:I

    mul-int/lit8 v4, v3, 0x2

    if-gt p5, v4, :cond_2

    div-int/lit8 p5, p5, 0x2

    goto :goto_1

    :cond_2
    sub-int/2addr p5, v3

    invoke-static {p1, v3, p5}, LEffectDef_p54LN8d;->Nz1TwXGk(III)I

    move-result p5

    :goto_1
    const-wide v3, 0xffffffffL

    and-long p1, p2, v3

    long-to-int p1, p1

    iget p2, p0, LKBPp3;->ETXmI:I

    sub-int/2addr p1, p2

    sub-int/2addr p1, p6

    sub-int/2addr p1, v1

    if-gez p1, :cond_3

    goto :goto_2

    :cond_3
    move v2, p1

    :goto_2
    int-to-long p1, v0

    shl-long/2addr p1, p4

    int-to-long p3, v1

    and-long/2addr p3, v3

    or-long/2addr p1, p3

    iget-object p0, p0, LKBPp3;->yzolvGg:LGraphics_LOUczobE;

    iget-object p3, p0, LGraphics_LOUczobE;->AAWjF6fH:Ljava/lang/Object;

    check-cast p3, LDataModel_rDGEZzxE;

    iget-object p0, p0, LGraphics_LOUczobE;->QVd7WzeM:Ljava/lang/Object;

    check-cast p0, LDataModel_rDGEZzxE;

    invoke-virtual {p3, p5}, LDataModel_rDGEZzxE;->ADIKda(I)V

    invoke-virtual {p0, v2}, LDataModel_rDGEZzxE;->ADIKda(I)V

    return-wide p1
.end method
