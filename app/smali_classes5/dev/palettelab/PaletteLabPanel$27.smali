.class Ldev/palettelab/PaletteLabPanel$27;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$b:Ljava/lang/String;

.field final synthetic val$resetCurrent:Z

.field final synthetic val$seq:I


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;ILjava/lang/String;Z)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 456
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput p2, p0, Ldev/palettelab/PaletteLabPanel$27;->val$seq:I

    iput-object p3, p0, Ldev/palettelab/PaletteLabPanel$27;->val$b:Ljava/lang/String;

    iput-boolean p4, p0, Ldev/palettelab/PaletteLabPanel$27;->val$resetCurrent:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .prologue
    .line 458
    iget v0, p0, Ldev/palettelab/PaletteLabPanel$27;->val$seq:I

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->genSeq:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$3300(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    if-eq v0, v1, :cond_b

    .line 474
    :goto_a
    return-void

    .line 459
    :cond_b
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$3400(Ldev/palettelab/PaletteLabPanel;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$27;->val$b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 460
    if-eqz v0, :cond_23

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-boolean v2, p0, Ldev/palettelab/PaletteLabPanel$27;->val$resetCurrent:Z

    # invokes: Ldev/palettelab/PaletteLabPanel;->applyGen(Ljava/util/List;Z)V
    invoke-static {v1, v0, v2}, Ldev/palettelab/PaletteLabPanel;->access$3500(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;Z)V

    goto :goto_a

    .line 461
    :cond_23
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/4 v1, 0x1

    # setter for: Ldev/palettelab/PaletteLabPanel;->busy:Z
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$3602(Ldev/palettelab/PaletteLabPanel;Z)Z

    .line 462
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$27$1;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$27$1;-><init>(Ldev/palettelab/PaletteLabPanel$27;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 473
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    goto :goto_a
.end method
